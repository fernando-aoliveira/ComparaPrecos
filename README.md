# 🛒 Comparador de Preços (Android)

[![Kotlin](https://img.shields.io/badge/Kotlin-2.2.10-7F52FF.svg?style=flat&logo=kotlin&logoColor=white)](https://kotlinlang.org)
[![Android](https://img.shields.io/badge/Android-API%2024%2B-3DDC84.svg?style=flat&logo=android&logoColor=white)](https://developer.android.com)
[![Jetpack Compose](https://img.shields.io/badge/Jetpack%20Compose-Material%203-4285F4.svg?style=flat&logo=jetpackcompose&logoColor=white)](https://developer.android.com/jetpack/compose)
[![Build](https://img.shields.io/badge/Build-Passing-brightgreen.svg?style=flat)](#)

Um aplicativo Android moderno desenvolvido em **Jetpack Compose** e **Material 3** projetado para comparar o custo-benefício de dois produtos (Produto A e Produto B), ajudando o usuário a identificar rapidamente a opção mais econômica no supermercado ou no dia a dia.

---

## 🚀 Funcionalidades

- ✏️ **Entrada Flexível de Dados**: Suporta vírgula (`,`) ou ponto (`.`) como separador decimal para preços e quantidades.
- ⚖️ **Suporte a Diversas Unidades de Medida**:
  - **Unidades**: `un.` (exige quantidade inteira).
  - **Peso**: `kg` (quilograma) e `g` (gramas com conversão automática para `kg`).
  - **Volume**: `L` (litro) e `mL` (mililitros com conversão automática para `L`).
- 🛑 **Validações em Tempo Real**:
  - Orientação dinâmica enquanto houver campos em branco.
  - Alertas para valores nulos ou menores/iguais a zero.
  - Verificação de compatibilidade de medidas (impede comparar peso com volume).
- 🏆 **Resultado Claro e Detalhado**:
  - Exibição dos custos unitários (`R$/kg`, `R$/L` ou `R$/un.`).
  - Economia em porcentagem e destaque do produto vencedor ou aviso em caso de empate (*"Mesmo custo por..."*).
  - **Preço Equivalente**: Mostra quanto a opção mais cara deveria custar para ter o mesmo custo unitário da vencedora.
- 🔍 **Precisão Decimal Adaptativa**: Se dois custos unitários diferentes parecerem iguais com 2 casas decimais, o app ajusta dinamicamente a exibição das casas decimais para evidenciar a diferença real.
- 🌓 **Tema Claro e Escuro**: Paleta própria em verde e azul, seguindo o tema do sistema.
- 🧹 **Limpar**: Botão na barra superior para começar uma nova comparação.
- 🇧🇷 **Formatação Monetária**: Exibição dos valores em Reais no padrão brasileiro (`R$ X,XX`).

---

## 🛠️ Tecnologias Utilizadas

- **Linguagem**: [Kotlin](https://kotlinlang.org/) `2.2.10`
- **UI Toolkit**: [Jetpack Compose](https://developer.android.com/jetpack/compose) com [Material 3](https://m3.material.io/)
- **Android SDK**:
  - `compileSdk`: 37
  - `minSdk`: 24 (Android 7.0 Nougat ou superior)
  - `targetSdk`: 37
- **Gerenciador de Dependências**: Gradle Version Catalog (`libs.versions.toml`)
- **Arquitetura**: Single Activity com gerenciamento de estado reativo em Compose

---

## 📱 Interface do Usuário

O aplicativo é composto por uma **tela única** contendo:
1. Card de entrada do **Produto A** (Preço, Quantidade e Unidade).
2. Card de entrada do **Produto B** (Preço, Quantidade e Unidade).
3. Card dinâmico de **Orientação / Alerta / Resultado**.

---

## 🔧 Como Executar o Projeto

### Pré-requisitos
- **Android Studio** (versão recente com suporte a Jetpack Compose).
- **JDK 11** ou superior.
- Dispositivo físico Android (com Depuração USB ativa) ou Emulador Android (API 24+).

### Passo a Passo

1. **Clonar o Repositório**:
   ```bash
   git clone https://github.com/fernando-aoliveira/ComparaPrecos.git
   cd ComparaPrecos
   ```

2. **Abrir no Android Studio**:
   - Abra o Android Studio.
   - Selecione **Open** e navegue até a pasta do projeto.

3. **Compilar e Executar**:
   - Aguarde o Gradle sincronizar as dependências.
   - Selecione o dispositivo/emulador desejado.
   - Clique em **Run** (`Shift + F10`) ou compile via terminal:
     ```bash
     ./gradlew assembleDebug
     ```

---

## 📦 Localização do APK Compilado

Após o build, o arquivo APK executável pode ser encontrado em:
```text
app/build/outputs/apk/debug/app-debug.apk
```

---

## 📄 Licença

Este projeto está licenciado sob a [Licença MIT](LICENSE).

Foi desenvolvido para fins demonstrativos e educacionais.
