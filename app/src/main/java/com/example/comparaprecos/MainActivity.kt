package com.example.comparaprecos

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.comparaprecos.ui.theme.ComparaPrecosTheme
import java.text.NumberFormat
import java.util.Locale
import kotlin.math.abs

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComparaPrecosTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background,
                ) {
                    PriceComparatorScreen()
                }
            }
        }
    }
}

enum class MeasureCategory {
    UNIDADE,
    PESO,
    LITROS,
}

enum class UnitOption(val label: String, val category: MeasureCategory, val baseUnitName: String) {
    UN("un.", MeasureCategory.UNIDADE, "unidade"),
    KG("kg", MeasureCategory.PESO, "kg"),
    G("g", MeasureCategory.PESO, "kg"),
    L("L", MeasureCategory.LITROS, "litro"),
    ML("mL", MeasureCategory.LITROS, "litro"),
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PriceComparatorScreen() {
    var priceAStr by remember { mutableStateOf("") }
    var qtyAStr by remember { mutableStateOf("") }
    var selectedUnitA by remember { mutableStateOf(UnitOption.KG) }

    var priceBStr by remember { mutableStateOf("") }
    var qtyBStr by remember { mutableStateOf("") }
    var selectedUnitB by remember { mutableStateOf(UnitOption.KG) }

    var expandedA by remember { mutableStateOf(false) }
    var expandedB by remember { mutableStateOf(false) }

    val evaluation = remember(priceAStr, qtyAStr, selectedUnitA, priceBStr, qtyBStr, selectedUnitB) {
        evaluateComparison(priceAStr, qtyAStr, selectedUnitA, priceBStr, qtyBStr, selectedUnitB)
    }

    Scaffold(
        topBar = {
            TopAppBar(
                title = { Text("Comparador de Preços") },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primaryContainer,
                    titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer,
                ),
            )
        },
    ) { innerPadding ->
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .verticalScroll(rememberScrollState())
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            ProductInputCard(
                title = "Produto A",
                priceStr = priceAStr,
                onPriceChange = { priceAStr = it },
                qtyStr = qtyAStr,
                onQtyChange = { qtyAStr = it },
                selectedUnit = selectedUnitA,
                onUnitSelected = { selectedUnitA = it },
                expanded = expandedA,
                onExpandedChange = { expandedA = it },
            )

            ProductInputCard(
                title = "Produto B",
                priceStr = priceBStr,
                onPriceChange = { priceBStr = it },
                qtyStr = qtyBStr,
                onQtyChange = { qtyBStr = it },
                selectedUnit = selectedUnitB,
                onUnitSelected = { selectedUnitB = it },
                expanded = expandedB,
                onExpandedChange = { expandedB = it },
            )

            Spacer(modifier = Modifier.height(8.dp))
            ResultSection(evaluation = evaluation)
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ProductInputCard(
    title: String,
    priceStr: String,
    onPriceChange: (String) -> Unit,
    qtyStr: String,
    onQtyChange: (String) -> Unit,
    selectedUnit: UnitOption,
    onUnitSelected: (UnitOption) -> Unit,
    expanded: Boolean,
    onExpandedChange: (Boolean) -> Unit,
) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp),
        ) {
            Text(
                text = title,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold,
                color = MaterialTheme.colorScheme.primary,
            )

            OutlinedTextField(
                value = priceStr,
                onValueChange = onPriceChange,
                label = { Text("Preço (R$)") },
                placeholder = { Text("Ex: 10,99 ou 10.99") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                modifier = Modifier.fillMaxWidth(),
            )

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                OutlinedTextField(
                    value = qtyStr,
                    onValueChange = onQtyChange,
                    label = { Text("Quantidade") },
                    placeholder = { Text(if (selectedUnit == UnitOption.UN) "Ex: 6" else "Ex: 500 ou 1,5") },
                    singleLine = true,
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Decimal),
                    modifier = Modifier.weight(1f),
                )

                ExposedDropdownMenuBox(
                    expanded = expanded,
                    onExpandedChange = onExpandedChange,
                    modifier = Modifier.width(130.dp),
                ) {
                    OutlinedTextField(
                        value = selectedUnit.label,
                        onValueChange = {},
                        readOnly = true,
                        label = { Text("Unidade") },
                        trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                        modifier = Modifier.menuAnchor(ExposedDropdownMenuAnchorType.PrimaryNotEditable, true),
                    )
                    ExposedDropdownMenu(
                        expanded = expanded,
                        onDismissRequest = { onExpandedChange(false) },
                    ) {
                        UnitOption.entries.forEach { option ->
                            DropdownMenuItem(
                                text = { Text(option.label) },
                                onClick = {
                                    onUnitSelected(option)
                                    onExpandedChange(false)
                                },
                            )
                        }
                    }
                }
            }
        }
    }
}

