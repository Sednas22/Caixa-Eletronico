# Caixa Eletrônico

<p>
Projeto desenvolvido para a disciplina de Técnicas de Programação e Algoritmo, apresentado ao curso de Desenvolvimento de Sistemas, pela Etec de Itaquaquecetuba 2023. Utilizando <b>Java</b> e criado inicialmente para a IDE NetBeans, o projeto foi adaptado para execução no Visual Studio Code. Desenvolvido por Cainã Sandes Batista.

<hr>

<h3>Descrição do Caso:</h3>

<p>
O Caixa Eletrônico é uma aplicação desenvolvida em Java com o objetivo de simular operações básicas realizadas em um terminal bancário.

O sistema possui uma interface de interação com o usuário utilizando componentes do Java Swing (<code>JOptionPane</code>), permitindo entrada de valores, processamento de cálculos e exibição dos resultados através de janelas de diálogo.

A aplicação foi estruturada utilizando separação de responsabilidades entre classes, dividindo a lógica de menu, entrada/saída de dados, cálculos e conversão de valores.
</p>


<h3>Estrutura do projeto:</h3>

<p>

<ul>
<li>.gitignore</li>
<li>README.md</li>
<li>src</li>

<ul>

<li>caixaeletronico</li>

<ul>

<b><li>CaixaEletronico.java</b> - Classe principal da aplicação. Responsável pelo ponto de entrada do sistema (<code>main</code>) e inicialização do fluxo principal do caixa eletrônico;</li>

<b><li>Menu.java</b> - Classe responsável pelo controle do menu de opções exibido ao usuário, direcionando as operações disponíveis no sistema;</li>

<b><li>Calculos.java</b> - Classe responsável pela realização dos cálculos utilizados pelo sistema, concentrando a lógica matemática da aplicação;</li>

<b><li>ConversorNumeros.java</b> - Classe auxiliar responsável pela conversão e tratamento de valores numéricos utilizados durante a execução;</li>

<b><li>EntradaSaidaDados.java</b> - Classe responsável pela comunicação com o usuário, realizando entradas e exibições utilizando componentes de interface do Java.</li>

</ul>

</ul>

</ul>

</p>


<h3>Objetivo:</h3>

<p>
Desenvolver uma aplicação simples simulando um sistema bancário, aplicando conceitos fundamentais da linguagem Java como:

<ul>
<li>Organização de código utilizando classes;</li>
<li>Separação de responsabilidades;</li>
<li>Manipulação de entrada e saída de dados;</li>
<li>Criação de fluxos utilizando menus;</li>
<li>Aplicação de lógica de programação e cálculos.</li>
</ul>

</p>


<h3>Desenvolvimento:</h3>

<p>
A aplicação foi desenvolvida seguindo uma arquitetura simples baseada em classes independentes, onde cada arquivo possui uma responsabilidade específica dentro do funcionamento do sistema.
</p>


<ul>

<li><b>Organização da aplicação</b></li>

<ul>
<li>A classe principal inicializa o sistema e chama o fluxo responsável pelo menu;</li>

<li>O menu controla as opções disponíveis para o usuário;</li>

<li>As classes auxiliares realizam operações específicas evitando concentrar toda a lógica em um único arquivo.</li>

</ul>


<li><b>Interface com usuário</b></li>

<ul>

<li>Utilização do <code>JOptionPane</code> para criação de telas de entrada e saída;</li>

<li>O usuário consegue interagir com o sistema sem necessidade de executar comandos diretamente pelo terminal;</li>

<li>As informações são exibidas através de janelas gráficas do próprio Java.</li>

</ul>


<li><b>Lógica de processamento</b></li>

<ul>

<li>Cálculos separados em uma classe própria para facilitar manutenção;</li>

<li>Tratamento de valores numéricos através de uma classe auxiliar;</li>

<li>Fluxo organizado para execução das operações escolhidas pelo usuário.</li>

</ul>

</ul>


<h3>Sobre a migração do NetBeans para VS Code:</h3>

<p>

O projeto foi originalmente desenvolvido utilizando o NetBeans, utilizando a estrutura padrão gerada pela IDE.

Para adaptação ao Visual Studio Code, foram removidos arquivos específicos do NetBeans, mantendo apenas o código-fonte necessário para execução da aplicação.

Arquivos como:

<ul>
<li><code>build/</code></li>
<li><code>nbproject/</code></li>
<li><code>build.xml</code></li>
</ul>

não fazem parte da lógica da aplicação e são gerados pela própria IDE.

A execução atual utiliza apenas o código presente dentro da pasta <code>src</code>.

</p>


<h3>Como executar:</h3>

<p>
É necessário possuir o <b>Java JDK 17 ou superior</b> instalado.
</p>


```bash
# Clone o repositório

git clone https://github.com/Sednas22/Caixa-Eletronico.git


# Entre na pasta do projeto

cd Caixa-Eletronico


# Compile o projeto

javac -d bin src/caixaeletronico/*.java


# Execute a aplicação

java -cp bin caixaeletronico.CaixaEletronico
```
Como alternativa para compilar e executar, você também pode dispor das funcionalidades "Run" e "Debug" presentes tanto no <code>Visual Studio Code</code>.