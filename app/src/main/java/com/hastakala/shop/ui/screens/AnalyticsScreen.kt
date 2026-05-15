package com.hastakala.shop.ui.screens

import android.view.ViewGroup
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.viewinterop.AndroidView
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.*
import com.github.mikephil.charting.utils.ColorTemplate
import com.hastakala.shop.viewmodel.HastaKalaViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AnalyticsScreen(viewModel: HastaKalaViewModel) {
    val salesByColor by viewModel.salesByColor.collectAsState()
    val bestSellingProducts by viewModel.bestSellingProducts.collectAsState()

    Scaffold(
        topBar = { TopAppBar(title = { Text("Shop Analytics") }) }
    ) { padding ->
        LazyColumn(
            modifier = Modifier.padding(padding).fillMaxSize().padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(24.dp)
        ) {
            item {
                Text(text = "Sales by Color", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                if (salesByColor.isEmpty()) {
                    Text("No data to display")
                } else {
                    PieChartComposable(salesByColor)
                }
            }

            item {
                Text(text = "Top Selling Products", style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
                Spacer(modifier = Modifier.height(8.dp))
                if (bestSellingProducts.isEmpty()) {
                    Text("No data to display")
                } else {
                    BarChartComposable(bestSellingProducts)
                }
            }
        }
    }
}

@Composable
fun PieChartComposable(data: Map<String, Float>) {
    val entries = data.map { PieEntry(it.value, it.key) }
    val dataSet = PieDataSet(entries, "Colors").apply {
        colors = ColorTemplate.MATERIAL_COLORS.toList()
        valueTextSize = 12f
    }
    val pieData = PieData(dataSet)

    AndroidView(
        factory = { context ->
            PieChart(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    700
                )
                description.isEnabled = false
                legend.isEnabled = true
                setEntryLabelColor(android.graphics.Color.BLACK)
            }
        },
        update = { chart ->
            chart.data = pieData
            chart.invalidate()
        },
        modifier = Modifier.fillMaxWidth().height(300.dp)
    )
}

@Composable
fun BarChartComposable(data: List<Pair<String, Int>>) {
    val entries = data.mapIndexed { index, pair -> BarEntry(index.toFloat(), pair.second.toFloat()) }
    val dataSet = BarDataSet(entries, "Quantity Sold").apply {
        color = ColorTemplate.MATERIAL_COLORS[0]
        valueTextSize = 12f
    }
    val barData = BarData(dataSet)

    AndroidView(
        factory = { context ->
            BarChart(context).apply {
                layoutParams = ViewGroup.LayoutParams(
                    ViewGroup.LayoutParams.MATCH_PARENT,
                    700
                )
                description.isEnabled = false
                xAxis.valueFormatter = object : com.github.mikephil.charting.formatter.ValueFormatter() {
                    override fun getFormattedValue(value: Float): String {
                        return data.getOrNull(value.toInt())?.first ?: ""
                    }
                }
                xAxis.position = com.github.mikephil.charting.components.XAxis.XAxisPosition.BOTTOM
                xAxis.setDrawGridLines(false)
                axisLeft.setDrawGridLines(false)
                axisRight.isEnabled = false
            }
        },
        update = { chart ->
            chart.data = barData
            chart.invalidate()
        },
        modifier = Modifier.fillMaxWidth().height(300.dp)
    )
}
