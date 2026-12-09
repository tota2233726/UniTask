"""Install APKs, run navigation test, collect real screenshots."""
import argparse
import subprocess
import sys
from pathlib import Path

parser = argparse.ArgumentParser()
parser.add_argument('--adb', default='adb')
args = parser.parse_args()
root = Path(__file__).resolve().parent.parent
app = root / 'app/build/outputs/apk/debug/app-debug.apk'
test = root / 'app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk'
for apk in (app, test):
    if not apk.is_file():
        raise SystemExit(f'Missing {apk}. Build assembleDebug and assembleDebugAndroidTest first.')
    subprocess.run([args.adb, 'install', '-r', '-t', str(apk)], check=True)
subprocess.run([args.adb, 'shell', 'pm', 'clear', 'com.unitask.app'], check=True)
result = subprocess.run([args.adb, 'shell', 'am', 'instrument', '-w', '-r', 'com.unitask.app.test/androidx.test.runner.AndroidJUnitRunner'], capture_output=True, text=True, check=True)
print(result.stdout)
if 'OK (1 test)' not in result.stdout or 'FAILURES!!!' in result.stdout:
    raise SystemExit('Navigation test did not pass; screenshots are not accepted.')
subprocess.run([sys.executable, str(root / 'scripts/collect_screenshots.py'), '--adb', args.adb, '--output', str(root / 'captures')], check=True)
