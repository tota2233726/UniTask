"""Copy actual test screenshots from a connected debug Android device."""
import argparse
import pathlib
import subprocess

NAMES = ("01-login", "02-dashboard", "03-tasks", "04-notes", "05-profile")
parser = argparse.ArgumentParser()
parser.add_argument("--adb", default="adb")
parser.add_argument("--output", default="captures")
args = parser.parse_args()
output = pathlib.Path(args.output)
output.mkdir(parents=True, exist_ok=True)
for name in NAMES:
    content = subprocess.check_output([args.adb, "exec-out", "run-as", "com.unitask.app", "cat", f"files/screenshots/{name}.png"])
    if not content.startswith(b"\x89PNG\r\n\x1a\n"):
        raise SystemExit(f"Invalid or missing real screenshot: {name}")
    (output / f"{name}.png").write_bytes(content)
    print(f"Saved {name}.png")
