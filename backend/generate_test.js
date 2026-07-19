const fs = require('fs');
const path = require('path');
const controllersDir = 'C:\\\\Users\\\\NTG SCHOOL\\\\Desktop\\\\New folder (2)\\\\Web\\\\Web\\\\web\\\\backend\\\\src\\\\main\\\\java\\\\com\\\\sms\\\\sms_backend';

function findControllers(dir, fileList = []) {
  const files = fs.readdirSync(dir);
  for (const file of files) {
    const filePath = path.join(dir, file);
    if (fs.statSync(filePath).isDirectory()) {
      findControllers(filePath, fileList);
    } else if (filePath.endsWith('Controller.java')) {
      fileList.push(filePath);
    }
  }
  return fileList;
}

const controllers = findControllers(controllersDir);
let paths = [];
for (const file of controllers) {
    const content = fs.readFileSync(file, 'utf8');
    const match = content.match(/@RequestMapping\(\"([^\"]+)\"\)/);
    if (match) {
        paths.push(match[1]);
    }
}
console.log('Endpoints to test:', paths);

const testCode = `const http = require('http');

async function request(method, path, body = null, token = null) {
  return new Promise((resolve, reject) => {
    const options = {
      hostname: 'localhost',
      port: 8080,
      path: path,
      method: method,
      headers: {
        'Content-Type': 'application/json',
      }
    };
    if (token) {
      options.headers['Authorization'] = token.trim();
    }

    const req = http.request(options, (res) => {
      let data = '';
      res.on('data', chunk => data += chunk);
      res.on('end', () => {
        resolve({
          status: res.statusCode,
          body: data ? (data.startsWith('{') || data.startsWith('[') ? JSON.parse(data) : data) : null
        });
      });
    });

    req.on('error', reject);
    if (body) {
      req.write(JSON.stringify(body));
    }
    req.end();
  });
}

async function testAll() {
  try {
    console.log('--- STARTING EXHAUSTIVE E2E API TESTS ---');

    console.log('1. Login as Admin...');
    let res = await request('POST', '/api/auth/login', { username: 'admin', password: 'password123' });
    if (res.status !== 200 || !res.body.token) throw new Error('Login failed: ' + JSON.stringify(res));
    const token = res.body.token;
    console.log('Login OK.');

    const endpoints = ${JSON.stringify(paths)};
    let passed = 0;
    let failed = 0;
    for (const ep of endpoints) {
        if (ep.includes('{') || ep.includes('auth')) continue; // Skip variables and auth

        console.log('Testing GET ' + ep + ' ...');
        // Test GET all
        let getRes = await request('GET', ep, null, token);
        if (getRes.status === 200) {
            console.log('  -> Success');
            passed++;
        } else {
            console.log('  -> Failed (' + getRes.status + ') - ' + JSON.stringify(getRes.body));
            failed++;
        }
    }

    console.log('--- EXHAUSTIVE GET TESTS COMPLETE ---');
    console.log('Passed: ' + passed + ', Failed: ' + failed);
  } catch (error) {
    console.error('TEST FAILED:', error);
  }
}
testAll();
`;

fs.writeFileSync('../data-seeder/e2e_exhaustive.js', testCode);
console.log('Created e2e_exhaustive.js');
