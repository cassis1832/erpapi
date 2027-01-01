# Configuracao por ambiente

A aplicacao usa o perfil `local` por padrao. Para producao, defina `SPRING_PROFILES_ACTIVE=prod` no ambiente do
processo.

## Ambiente local

O perfil local conecta ao PostgreSQL em `localhost:5432/erp01`, com usuario `postgres` e a senha local padrao definida
em `application-local.properties` (sobrescrevivel por `ERP_DB_PASSWORD`). Se sua instalacao local tiver outros dados,
configure as variaveis de ambiente. O Spring Boot nao carrega arquivos `.env` automaticamente; configure as variaveis no
terminal/IDE. Nunca coloque credenciais reais em `.env.example`.

No PowerShell, as variaveis podem ser definidas para a sessao atual assim:

```powershell
$env:ERP_DB_URL = 'jdbc:postgresql://localhost:5432/facil'
$env:ERP_DB_USERNAME = 'postgres'
```

Para um SMTP local, o perfil usa `localhost:1025` sem autenticacao por padrao. Ajuste `ERP_MAIL_*` quando usar outro
servidor.

## Producao

Ative o perfil `prod` e injete estas variaveis pelo gerenciador de segredos/ambiente da implantacao:

- `ERP_DB_URL`, `ERP_DB_USERNAME`, `ERP_DB_PASSWORD`
- `ERP_MAIL_HOST`, `ERP_MAIL_PORT`, `ERP_MAIL_USERNAME`, `ERP_MAIL_PASSWORD`
- `ERP_JWT_SECRET_BASE64` (chave aleatoria Base64 de 32 bytes)
- Opcionalmente: `ERP_MAIL_SMTP_AUTH`, `ERP_MAIL_STARTTLS`, `ERP_MAIL_SSL`, `ERP_MAIL_TEST_CONNECTION`

As propriedades obrigatorias sem valor padrao fazem a aplicacao falhar na inicializacao se nao forem configuradas. Isso
evita iniciar com credenciais vazias ou valores de producao embutidos no codigo.

## Testes

Os testes ativam o perfil `test`, que usa H2 em memoria e nao precisa de PostgreSQL, SMTP ou credenciais reais.

## Chave JWT

No perfil local, se `ERP_JWT_SECRET_BASE64` não estiver definida, a aplicação cria uma chave aleatória persistente em
`~/.erpapi/jwt-secret-base64` na primeira inicialização e reutiliza essa chave depois. Para usar uma chave administrada
pelo ambiente, gere uma com `openssl rand -base64 32` e configure o resultado em `ERP_JWT_SECRET_BASE64`.

Nos demais ambientes, `ERP_JWT_SECRET_BASE64` é obrigatória. Use uma chave diferente em cada ambiente e guarde-a no
gerenciador de segredos. O perfil de teste usa configuração própria sem uso fora dos testes.

## Login JWT

O endpoint `POST /api/auth/token` recebe `email` e `password`, consulta a tabela `public.usuario` e retorna um bearer
token com validade de 30 minutos. As senhas da coluna `senha` precisam estar armazenadas em BCrypt. O campo `roles`
aceita papéis separados por vírgula, ponto e vírgula ou espaços; o prefixo `ROLE_` e normalizado automaticamente. Envie
o token nas rotas protegidas com `Authorization: Bearer <token>`. `GET /api/auth/me` retorna a identidade e os papéis do
token.
