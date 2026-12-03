# EstoqueLojaPro

Sistema acadêmico de controle de estoque desenvolvido em Java, com interface de linha de comando e persistência em MySQL.

## Funcionalidades

- Cadastro de produtos perecíveis e eletrônicos.
- Listagem e busca por ID.
- Entrada e saída de estoque com verificação de saldo disponível.
- Remoção lógica de produtos.
- Registro de movimentações no banco de dados.
- Relatórios de estoque baixo, descontos, validade e garantia.

## Tecnologias e conceitos

Java 17, Maven, MySQL, JDBC, Apache NetBeans, DAO, arquitetura em camadas, encapsulamento, herança, abstração e polimorfismo.

## Estrutura

- `model`: entidades e regras específicas dos produtos.
- `dao`: acesso ao banco de dados.
- `service`: operações de negócio.
- `view`: menu interativo no terminal.
- `util`: conexão JDBC.
- `database/banco.sql`: estrutura e dados de exemplo.

## Como executar

1. Instale JDK 17, Maven e MySQL.
2. Execute `database/banco.sql` em um banco local de desenvolvimento novo. O script inclui dados de exemplo e deve ser executado uma única vez.
3. Configure as variáveis de ambiente `DB_USER` e `DB_PASSWORD` com suas credenciais locais. A conexão usa `localhost:3306/estoque_loja`.

No PowerShell:

```powershell
$env:DB_USER = "root"
$env:DB_PASSWORD = "SUA_SENHA_LOCAL"
mvn compile exec:java
```

No NetBeans, abra a pasta como projeto Maven e execute a classe `com.estoque.App`, com as variáveis de ambiente configuradas antes de iniciar a IDE.

## Melhorias futuras

- Validação de entradas inválidas e quantidades negativas.
- Transações para garantir consistência entre estoque e movimentações.
- Testes automatizados e tratamento de erros de persistência.
- Interface gráfica.

Projeto acadêmico de Análise e Desenvolvimento de Sistemas.
