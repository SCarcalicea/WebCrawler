# WebCrawler
Application which makes a price table with data from multiple websites. Easy way to find the cheapest price

Websites to be added:
- Complicated:
  - https://www.plurifarmdent.ro/
  - https://www.nastimed.ro/
  - https://www.tehnicaldent.ro/ (Way to many products)
 

Already integrated:
- https://www.dentotal.ro/jolisearch?s=filtek+supreme
- https://medidentexim.ro/filtek-supreme-flow-refill-compozit-fotopolimerizabil-3m
- https://dentstore.ro/jolisearch?s=filtek+supreme
- https://www.sodent.ro/cauta?search=filtek+supreme
- https://www.doriotdent.ro/
- https://www.dentex.ro/
- https://www.ddi.ro/
- https://www.terradent.ro/ (JSON conversion not working)
- https://www.poka.ro/

TODO (Ordered by priority):
- Refactor the files, organize in packages. (DONE)
- Split the WebService into multiple services. (DONE)
- Integrate Simple JSON first. (FVP) (DONE) 
- PHASE II can be started after this step:
  - lowest price with colour for each provider; (DONE)
  - export to xml; (DONE)
  - small tweaks to UI; (DONE)
  - validate export, display message if successful or error;
  - run in background with input list;
  - selective search.

Make sure that resources are properly closed:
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

Optional stuff:
- Integrate complicated ones.
- Add information about the price before the discount. If possible.
- Show summary table using: https://www.primefaces.org/showcase-v8/ui/data/datatable/expansion.xhtml
- Add filtering to table: https://www.primefaces.org/showcase-v8/ui/data/datatable/filter.xhtml
- Add sorting to table: 
  1. https://www.primefaces.org/showcase-v8/ui/data/datatable/sort.xhtml 
  2. DataService -> Sort the result before sending it to the UI.
