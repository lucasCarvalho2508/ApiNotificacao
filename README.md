# API de Agendamento de Notificações

A API de Notificação permite criar e consultar agendamentos de mensagens por e-mail e telefone.

O projeto foi desenvolvido com Spring Boot, Spring Data JPA e banco de dados H2 em memória.

## Tecnologias

- Java 21
- Spring Boot 4.2.0
- Spring Web MVC
- Spring Data JPA
- H2 Database
- MapStruct
- Lombok
- Maven

## Pré-requisitos

- Java 21 configurado no `JAVA_HOME`
- Git

Não é necessário instalar o Maven: o projeto inclui o Maven Wrapper.

Verifique a instalação do Java:

```powershell
java -version
```

## Executando o projeto

Clone o repositório e acesse a pasta do projeto:

```powershell
git clone <URL_DO_REPOSITORIO>
cd apiNotificacao
```

No Windows, execute:

```powershell
.\mvnw.cmd spring-boot:run
```

A API ficará disponível em:

```text
http://localhost:8080
```

Para executar os testes:

```powershell
.\mvnw.cmd test
```

Para gerar o arquivo executável:

```powershell
.\mvnw.cmd clean package
java -jar target\apiNotificacao-0.0.1-SNAPSHOT.jar
```

## Banco de dados

Por padrão, a aplicação utiliza um banco H2 em memória chamado `NOTIFICACAODB`.

Como o banco é em memória:

- Os dados são apagados quando a aplicação é encerrada.
- Não é necessário configurar PostgreSQL ou outro banco local.
- O esquema é criado automaticamente ao iniciar a aplicação.

Acesse o console do H2 em:

```text
http://localhost:8080/h2-console
```

Configurações do console:

| Configuração | Valor |
|---|---|
| Driver Class | `org.h2.Driver` |
| JDBC URL | `jdbc:h2:mem:notificacaodb` |
| Usuário | `sa` |
| Senha | vazia |

## Endpoints

Base URL:

```text
http://localhost:8080
```

### Criar agendamento

```http
POST /agendamento
Content-Type: application/json
```

Exemplo de corpo:

```json
{
  "emailDestinatario": "cliente@email.com",
  "telefoneDestinatario": "11999999999",
  "mensagem": "Sua consulta está agendada para amanhã.",
  "dataHoraEnvio": "15-12-2026 14:30:00"
}
```

Exemplo no PowerShell:

```powershell
$body = @{
  emailDestinatario = "cliente@email.com"
  telefoneDestinatario = "11999999999"
  mensagem = "Sua consulta está agendada para amanhã."
  dataHoraEnvio = "15-12-2026 14:30:00"
} | ConvertTo-Json

Invoke-RestMethod `
  -Uri "http://localhost:8080/agendamento" `
  -Method Post `
  -ContentType "application/json" `
  -Body $body
```

Exemplo no `curl`:

```bash
curl -X POST "http://localhost:8080/agendamento" \
  -H "Content-Type: application/json" \
  -d '{
    "emailDestinatario": "cliente@email.com",
    "telefoneDestinatario": "11999999999",
    "mensagem": "Sua consulta está agendada para amanhã.",
    "dataHoraEnvio": "15-12-2026 14:30:00"
  }'
```

Resposta:

```json
{
  "id": 1,
  "emailDestinatario": "cliente@email.com",
  "telefoneDestinatario": "11999999999",
  "mensagem": "Sua consulta está agendada para amanhã.",
  "dataHoraEnvio": "15-12-2026 14:30:00",
  "statusNotificacao": "AGENDADO"
}
```

### Consultar agendamento

```http
GET /agendamento/{id}
```

Exemplo no PowerShell:

```powershell
Invoke-RestMethod -Uri "http://localhost:8080/agendamento/1"
```

Exemplo no `curl`:

```bash
curl "http://localhost:8080/agendamento/1"
```

## Campos

### Campos de entrada

| Campo | Tipo | Descrição |
|---|---|---|
| `emailDestinatario` | String | E-mail que receberá a notificação |
| `telefoneDestinatario` | String | Telefone do destinatário |
| `mensagem` | String | Conteúdo da notificação |
| `dataHoraEnvio` | String | Data e hora no formato `dd-MM-yyyy HH:mm:ss` |

### Campos de resposta

Além dos campos enviados, a resposta inclui:

| Campo | Tipo | Descrição |
|---|---|---|
| `id` | Long | Identificador gerado pelo banco |
| `statusNotificacao` | Enum | Estado atual do agendamento |

## Status da notificação

| Status | Descrição |
|---|---|
| `AGENDADO` | Agendamento criado e aguardando envio |
| `ENVIADO` | Notificação enviada |
| `CANCELADO` | Agendamento cancelado |

Ao criar um agendamento, o status inicial definido pela aplicação é `AGENDADO`.

## Estrutura do projeto

```text
src/main/java/com/lucasCarvalho2508/apiNotificacao/
├── ApiNotificacaoApplication.java
├── business/
│   ├── mapper/
│   │   └── IAgendamentoMapper.java
│   └── service/
│       └── AgendamentoService.java
├── controller/
│   ├── ApiController.java
│   └── dto/
│       ├── in/AgendamentoRequest.java
│       └── out/AgendamentoReponse.java
└── infraestructure/
    ├── entity/Agendamento.java
    ├── enums/StatusNotificacaoEnum.java
    └── repository/AgendamentoRepository.java
```