sealed class EvaluationResult {
    data class Guidance(val message: String) : EvaluationResult()
    data class Error(val message: String) : EvaluationResult()
    data class Success(
        val unitCostA: Double,
        val unitCostB: Double,
        val formattedCostA: String,
        val formattedCostB: String,
        val baseUnitLabel: String,
        val winner: Winner,
        val fairPriceOther: Double?,
        val otherProductName: String?,
    ) : EvaluationResult()
}

enum class Winner {
    PRODUCT_A,
    PRODUCT_B,
    TIE,
}

fun parseNumber(input: String): Double? {
    val cleaned = input.trim().replace(',', '.')
    if (cleaned.isEmpty()) return null
    return cleaned.toDoubleOrNull()
}

fun evaluateComparison(
    priceAStr: String,
    qtyAStr: String,
    unitA: UnitOption,
    priceBStr: String,
    qtyBStr: String,
    unitB: UnitOption,
): EvaluationResult {
    val pA = parseNumber(priceAStr)
    val qA = parseNumber(qtyAStr)
    val pB = parseNumber(priceBStr)
    val qB = parseNumber(qtyBStr)

    if (priceAStr.isBlank() || qtyAStr.isBlank() || priceBStr.isBlank() || qtyBStr.isBlank()) {
        return EvaluationResult.Guidance("Preencha todos os campos do Produto A e Produto B para comparar.")
    }

    if (pA == null || qA == null || pB == null || qB == null) {
        return EvaluationResult.Error("Por favor, insira números válidos nos campos de preço e quantidade.")
    }

    if (pA <= 0.0 || qA <= 0.0 || pB <= 0.0 || qB <= 0.0) {
        return EvaluationResult.Error("O preço e a quantidade devem ser maiores que zero.")
    }

    if (unitA == UnitOption.UN && qA % 1.0 != 0.0) {
        return EvaluationResult.Error("A quantidade do Produto A em unidades (un.) deve ser um número inteiro.")
    }
    if (unitB == UnitOption.UN && qB % 1.0 != 0.0) {
        return EvaluationResult.Error("A quantidade do Produto B em unidades (un.) deve ser um número inteiro.")
    }

    if (unitA.category != unitB.category) {
        val catNameA = unitCategoryName(unitA.category)
        val catNameB = unitCategoryName(unitB.category)
        return EvaluationResult.Error("Não é possível comparar $catNameA (Produto A) com $catNameB (Produto B). As medidas devem ser do mesmo tipo.")
    }

    val convertedQtyA = convertToBase(qA, unitA)
    val convertedQtyB = convertToBase(qB, unitB)

    val unitCostA = pA / convertedQtyA
    val unitCostB = pB / convertedQtyB

    val diff = unitCostA - unitCostB
    val tolerance = 1e-9
    val winner = when {
        abs(diff) <= tolerance -> Winner.TIE
        unitCostA < unitCostB -> Winner.PRODUCT_A
        else -> Winner.PRODUCT_B
    }

    val baseUnitLabel = unitA.baseUnitName

    val (formattedCostA, formattedCostB) = formatUnitCosts(unitCostA, unitCostB, baseUnitLabel)

    var fairPriceOther: Double? = null
    var otherName: String? = null

    if (winner == Winner.PRODUCT_A) {
        fairPriceOther = unitCostA * convertedQtyB
        otherName = "Produto B"
    } else if (winner == Winner.PRODUCT_B) {
        fairPriceOther = unitCostB * convertedQtyA
        otherName = "Produto A"
    }

    return EvaluationResult.Success(
        unitCostA = unitCostA,
        unitCostB = unitCostB,
        formattedCostA = formattedCostA,
        formattedCostB = formattedCostB,
        baseUnitLabel = baseUnitLabel,
        winner = winner,
        fairPriceOther = fairPriceOther,
        otherProductName = otherName,
    )
}

fun unitCategoryName(category: MeasureCategory): String {
    return when (category) {
        MeasureCategory.UNIDADE -> "unidades"
        MeasureCategory.PESO -> "peso (kg/g)"
        MeasureCategory.LITROS -> "volume (L/mL)"
    }
}

fun convertToBase(qty: Double, unit: UnitOption): Double {
    return when (unit) {
        UnitOption.G -> qty / 1000.0
        UnitOption.ML -> qty / 1000.0
        else -> qty
    }
}

