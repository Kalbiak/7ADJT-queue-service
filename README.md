# Queue Service

## Visão Geral
Serviço responsável por gerenciar a fila virtual inteligente, considerando risco e ordem de chegada.  
Fornece posição, ETA, confirmação de presença e remarcação.

## Funcionalidade
- Enfileirar paciente com base na triagem.
- Consultar posição e ETA na fila.
- Confirmar presença.
- Remarcar paciente.
- Publicar atualizações de posição.

## Arquitetura
- Clean Architecture / Hexagonal.
- Comunicação assíncrona via RabbitMQ.
- Persistência em PostgreSQL.
- APIs REST expostas com Swagger/OpenAPI.

## Endpoints
- `POST /internal/enqueue` - enfileira paciente.
- `GET /api/v1/queue/position/{cpf}` - posição na fila.
- `POST /api/v1/queue/confirm/{cpf}` - confirma presença.
- `POST /api/v1/queue/reschedule/{cpf}` - remarca paciente.

## Mensageria
- Consome `triage.completed` do `triage-service`.
- Publica `queue.updated` para o `notification-service`.

## Banco de Dados
- Tabela: `queue_entries`.

## Execução
```bash
mvn clean install

```

## Testes
- Cobertura garantida com JaCoCo.
- Testes unitários e integração.

## Próximos Passos
- Melhorar políticas de prioridade.
- Dashboard para monitoramento em tempo real.
