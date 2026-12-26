Dubai Queen App v4.4 - Full Model Step 1
Account (Individual/Salon-Spa/Trading/Freelancer/Staff), Trading/Freelancer licence+TRN pending approve,
522 product, 46 real photo, cart, checkout full fill, COD only, invoice.
Order Firebase (free) dubaiqueen/orders-e jabe; offline hole phone-e save, pore auto jabe.
Warehouse/GM panel: Dubai_Queen_Warehouse_Panel.html (order, print, approve, driver search)
Database design: DATABASE_DESIGN.txt

Stock: prottek product card-e customer 'Stock: X pcs' dekhbe; stock 0 hole Out of stock, cart-e jog hobe na.
Stock ekhon placeholder 10 pcs sob product-e — Warehouse panel theke stock bodlano porer step.

v2.2: Fixed debug keystore (android/app/debug.p12) — sob version-e eki signature thakbe,
update install-e "package appears to be invalid" asbe na. Keystore file delete/regenerate korbe na.
Build: assembleDebug (signed). Phone-e ekbar purono app uninstall kore v2.2 install korte hobe,
tarpor theke update sorasori hobe.

v2.3: Website-er same color option — 5 product-e asol colour swatch (Non-Woven Bedroll JQ01/02/03, Disposable Tube Gown, Disposable Bra), customer colour beche cart/order/invoice-e colour dekhbe. 434 product-e website-er variant/size/pack label. WhatsApp order button (shop number) cart-e jog.

v2.4: Website-er baki sob — 5 language (EN/AR/ML/HI/BN, website translation), sales agent chat (rule-based, fixed shop price, human hole WhatsApp contact), delivery charge checkout-e (Dubai AED 25, Other emirates AED 40, AED 500+ free, Intl cargo TBD — website niyom), dark mode, Show more pagination (48 kore, sob 522 product).

v2.5: Checkout-e delivery date + time option — customer din bachbe (date picker, aj theke, ager din hobe na) ar somoy: joto taratari / 2 ghonta por / 4 ghonta por / nirdishto somoy (time picker). Baddhotamulok. Delivery date/time order data, invoice summary, WhatsApp order text ar Warehouse panel invoice-e dekhabe.
v2.5 aro: My Orders button — customer nijer order dekhbe (phone-e save + login thakle server theke). Delivery date/time-er 24 ghonta age porjonto Cancel Order button; 24 ghontar kom baki thakle cancel hobe na, karon lekha dekhabe. Cancel hole status cancelled server-e jabe (offline hole queue, login/internet hole auto).

