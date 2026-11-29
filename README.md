# Invocação Remota de Métodos – Solução da Atividade

Este repositório contém a implementação em Java de um simples protocolo RPC usando sockets datagrama (UDP).

## Estrutura do Projeto
```
invocacao-remota/
├─ pom.xml                # Projeto Maven
├─ README.md              # Este documento
└─ src/
   └─ main/
       └─ java/
           └─ com/example/rpc/
               ├─ Server.java   # Servidor UDP
               └─ Client.java   # Cliente UDP de teste
```

## Como compilar e executar
1. **Instalar JDK 8+** e garantir que `java` e `mvn` estejam no `PATH`.
2. Abrir o terminal na pasta raiz do repositório:
   ```powershell
   cd C:\Users\Mayran\Downloads\invocacao-remota
   ```
3. Compilar e empacotar com Maven:
   ```powershell
   mvn clean package
   ```
   O artefato compilado será gerado em `target/`.
4. Executar o servidor (em um terminal):
   ```powershell
   java -cp target/classes com.example.rpc.Server
   ```
5. Executar o cliente (em outro terminal):
   ```powershell
   java -cp target/classes com.example.rpc.Client
   ```
   Você verá as respostas das operações de soma e subtração.

## Testes rápidos (PowerShell)
```powershell
# Inicia o servidor em background
Start-Process -FilePath "java" -ArgumentList "-cp","target/classes","com.example.rpc.Server" -NoNewWindow -PassThru | Out-Null
Start-Sleep -Seconds 1
$clientOut = java -cp target/classes com.example.rpc.Client
if ($clientOut -match "1,12" -and $clientOut -match "2,7") {
    Write-Host "✅ Testes passaram"
} else {
    Write-Host "❌ Testes falharam"
    Write-Host $clientOut
}
```

## Extensões Possíveis
- Adicionar mais operações (`opId`), usar JSON para serialização, ou suportar comunicação entre máquinas distintas.

---
**Arquivos incluídos**
- `pom.xml`
- `src/main/java/com/example/rpc/Server.java`
- `src/main/java/com/example/rpc/Client.java`
- `README.md`

