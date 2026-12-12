# 🧮 Calculadora de IMC

Aplicativo Android nativo, desenvolvido em **Kotlin**, que calcula o **Índice de Massa Corporal (IMC)** a partir do peso e da altura informados e mostra a classificação correspondente.

Projeto de estudo para praticar os fundamentos do desenvolvimento Android: telas com XML, navegação entre Activities, entrada de dados, Linear Layout, gradient e regras de negócio simples.

## 📱 Telas

<img width="2400" height="1722" alt="CalculadoraIMC_telas" src="https://github.com/user-attachments/assets/598388cf-c053-48b9-ad75-b76b0919f06a" />

## ✨ Funcionalidades

- Tela inicial com botão para começar o cálculo
- Entrada de **peso (kg)** e **altura (m)**
- Cálculo do IMC e **classificação automática**
- Tela de resultado com o valor do IMC e a faixa em que a pessoa se encontra
- Botão de voltar na barra superior e opção de calcular novamente

## 📐 Como o IMC é calculado

```
IMC = peso (kg) / (altura (m) × altura (m))
```

Classificação utilizada:

| IMC | Classificação |
|---|---|
| menor que 18,5 | Abaixo do peso |
| 18,5 a 24,9 | Peso normal |
| 25,0 a 29,9 | Sobrepeso |
| 30,0 a 34,9 | Obesidade grau I |
| 35,0 a 39,9 | Obesidade grau II |
| 40,0 ou mais | Obesidade grau III |

## 🛠️ Tecnologias

- **Kotlin**
- **Android SDK**
- **XML** para os layouts
- **Gradientes** com `shape drawable` e cantos arredondados
- **ConstraintLayout** e **Material Components** (`MaterialToolbar`)
- **AppCompat** e **Edge-to-Edge**
- **Gradle** (Kotlin DSL)

## 🗂️ Estrutura do projeto

```
app/src/main/
├── java/com/example/calculadoradeimc/
│   ├── MainActivity.kt            # Tela inicial
│   ├── EntradaDeDadosActivity.kt  # Entrada de peso e altura + cálculo
│   └── ResultadoActivity.kt       # Exibição do IMC e da classificação
└── res/
    ├── layout/                    # activity_main, activity_entrada_de_dados, activity_resultado
    ├── drawable/                  # Backgrounds e ícones
    └── values/                    # Cores, strings e temas
```

Os dados passam da tela de entrada para a de resultado por meio de `Intent` com `putExtra`.

## 📚 O que aprendi

- Criar e conectar várias Activities com `Intent`
- Montar layouts com `ConstraintLayout` e `MaterialToolbar`
- Criar gradientes e cantos arredondados em XML (`drawable`) para dar identidade visual às telas
- Enviar e receber dados entre telas
- Tratar regras de classificação com faixas numéricas (e cuidar dos valores de fronteira)
- Organizar e publicar um projeto no GitHub

## 👤 Autor

Feito por **Matheus Gomes**, desenvolvedor mobile (Android | Kotlin).

- GitHub: [@inojosaaDev](https://github.com/inojosaaDev)
- LinkedIn: [in/matheus-inojosa](https://www.linkedin.com/in/matheus-inojosa/)
