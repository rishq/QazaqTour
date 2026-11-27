import http.server
import json
import os
import urllib.error
import urllib.request
from urllib.parse import urlsplit

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
PREVIEW_DIR = os.path.join(REPO, 'preview')
SEED_PATH = os.path.join(REPO, 'app', 'src', 'main', 'assets', 'data', 'trails_seed.json')
LOCAL_PROPS = os.path.join(REPO, 'local.properties')
ALLOWED_ORIGINS = {'http://localhost:8080', 'http://127.0.0.1:8080'}


def read_gemini_key():
    if not os.path.exists(LOCAL_PROPS):
        return ''
    with open(LOCAL_PROPS, 'r', encoding='utf-8') as f:
        for line in f:
            line = line.strip()
            if line.startswith('GEMINI_API_KEY='):
                return line.split('=', 1)[1].strip()
    return ''


class QazaqTourHandler(http.server.SimpleHTTPRequestHandler):
    def __init__(self, *args, **kwargs):
        super().__init__(*args, directory=PREVIEW_DIR, **kwargs)

    def do_GET(self):
        if self.path == '/api/trails':
            try:
                with open(SEED_PATH, 'r', encoding='utf-8') as f:
                    data = f.read().encode('utf-8')
            except OSError as exc:
                self._send_json(500, {'error': f'Cannot read trails seed: {exc}'})
                return
            self.send_response(200)
            self.send_header('Content-Type', 'application/json; charset=utf-8')
            self.send_header('Cache-Control', 'no-store')
            self.end_headers()
            self.wfile.write(data)
            return
        super().do_GET()

    def do_POST(self):
        if self.path == '/api/gemini':
            # Peer and origin verification: reject cross-site requests to loopback
            origin = self.headers.get('Origin', '')
            sec_fetch_site = self.headers.get('Sec-Fetch-Site', '')
            if sec_fetch_site and sec_fetch_site not in ('same-origin', 'none'):
                self._send_json(403, {'error': 'Cross-site requests forbidden'})
                return
            if origin:
                parts = urlsplit(origin)
                if f'{parts.scheme}://{parts.netloc}' not in ALLOWED_ORIGINS:
                    self._send_json(403, {'error': 'Forbidden origin'})
                    return

            length = int(self.headers.get('Content-Length', 0))
            body = json.loads(self.rfile.read(length).decode('utf-8'))
            query = body.get('query', '')
            key = read_gemini_key()
            if not key:
                self._send_json(400, {'error': 'GEMINI_API_KEY not found in local.properties'})
                return

            with open(SEED_PATH, 'r', encoding='utf-8') as f:
                trails = json.load(f)
            ctx = '\n'.join(
                f"- {t['name']} ({t['region']}): {t['difficulty']}, {t['distanceKm']} км, +{t['elevationGainMeters']} м, "
                f"{t['durationMinutes']} мин, связь={t['infrastructure']['hasCellSignal']}, вода={t['infrastructure']['hasWaterSource']}"
                for t in trails
            )
            prompt = (
                "Ты — опытный горный гид QazaqTour по Казахстану.\n"
                "Подбери туристу 1-2 подходящих маршрута СТРОГО из списка ниже.\n"
                "Укажи время, сложность, наличие связи и 2 коротких совета по безопасности.\n"
                "Отвечай дружелюбно и кратко на русском языке.\n\n"
                f"Каталог:\n{ctx}\n\nЗапрос туриста: {query}"
            )
            payload = json.dumps({'contents': [{'parts': [{'text': prompt}]}]}).encode('utf-8')
            url = 'https://generativelanguage.googleapis.com/v1beta/models/gemini-flash-latest:generateContent'
            req = urllib.request.Request(
                url,
                data=payload,
                headers={
                    'Content-Type': 'application/json',
                    'x-goog-api-key': key
                }
            )
            try:
                with urllib.request.urlopen(req, timeout=25) as r:
                    resp = json.loads(r.read().decode('utf-8'))
                text = resp.get('candidates', [{}])[0].get('content', {}).get('parts', [{}])[0].get('text', '')
                self._send_json(200, {'text': text, 'source': 'Gemini Live'})
            except urllib.error.HTTPError as e:
                self._send_json(e.code, {'error': e.read().decode('utf-8', errors='ignore')})
            except Exception as e:
                self._send_json(500, {'error': str(e)})
            return
        self.send_error(404)

    def _send_json(self, code, obj):
        data = json.dumps(obj, ensure_ascii=False).encode('utf-8')
        self.send_response(code)
        self.send_header('Content-Type', 'application/json; charset=utf-8')
        self.end_headers()
        self.wfile.write(data)


if __name__ == '__main__':
    server = http.server.ThreadingHTTPServer(('127.0.0.1', 8080), QazaqTourHandler)
    print('QazaqTour Preview Server running on http://localhost:8080')
    server.serve_forever()
