# SavePoint Collection

## Tecnologias Utilizadas

* **Java 8** (Definido via `maven-compiler-plugin`)
* **JSF 2.2** (`javax.faces` da GlassFish)
* **PrimeFaces 6.0** + `all-themes` (Biblioteca de componentes rica para a interface)
* **CDI / Weld Servlet 2.3** (Injeção de dependências e gerenciamento de escopo)
* **JPA 2.1 / Hibernate 5.6** (`hibernate-entitymanager` como provedor ORM)
* **PostgreSQL 42.2** (Banco de dados relacional)
* **Maven** (Gerenciador de dependências e automação de build)

## Arquitetura do Projeto

O projeto está estruturado seguindo o padrão de separação de camadas:

* `domain/`: Classes de modelo (Entidades JPA) que mapeiam as tabelas do banco de dados (`Product`, `Supplier`).
* `mb/` (Managed Beans): Controladores JSF/CDI que fazem a ponte entre a interface e a persistência.
* `persistence/`: Camada de persistência (DAOs), responsável por realizar as operações de CRUD utilizando o `EntityManager`.
* `webapp/`: Páginas de interface de usuário em XHTML (`home.xhtml`, `product.xhtml`, `supplier.xhtml`) integradas com componentes PrimeFaces.

---

## Configuração e Instalação

### 1. Pré-requisitos
* **JDK 8** instalado e configurado.
* **PostgreSQL** instalado e rodando localmente.
* Um servidor de aplicação/servlet container (como **Apache Tomcat 8.5/9.0** ou **WildFly**) configurado na sua IDE.

### 2. Configuração do Banco de Dados
Crie um banco de dados no seu PostgreSQL chamado `Fabricante`. 

Antes de rodar o projeto, acesse o arquivo de configuração da persistência em:
`src/main/resources/META-INF/persistence.xml`

Preencha as propriedades com as credenciais do seu banco local:
```xml
<property name="javax.persistence.jdbc.user" value="SEU_USUARIO" />
<property name="javax.persistence.jdbc.password" value="SUA_SENHA" />
