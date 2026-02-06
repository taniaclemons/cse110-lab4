package edu.ucsd.spendingtracker.view.charts;

import edu.ucsd.spendingtracker.model.Category;
import javafx.scene.Node;
import java.util.Map;
import javafx.scene.chart.PieChart;

public class PieChartProvider implements IChartProvider {
    @Override
    public Node createChart(Map<Category, Double> data) {
        PieChart pieChart = new PieChart();
        data.forEach((cat, sum) -> {
            PieChart.Data slice = new PieChart.Data(cat.name(), sum);
            pieChart.getData().add(slice);
        });
        for(PieChart.Data slice : pieChart.getData()) {
            String color = Category.valueOf(slice.getName()).color;
            Node s = slice.getNode();
            if (s != null) {
                s.setStyle("-fx-pie-color: " + color + ";");
            }
        }
        pieChart.setLegendVisible(false);
        return pieChart; 
    }

    @Override
    public String getDisplayName() {
        return "Pie Chart";
    }
    
}