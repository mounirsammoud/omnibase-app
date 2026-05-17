const http = require('http');

const endpoints = [
    '/kpi/summary/users-agencies-clients',
    '/kpi/function/employee-count',
    '/kpi/agencies/employee-count',
    '/kpi/clients/consultant-count',
    '/kpi/agencies/consultant-count',
    '/kpi/commerciaux/client-count',
    '/kpi/consultants/skill-count',
    '/kpi/certifications/technology-count'
];

const loginData = JSON.stringify({ email: 'mounirsammoud773@gmail.com', password: '123456' });

const req = http.request({
    hostname: 'localhost',
    port: 8081,
    path: '/omnibase-api/authenticate',
    method: 'POST',
    headers: {
        'Content-Type': 'application/json',
        'Content-Length': Buffer.byteLength(loginData)
    }
}, (res) => {
    let data = '';
    res.on('data', chunk => data += chunk);
    res.on('end', () => {
        const token = JSON.parse(data).accessToken;
        console.log('Login successful, getting KPIs...');
        endpoints.forEach(endpoint => {
            http.get({
                hostname: 'localhost',
                port: 8081,
                path: '/omnibase-api' + endpoint,
                headers: {
                    'Content-Type': 'application/json',
                    'Authorization': 'Bearer ' + token
                }
            }, (res) => {
                let kpiData = '';
                res.on('data', chunk => kpiData += chunk);
                res.on('end', () => {
                    console.log(`[${res.statusCode}] ${endpoint} ->`, kpiData.substring(0, 150));
                });
            });
        });
    });
});

req.write(loginData);
req.end();
