# Teste Tokio Marine (Back-end)

Este projeto contém as soluções dos pontos levantados na avaliação prática fornecida no [PDF](AvaliaçãoPraticaJava.pdf) relativos ao **BACK-END**

## Overview

### Requisitos

Com base nos trechos a seguir, tomei algumas decisões que julguei fazer sentido neste cenário.

**Tomei essas decisões eu mesmo para agilizar a resolução deste teste e porque achei melhor não fazer várias perguntas de negócio sobre requisitos hipotéticos**.

#### 1. Lógica de login
> "O usuário deve poder agendar uma transferência financeira com as seguintes informações:
> 1. Conta de origem (padrão XXXXXXXXXX), conta de destino (padrão XXXXXXXXXX), valor da
     transferência, taxa (a ser calculada conforme tabela abaixo), data da transferência (data em
     que será realizada a transferência) e data de agendamento (hoje) [...]";

Criei uma lógica de login das contas para que a conta logada seja sempre a conta de origem da transferência.

#### 2. Cálculo das taxas
> 2. O cálculo da taxa sobre o valor a ser transferido depende da data de transferência como
     segue:
     > | Dias Transferência |       |     R$   | Taxa  |
     > |--------------------|-------|----------|-------|
     > | De                 | Até   |          |       |
     > | 0                  | 0     | R$ 3,00  | 2,5%  |
     > | 1                  | 10    | R$ 12,00 | 0,0%  |
     > | 11                 | 20    | R$ 0,00  | 8,2%  |
     > | 21                 | 30    | R$ 0,00  | 6,9%  |
     > | 31                 | 40    | R$ 0,00  | 4,7%  |
     > | 41                 | 50    | R$ 0,00  | 1,7%  |

Para mim não ficou muito claro qual seria a lógica, então decidi que seria a seguinte:
- Se a diferença da data atual e da data agendada da transferência for de 0 dias, uma taxa fixa de 3 reais e uma taxa de 2,5% do valor da transferência serão aplicadas;
- Se a diferença da data atual e da data agendada da transferência for de 1 a 10 dias, uma taxa fica de 12 reais e uma taxa de 0% do valor da transferência serão aplicadas;
- Mesma lógica com os demais períodos (entre 11 e 20, 21 e 30, 31 e 40, 41 e 50);

### Camadas das classes

Este projeto está separado em três camadas principais:
- **Controller** - Controllers REST e ExceptionHandler: Responsáveis pela entrada das requisições e tratamento de respostas HTTP;
- **Service** - Services e Validators: Responsável por aplicar regras de negócio;
- **Repository**: Responsável pela execução de querys no banco de dados.


Todas as classes da camada Service possuem interfaces. As interfaces foram criadas para seguir os princípios SOLID, mais especificamente o princípio D (Dependency Inversion Principle).
Além disso, se novas implementações sejam criadas, não será preciso alterar o código das classes que dependem do comportamento fornecido por elas.

Exemplo:
- **ContaService (interface)**: Criada com apenas um método que lista contas. Podem haver outras maneiras de buscar as contas cadastradas além de buscar diretamente do banco neste microserviço, chamando outro microserviço por exemplo.
- **TaxaTransferenciaService (interface)**: Traz as regras de aplicação de taxa. Criada com a mesma ideia da ContaService: existem várias maneiras de buscar uma regra de aplicação de taxa: buscando diretamente no banco neste microserviço, buscando em outro serviço, buscando em cache ou dentro de um excel.

### Tecnologias utilizadas:
- **Java**: versão 11;
- **Springboot**;
    - **Data JPA**: Utilizado para manipulação do banco de dados;
    - **Security**: Utilizado como camada de segurança com autenticação através de um endpoint de login (/login);
    - **Web**: Utilizado porque o back-end fornece endpoints ao front-end;
- **H2**: banco de dados relacional em memória;
- **Java JWT**: Para geração de tokens no login;
- **Lombok**: Agiliza a criação de classes POJO;