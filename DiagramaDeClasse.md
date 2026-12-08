# Diagrama de classes — PetCare

Diagrama simplificado das principais classes de negócio, sem telas e persistência.

```mermaid
classDiagram
    class Clinica {
        -List~Tutor~ tutores
        -List~Animal~ animais
        -List~Profissional~ profissionais
        -List~Servico~ servicos
        -List~Vacina~ vacinas
        -List~RegistroVacinal~ registrosVacinais
        -List~Atendimento~ atendimentos
        +cadastrarTutor(nome, telefone)
        +cadastrarAnimal(nome, especie, porte, idTutor)
        +cadastrarProfissional(nome, habilitacoes)
        +agendar(animal, profissional, servico, sala, inicio, fim) Atendimento
        +cancelar(id)
        +realizarAtendimento(id)
        +consultarHistorico(animal)
        +listarVacinasVencidas()
        +calcularFaturamento(inicio, fim, servico) double
    }

    class Tutor {
        -int id
        -String nome
        -String telefone
        -List~Animal~ animais
    }

    class Animal {
        -int id
        -String nome
        -String especie
        -String porte
        -Tutor tutor
    }

    class Profissional {
        -int id
        -String nome
        -List~String~ habilitacoes
        +podeRealizar(servico) boolean
    }

    class Atendimento {
        -int id
        -String sala
        -LocalDateTime inicio
        -LocalDateTime fim
        -String status
        -String descricaoAtendimento
        -double valorFinal
        +calcularValor() double
        +realizar()
        +cancelar()
    }

    class Pagamento {
        -double valorTotal
        -double valorPago
        -int quantidadeParcelas
        -String formaPagamento
        +calcularSaldoDevedor() double
        +registrarPagamento(valor)
    }

    class Servico {
        <<abstract>>
        -String nome
        -List~String~ especiesPermitidas
        +verificarCompatibilidade(animal) boolean
        +calcularValor(atendimento) double*
    }

    class Consulta {
        -double precoFixo$
    }
    class BanhoETosa {
        -double precoBase
    }
    class Cirurgia {
        -double ValorHora$
    }
    class Internacao {
        -double valorDiario$
    }
    class Vacinacao {
        -Vacina vacina
        -double preco
    }

    class Especie {
        +List~String~ DISPONIVEIS$
        +validar(especie) String$
    }

    class Vacina {
        -String nome
        -int validadeVacina
        -List~String~ especiesPermitidas
        +getValidadeParaEspecie(especie) int
    }

    class RegistroVacinal {
        -LocalDate dataAplicacao
        -LocalDate dataVencimento
        +estaVencida() boolean
        +estaAVencer(dias) boolean
    }

    Clinica "1" o-- "0..*" Tutor : cadastra
    Clinica "1" o-- "0..*" Animal : cadastra
    Clinica "1" o-- "0..*" Profissional : cadastra
    Clinica "1" o-- "0..*" Servico : cadastra
    Clinica "1" o-- "0..*" Vacina : cadastra
    Clinica "1" o-- "0..*" Atendimento : organiza
    Clinica "1" o-- "0..*" RegistroVacinal : registra
    Tutor "1" -- "0..*" Animal : responsável por
    Animal "1" -- "0..*" Atendimento : recebe
    Profissional "1" -- "0..*" Atendimento : realiza
    Servico "1" -- "0..*" Atendimento : define
    Atendimento "1" --> "0..1" Pagamento : possui
    Atendimento "0..1" <-- "0..*" Atendimento : origem do retorno
    Animal "1" -- "0..*" RegistroVacinal : possui
    Vacina "1" -- "0..*" RegistroVacinal : identifica
    Vacinacao --> "1" Vacina : aplica
    Animal ..> Especie : valida
    Servico ..> Especie : valida
    Vacina ..> Especie : valida
    Servico <|-- Consulta
    Servico <|-- BanhoETosa
    Servico <|-- Cirurgia
    Servico <|-- Internacao
    Servico <|-- Vacinacao
```

