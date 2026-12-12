import { defineConfig } from 'vite';

export default defineConfig({
    base: './',

    build: {
        outDir: '../map-desktop/src/main/resources/map',
        emptyOutDir: true
    }
});