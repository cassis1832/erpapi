# Configuracao por ambiente

A aplicacao usa o perfil `local` por padrao. Para producao, defina `SPRING_PROFILES_ACTIVE=prod` no ambiente do processo.

## Ambiente local

O perfil local conecta ao PostgreSQL em `localhost:5432/facil`, com usuario `postgres` e senha vazia por padrao. Se sua instalacao local tiver outros dados, configure as variaveis de ambiente. O Spring Boot nao carrega arquivos `.env` automaticamente; configure as variaveis no terminal/IDE. Nunca coloque credenciais reais em `.env.example`.

No PowerShell, as variaveis podem ser definidas para a sessao atual assim:

```powershell
$env:ERP_DB_URL = 'jdbc:postgresql://localhost:5432/facil'
$env:ERP_DB_USERNAME = 'postgres'
$env:ERP_DB_PASSWORD = ''
```

Para um SMTP local, o perfil usa `localhost:1025` sem autenticacao por padrao. Ajuste `ERP_MAIL_*` quando usar outro servidor.

## Producao

Ative o perfil `prod` e injete estas variaveis pelo gerenciador de segredos/ambiente da implantacao:

- `ERP_DB_URL`, `ERP_DB_USERNAME`, `ERP_DB_PASSWORD`
- `ERP_MAIL_HOST`, `ERP_MAIL_PORT`, `ERP_MAIL_USERNAME`, `ERP_MAIL_PASSWORD`
- Opcionalmente: `ERP_MAIL_SMTP_AUTH`, `ERP_MAIL_STARTTLS`, `ERP_MAIL_SSL`, `ERP_MAIL_TEST_CONNECTION`

As propriedades obrigatorias sem valor padrao fazem a aplicacao falhar na inicializacao se nao forem configuradas. Isso evita iniciar com credenciais vazias ou valores de producao embutidos no codigo.

## Testes

Os testes ativam o perfil `test`, que usa H2 em memoria e nao precisa de PostgreSQL, SMTP ou credenciais reais.
