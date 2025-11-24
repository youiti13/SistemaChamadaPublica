SISTEMA DE CHAMADA PÚBLICA DE DOCENTES
-------------------------------------

1. SOBRE O SISTEMA
O sistema simula o processo de chamada pública para contratação temporária de docentes.
Apenas funcionários autenticados têm acesso. O sistema utiliza exclusivamente técnicas e
estruturas de dados ensinadas em aula: lista encadeada, fila, pilha, tabela hash, leitura e
gravação de arquivos CSV, algoritmos de ordenação manuais e interface gráfica Swing.

Não é utilizada nenhuma coleção do Java, como ArrayList, HashMap, LinkedList, Streams ou
qualquer recurso além do conteúdo trabalhado na disciplina.

Arquitetura em três camadas:
- model (classes de domínio)
- controller (regras de negócio e persistência CSV)
- view (telas Swing)

-----------------------------------------------------------------------

2. ARQUIVOS CSV UTILIZADOS PELO SISTEMA

2.1. cursos.csv
Formato:
codigoCurso;nomeCurso;areaConhecimento

Exemplo:
ADS;Análise e Desenvolvimento de Sistemas;Tecnologia

2.2. disciplinas.csv
Formato:
codigoDisciplina;nome;diaSemana;horarioInicio;horasDiarias;codigoCurso

Exemplo:
ADS101;Estruturas de Dados;Segunda;19:00;4;ADS

2.3. professor.csv
Formato:
cpf;nome;areaInscricao;pontuacao

Exemplo:
12345678900;José da Silva;Computação;85

2.4. inscricoes.csv
Formato:
cpfProfessor;codigoDisciplina;codigoProcesso

Exemplo:
12345678900;ADS101;PROC001

O sistema permite acesso com:
Usuário: funcionario
Senha: senha123

-----------------------------------------------------------------------

3. FUNCIONALIDADES DO SISTEMA

3.1. Autenticação
Acesso restrito a funcionários, validado via arquivo funcionarios.csv ou credencial padrão.

3.2. CRUD de Cursos
Inserção, consulta e remoção utilizando lista encadeada. Os dados são persistidos em cursos.csv.

3.3. CRUD de Disciplinas
Validação de curso existente antes da criação.
Remoção em cascata: ao remover uma disciplina, suas inscrições são automaticamente removidas.
Dados armazenados em disciplinas.csv.

3.4. CRUD de Professores
Cadastro, consulta, remoção e atualização de pontuação.
Listagem ordenada por pontuação utilizando algoritmo Bubble Sort.
Dados armazenados em professor.csv.

3.5. CRUD de Inscrições
Validação de professor e disciplina antes da inscrição.
Remoção de inscrições por CPF + Disciplina + Processo.
Dados armazenados em inscricoes.csv.

3.6. Consultas via Fila
As consultas de cursos, professores e disciplinas são realizadas usando fila,
conforme exigido no enunciado. A fila é populada a partir dos arquivos CSV.

3.7. Ranking de Inscritos por Disciplina
Busca todos os professores inscritos em uma disciplina.
Ordenação por pontuação utilizando Bubble Sort.
Exibe CPF, nome, área e pontuação.

3.8. Tabela Hash para Processos Abertos
Lista todas as disciplinas que possuem inscrições (processos ativos).
A estrutura de hash é implementada manualmente com função de espalhamento e sondagem linear.

-----------------------------------------------------------------------

4. COMO EXECUTAR

1. Certifique-se de que os arquivos CSV estejam na mesma pasta da aplicação:
- cursos.csv
- disciplinas.csv
- professor.csv
- inscricoes.csv


2. Execute a classe principal SwingMain:
   java view.SwingMain

3. Faça login com um funcionário cadastrado ou utilize a credencial padrão.

-----------------------------------------------------------------------

5. TESTES RECOMENDADOS

1. Criar um novo curso.
2. Criar uma disciplina vinculada ao curso.
3. Cadastrar um professor.
4. Criar uma inscrição.
5. Verificar:
   - Ranking de inscritos
   - Tabela hash de processos abertos
6. Remover a disciplina e confirmar que as inscrições associadas foram removidas.

-----------------------------------------------------------------------

6. OBSERVAÇÕES IMPORTANTES

- Todos os dados são carregados e manipulados usando exclusivamente estruturas
  de dados implementadas manualmente (lista, fila, pilha e hash).
- Os arquivos CSV nunca ficam com linhas vazias, pois o sistema reescreve
  o arquivo inteiro ao salvar modificações.
- A aplicação segue rigorosamente as exigências do enunciado e os limites
  impostos pela disciplina.
