# Bissecao em Java

Projeto simples em Java que aplica o metodo da **bissecao** para aproximar uma raiz da funcao:

`f(x) = exp(-x) - x`

O programa le tres valores (`a`, `b`, `TOL`), verifica se existe mudanca de sinal no intervalo `[a, b]` e repete o processo ate o erro entre iteracoes ser menor ou igual a tolerancia.

## Estrutura

```text
Bisssecao/
  src/
    Main.java
```

## Pre-requisitos

- JDK 8+ instalado
- PowerShell (Windows) ou terminal equivalente

## Como compilar e executar (PowerShell)

No diretorio raiz do projeto:

```powershell
javac -d out .\src\Main.java
java -cp out Main
```

## Entrada esperada

Quando o programa pedir:

`Entre c/ a, b, TOL:`

informe tres numeros (`double`) nesta ordem:

- `a`: limite inferior do intervalo
- `b`: limite superior do intervalo
- `TOL`: tolerancia do criterio de parada

Exemplo:

```text
0 1 0.0001
```

## Exemplo de uso

Entrada:

```text
0 1 0.0001
```

Saida (aproximada):

```text
Square root: 0.5671
```

## 🚀 Como Executar o Projeto
### Clone o repositório:
  ```
  git clone https://github.com/Dev-Joao-Medeiros/Bisection-method.git
  ```

## Observacoes

- O metodo so avanca quando `f(a) * f(b) < 0`.
- Escolha um intervalo inicial com mudanca de sinal para garantir raiz no intervalo.
- A mensagem de saida atual (`Square root`) e apenas um rotulo no codigo; o valor exibido e a raiz aproximada de `f(x)`.