v3.0: Account panel 5 language (EN/AR/ML/HI/BN) sesh. Warehouse invoice ekhon
Jahid-er photo format-e exact TAX INVOICE structure (client/mobile/billing date/
invoice number/address/remark, table SR/product/qty/unit/unit price/amount/
VAT 5%/total/outgoing, terms, total/VAT/delivery/grand total, payment term,
bill/delivery/prepared/consignee signature) — A4 print.
Security: SECURITY_RULES.json + SECURITY_STEP_BANGLA.txt — customer sudhu nijer
order, panel sudhu admin list, login chara keu dhukte parbe na. Rules console-e
bosate hobe (backup niye, purono rules muche na, sudhu dubaiqueen ongsho jog).
Warehouse panel laptop-e: docs/warehouse/index.html (GitHub Pages /docs theke
https://jahid-5243.github.io/dubai-queen-mobile-app/warehouse/) +
LAPTOP_PANEL_STEP_BANGLA.txt. Panel ekhon admin check kore khulbe.
Exam pack alada zip: Dubai_Queen_Final_Project (PyCharm main.py).

v3.1: Delivery earliest porer din bikal 4ta theke (rat 10tay order korleo porer
din dupur/bikal 4ta theke jekono somoy delivery pabe), sorbochcho 1 week (7 din)
porjonto date beche neowa jabe. Time slot beche neowa date-e: joto taratari =
bikal 4ta, 2 ghonta por = sondha 6ta, 4 ghonta por = rat 8ta, nirdishto somoy =
bikal 4tar por jekono somoy (4tar age hole order hobe na). Checkout-e earliest
delivery date/time clear lekha dekhabe. WhatsApp order-eo eki niyom.
Cancel Order: delivery-r 10 ghonta age porjonto cancel kora jabe (age 24 ghonta
chilo); 10 ghontar kom baki thakle cancel bondho, karon 5 bhashay dekhabe.
My Orders-e cancel niyom lekha thakbe.

v3.2: Delivery rule bodol — order-er 20 ghonta por theke delivery, delivery
time bikal 3ta theke shuru. Date kal theke sorbochcho 1 week (7 din) porjonto.
Time slot beche neowa date-e: joto taratari = bikal 3ta, 2 ghonta por =
bikal 5ta, 4 ghonta por = sondha 7ta, nirdishto somoy = bikal 3tar por
jekono somoy (3tar age hole order hobe na). Earliest hobe order+20 ghonta
ebong bikal 3ta — dutori pore jeta, setai. Checkout-e earliest delivery
date/time clear lekha dekhabe 5 bhashay. WhatsApp order-eo eki niyom.
Cancel Order ager motoi: delivery-r 10 ghonta age porjonto cancel kora jabe.

v3.3: Final delivery rule — ekhon order korle delivery kal bikal 2tar por
theke rat 10ta porjonto. Customer chaile 2 din por ba 1 week porer date-o
nite parbe (kal theke sorbochcho +7 din). Time slot: joto taratari = bikal
2ta, 2 ghonta por = bikal 4ta, 4 ghonta por = sondha 6ta, nirdishto somoy =
bikal 2ta-rat 10tar moddhe jekono somoy (er baire hole order hobe na).
20 ghonta rule thakbe: earliest hobe kal bikal 2ta ebong order+20 ghonta —
dutori pore jeta, setai; rat 10ta periye gele porer din bikal 2ta.
Checkout lekha 5 bhashay update. WhatsApp order-eo eki niyom.
Cancel Order ager motoi: delivery-r 10 ghonta age porjonto cancel kora jabe.


v3.4: Cancel rule bodol — ajke order korle kal sokal 9tar agei cancel
 korte hobe. Cancel deadline = delivery date-er sokal 9:00. 9tar por
cancel bondho, karon 5 bhashay dekhabe. My Orders-e cancel deadline
(date + 9:00 AM) clear lekha thakbe. Delivery rule ager motoi:
kal bikal 2ta-rat 10ta, kal theke sorbochcho +7 din (1 week).


v3.6: Account panel-e Forgot password button — email dile Firebase
password reset email jabe, Bangla message dekhabe. Error message-o
sohoj Banglay (email already use hole Login / Forgot password bolbe).


v3.7: Delivery time slot dropdown-e ghorir somoy clear lekha —
As soon as possible (2:00 PM), After 2 hours (4:00 PM),
After 4 hours (6:00 PM), Specific time (2:00 PM-10:00 PM). 5 bhashatei.

v3.8: Shop + Room number ek line-e pasapasi. App halka: 24 card kore render, search debounce, colour-e full render nai, search index, product map, blur nai.

v3.9: Shop number + Room number ekta-i field 'Shop / Room number' (Shop name alada). Order-e shopRoom jabe, purono room field-eo eki value compatibility.
v3.9 login: ekbar login hole app bondho/khulleo login thakbe (Firebase LOCAL persistence + local save, password save hoy na). Account-e login obostha clear, Logout button ache.

v4.0: My Orders-e Edit Order option — cancel deadline (delivery din sokal
9ta) age customer order edit korte parbe: item qty barano/komano, item bad,
delivery date/time bodol, address bodol. Cancelled order-eo Edit kore abar
active kora jabe (deadline age hole). Save hole total abar hisab, server-e
update jabe (offline hole queue, login/internet hole auto). Deadline par
hole Edit hobe na, karon 5 bhashay dekhabe.

v4.1: Invoice-e product code number soho asbe — prottek item line-e code.
Warehouse panel invoice print Jahid-er photo structure-e (TAX INVOICE,
client/mobile/billing date/customer TRN/sales dept/print date/invoice
number/sales by/address/new add & mob/remark, table SR/CODE/PRODUCT NAME
& DESCRIPTION/QTY/UNIT/UNIT PRICE/AMOUNT/VAT(5%)/TOTAL AMOUNT/outgoing,
description-eo name + code + pack photo-r moto, terms 7 point photo-r
lekha, total/VAT/grand total, payment term/amount received/difference,
bill/delivery/item prepared/consignee signature) — A4 print.
Cart, My Orders, Edit Order, Order Done invoice ar WhatsApp order-eo
code dekhabe. Order data-te item-er id/code/pack save hobe; purono
order-e code na thakle product name diye code khuje dekhabe. Warehouse
search-e product code diyeo khonja jabe.


v4.2: Dubai Queen brand colour — website-er purple/gold same to same.
App header-e DUBAI QUEEN naam gold gradient, purple header, gold border,
gold crown logo purple badge-e. Warehouse panel header-eo eki colour.
Invoice print-e DUBAI QUEEN purple/gold gradient, crown logo, TAX INVOICE
purple/gold line, table header purple/gold, COD box gold — print-eo colour
asbe (print-color-adjust exact). Icon ager purple/gold crown-i ache.


v4.3: Warehouse panel-e Driver Invoice Search result ar Orders-e boro
green 'Google Maps-e Location khulun' button + customer name/phone/address
sposto dekhabe (location pin na thakle sotorko lekha + address diye Maps
search). Cancelled order alada lal 'Cancelled Orders' section-e, active
order alada section-e. Invoice print ager motoi (location button print-e asbe na).


v4.4: Invoice print-e alada Location QR code (print-only, Admin/Warehouse
panel screen-e QR dekhabe na). Driver kagojer invoice scan korlei phone-e
customer location Google Maps-e khulbe. QR-er niche 'Scan for Location'
lekha. Location pin na thakle QR address diye Maps search khulbe.

v5.0: Professional Admin/Warehouse/GM panel A-Z (sidebar): Dashboard (ajker
order/sales, pending, cancelled, low stock), Products search + Add/Edit
(name, code, 4 type price: Individual / Salon-Spa / Trading-Freelancer / Staff,
stock, photo URL, category, active/inactive), Stock In/Out + history + low
stock alert, Orders status (New/Preparing/Out for Delivery/Delivered/Cancelled)
+ invoice print, Customers list + Add + Trading/Freelancer approve/reject,
Driver invoice search, Reports (daily sales 14 din, top product, CSV),
Driver code generate, Settings (delivery charge, free above, company info).
Sob Firebase dubaiqueen/ path-e save (products/settings/customers/driverCodes/
stockHistory/history). App panel theke price (account type onujayi) + stock +
delivery charge live nebe; panel-e product na thakle app-er 522 product cholbe.
Prothombar panel-e '522 Product Server-e bosao' button chapte hobe.
Order hole stock kombe, cancel hole stock ferot, edit hole hisab milbe —
panel khola thakle sathe sathe, bondho thakle panel khullei reconcile hobe.
Trading/Freelancer pending thakle app-e price dekhabe na (approval por dekhabe).


v5.1: Invoice photo-r moto exact — PRODUCT NAME & DESCRIPTION ek column-e
name + code + (pack), alada CODE column nai. Table: SR / PRODUCT NAME &
DESCRIPTION / QTY / UNIT / UNIT PRICE / AMOUNT / VAT(5%) / TOTAL AMOUNT /
outgoing. Header, TAX INVOICE, client/mobile/billing, terms, totals,
payment, signature photo structure-ei. Dubai Queen naam/colour ar print-only
Location QR ager motoi thakbe (admin panel screen-e QR dekhabe na).

v5.2: Admin panel Products list-e boro photo thumbnail (76px), 46 real photo panel-eo, photo click-e boro preview, photo na thakle crown placeholder.

v5.3: Admin panel Stock column-e '100 pcs / ctn' (age pcs, pore ctn),
Stock page + dashboard low-stock list-eo pcs / ctn. App-e 'Stock: 100 pcs'
ager motoi.

v5.4: Stock hisab ctn-e — pack theke pcs per ctn (6 roll ctn hole
100 ctn = 600 pcs). Panel Products/Stock/Dashboard ar app-e
'100 ctn = 600 pcs' dekhabe; pack-e pcs na pele shudhu '100 ctn'.

v5.5: Customer 1 ctn order korte parbe, 1 pcs-o order korte parbe. Product card-e unit select (1 ctn / 1 pcs, duitar dam-i dekhabe; pcs dam = ctn dam / pack pcs). Cart/WhatsApp/Order Done/My Orders/Edit order/Warehouse invoice-e unit (ctn/pcs) dekhabe. Stock ctn hisabe thake: 1 pcs order hole stock theke 1/pack ctn kombe (jemon 100 ctn, 6 pcs/ctn, 1 pcs order -> 99.833 ctn = 599 pcs); cancel hole ferot, edit hole hisab milbe. Pack-e pcs jana na thakle (furniture ityadi) sudhu pcs order hobe.

v5.6: Trading/Freelancer price = Salon price theke 25% kom (salon x 0.75), sob 522 product. Panel-e Salon price likhlei Trading price auto hisab hobe; app-e Trading/Freelancer customer oi dam-i dekhbe (ctn/pcs duitai). Server-e bosate dq-products-trading25.json Firebase dubaiqueen/products node-e import korte hobe (stock 100 ctn oporibortito).


v5.7: Staff price = Salon price theke 35% kom (salon x 0.65), sob 522 product.
Trading/Freelancer = Salon theke 25% kom (x 0.75), Spa = Salon price same.
Panel-e Salon price likhlei Trading + Staff price auto hisab hobe (readonly);
app-e Staff/Trading/Freelancer customer oi dam-i dekhbe (ctn/pcs duitai),
server-e purono dam thakleo app auto hisab dekhabe.
Server-e bosate dq-products-final-prices.json Firebase dubaiqueen/products node-e
import korte hobe (stock 100 ctn oporibortito; import-e stock 100 reset hobe).

v5.8: Agent order status bolte parbe - invoice number dile position (New/Preparing/Out for Delivery/Delivered), delivery date/time, driver ber hole janabe (app khola thakle status bodlale agent nije janabe). My Orders-e status timeline.

v5.9: Mobile app My Orders-e Remove Invoice option - shudhu nijer
cancelled order-e button asbe, confirm korle invoice My Orders theke
remove hobe, server theke abar fire asbe na. Warehouse panel-e order
history thakbe (company record delete hobe na). Remove kora old
invoice My Orders-er niche Removed Invoice list theke Restore kore
firiye ana jabe (undo). Active/delivered ba
onner order remove kora jabe na.

v6.1: Order PERMANENT delete option app + panel duitai.
App My Orders-e nijer cancelled order-e Permanent Delete button
(Removed Invoice list-eo), double confirm, server theke order node
delete, restore ar hobe na. Login/internet na thakle phone-e queue
thakbe, pore nije server theke delete hobe. Active/delivered ba
onner order app theke permanent delete hobe na.
Panel Orders-e admin Permanent Delete button (jekono status),
double confirm, delivered na hole stock ferot, history audit thakbe.
IMPORTANT: app theke customer permanent delete server-e kaj korte
SECURITY_RULES.json-er notun dubaiqueen ongsho Firebase console-e
bosate hobe (purono HK rules muche na, backup niye). Admin account
diye delete ager rules-eo hobe.
