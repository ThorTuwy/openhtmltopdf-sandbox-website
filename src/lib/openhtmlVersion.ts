import pomXml from '../../java-lib/openhtmltopdf-renderer/pom.xml?raw';

const version = pomXml.match(/<openhtml\.version>\s*([^<\s]+)\s*<\/openhtml\.version>/)?.[1];

if (!version) {
	throw new Error('Could not read <openhtml.version> from java-lib/openhtmltopdf-renderer/pom.xml');
}

export const openHtmlVersion = version;
