/// <reference types="astro/client" />

declare function cheerpjInit(options?: Record<string, unknown>): Promise<void>;
declare function cheerpjRunLibrary(classpath: string): Promise<any>;
declare function cjFileBlob(path: string): Promise<Blob>;
