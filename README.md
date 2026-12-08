# cep-service

Serviço de consulta de CEP do Projeto Prático 2 (TSIN36B).

Expõe endereços a partir do arquivo `enderecos.json` disponibilizado na atividade.
Substituir o arquivo de exemplo em `src/main/resources/data/enderecos.json` pelo oficial.

## Endpoint

| Método | Rota | Descrição |
|--------|------|-----------|
| GET | `/cep/{cep}` | Retorna o endereço correspondente ou 404 |

Porta: `8082`
