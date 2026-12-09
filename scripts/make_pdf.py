"""Generate submission PDF only when all five real application screenshots exist."""
import argparse
from pathlib import Path
from reportlab.pdfgen import canvas
from reportlab.lib.pagesizes import A4
from reportlab.lib.colors import HexColor, white
from reportlab.lib.utils import ImageReader

SCREENS = [
    ("01-login", "Login & Register", "Mock login, account registration and input validation."),
    ("02-dashboard", "Main Home Screen (Dashboard)", "Today's classes, deadlines and quick actions."),
    ("03-tasks", "Tasks & Assignments", "View, add, edit, delete and complete assignments."),
    ("04-notes", "Course Notes", "Create and organize lecture notes by subject."),
    ("05-profile", "Profile & Settings", "Student details, theme, reminder preference and logout."),
]
p = argparse.ArgumentParser()
p.add_argument("--student-id", required=True)
p.add_argument("--screenshots", default="captures")
p.add_argument("--output", default="submission/UniTask_Stage2_UI.pdf")
a = p.parse_args()
if not a.student_id.strip() or a.student_id.strip().lower() in {"unknown", "placeholder", "student-id"}:
    p.error("Enter the real student ID.")
paths = [Path(a.screenshots) / (key + ".png") for key, _, _ in SCREENS]
for path in paths:
    if not path.is_file(): p.error(f"Missing real app screenshot: {path}")
    ImageReader(str(path)).getSize()
output = Path(a.output)
output.parent.mkdir(parents=True, exist_ok=True)
w, h = A4
c = canvas.Canvas(str(output), pagesize=A4)
c.setTitle("UniTask - Stage 02 UI Documentation")
c.setAuthor("Mohamed Maher Shehda Fayyad")
for i, ((_, title, description), path) in enumerate(zip(SCREENS, paths), 1):
    c.setFillColor(HexColor("#4F46E5")); c.rect(0, h-92, w, 92, fill=1, stroke=0)
    c.setFillColor(white); c.setFont("Helvetica-Bold", 25); c.drawString(36, h-43, "UniTask")
    c.setFont("Helvetica", 11); c.drawString(36, h-64, "Student Companion  |  Stage 02 - UI Design & Project Structure")
    c.setFillColor(HexColor("#1C2338")); c.setFont("Helvetica", 10)
    c.drawString(36, h-112, "Student: Mohamed Maher Shehda Fayyad")
    c.drawString(36, h-127, f"Student ID: {a.student_id}")
    c.drawString(36, h-142, "Course: Mobile Application Development 3_176")
    c.setFont("Helvetica-Bold", 19); c.drawString(36, h-179, f"{i:02d} / {title}")
    c.setFont("Helvetica", 10); c.drawString(36, h-197, description)
    img = ImageReader(str(path)); iw, ih = img.getSize()
    ratio = min((w-80)/iw, (h-259)/ih)
    dw, dh = iw*ratio, ih*ratio
    c.drawImage(img, (w-dw)/2, 39+(h-259-dh)/2, dw, dh)
    c.setStrokeColor(HexColor("#DCE0ED")); c.line(36, 32, w-36, 32)
    c.setFillColor(HexColor("#515970")); c.setFont("Helvetica", 9)
    c.drawString(36, 18, "Actual application screenshot | Android debug build")
    c.drawRightString(w-36, 18, f"{i} / 5")
    c.showPage()
c.save()
print(output)
