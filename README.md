# PetCare

Sistema desktop em Java para auxiliar a organização de uma clínica veterinária.
altetando aqui novamente.

## Funcionalidades

- Cadastro de tutores, animais, profissionais, serviços e vacinas.
- Agendamento e cancelamento de atendimentos, com verificação de disponibilidade e compatibilidade.
- Registro de atendimentos, valores e pagamentos.
- Consulta de histórico, vacinas vencidas ou a vencer e faturamento.
- Armazenamento dos dados em arquivo entre execuções.

## Integrantes

- [euandr](https://github.com/euandr)
- [bayrondacostasilva-maker](https://github.com/bayrondacostasilva-maker)
- [davi-play07](https://github.com/davi-play07)
- [denys](https://github.com/denysr-pixel)

## Requisitos

- JDK 11 ou superior, com os comandos `java` e `javac` disponíveis.
- Git instalado para clonar o repositório.
- Ambiente gráfico para executar a interface Swing.

## Como executar

No Windows, abra o PowerShell e clone o repositório:

```powershell
git clone https://github.com/bayroncosta-boop/PetCare-.git
cd PetCare-
```
Em seguida, compile e execute a aplicação a partir da raiz do projeto:

```powershell
     New-Item -ItemType Directory -Force -Path out
$arquivos = Get-ChildItem src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
javac -encoding UTF-8 -d out $arquivos
java -cp out telas.TelaPrincipal
```

Execute a aplicação a partir da raiz para que encontre a imagem da tela inicial. Os dados são lidos de `dados.dat` nessa pasta e salvos ao fechar a janela normalmente.

## Diagrama de classes

- [Diagrama em Mermaid](DiagramaDeClasse.md)
- [Diagrama no Excalidraw](https://excalidraw.com/#json=VAEkNndiUwVHluAt_VS19,krhYbt7H771okSkP39sZaQ)

## Captura de tela
![alt text](./src/assets/image.png)
