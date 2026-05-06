#!/bin/bash
echo "Inicializando infraestrutura local da AWS..."
awslocal sqs create-queue --queue-name cep-logs-queue
echo "Fila cep-logs-queue criada com sucesso!"
