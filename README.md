🧩 Users Role Dispatcher (Java Study Project)

Projeto desenvolvido para praticar conceitos fundamentais de Programação Orientada a Objetos (POO) em Java, com foco em:

Herança

Polimorfismo

sealed classes

switch com pattern matching

Separação de responsabilidades

Organização por domínio (Finanças / Serviços Administrativos)

📚 Objetivo

O objetivo deste projeto é simular um sistema simples com diferentes tipos de usuários dentro de uma empresa, onde cada tipo possui responsabilidades específicas.

A estrutura foi pensada para:

Centralizar comportamentos comuns em uma classe base (Users)

Separar comportamentos exclusivos por tipo

Utilizar switch com sealed class para realizar dispatch controlado

Retornar mensagens confirmando execução correta das operações

🏗 Estrutura do Projeto
Model/
 ├── Users.java
 ├── Salesman.java
 ├── Attendant.java
 ├── Manager.java

App.java

👤 Hierarquia
Users (sealed)

Classe base comum contendo:

Nome

Email

Senha

Permissões

Métodos globais (ex: alterar nome, alterar senha, etc.)

Salesman

Responsável por:

makeSell(double value)

Attendant

Responsável por:

receiveSales(double value)

closeTheBill()

Manager

Responsável por:

generateFinancialReports()

🔁 Dispatcher por Domínio
Finanças
public static void finances(Users user, double value)


Roteia por tipo:

Salesman → realiza venda

Attendant → recebe venda

Outros → objeto inválido

Serviços Administrativos
public static void adminitratorServices(Users user)


Roteia por tipo:

Attendant → fecha caixa

Manager → gera relatório

Outros → objeto inválido

⚙️ Tecnologias Utilizadas

Java 21+

sealed classes

switch com pattern matching

Estrutura orientada a objetos clássica

🧠 Conceitos Praticados

✔ Diferença entre herança e polimorfismo
✔ Uso correto de sealed para hierarquia fechada
✔ Quando usar switch vs polimorfismo
✔ Separação de responsabilidades por setor
✔ Controle de fluxo baseado em tipo


GIT CLONE
git clone https://github.com/FernandoS01/Manager-System-Basic---java-learning-.git




