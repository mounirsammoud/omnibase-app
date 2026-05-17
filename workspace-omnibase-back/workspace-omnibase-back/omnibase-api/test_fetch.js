async function test() {
  const loginRes = await fetch('http://localhost:8081/omnibase-api/authenticate', {
    method: 'POST',
    headers: { 'Content-Type': 'application/json' },
    body: JSON.stringify({ email: 'mounirsammoud773@gmail.com', password: '123456' })
  });
  
  if (!loginRes.ok) {
    console.error('Login failed', loginRes.status);
    const text = await loginRes.text();
    console.log(text);
    return;
  }
  const token = (await loginRes.json()).accessToken;
  console.log('Login successful');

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

  for (const ep of endpoints) {
    const res = await fetch('http://localhost:8081/omnibase-api' + ep, {
      headers: { 'Authorization': 'Bearer ' + token }
    });
    const data = await res.text();
    console.log(`[${res.status}] ${ep} ->`, data.substring(0, 100));
  }
}
test();
