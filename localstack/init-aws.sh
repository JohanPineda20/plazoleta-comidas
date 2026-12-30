#!/bin/bash

set -e

echo "Inicializando recursos de AWS en LocalStack..."
awslocal dynamodb create-table \
    --table-name trazabilidad-pedidos \
    --attribute-definitions \
        AttributeName=pedidoId,AttributeType=N \
        AttributeName=fecha,AttributeType=S \
        AttributeName=clienteId,AttributeType=N \
    --key-schema \
        AttributeName=pedidoId,KeyType=HASH \
        AttributeName=fecha,KeyType=RANGE \
    --global-secondary-indexes '[
        {
            "IndexName": "clienteId-fecha-idx",
            "KeySchema": [
                {"AttributeName": "clienteId", "KeyType": "HASH"},
                {"AttributeName": "fecha", "KeyType": "RANGE"}
            ],
            "Projection": {"ProjectionType": "ALL"}
        }
    ]' \
    --billing-mode PAY_PER_REQUEST

echo "Verificando tablas creadas en DynamoDB:"
awslocal dynamodb list-tables