# Web Server + Desktop Client (Java) — Command Pattern

Este refactor troca o servidor socket por um **servidor Web (HTTP)** e o cliente Android por um **cliente desktop Java (Swing)**, preservando o uso de padrões de projeto — principalmente **Command**.

## Estrutura

```
src/
  server/
    DAO.java
    Student.java
    web/
      StudentStore.java
      WebServer.java
  client/
    Invoker.java
    WebDao.java
    DesktopApp.java
    command/
      Command.java
      GetCommand.java
      AddCommand.java
      UpdateCommand.java
      DeleteCommand.java
```

## Como executar

1) Servidor Web (porta 8080):

```bash
javac -d out $(find src -name "*.java")
java -cp out server.web.WebServer
```

2) Cliente Desktop (aponta para `http://localhost:8080` por padrão):

```bash
java -cp out client.DesktopApp
# ou informando a URL:
java -cp out client.DesktopApp http://localhost:8080
```

## API

- `GET /students/{id}` → retorna JSON do aluno
- `POST /students` (body JSON) → cria/atualiza
- `PUT /students/{id}` (body JSON) → atualiza
- `DELETE /students/{id}` → remove

### Exemplo de JSON
```json
{"key":200934878,"name":"Alberico","grade":90.5}
```

## Padrões aplicados

- **Command**: `client.command.*` encapsula cada ação (Get/Add/Update/Delete).
- **Invoker**: `client.Invoker` orquestra a execução dos comandos sobre o DAO.
- **DAO**: `client.WebDao` implementa `DAO<Long, Student>` comunicando via HTTP.
- **Separation of Concerns**: servidor (`server.web.*`) isolado do cliente.
- **DTO/Entity**: `server.Student` trafega como JSON simples (sem libs externas).
