package ru.mejjyor;

import org.jfree.chart.ChartFactory;
import org.jfree.chart.ChartUtils;
import org.jfree.chart.JFreeChart;
import org.jfree.chart.plot.PlotOrientation;
import org.jfree.chart.plot.CategoryPlot;
import org.jfree.chart.renderer.category.BarRenderer;
import org.jfree.chart.renderer.category.StandardBarPainter;
import org.jfree.data.category.DefaultCategoryDataset;

import java.awt.Color;
import java.awt.Font;
import java.io.File;
import java.io.IOException;
import java.util.Map;

import org.jfree.chart.labels.StandardCategoryItemLabelGenerator;
import org.jfree.chart.labels.ItemLabelPosition;
import org.jfree.chart.labels.ItemLabelAnchor;
import org.jfree.chart.ui.TextAnchor;
import java.text.DecimalFormat;

public class GameChart {

    public static void createChart(Map<String, Double> sales)
            throws IOException {

        DefaultCategoryDataset dataset = new DefaultCategoryDataset();

        for (Map.Entry<String, Double> entry : sales.entrySet()) {
            dataset.addValue(entry.getValue(), "средние продажи", entry.getKey());
        }

        JFreeChart chart = ChartFactory.createBarChart("средние глобальные продажи видеоигр по платформам", "платформа", "средние продажи (млн копий)",
                dataset, PlotOrientation.HORIZONTAL, false, true, false);

        chart.setBackgroundPaint(Color.WHITE);
        chart.getTitle().setFont(new Font("SansSerif", Font.BOLD, 24));

        CategoryPlot plot = chart.getCategoryPlot();

        plot.setBackgroundPaint(Color.WHITE);
        plot.setRangeGridlinePaint(new Color(220, 220, 220));
        plot.setOutlineVisible(false);

        plot.getDomainAxis().setTickLabelFont(new Font("SansSerif", Font.PLAIN, 16));
        plot.getDomainAxis().setLabelFont(new Font("SansSerif", Font.BOLD, 18));
        plot.getRangeAxis().setLabelFont(new Font("SansSerif", Font.BOLD, 18));

        BarRenderer renderer = (BarRenderer) plot.getRenderer();

        renderer.setSeriesPaint(0, new Color(92, 107, 192));
        renderer.setBarPainter(new StandardBarPainter());
        renderer.setShadowVisible(false);
        renderer.setDrawBarOutline(false);
        
        renderer.setDefaultItemLabelGenerator(
        new StandardCategoryItemLabelGenerator("{2}", new DecimalFormat("0.0000")));

        renderer.setDefaultItemLabelsVisible(true);
        renderer.setDefaultItemLabelFont(new Font("SansSerif", Font.PLAIN, 14));
        renderer.setDefaultPositiveItemLabelPosition(new ItemLabelPosition(ItemLabelAnchor.OUTSIDE3,TextAnchor.CENTER_LEFT));

        plot.getRangeAxis().setUpperMargin(0.15);
        File directory = new File("screenshots");

        if (!directory.exists()) {
            directory.mkdirs();
        }

        ChartUtils.saveChartAsPNG(
                new File(directory, "sales_by_platform.png"), chart, 1400, 1200);
    }
}