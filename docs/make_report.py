from pathlib import Path
import argparse, math
from reportlab.pdfgen import canvas
from reportlab.lib.pagesizes import A4
from reportlab.lib.colors import HexColor, white
from reportlab.lib.utils import ImageReader
from reportlab.platypus import Paragraph
from reportlab.lib.styles import ParagraphStyle
from xml.sax.saxutils import escape
root=Path(__file__).resolve().parent.parent
parser=argparse.ArgumentParser();parser.add_argument('--native',action='store_true');args=parser.parse_args()
folder=root/'docs'/('screenshots' if args.native else 'preview-captures')
names=['01-home','02-diagnosis','03-history','04-community','05-post','06-editor','07-calculator','08-settings']
for n in names:
 if not (folder/(n+'.png')).is_file(): raise SystemExit('Missing evidence: '+str(folder/(n+'.png')))
out=root/'KisanAI_Assignment2.pdf'; c=canvas.Canvas(str(out),pagesize=A4);c.setTitle('KisanAI | Assignment 2');c.setAuthor('Muhammad Abu Bakar');W,H=A4
G=HexColor('#2E7D32');D=HexColor('#1B1B1B');M=HexColor('#4F6050');B=HexColor('#B7C9AE');P=HexColor('#F4F9F1');A=HexColor('#F9A825');RED=HexColor('#C62828')
def txt(x,y,s,size=10,font='Helvetica',color=D):c.setFillColor(color);c.setFont(font,size);c.drawString(x,y,s)
def para(x,y,w,s,size=10,color=D,leading=None):
 st=ParagraphStyle('p',fontName='Helvetica',fontSize=size,leading=leading or size*1.35,textColor=color);p=Paragraph(s,st);_,h=p.wrap(w,1000);p.drawOn(c,x,y-h);return y-h
def line(x1,y1,x2,y2,color=B):c.setStrokeColor(color);c.setLineWidth(.7);c.line(x1,y1,x2,y2)
def rect(x,y,w,h,fill=P,stroke=B,r=10):c.setFillColor(fill);c.setStrokeColor(stroke);c.roundRect(x,y,w,h,r,fill=1,stroke=1)
def header(n,title,sub):
 c.setFillColor(G);c.rect(0,H-11,W,11,fill=1,stroke=0);txt(35,H-37,'KISANAI  /  MOBILE APPLICATION DEVELOPMENT',9,'Helvetica-Bold',G);txt(35,H-70,title,25,'Helvetica-Bold');txt(35,H-88,sub,9,'Helvetica',M);line(35,H-103,W-35,H-103)
 line(35,36,W-35,36);txt(35,22,'PAF-IAST  |  B24F1022SE026  |  10 DEC 2026',8,'Helvetica',M);txt(W-96,22,f'{n:02d} / 04',8,'Helvetica-Bold',G)
def section(y,s):txt(35,y,s,13,'Helvetica-Bold',G)
def node(x,y,w,h,top,bottom='',selected=False):rect(x,y,w,h,P if selected else white,G if selected else B,7);txt(x+9,y+h-16,top,10,'Helvetica-Bold',G if selected else D);txt(x+9,y+8,bottom,8,'Helvetica',M) if bottom else None
def arrow(x1,y1,x2,y2):
 c.setStrokeColor(G);c.setLineWidth(1);c.line(x1,y1,x2,y2);a=math.atan2(y2-y1,x2-x1);c.line(x2,y2,x2-6*math.cos(a-.45),y2-6*math.sin(a-.45));c.line(x2,y2,x2-6*math.cos(a+.45),y2-6*math.sin(a+.45))
