# Simulador de Loteria

Simulador de loteria em Java, executado no terminal. Você registra um ou mais bilhetes com 6 números, o programa faz o sorteio e mostra quantos números você acertou.

## Funcionalidades

- Registro de vários bilhetes
- Sorteio de 6 números para cada bilhete
- Exibição dos números escolhidos, dos sorteados e do total de acertos

## Tecnologias

- Java (`Scanner`, `ArrayList`, `Arrays`, `Random`)

## Como executar

Com o JDK instalado, rode na pasta dos arquivos:

```bash
javac -encoding UTF-8 SimuladorLoteria.java Bilhete.java
java SimuladorLoteria
```

## Como usar

1. Digite 6 números entre 1 e 60.
2. Responda `s` para registrar outro bilhete ou `n` para sortear.
3. Veja os resultados.

## Estrutura

| Arquivo | Responsabilidade |
|---|---|
| `SimuladorLoteria.java` | Lê os bilhetes e inicia os sorteios |
| `Bilhete.java` | Guarda os números, sorteia e conta os acertos |

## Melhorias futuras

- Sortear entre 1 e 60, sem números repetidos
- Validar os números digitados
- Usar um único sorteio para todos os bilhetes
