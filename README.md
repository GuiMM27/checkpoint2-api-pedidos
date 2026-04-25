# Checkpoint 2 - API ReST para Gerenciamento de Pedidos

👥 Integrantes do Grupo

Enzo Almeida - RM: 556900

Guilherme Moreira - RM: 557290

Gabriel Mello - RM: 554421

José Kretzer - RM: 555523

## 📝 Descrição do Projeto
Este projeto consiste no desenvolvimento de uma API ReST utilizando **Spring Boot** para gerenciar pedidos de clientes. [cite_start]A aplicação permite realizar todas as operações de um CRUD básico (Create, Read, Update e Delete), seguindo os princípios de arquitetura orientada a serviços (SOA)[cite: 111, 116].

O projeto foi estruturado com as seguintes camadas:
* **Controller**: Exposição dos endpoints da API.
* **Service**: Implementação das regras de negócio.
* **Repository**: Interface de comunicação com o banco de dados via Spring Data JPA.
* **Model**: Representação da entidade `Pedido` no banco de dados.

## 🛠️ Tecnologias Utilizadas
* **Java 17** ou superior.
* **Spring Boot 3.x**.
* **Spring Data JPA**: Para persistência de dados.
* **H2 Database**: Banco de dados em memória para desenvolvimento e testes.
* **Lombok**: Para redução de código boilerplate (getters/setters).
* **Bean Validation**: Para validação dos dados de entrada.
* **Maven**: Gerenciador de dependências e automação de build.

## 🚀 Como Executar a Aplicação

1. Certifique-se de ter o **JDK 17+** instalado.
2. Clone o repositório para sua máquina local.
3. Abra o projeto em sua IDE de preferência (IntelliJ, Eclipse, VS Code).
4. Execute a classe principal: `br.com.fiap3ESPH.checkpoint2.Checkpoint2Application`.
5. A API estará disponível em: `http://localhost:8085`.

### Acesso ao Banco de Dados (H2 Console)
Você pode visualizar os dados salvos em tempo real acessando:
* **URL**: `http://localhost:8085/h2-console`
* **JDBC URL**: `jdbc:h2:file:~/testdb` 
* **User**: `sa`
* **Password**: `password`

## 🛣️ Endpoints da API

| Método | Endpoint | Descrição |
| :--- | :--- | :--- |
| **POST** | `/pedidos` | Cadastra um novo pedido. |
| **GET** | `/pedidos` | Retorna a lista de todos os pedidos. |
| **GET** | `/pedidos/{id}` | Busca um pedido específico pelo ID. |
| **PUT** | `/pedidos/{id}` | Atualiza os dados de um pedido existente. |
| **DELETE** | `/pedidos/{id}` | Remove um pedido do sistema. |

### Exemplo de Payload (JSON) para POST/PUT:
```json
{
  "clienteNome": "Seu Nome Aqui",
  "valorTotal": 150.00
}
```
