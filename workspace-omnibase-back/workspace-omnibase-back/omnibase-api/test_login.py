import urllib.request
import json

url = 'http://localhost:8081/omnibase-api/authenticate'
data = json.dumps({'email': 'mounirsammoud773@gmail.com', 'password': '123456'}).encode('utf-8')
req = urllib.request.Request(url, data=data, headers={'Content-Type': 'application/json'})

try:
    with urllib.request.urlopen(req) as response:
        print(response.read().decode('utf-8'))
except Exception as e:
    print(f"Error: {e}")
