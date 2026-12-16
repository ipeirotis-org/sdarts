# SDARTS: a protocol and toolkit for metasearching (2002–2005)

SDARTS is a protocol for metasearching over document collections, together with a Java toolkit that implements it. It was developed as part of PERSIVAL, an NSF Digital Library Initiative (Phase 2) project, at the Computer Science Department of Columbia University.

SDARTS combines two earlier protocols, [STARTS](http://www-db.stanford.edu/~gravano/starts_home.html) and [SDLIP](http://www-diglib.stanford.edu/~testbed/doc2/SDLIP/): it is an instantiation of SDLIP with STARTS's richer metadata, which a metasearcher can use to choose and combine collections. The toolkit has configurable wrappers for local text and XML collections and for web-accessible databases, and tools that extract content summaries (vocabulary and word frequencies) from web databases it cannot read directly.

This repository keeps the code as it was distributed. It is a historical record, not maintained code.

## Contents

### `sdarts/`: the SDARTS server and toolkit

From `sdarts.zip` (files dated 7 September 2002 to 14 November 2005).

- `edu/columbia/cs/sdarts/`: Java sources and compiled classes. The packages are `backend` (wrappers: `doc` with a Lucene-based variant, `impls/text`, `impls/xml`, and `www` with the `classifier` and `contentsummarybuilder` for web databases), `frontend`, `common`, `client`, `webclient`, `dbselection`, `tools` and `util`. `backend/www/WWWSession.java` comes with two variants, `.cookie` and `.nocookie`.
- `Build.xml` (Ant), the manifests `sdarts-server-manifest` and `dbselection-manifest`, and the Eclipse project files.
- `tools/`: the server start script `sdarts.sh`, setup and test scripts in `tools/tools/`, the server documentation (`readme.txt`, `sdarts-server-install.txt`, `config.txt`, and the `wrapper_*.txt` guides), the classifier hierarchies in `Classifications/` (`hierarchy_ripper.xml`, `hierarchy_svm.xml`), and sample wrapper configurations in `config/`. `config/noah/content_summary.xml` (13 MB) is an extracted content summary.

`tools/readme.txt` (SDARTS Server v1.1a, 15 July 2002) names its authors: Panos Ipeirotis, after an initial version by Noah Green, modified by Sergey Sigelman and by Jiangcheng Bao. The Javadoc `@author` tags name Noah Green for most of the server's classes, with changes by Sergey Sigelman and Jiangcheng Bao; a few classes name Alex Besidski, Panos Ipeirotis or others.

The scripts and configurations point to Columbia machines and paths of the time (for example `SDARTS_HOME=/home/dli2test/sdarts` and collections under `http://sdarts.cs.columbia.edu/collections/`).

### `soapsdarts/`: the SOAP interface

From `soapsdarts.zip` (files dated 29 June 2003 to 14 November 2005).

- `edu/columbia/cs/sdarts/`: the SOAP service and client classes (`soapAPI`, `SDARTSIndex`, `mi`) with `soapAPI/sdartsSOAP.jar`, and a SOAP client stub for Snowball in `edu/columbia/cs/snowball/`. The Javadoc names Boyle M Lee as the author of the `soapAPI` classes.
- `doc/javadoc_api/` and `doc/javadoc_wsdl/`: Javadoc for the API and the WSDL-generated classes.
- `samples/`, `miquery1.dtd` and `sample1.xml` to `sample4.xml`: example clients and queries.
- `edu/columbia/cs/sdarts/soapAPI/webdocs/`: download pages for client kits. `SdartsSearch_lite.tar.gz` opens. `SdartsSearch_full.tar.gz` and `SdartsSearch_full_jar.tar.gz` were already damaged in the ZIP: every line feed in them has a carriage return before it, as after a text-mode transfer. Removing those carriage returns lets the data decompress, but the gzip checksum still fails, so some bytes remain wrong. They are kept as they were.

## Left out

- **CVS bookkeeping:** the 189 files in `CVS/` folders, which record the Columbia CVS server and the revision of each file.
- **Third-party libraries:** the 24 JARs in `sdarts/3rdParty/`. They are other projects' software under their own licences, one of them proprietary:
  - Apache Axis 1.1 and what it ships with: `axis.jar`, `axis-ant.jar`, `commons-discovery.jar`, `commons-logging.jar`, `jaxrpc.jar`, `log4j-1.2.8.jar`, `saaj.jar`, `wsdl4j.jar`, `xmlsec.jar`;
  - `lucene.jar`, `soap-1_1.jar` (Apache SOAP), `xerces.jar`, `xml-apis.jar`, `xmlParserAPIs.jar`, `servlet.jar` (servlet API 2.3.1);
  - `mail.jar` (JavaMail 1.3) and `activation.jar` (JavaBeans Activation Framework 1.0.2), from Sun;
  - `jdom-1_1.jar`, `gnu-regexp-1_1_4.jar`, `htmlparser.jar`, `Tidy.jar` (JTidy), `mm.mysql-2.0.7-bin.jar` (MySQL JDBC driver), `sdlip-2_0.jar` (SDLIP 2.0);
  - `visualnumerics.jar`, Visual Numerics' Java numerical library.

  To build the code you need these libraries again; `.classpath` and `Build.xml` show where it expects them. The code dates from Java 1.4 (`JAVA_HOME=/usr/local/java/java1.4` in `sdarts.sh`).

Everything else from the two ZIPs is here, byte for byte. `SHA256SUMS` lists every file with the checksum of the ZIP entry; check it with `sha256sum -c SHA256SUMS`. `.gitattributes` turns off line-ending conversion, so a checkout keeps the original bytes.

## Where the files come from

The two ZIPs were served by the old ipeirotis.org WordPress site at `/wp-content/themes/ipeirotis/legacy_sites/code/sdarts.zip` and `.../code/soapsdarts.zip`. They were copied from the site's backup, and ipeirotis.org keeps serving them at those addresses.

## Papers

- L. Gravano, N. Green and P. G. Ipeirotis. [SDLIP + STARTS = SDARTS. A Protocol and Toolkit for Metasearching](https://ipeirotis.org/publication/sdlip-starts-sdarts-a-protocol-and-toolkit-for-metasearching/). JCDL 2001.
- T. Barry, L. Gravano and P. G. Ipeirotis. [Extending SDARTS: Extracting Metadata from Web Databases and Interfacing with the Open Archives Initiative](https://ipeirotis.org/publication/extending-sdarts-extracting-metadata-from-web-databases-and-interfacing-with-the-open-archives-initiative/). JCDL 2002.
- L. Gravano and P. G. Ipeirotis. [Distributed Search over the Hidden-Web: Hierarchical Database Sampling and Selection](https://ipeirotis.org/publication/distributed-search-over-the-hidden-web-hierarchical-database-sampling-and-selection/). VLDB 2002.
- L. Gravano, P. G. Ipeirotis and M. Sahami. [QProber: A System for Automatic Classification of Hidden-Web Databases](https://ipeirotis.org/publication/qprober-a-system-for-automatic-classification-of-hidden-web-databases/). ACM TOIS, January 2003.

## Licence

No licence came with the code, and the sources carry no copyright notices. None is added here.
