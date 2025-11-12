# 🧠 Refazendo Desafio 03

Projeto desenvolvido em **Java 21 com Spring Boot**, utilizando **arquitetura em camadas (DDD - Domain Driven Design)** e **Spring Data JPA** para persistência.  
O sistema simula o gerenciamento de **alunos e turmas**, aplicando conceitos de **relacionamento Many-to-Many**, **DTOs**, **validações de regras de negócio** e **tratamento global de exceções**.

---

## ⚙️ Tecnologias utilizadas
- **Java 21**
- **Spring Boot 3.x**
- **Spring Data JPA**
- **PostgreSQL**
- **Docker + Docker Compose**
- **Lombok**
- **Swagger (OpenAPI)** para documentação da API

---

## 🧱 Estrutura do projeto (DDD simplificado)

```
src
 └── main
     ├── java
     │   └── br.com.praticar
     │       ├── application           # Controllers (camada de apresentação)
     │       ├── domain
     │       │   ├── dtos              # DTOs de entrada e saída
     │       │   ├── entities          # Entidades JPA
     │       │   ├── exceptions        # Exceções personalizadas
     │       │   ├── handlers          # Tratadores globais de erro (@ControllerAdvice)
     │       │   └── services          # Regras de negócio (camada de serviço)
     │       └── infrastructure
     │           └── repositories      # Interfaces do Spring Data JPA
     └── resources
         ├── application.properties    # Configurações da aplicação
         └── docker-compose.yml        # Configuração de containers
```

---

## 🧩 Funcionalidades principais

### 🧍‍♂️ Aluno
- Cadastrar novo aluno (vinculado a uma turma)
- Adicionar aluno existente a outra turma
- Consultar aluno com suas turmas associadas

### 🏫 Turma
- Cadastrar nova turma
- Consultar turmas
- Regras de negócio aplicadas:
  - Cada turma comporta **no máximo 5 alunos**
  - Um aluno não pode ser cadastrado **duas vezes na mesma turma**
  - Uma turma **não pode ser excluída** se possuir alunos vinculados
  - Um aluno **não pode ser excluído** se estiver associado a turmas

---

## 🧠 Regras de negócio implementadas
- Aluno deve ser cadastrado com **pelo menos 1 turma**
- **CPF e e-mail** do aluno são **únicos e obrigatórios**
- **Turma cheia (5 alunos)** → lança `TurmaCheiaException`
- **Aluno já cadastrado** → lança `AlunoJaCadastradoNaTurmaException`
- **Turma ou aluno não encontrados** → lança exceções específicas
- Todas as exceções são tratadas no **GlobalExceptionHandler**

---

## 🔗 Relacionamento entre entidades

- `Aluno` ↔ `Turma`: **Many-to-Many**
- A tabela de junção `turmas_alunos` é atualizada **pelo lado dono do relacionamento (`Turma`)**.
- `fetch = FetchType.LAZY` por padrão
- Consultas específicas usam `@EntityGraph` para carregar coleções quando necessário

---

## 🚀 Endpoints principais

| Método | Endpoint | Descrição |
|--------|-----------|-----------|
| **POST** | `/api/v1/alunos/cadastrar` | Cadastra novo aluno já vinculado a uma turma |
| **POST** | `/api/v1/alunos/add/turma` | Adiciona aluno existente em nova turma |
| **GET**  | `/api/v1/alunos/{id}` | Consulta aluno e suas turmas |
| **POST** | `/api/v1/turmas/cadastrar` | Cadastra nova turma |

---

## 🐳 Docker Compose

```yaml
services:
  treino_api:
    container_name: springboot-praticarapi
    build:
      context: .
      dockerfile: Dockerfile
    ports:
      - "8080:8080"
    networks:
      - praticarapi-network
    depends_on:
      - postgres
    environment:
      SPRING_DATASOURCE_URL: jdbc:postgresql://postgres:5434/db_praticar

  postgres:
    image: postgres:16
    container_name: postgres-treinoapi
    environment:
      POSTGRES_DB: db_praticar
      POSTGRES_USER: user_treino
      POSTGRES_PASSWORD: user_treino
    ports:
      - "5434:5432"
    networks:
      - praticarapi-network
    volumes:
      - postgres_data:/var/lib/postgresql/data

networks:
  praticarapi-network:

volumes:
  postgres_data:
```

---

## 🧪 Testar localmente

1. **Clonar o projeto**
   ```bash
   git clone https://github.com/seuusuario/refazendo-desafio03.git
   ```

2. **Subir containers**
   ```bash
   docker-compose up -d
   ```

3. **Acessar Swagger**
   ```
   http://localhost:8080/swagger-ui.html
   ```

---

## 📘 Aprendizados Técnicos

Durante o desenvolvimento deste projeto, foram consolidados os seguintes conceitos:

- ✅ Uso correto de **DTOs** para entrada e saída de dados (sem expor entidades)
- ✅ Compreensão prática de **Optional**, `.orElseThrow()` e exceções customizadas
- ✅ Implementação completa de **relacionamentos Many-to-Many**
- ✅ Uso de `@Transactional` para manter o contexto aberto durante alterações em coleções
- ✅ Controle de transações e uso seguro do `EntityManager` via JPA
- ✅ Tratamento global de exceções com **@ControllerAdvice + @ExceptionHandler**
- ✅ Estruturação limpa com **arquitetura em camadas** (Controller → Service → Repository → Entity)
- ✅ Boas práticas com `spring.jpa.open-in-view=false` e `fetch = LAZY`
- ✅ Criação de containers **Spring Boot + PostgreSQL** usando **Docker Compose**
- ✅ Documentação de API com **Swagger (OpenAPI)**

---

## 💡 Autor

**Miller Santos**  
Iniciante dedicado rumo a **Dev Full Stack**  
Aprendendo **Spring Boot, JPA, PostgreSQL e DDD**  
> “Primeiro entendo o porquê, depois o código.”