fun formatBrl(value: Double): String {
    val brLocale = Locale.forLanguageTag("pt-BR")
    val cf = NumberFormat.getCurrencyInstance(brLocale)
    return cf.format(value)
}

fun formatUnitCosts(costA: Double, costB: Double, baseUnit: String): Pair<String, String> {
    val brLocale = Locale.forLanguageTag("pt-BR")
    val formatted2A = String.format(brLocale, "%.2f", costA)
    val formatted2B = String.format(brLocale, "%.2f", costB)

    if (costA != costB && formatted2A == formatted2B) {
        var decimals = 3
        var strA = String.format(brLocale, "%.${decimals}f", costA)
        var strB = String.format(brLocale, "%.${decimals}f", costB)
        while (strA == strB && decimals < 8) {
            decimals++
            strA = String.format(brLocale, "%.${decimals}f", costA)
            strB = String.format(brLocale, "%.${decimals}f", costB)
        }
        return Pair("R$ $strA / $baseUnit", "R$ $strB / $baseUnit")
    }

    val unitRef = when (baseUnit) {
        "kg" -> "kg"
        "litro" -> "L"
        else -> "un."
    }
    return Pair("R$ $formatted2A / $unitRef", "R$ $formatted2B / $unitRef")
}

@Composable
fun ResultSection(evaluation: EvaluationResult) {
    Card(
        modifier = Modifier.fillMaxWidth(),
        colors = CardDefaults.cardColors(
            containerColor = when (evaluation) {
                is EvaluationResult.Success -> MaterialTheme.colorScheme.secondaryContainer
                is EvaluationResult.Error -> MaterialTheme.colorScheme.errorContainer
                is EvaluationResult.Guidance -> MaterialTheme.colorScheme.surfaceVariant
            },
        ),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp),
        ) {
            when (evaluation) {
                is EvaluationResult.Guidance -> {
                    Text(
                        text = "Orientação",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )
                    Text(
                        text = evaluation.message,
                        style = MaterialTheme.typography.bodyMedium,
                    )
                }
                is EvaluationResult.Error -> {
                    Text(
                        text = "Atenção",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                        color = MaterialTheme.colorScheme.error,
                    )
                    Text(
                        text = evaluation.message,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onErrorContainer,
                    )
                }
                is EvaluationResult.Success -> {
                    Text(
                        text = "Resultado da Comparação",
                        style = MaterialTheme.typography.titleMedium,
                        fontWeight = FontWeight.Bold,
                    )

                    Spacer(modifier = Modifier.height(4.dp))

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("Custo unitário Produto A:", fontWeight = FontWeight.SemiBold)
                        Text(evaluation.formattedCostA)
                    }

                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        horizontalArrangement = Arrangement.SpaceBetween,
                    ) {
                        Text("Custo unitário Produto B:", fontWeight = FontWeight.SemiBold)
                        Text(evaluation.formattedCostB)
                    }

                    HorizontalDivider(modifier = Modifier.padding(vertical = 8.dp))

                    when (evaluation.winner) {
                        Winner.PRODUCT_A -> {
                            Text(
                                text = "🏆 Produto A é mais econômico!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                        Winner.PRODUCT_B -> {
                            Text(
                                text = "🏆 Produto B é mais econômico!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                        Winner.TIE -> {
                            val refText = when (evaluation.baseUnitLabel) {
                                "kg" -> "kg"
                                "litro" -> "litro"
                                else -> "unidade"
                            }
                            Text(
                                text = "🤝 Mesmo custo por $refText!",
                                style = MaterialTheme.typography.titleMedium,
                                fontWeight = FontWeight.Bold,
                                color = MaterialTheme.colorScheme.primary,
                            )
                        }
                    }

                    if (evaluation.fairPriceOther != null && evaluation.otherProductName != null) {
                        Spacer(modifier = Modifier.height(4.dp))
                        val otherName = evaluation.otherProductName
                        val winnerName = if (evaluation.winner == Winner.PRODUCT_A) "Produto A" else "Produto B"
                        val formattedFairPrice = formatBrl(evaluation.fairPriceOther)
                        Text(
                            text = "Para o $otherName ter o mesmo custo unitário do $winnerName, ele deveria custar $formattedFairPrice.",
                            style = MaterialTheme.typography.bodyMedium,
                        )
                    }
                }
            }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun PriceComparatorPreview() {
    ComparaPrecosTheme {
        PriceComparatorScreen()
    }
}
