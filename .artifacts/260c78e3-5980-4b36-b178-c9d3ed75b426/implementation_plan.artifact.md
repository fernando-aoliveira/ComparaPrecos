# Implementação do Aplicativo "Comparador de Preços"

## Visão Geral

Desenvolvimento de um aplicativo Android em Jetpack Compose com tela única para comparar o custo-benefício entre dois produtos (Produto A e Produto B). O aplicativo aceita vírgula e ponto como separadores decimais, suporta unidades de medida (unidade, peso em kg/g, litros em L/mL), valida entradas, converte unidades para base comum (kg, L, un.), destaca a opção mais econômica, calcula o preço equivalente e lida com empates e precisão decimal adaptativa.

## User Review Required

> [!IMPORTANT]
> - **Interface**: Tela única limpa e intuitiva utilizando Material 3 com campos organizados em cards para Produto A e Produto B.
> - **Validação e Orientação**: Mensagens dinâmicas orientando o preenchimento enquanto houver campos vazios ou exibindo erros claros para valores inválidos/incompatíveis.

## Open Questions

Nenhuma questão pendente; todas as regras do prompt foram detalhadas.

## Proposed Changes

### [Component Name]

#### [MODIFY] [MainActivity.kt](file:///C:/Dados/Projetos/android-compara-preco/app/src/main/java/com/example/comparaprecos/MainActivity.kt)
- Implementar a tela completa do Comparador de Preços (`PriceComparatorScreen`) com:
  - Estado reativo para os inputs do Produto A e Produto B (preço, quantidade, tipo/subtipo de unidade).
  - Lógica robusta de parsing de números (aceitando vírgula e ponto).
  - Conversão de unidades (`g` para `kg`, `mL` para `L`).
  - Validação de regras (preço e quantidade > 0, quantidade inteira para `un.`, compatibilidade de tipos de medida).
  - Cálculo de custo unitário (R$/kg, R$/L, R$/un.) determinado *antes* do arredondamento.
  - Formatação monetária no padrão brasileiro (`R$ X,XX`) com suporte a casas decimais adicionais caso custos diferentes pareçam iguais com 2 casas.
  - Exibição do destaque da opção mais econômica (ou empate: "Mesmo custo por [unidade]") e do preço equivalente (quanto a outra embalagem custaria com o preço unitário da vencedora).

## Verification Plan

### Automated Tests
- Compilação e execução de testes básicos/instrumentados se aplicável.
- Verificação de build com Gradle (`app:assembleDebug`).

### Manual Verification
- Testar inserção com vírgula e ponto (`10,50` e `10.50`).
- Testar unidades compatíveis e incompatíveis (ex: comparar kg com Litro).
- Testar empate e cálculo de preço equivalente.
- Verificar formatação e exibição de casas decimais em custos próximos.
