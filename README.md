[![Review Assignment Due Date](https://classroom.github.com/assets/deadline-readme-button-22041afd0340ce965d47ae6ef1cefeee28c7c493a6346c4f15d667ab976d596c.svg)](https://classroom.github.com/a/Hh7Ezb62)
# projeto-base

## Parkflow - Sistema gestor de estacionamento  
# Trabalho final INF01120 - Desenvolvimento de Software  
Derick Schereder de Oliveira - 00601479  
Izadora Candotti de Oliveira - 00599269  
Deborah Ferreira Ribeiro - 00599070  
Manuela Cristina Zen Dalmonte - 00599075  
Lucas Lemos Merotto - 00166157  
  
  
# Descrição geral:  
Parkflow é um sistema web desenvolvido em linguagem Java como trabalho final da disciplina de Desenvolvimento de Software do Instituto de Informática (INF) da Universidade Federal do Rio Grande do Sul (UFRGS). O objetivo do software é realizar a gestão de entradas e saídas de veículos em um pátio de estacionamento. Procuramos sempre aplicar os diversos conhecimentos aprendidos na disciplina em nossa organização como grupo e em nosso código. Para citar alguns: modularidade, metodologia SOLID, orientação a objetos, padrões de projeto, testes, documentação.  
  
  
# Funcionalidades do nosso sistema (como especificado pela descrição do trabalho):  
- Carga de Pátio (CSV): A interface deve permitir carregar um arquivo .csv contendo veículos que já estão estacionados (entradas sem data de saída).  
- Registro de Entrada: Interface para inserir manualmente os dados do veículo: placa, tipo (Carro/Moto) e horário de entrada.  
- Registro de Saída (Cálculo): O sistema deve permitir a busca pela placa para realizar a saída, capturando o horário atual (ou inserido) e aplicando a lógica de tarifação:  
  Regra de Tarifa: R$ 10,00 para a primeira hora e R$ 2,00 para cada hora adicional (ou fração)  
- Checkout e Exportação: Ao confirmar a saída, o veículo deve ser removido da lista de "estacionados" e a aplicação deve gerar/atualizar um arquivo de log/histórico CSV com o registro completo (incluindo valor e horário de saída).  
  
  
# Tecnologias utilizadas:  
- Linguagem: Java - JDK 17 ou superior  
- Frontend: gerado com Stitch  
- Gerenciador de Dependências: Maven  
- Manipulação de Dados: Biblioteca Tablesaw  
- Suíte de Testes: JUnit 5 e Mockito  
- Containerização: Docker  
  
Assim, a aplicação Java Web é executada dentro de um Tomcat, empacotada como WAR e rodando dentro de um container Docker.  
  
  
# Arquitetura do projeto:  
Para mais detalhes sobre as layers veja o diagrama de classes em docs/diagrams/class-diagram.svg  
- controller: composto de servlets, recebe as requisições HTTP do frontend e delega para a camada lógica  
- logic: regras de negócio do sistema (abstrações do mundo real), como calculadoras de tempo e de preço e gerenciadores  
- data: armazenamento temporário e manipulação de arquivos (repositórios)  
- model: classes que representam entidades, como Placa, Veiculo...  
- util: apenas para importação e exportação dos arquivos CSV  
  
  
# Como rodar o projeto:
Construir a imagem (pela primeira vez):
docker-compose up --build -d  
  
Nas próximas vezes:
docker compose down
docker compose build --no-cache
docker compose up  
  
  
# Como ver a cobertura de testes:
mvn clean test -Dnet.bytebuddy.experimental=true
Para não ter problema com a versão do Java

E acessar o arquivo que é criado em:
target/site/jacoco/index.html
