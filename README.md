# Biblioteca - Sistema de Gerenciamento de Livros

API REST para gerenciamento de livros, autores e editoras com autenticação JWT.

## Tecnologias

- Java 21
- Spring Boot 4.1.0
- Spring Data JPA
- PostgreSQL
- Hibernate
- Flyway
- Spring Security
- JWT Token
- Docker

## Pré-requisitos

- Java 21
- Maven
- Docker

## Como Executar

### 1. Iniciar o Banco de Dados

```bash
docker-compose up -d
```

### 2. Compilar o Projeto

```bash
./mvnw clean package
```

### 3. Executar a Aplicação

```bash
./mvnw spring-boot:run
```

A aplicação estará disponível em: `http://localhost:8080`

## Migrations

As migrations são executadas automaticamente ao iniciar a aplicação através do Flyway.

## Endpoints

### Autenticação

#### Login
```bash
POST /auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}
```

Resposta:
```json
{
  "token": "eyJhbGciOiJIUzI1NiJ9...",
  "type": "Bearer"
}
```

### Livros (Público)

#### Listar todos os livros (com paginação)
```bash
GET /livros?page=0&size=10
```

#### Buscar livro por ID
```bash
GET /livros/{id}
```

### Livros (Privado - Requer autenticação)

#### Criar livro
```bash
POST /livros
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Dom Casmurro",
  "isbn": "978-85-333-0225-1",
  "anoPublicacao": 1899,
  "editoraId": 1,
  "textoResumo": " romance de Machado de Assis"
}
```

#### Atualizar livro
```bash
PUT /livros/{id}
Authorization: Bearer {token}
Content-Type: application/json

{
  "titulo": "Dom Casmurro",
  "isbn": "978-85-333-0225-1",
  "anoPublicacao": 1899,
  "editoraId": 1,
  "textoResumo": " romance de Machado de Assis"
}
```

#### Excluir livro
```bash
DELETE /livros/{id}
Authorization: Bearer {token}
```

#### Associar autor a livro
```bash
POST /livros/{livroId}/autores/{autorId}
Authorization: Bearer {token}
```

### Editoras (Privado)

#### Criar editora
```bash
POST /editoras
Authorization: Bearer {token}
Content-Type: application/json

{
  "nome": "Editora Nova",
  "cnpj": "12.345.678/0001-90"
}
```

#### Listar editoras
```bash
GET /editoras
Authorization: Bearer {token}
```

### Autores (Privado)

#### Criar autor
```bash
POST /autores
Authorization: Bearer {token}
Content-Type: application/json

{
  "nome": "Machado de Assis",
  "nacionalidade": "Brasileiro"
}
```

#### Listar autores
```bash
GET /autores
Authorization: Bearer {token}
```

## Auditoria

A entidade Livro possui auditoria automática via Hibernate Envers. As tabelas de auditoria são criadas automaticamente através das migrations.

## Validações

- Título: obrigatório
- ISBN: obrigatório e deve seguir formato válido (ISBN-10 ou ISBN-13)
- Ano de publicação: obrigatório e positivo
- Editora: obrigatória

## Estrutura do Projeto

```
src/main/java/br/ufrn/biblioteca/
├── controller/     # Controllers REST
├── service/        # Regras de negócio
├── repository/     # Acesso a dados
├── entity/         # Entidades JPA
├── dto/            # Data Transfer Objects
├── exception/      # Tratamento de exceções
├── security/       # Configuração de segurança JWT
└── config/         # Configurações gerais
```

## Usuário Padrão

- Username: admin
- Password: admin123
- Role: ADMIN