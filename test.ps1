$ErrorActionPreference = "Stop"
Out-File -FilePath docs\evidencia_endpoints.txt -InputObject "--- 1. POST /api/productos ---" -Encoding utf8

$body = '{"nombre":"Laptop Gamer","descripcion":"Laptop de alto rendimiento","precio":1500.50,"stock":10}'
$res1 = Invoke-RestMethod -Uri http://localhost:8080/api/productos -Method Post -Body $body -ContentType "application/json"
$res1 | ConvertTo-Json -Compress | Out-File -FilePath docs\evidencia_endpoints.txt -Append -Encoding utf8

Out-File -FilePath docs\evidencia_endpoints.txt -InputObject "`n--- 2. GET /api/productos ---" -Append -Encoding utf8
$res2 = Invoke-RestMethod -Uri http://localhost:8080/api/productos -Method Get
$res2 | ConvertTo-Json -Compress | Out-File -FilePath docs\evidencia_endpoints.txt -Append -Encoding utf8

Out-File -FilePath docs\evidencia_endpoints.txt -InputObject "`n--- 3. PATCH /api/productos/1/stock?cantidad=2 (Reducir stock valido) ---" -Append -Encoding utf8
$res3 = Invoke-RestMethod -Uri "http://localhost:8080/api/productos/1/stock?cantidad=2" -Method Patch
$res3 | ConvertTo-Json -Compress | Out-File -FilePath docs\evidencia_endpoints.txt -Append -Encoding utf8

Out-File -FilePath docs\evidencia_endpoints.txt -InputObject "`n--- 4. PATCH /api/productos/1/stock?cantidad=9999 (Reducir stock invalido/StockInsuficiente) ---" -Append -Encoding utf8
try {
    Invoke-RestMethod -Uri "http://localhost:8080/api/productos/1/stock?cantidad=9999" -Method Patch | Out-Null
} catch {
    $reader = [System.IO.StreamReader]::new($_.Exception.Response.GetResponseStream())
    $responseBody = $reader.ReadToEnd()
    $responseBody | Out-File -FilePath docs\evidencia_endpoints.txt -Append -Encoding utf8
}
