# Small Software Factory

Pilot ověřuje, jestli AI agent zvládne převést schválené GitHub issue na otestovaný draft pull request. Agent pracuje z VS Code ve vlastní větvi; GitHub Actions ověří změnu a člověk rozhodne o merge. Agent změny do `main` neposílá a nepotřebuje přístup k produkci.

## Spuštění

Vyžaduje JDK 21. Maven Wrapper stáhne správnou verzi Mavenu.

```sh
./mvnw verify
./mvnw spring-boot:run
```

```sh
curl -fsS http://localhost:8080/api/greeting
# {"message":"Ahoj!"}

curl -fsS 'http://localhost:8080/api/greeting?name=Jana'
# {"message":"Ahoj, Jana!"}
```

Je-li parametr `name` uvedený, musí mít 1 až 50 znaků. Jinak endpoint vrátí HTTP `400`.

## První úkol pro agenta

Po zveřejnění výchozí verze založte issue „Přidat volitelný parametr `name` pro pozdrav“ s těmito akceptačními kritérii:

- `GET /api/greeting` nadále vrací `200` a `{"message":"Ahoj!"}`.
- `GET /api/greeting?name=Jana` vrací `200` a `{"message":"Ahoj, Jana!"}`.
- Prázdné jméno nebo jméno delší než 50 znaků vrátí `400`.
- Agent doplní testy a v popisu draft PR uvede, jak ověřil jednotlivá kritéria.

Při pilotu zaznamenejte čas lidského review a počet oprav, které si reviewer vyžádal.
