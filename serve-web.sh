#!/bin/bash
# Script para servir la version web con los headers COOP/COEP necesarios
# para que Skiko WASM funcione correctamente.

set -e

DIST_DIR="webApp/build/dist/js/productionExecutable"

if [ ! -d "$DIST_DIR" ]; then
    echo "Generando distribucion web..."
    ./gradlew :webApp:jsBrowserDistribution
fi

cd "$DIST_DIR"

echo "Sirviendo en http://localhost:8080"
echo "Abre http://localhost:8080 en tu navegador"
echo ""

if command -v node &> /dev/null; then
    node -e "
        const http = require('http');
        const fs = require('fs');
        const path = require('path');
        const mime = {
            '.html': 'text/html',
            '.js': 'application/javascript',
            '.mjs': 'application/javascript',
            '.wasm': 'application/wasm',
            '.css': 'text/css',
            '.png': 'image/png',
            '.xml': 'text/xml',
            '.map': 'application/json'
        };
        http.createServer((req, res) => {
            const file = req.url === '/' ? '/index.html' : req.url;
            const filePath = path.join('.', file);
            const ext = path.extname(file);
            res.setHeader('Cross-Origin-Opener-Policy', 'same-origin');
            res.setHeader('Cross-Origin-Embedder-Policy', 'require-corp');
            res.setHeader('Access-Control-Allow-Origin', '*');
            fs.readFile(filePath, (err, data) => {
                if (err) {
                    res.writeHead(404);
                    res.end('Not found');
                } else {
                    res.writeHead(200, { 'Content-Type': mime[ext] || 'application/octet-stream' });
                    res.end(data);
                }
            });
        }).listen(8080, () => console.log('Servidor corriendo en http://localhost:8080'));
    "
else
    echo "ADVERTENCIA: Sin Node.js. Usando Python (sin headers COOP/COEP)."
    echo "Instala Node.js o usa Chrome con flags: --disable-features=SharedArrayBuffer"
    python3 -m http.server 8080
fi
