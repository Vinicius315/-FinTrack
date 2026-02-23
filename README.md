FinTrack - Controle de Finanças Pessoais
O FinTrack é uma aplicação Java via console desenvolvida para facilitar a gestão financeira básica. O sistema permite o registro de entradas e saídas, oferecendo uma visão clara do saldo atual através de uma interface simples e eficiente.

🚀 Funcionalidades
Gestão de Transações: Cadastro de receitas e despesas.

Cálculo de Saldo: Atualização automática do saldo disponível com base nas movimentações.

Interface no Console: Menu interativo e intuitivo para navegação do usuário.

Tratamento de Erros: Sistema preparado para lidar com entradas inválidas e exceções comuns.

🛠️ Tecnologias e Conceitos Aplicados
Este projeto foi construído utilizando os pilares fundamentais do Java:

POO (Programação Orientada a Objetos): Organização do código em classes, encapsulamento e separação de responsabilidades.

Listas (Collections): Uso de ArrayList para armazenamento dinâmico das transações.

Exceções: Implementação de try-catch para garantir a estabilidade da aplicação.

Pacotes: Estrutura de pastas organizada para melhor manutenção.

📦 Estrutura do Projeto
A entrega desta atividade contempla:

Código-fonte: Organizado rigorosamente em pacotes.

Menu Funcional: Navegação completa via console.

Lógica de Negócio: Cálculo de saldo e persistência em memória durante a execução.

Robustez: Tratamento básico de erros de entrada de dados.

📂 Como executar
Certifique-se de ter o JDK (Java Development Kit) instalado.

Clone este repositório ou baixe os arquivos fonte.

Navegue até a pasta raiz e compile as classes:

Bash
javac -d bin src/**/*.java
Execute a aplicação:

Bash
java -cp bin com.fintrack.main.Main
