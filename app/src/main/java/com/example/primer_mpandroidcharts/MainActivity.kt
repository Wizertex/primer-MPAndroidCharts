package com.example.primer_mpandroidcharts

import android.graphics.Color
import android.graphics.Paint
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.primer_mpandroidcharts.databinding.ActivityMainBinding
import com.github.mikephil.charting.charts.BarChart
import com.github.mikephil.charting.charts.CandleStickChart
import com.github.mikephil.charting.charts.Chart
import com.github.mikephil.charting.charts.LineChart
import com.github.mikephil.charting.charts.PieChart
import com.github.mikephil.charting.data.BarData
import com.github.mikephil.charting.data.BarDataSet
import com.github.mikephil.charting.data.BarEntry
import com.github.mikephil.charting.data.CandleData
import com.github.mikephil.charting.data.CandleDataSet
import com.github.mikephil.charting.data.CandleEntry
import com.github.mikephil.charting.data.Entry
import com.github.mikephil.charting.data.LineData
import com.github.mikephil.charting.data.LineDataSet
import com.github.mikephil.charting.data.PieData
import com.github.mikephil.charting.data.PieDataSet
import com.github.mikephil.charting.data.PieEntry

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        ViewCompat.setOnApplyWindowInsetsListener(binding.main) { v, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        binding.btnFinance.setOnClickListener { prikaziFinance() }
        binding.btnVolitve.setOnClickListener { prikaziVolitve() }
        binding.btnValuta.setOnClickListener { prikaziValuto() }
        binding.btnTemperatura.setOnClickListener { prikaziTemperaturo() }
        binding.btnBorza.setOnClickListener { prikaziBorzo() }

        prikaziFinance()
    }

    private fun prikaziFinance() {
        binding.tvTitle.text = "1. Finance: Prihodki in odhodki"
        val chart = BarChart(this)

        val prihodki = listOf(BarEntry(0f, 1500f), BarEntry(1f, 1650f), BarEntry(2f, 1600f))
        val odhodki = listOf(BarEntry(0f, 1100f), BarEntry(1f, 1300f), BarEntry(2f, 950f))

        val setPrihodki = BarDataSet(prihodki, "Prihodki (€)").apply { color = Color.GREEN }
        val setOdhodki = BarDataSet(odhodki, "Odhodki (€)").apply { color = Color.RED }

        val data = BarData(setPrihodki, setOdhodki).apply { barWidth = 0.35f }
        chart.data = data
        chart.groupBars(0f, 0.2f, 0.05f)
        chart.description.isEnabled = false
        chart.animateY(800)

        zamenjajGraf(chart)
    }

    private fun prikaziVolitve() {
        binding.tvTitle.text = "2. Volitve: Glasovi ZA in PROTI (%)"
        val chart = PieChart(this)

        val entries = listOf(
            PieEntry(62f, "ZA"),
            PieEntry(38f, "PROTI")
        )

        val dataSet = PieDataSet(entries, "Rezultati").apply {
            colors = listOf(Color.parseColor("#4CAF50"), Color.parseColor("#F44336"))
            valueTextSize = 16f
            valueTextColor = Color.WHITE
        }

        chart.data = PieData(dataSet)
        chart.centerText = "Referendum 2026"
        chart.description.isEnabled = false
        chart.animateXY(800, 800)

        zamenjajGraf(chart)
    }

    private fun prikaziValuto() {
        binding.tvTitle.text = "3. Valuta: tečaj EUR / USD skozi dni"
        val chart = LineChart(this)

        val entries = listOf(
            Entry(1f, 1.08f),
            Entry(2f, 1.09f),
            Entry(3f, 1.07f),
            Entry(4f, 1.11f),
            Entry(5f, 1.12f)
        )

        val dataSet = LineDataSet(entries, "Tečaj EUR/USD").apply {
            color = Color.BLUE
            lineWidth = 3f
            circleColors = listOf(Color.BLUE)
        }

        chart.data = LineData(dataSet)
        chart.description.isEnabled = false
        chart.animateX(800)

        zamenjajGraf(chart)
    }

    private fun prikaziTemperaturo() {
        binding.tvTitle.text = "4. Temperatura: stanovanje in zunanjost"
        val chart = LineChart(this)

        val znotraj = listOf(Entry(0f, 21f), Entry(6f, 20f), Entry(12f, 22.5f), Entry(18f, 23f))
        val zunaj = listOf(Entry(0f, 5f), Entry(6f, 3f), Entry(12f, 14f), Entry(18f, 11f))

        val setZnotraj = LineDataSet(znotraj, "Stanovanje (°C)").apply {
            color = Color.parseColor("#FF9800")
            lineWidth = 3f
        }
        val setZunaj = LineDataSet(zunaj, "Zunaj (°C)").apply {
            color = Color.CYAN
            lineWidth = 3f
        }

        chart.data = LineData(setZnotraj, setZunaj)
        chart.description.isEnabled = false
        chart.animateX(800)

        zamenjajGraf(chart)
    }

    private fun prikaziBorzo() {
        binding.tvTitle.text = "5. Borza: Gibanje cene neke delnice"
        val chart = CandleStickChart(this)

        val entries = listOf(
            CandleEntry(0f, 115f, 98f, 100f, 110f),
            CandleEntry(1f, 125f, 108f, 110f, 120f),
            CandleEntry(2f, 122f, 102f, 120f, 105f),
            CandleEntry(3f, 114f, 95f, 105f, 112f)
        )

        val dataSet = CandleDataSet(entries, "Cena delnice (€)").apply {
            shadowColor = Color.DKGRAY
            shadowWidth = 1.5f
            decreasingColor = Color.RED
            decreasingPaintStyle = Paint.Style.FILL
            increasingColor = Color.GREEN
            increasingPaintStyle = Paint.Style.FILL
            neutralColor = Color.BLUE
        }

        chart.data = CandleData(dataSet)
        chart.description.isEnabled = false
        chart.animateY(800)

        zamenjajGraf(chart)
    }

    private fun zamenjajGraf(novGraf: Chart<*>) {
        binding.chartContainer.removeAllViews()
        binding.chartContainer.addView(novGraf)
    }
}
