# WebCrawler

Application which makes a price table with data from multiple websites. Easy way to find the cheapest price

## V1 (master)

Already integrated:
- https://www.dentotal.ro/jolisearch?s=filtek+supreme
- https://medidentexim.ro/filtek-supreme-flow-refill-compozit-fotopolimerizabil-3m
- https://dentstore.ro/jolisearch?s=filtek+supreme
- https://www.sodent.ro/cauta?search=filtek+supreme
- https://www.doriotdent.ro/
- https://www.dentex.ro/
- https://www.ddi.ro/
- https://www.poka.ro/
- https://www.terradent.ro/
- https://www.tehnicaldent.ro/
- https://www.plurifarmdent.ro/
- https://www.nastimed.ro/
- www.sitea.ro

TODO (Ordered by priority):
- Refactor the files, organize in packages. (DONE)
- Split the WebService into multiple services. (DONE)
- Integrate Simple JSON first. (FVP) (DONE) 
- PHASE II can be started after this step:
  - lowest price with colour for each provider; (DONE)
  - export to xml; (DONE)
  - small tweaks to UI; (DONE)
  - validate export, display message if successful or error; (DONE)
  - selective search. (DONE)

Make sure that resources are properly closed: (Not Fixed Yet - It does not seem to produce a memory leak for now)
- DentXYZEngine
- DDIEngine
- DoritodentEngine
- JSONGetRequest
- MediAndDentexEngine
- PokaEngine
- SodentEngine
- TerraEngine
- Util
- DataService

Optional stuff: (Mostly Done)
- Integrate complicated ones.
- Add information about the price before the discount. If possible.
- Show summary table using: https://www.primefaces.org/showcase-v8/ui/data/datatable/expansion.xhtml
- Add filtering to table: https://www.primefaces.org/showcase-v8/ui/data/datatable/filter.xhtml
- Add sorting to table: 
  1. https://www.primefaces.org/showcase-v8/ui/data/datatable/sort.xhtml 
  2. DataService -> Sort the result before sending it to the UI.

Bugs:
- Medidentexim does not return anything for "manusi" (DONE)
- Sodent does not return the correct number of products for "manusi" (DONE)

Small enhancement for Dentex: search for indurent.

Manual and performance testing done, no bugs found and there are no memory leaks.

PRODUCT COMPLETE!!!

## V2 (feature/enhancements)

- Add filter for Sodent (filter by brand);
- Change export colour from red to white and from white to yellow (the logic is that all other products besides the cheapest are displayed with a light yellow and the rest are displayed in a normal way with white background);
- Refactor the export of the Excel file (output will be using a different format).

Future work 
- Add information for Sodent about "Cod produs" (Implement when the information will be available)

FEATURE COMPLETE AND DELIVERED!!!

DEPLOY DETAILS:
Deliverable is the war file and the folder with logo.png which is called images. 
The folder 'images' must be in the same directory as the war file for it to work properly.