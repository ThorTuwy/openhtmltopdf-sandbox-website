// @ts-check
import { defineConfig } from 'astro/config';
import icon from 'astro-icon';

const basePath = process.env.BASE_PATH ?? '/';
const base = basePath.endsWith('/') ? basePath : `${basePath}/`;

// https://astro.build/config
export default defineConfig({
	site: process.env.SITE_URL,
	base,
	integrations: [icon()],
});