header(1,'User interface & navigation','Assignment 2  /  Individual submission  /  10 marks')
rect(35,628,525,95);txt(49,699,'Muhammad Abu Bakar',15,'Helvetica-Bold');txt(49,681,'B24F1022SE026  |  School of Computing Sciences  |  PAF-IAST',10);para(49,669,490,'Android crop-care UI for Pakistani farmers: eight static-data screens and four navigation tabs.',10);txt(49,639,'Repository: github.com/MAbuBakar01/KisanAi',10,'Helvetica-Bold',G);c.linkURL('https://github.com/MAbuBakar01/KisanAi',(48,638,530,654),relative=0)
section(604,'01  /  Updated screen flow')
# nodes main tabs; lower stack screens
node(35,532,124,44,'1  Home / Capture','START',True);node(167,532,124,44,'3  History','List',True);node(299,532,124,44,'4  Community','Board',True);node(431,532,129,44,'7  Calculator','Tab',True)
node(35,465,124,40,'8  Settings','Back to Home');node(167,465,124,40,'2  Diagnosis','Record detail');node(299,465,124,40,'5  Post detail','Comments');node(431,465,129,40,'6  Create / Edit','Form')
arrow(97,532,97,505);arrow(229,532,229,505);# peer tabs do not need a directional arrow; # visual connection for tabs; actual home to diag indicated below
arrow(361,532,361,505);arrow(423,485,431,485)
# explicit Home -> diagnosis line routed to bottom of diagnosis
c.setStrokeColor(G);c.setLineWidth(1);c.line(147,532,147,518);c.line(147,518,206,518);arrow(206,518,206,505)
# board to new: elbow above lower node
c.line(406,532,406,517);c.line(406,517,498,517);arrow(498,517,498,505)
# share route below
c.line(229,465,229,446);c.line(229,446,495,446);arrow(495,446,495,465)
txt(292,434,'Share to Community',8,'Helvetica',G)
para(35,422,525,'<b>Navigation:</b> four peer tabs; Home → Diagnosis / Settings; History → Diagnosis; Community → Post / New Post; Post → Edit; Diagnosis → Share. Back returns to the previous screen. Confirmed mock deletes return to History or Community.',9.5)
section(355,'02  /  Design continuity and scope')
para(35,340,525,'The A1 wireframes govern the screen mapping. The A1 diagram’s ambiguous History-to-Post and Calculator-to-New-Post arrows are corrected. A visible New Post button replaces the floating control. The eight screens and original green/amber palette remain; forest gradients, compact app copy, right-aligned Urdu headings and task-specific rounded icons refine the UI.',10)
para(35,286,525,'<b>Stack:</b> Kotlin, Jetpack Compose Material 3, Navigation Compose, hard-coded Kotlin models, no database or API. The camera, gallery, diagnosis, save/delete and calculator actions are simulated; no persistent changes are made.',10)
section(225,'03  /  Style guide')
for i,(name,col) in enumerate([('Primary','#2E7D32'),('Accent','#F9A825'),('Background','#F4F9F1'),('Text','#1B1B1B'),('Error','#C62828'),('Forest','#174C32')]):
 x=35+i*88;rect(x,174,75,25,HexColor(col),B,5);txt(x,160,name,8,'Helvetica-Bold');txt(x,148,col,8,'Helvetica',M)
