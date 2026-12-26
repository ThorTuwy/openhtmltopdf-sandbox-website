# `OpenHtmltoPDF Sandbox`

https://thortuwy.github.io/openhtmltopdf-sandbox-website/

![website.png](docs/showcase/website.png)

A simple website to test [OpenHtmltoPDF](https://github.com/openhtmltopdf/openhtmltopdf), 
rendering your PDFs fully on client side.

> [!WARNING]
> Do not take the rendering time of this website as the real rendering time of
> the library, it should be considerable faster when use it as intended.

Also, this website, auto-update daily to match openhtmltopdf's latest version automatically so it should be always up to date.

Thanks to the website been fully client-side, we do not
need any backend at all to process request, what allow
the website to run fully on GitHub pages: https://thortuwy.github.io/openhtmltopdf-sandbox-website/

# Developer instructions

## Prerequisites

+ Node22 + PNPM
+ Maven

## Run the project

To run the project, you need to first
build the jar that is the one that use
openhtmltopdf to render the pdfs.

```bash
pnpm build:jar
```

After that, you simply need to run the
astro project, for develepoing use
the following command:

```bash
pnpm dev
```

# Attribution

Built with CheerpJ: This project use CheerpJ CDN
`cjrtnc.leaningtech.com` to run the Java on the client-side.

It is the only option that was able to generate the PDF, and could
do it in a reasonable time, but feel free to open an issue/PR if you
find a FOSS alternative that is good enough for the job.

