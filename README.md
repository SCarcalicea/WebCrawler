# WebCrawler
Application which makes a price table with data from multiple websites. Easy way to find the chaepest price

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
  - export to xml;
  - run in background with input list;
  - small tweaks to UI.

Optional stuff:
- Integrate complicated ones.
- Add information about the price before the discount. If possible.
- Show summary table using: https://www.primefaces.org/showcase-v8/ui/data/datatable/expansion.xhtml