para(35,130,525,'14–22 dp corners; 48 dp minimum actions; labelled severity; adaptive paired controls. Noto Sans/system sans-serif; optional Noori Nastaleeq Regular asset, normal weight and generous RTL line height. Bilingual headings; full translation and voice remain A4.',9.5)
status='Native evidence supplied by student; verify actual build and commits before submission.' if args.native else 'DRAFT EVIDENCE: browser captures only. Native build, device screenshots, video and GitHub push remain outstanding.'
rect(35,49,525,40,HexColor('#FFF0CD'),A,6);para(45,80,505,status,9,leading=11)
c.showPage()
labels=[('01  Home / Capture','Start, sample photo and diagnosis action.'),('02  Diagnosis / Record','Mock severity, notes and share.'),('03  History','Search, filters and list items.'),('04  Community Board','Sample posts and new-post entry.'),('05  Post Detail','Comments and edit/delete actions.'),('06  Create / Edit Post','Required title, crop and description.'),('07  Pesticide Calculator','Static result and warning layout.'),('08  Settings','Preview preferences and disclaimer.')]
for page,offset in [(2,0),(3,4)]:
 header(page,'Screen evidence',('Native Android screenshots' if args.native else 'Browser companion captures — not Android runtime screenshots')+'  /  '+('Primary screens & lists' if page==2 else 'Detail, form and utilities'))
 for j in range(4):
  i=offset+j;x=35+(j%2)*267;y=H-124-(j//2)*331
  txt(x,y,labels[i][0],12,'Helvetica-Bold',G);txt(x,y-15,labels[i][1],8.4,'Helvetica',M)
  im=ImageReader(str(folder/(names[i]+'.png')));iw,ih=im.getSize();scale=min(244/iw,286/ih);ww=iw*scale;hh=ih*scale;xx=x+(244-ww)/2;yy=y-28-hh
  c.setStrokeColor(B);c.setLineWidth(.7);c.rect(xx-1,yy-1,ww+2,hh+2,stroke=1,fill=0);c.drawImage(im,xx,yy,ww,hh)
 c.showPage()
header(4,'Implementation summary','Reusable components, contribution and verification')
section(718,'04  /  Shared components')
rows=[('Panel / SamplePhoto','Home, diagnosis, history, community, post, calculator, settings'),('Action','Home, diagnosis, community, editor, calculator and settings'),('Field / Choice','Home, history, diagnosis, editor, calculator and settings'),('Tag / RecordCard / Intro','Severity and crop labels; records on Home and History'),('AdaptivePair / Empty / Confirm','Scrolling layout, empty list and delete confirmation states')]
y=702
for j,(a,b) in enumerate(rows):
 if j%2==0:c.setFillColor(P);c.rect(35,y-28,525,28,stroke=0,fill=1)
 txt(43,y-17,a,9,'Helvetica-Bold');para(222,y-8,330,b,9);y-=28
section(542,'05  /  Code organization')
para(35,527,525,'<b>Theme.kt</b> — palette, typography, spacing &amp; shapes. <b>MockData.kt</b> — immutable fixture models. <b>Components.kt</b> — shared widgets. <b>MainActivity.kt</b> — navigation and app shell. <b>Screens.kt</b> — eight UI screens and temporary state.',10)
section(466,'06  /  Verification and UI quality')
para(35,451,525,'Browser preview checks passed: eight screens, navigation paths, search/filter/empty, form validation, mock delete return, calculator warning, and control bounds and minimum height across 10 portrait/landscape viewports (280–1024 CSS px). Kotlin/Gradle syntax parsed successfully; native build, system back and device behavior remain unverified.',10)
section(385,'07  /  Contribution table')
rect(35,292,525,76,white,B,6);txt(45,349,'Member',9,'Helvetica-Bold',G);txt(213,349,'Responsibility / evidence',9,'Helvetica-Bold',G);line(45,341,550,341);para(45,334,158,'Muhammad Abu Bakar<br/>B24F1022SE026<br/>Individual owner',9);para(213,334,334,'Sole project responsibility (100% ownership). AI-assisted source and documentation; student review, build, validation and actual commits must be completed and recorded.',9)
section(280,'08  /  Tools used')
para(35,265,525,'Kotlin, Jetpack Compose Material 3, Navigation Compose, Android Studio (target IDE), Gradle (build configuration), Git/GitHub (repository), Chromium/Playwright (browser preview tests), Python/ReportLab (report), ChatGPT (AI-assisted drafting of code and documents). Crop images reused from A1 wireframes. Urdu headings use available Noto Nastaliq Regular fallback; exact Noori font is not bundled.',10)
section(193,'09  /  Submission status and next phase')
para(35,178,525,'Repository: public A1 link verified; A2 source not pushed by the generator. Native build and device walkthrough are not verified here. Follow the included recording checklist and capture instructions. A3 will add Gemini, camera, Room CRUD, stored-data search and calculator logic.',10)
rect(35,49,525,59,HexColor('#FFF0CD'),A,6);para(46,98,502,'<b>Important:</b> '+('This report uses files supplied as native screenshots. Confirm the source, actual video and genuine commit history before submitting.' if args.native else 'This is a report draft with actual browser-preview captures, not proof of a native Android run. Replace the eight captures with device screenshots, regenerate with --native, and attach the 1–2 minute Android recording.'),9.5)
c.showPage();c.save();print(out)
