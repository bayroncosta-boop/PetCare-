1. O contexto
A clínica PetCare atende cães, gatos, aves e, ocasionalmente, animais de maior porte,
como cavalos. Além de consultas, oferece vacinação, cirurgias, internação e banho e tosa. Os
atendimentos são marcados por telefone e anotados numa agenda de papel, e a carteira de
vacinação dos animais costuma se perder. Vários profissionais trabalham na clínica, mas nem
todos podem fazer todos os serviços.

2. O problema

A clínica precisa de um sistema de desktop que organize cadastros, agenda, atendimentos
e cobrança, e que ajude a lembrar quais animais estão com vacina vencida.
3. O que o sistema deve permitir

• Cadastrar tutores e os animais de cada tutor (um tutor pode ter vários animais).
• Cadastrar os profissionais da clínica e os serviços para os quais cada um está habilitado.
• Agendar um atendimento, escolhendo animal, serviço, profissional, data e horário.
• Realizar o atendimento, registrando observações e o que foi feito.
• Calcular o valor de cada atendimento e registrar o pagamento.
• Consultar o histórico completo de atendimentos e vacinas de um animal.
• Listar animais com vacinas vencidas ou a vencer.
• Emitir o faturamento por período e por tipo de serviço.

4. Regras do dia a dia

• O valor do atendimento é calculado de maneira diferente conforme o serviço: consulta
tem preço fixo, banho e tosa depende do porte, internação cobra por dia, cirurgia soma
materiais e tempo de sala.
• Animais de espécies diferentes se comportam de forma diferente no sistema (por exemplo,
cuidados e vacinas exigidos).
• Algumas espécies não podem receber certos serviços (não se faz tosa em ave).
• Cirurgias e internações exigem profissional habilitado e podem exigir retorno agendado.

Prof. Dr. Welington Galvão 1 Turma: ADS 2026/02

Campus Grajaú Programação Orientada a Objetos
Análise e Desenvolvimento de Sistemas

Projeto Integrador
Problema B

• Um profissional não pode ter dois atendimentos no mesmo horário.
• Atendimentos podem ser pagos à vista ou parcelados; o parcelamento só vale a partir de
um valor mínimo.
• Vacinas têm validade que depende da vacina e da espécie.

5. Quando algo dá errado

O sistema não pode travar nem exibir mensagens técnicas. Deve tratar, de forma
clara para o usuário, situações como:
• Marcar atendimento em horário em que o profissional ou a sala já está ocupado.
• Escolher um serviço incompatível com a espécie ou um profissional não habilitado.
• Informar peso, idade ou valor negativo ou impossível.
• Cadastrar animal sem tutor, ou remover um tutor que ainda tem animais ou débitos.
• Registrar pagamento maior ou menor do que o devido sem a devida regra.
• Falha ao ler ou gravar os dados em disco.

6. Dados que não podem se perder

Tutores, animais, profissionais, agenda, histórico de atendimentos, carteira de vacinação e
pagamentos devem permanecer guardados entre uma execução e outra.

7. Quem usa e como

A recepcionista marca e cancela atendimentos; os veterinários registram o que foi
feito; o gerente consulta faturamento e vacinas vencidas. O sistema deve ter interface
gráfica com telas de cadastro, agenda, atendimento, histórico do animal e relatórios.

8. Cenário para a demonstração
No seminário, o grupo deverá executar ao vivo este roteiro:
a) Cadastrar um tutor com três animais de espécies diferentes.
b) Agendar quatro atendimentos de serviços diferentes e mostrar o valor calculado de cada
um.
c) Tentar agendar um serviço incompatível com a espécie e mostrar a mensagem de erro.
d) Tentar marcar dois atendimentos no mesmo horário para o mesmo profissional.
e) Mostrar o histórico de um animal e a lista de vacinas vencidas.
f) Fechar o sistema, abri-lo de novo e mostrar que tudo continua lá.

Atenção: este enunciado descreve o problema, não a solução. Identificar o que precisa ser represen-
tado, modelar (UML) e organizar o código é trabalho do grupo, usando de forma justificada todos os

dez itens do documento Projeto Integrador: Orientações, Entrega e Seminário.