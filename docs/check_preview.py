from playwright.sync_api import sync_playwright
from pathlib import Path
root=Path(__file__).resolve().parent.parent; out=root/'docs/preview-captures'
with sync_playwright() as p:
 b=p.chromium.launch(executable_path=__import__('os').environ.get('CHROMIUM_PATH','/usr/bin/chromium'),args=['--no-sandbox']); page=b.new_page(viewport={'width':390,'height':960},device_scale_factor=2); errors=[];page.on('pageerror',lambda e:errors.append(str(e)));page.on('dialog',lambda d:d.accept());page.set_content((root/'preview/index.html').read_text())
 def cap(n): page.evaluate("document.querySelector('.toast')?.remove()"); page.screenshot(path=str(out/(n+'.png')))
 def click(t): page.get_by_role('button',name=t,exact=True).click()
 cap('01-home'); click('Diagnose with AI'); cap('02-diagnosis'); click('Share to Community'); assert page.locator('#title').input_value()=='Yellow Rust on Wheat';click('Cancel');click('Back');click('History');cap('03-history');page.locator('#search').fill('not found');assert page.get_by_text('Nothing found').is_visible();page.locator('#search').fill('');page.locator('#severity').select_option('Severe');assert page.locator('#results .card').count()==1;page.locator('#severity').select_option('Any');page.locator('#results .card').first.click();click('Delete');assert page.locator('header h1').inner_text()=='History';click('Community');cap('04-community');page.locator('#results .card').first.click();cap('05-post');click('Edit');cap('06-editor');click('Cancel');click('Delete');click('+ New post');click('Save post');assert page.locator('#err-title').inner_text();page.locator('#title').fill('Test');page.locator('#description').fill('Test notes');click('Save post');click('Calculator');click('Calculate');cap('07-calculator');page.locator('#product').select_option('Restricted sample product');click('Calculate');assert page.get_by_text('Restricted sample — do not use').is_visible();page.locator('#size').fill('0');click('Calculate');assert page.locator('#err-size').inner_text();click('Home');click('Settings');cap('08-settings');click('Back');assert page.locator('header h1').inner_text()=='KisanAI';assert not errors,errors
 # responsive checks in browser mirror only
 for width,height in ((280,640),(320,568),(360,740),(390,844),(412,915),(480,900),(600,960),(768,1024),(740,360),(1024,600)):
  page.set_viewport_size({'width':width,'height':height});
  for name in ('home','history','community','calculator','settings','diagnosis','post','editor'):
   page.evaluate(f"screen='{name}'; id=0; mode='edit'; render()")
   assert page.evaluate('document.querySelector("main").scrollWidth <= document.querySelector("main").clientWidth'),(width,name)
   issues=page.evaluate("""() => { const root=document.querySelector('#phone').getBoundingClientRect(); return [...document.querySelectorAll('main button,main input,main select,main textarea,nav button,header button')].filter(e=>e.getClientRects().length).filter(e=>{const b=e.getBoundingClientRect();return b.left<root.left-1||b.right>root.right+1||b.height<47.5}).map(e=>e.textContent.trim()||e.id||e.getAttribute('aria-label')) }""")
   assert not issues,(width,height,name,issues)
 b.close()
 print('PASS: browser preview all eight screens, navigation, form error, history filter/empty, mock deletes, calculator warning/validation; 10 viewport configurations from 280 to 1024 CSS pixels, portrait and landscape; control bounds and minimum height. Android not tested.')
