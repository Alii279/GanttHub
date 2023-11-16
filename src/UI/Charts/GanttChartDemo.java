package UI.Charts;

import java.time.LocalDate;
import java.time.ZoneOffset;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.WindowConstants;

import Reports.GanttChartDatasetFactory;
import container.TaskContainer;
import org.jfree.chart.ChartFactory;
import org.jfree.chart.swing.ChartPanel;
import org.jfree.chart.JFreeChart;
import org.jfree.data.category.IntervalCategoryDataset;
import org.jfree.data.gantt.Task;
import org.jfree.data.gantt.TaskSeries;
import org.jfree.data.gantt.TaskSeriesCollection;

public class GanttChartDemo  extends JFrame {

    private static final long serialVersionUID = 1L;

    public GanttChartDemo(String title) {
        super(title);

        // Create dataset
        IntervalCategoryDataset dataset = createSampleProject();

        // Create chart
        JFreeChart chart = ChartFactory.createGanttChart(
                "Gantt Chart Example", // Chart title
                "Software Development Phases", // X-Axis Label
                "Timeline", // Y-Axis Label
                dataset);

        ChartPanel panel = new ChartPanel(chart);
        setContentPane(panel);
    }

    private IntervalCategoryDataset loadProjectData()
    {
        ArrayList<Interface.Task> sortedByDate = TaskContainer.getInstance().getTasks();

        //sort tasks to display by increasing date
        Collections.sort(sortedByDate, new Comparator<Interface.Task>() {
            @Override
            public int compare(Interface.Task o1, Interface.Task o2) {
                return o1.getStartDate().compareTo(o2.getStartDate());
            }
        });

        TaskSeries estimateSeries = GanttChartDatasetFactory.CreateSeries("Project Timeline", sortedByDate);
        IntervalCategoryDataset data = GanttChartDatasetFactory.CreateDataSet(estimateSeries);

        return data;
    }

    private IntervalCategoryDataset createSampleProject()
    {
        //Create tasks

        entities.Task task = new entities.Task();
        task.setTitle("Requirement");
        task.setStartDate(Date.from(LocalDate.of(2017,7,3).atStartOfDay().toInstant(ZoneOffset.UTC)));
        task.setEndDate(Date.from(LocalDate.of(2017,7,7).atStartOfDay().toInstant(ZoneOffset.UTC)));
        TaskContainer.getInstance().addTask(task);

        task = new entities.Task();
        task.setTitle("Design");
        task.setStartDate(Date.from(LocalDate.of(2017,7,10).atStartOfDay().toInstant(ZoneOffset.UTC)));
        task.setEndDate(Date.from(LocalDate.of(2017,7,14).atStartOfDay().toInstant(ZoneOffset.UTC)));
        TaskContainer.getInstance().addTask(task);

        task = new entities.Task();
        task.setTitle("Coding");
        task.setStartDate(Date.from(LocalDate.of(2017,7,17).atStartOfDay().toInstant(ZoneOffset.UTC)));
        task.setEndDate(Date.from(LocalDate.of(2017,7,21).atStartOfDay().toInstant(ZoneOffset.UTC)));
        TaskContainer.getInstance().addTask(task);

        task = new entities.Task();
        task.setTitle("Testing");
        task.setStartDate(Date.from(LocalDate.of(2017,7,24).atStartOfDay().toInstant(ZoneOffset.UTC)));
        task.setEndDate(Date.from(LocalDate.of(2017,7,28).atStartOfDay().toInstant(ZoneOffset.UTC)));
        TaskContainer.getInstance().addTask(task);

        task = new entities.Task();
        task.setTitle("Deployment");
        task.setStartDate(Date.from(LocalDate.of(2017,7,31).atStartOfDay().toInstant(ZoneOffset.UTC)));
        task.setEndDate(Date.from(LocalDate.of(2017,8,4).atStartOfDay().toInstant(ZoneOffset.UTC)));
        TaskContainer.getInstance().addTask(task);


        //Create Chart
        ArrayList<Interface.Task> sortedByDate = TaskContainer.getInstance().getTasks();
        Collections.sort(sortedByDate, new Comparator<Interface.Task>() {
            @Override
            public int compare(Interface.Task o1, Interface.Task o2) {
                return o1.getStartDate().compareTo(o2.getStartDate());
            }
        });

        TaskSeries estimateSeries = GanttChartDatasetFactory.CreateSeries("Esimated Date", sortedByDate);
        IntervalCategoryDataset data = GanttChartDatasetFactory.CreateDataSet(estimateSeries);

        return data;
    }
    private IntervalCategoryDataset getCategoryDataset() {

        TaskSeries series1 = new TaskSeries("Estimated Date");
        series1.add(new Task("Requirement",
                Date.from(LocalDate.of(2017,7,3).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 7,7).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series1.add(new Task("Design",Date.from(LocalDate.of(2017, 7,10).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 7, 14).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series1.add(new Task("Coding",Date.from(LocalDate.of(2017, 7,17).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 7, 21).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series1.add(new Task("Testing", Date.from(LocalDate.of(2017, 7,24).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 7, 28).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series1.add(new Task("Deployment", Date.from(LocalDate.of(2017, 07,31).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 8, 4).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));


        TaskSeries series2 = new TaskSeries("Actual Date");
        series2.add(new Task("Requirement",Date.from(LocalDate.of(2017, 7,3).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 7, 05).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series2.add(new Task("Design",
                Date.from(LocalDate.of(2017, 7, 6).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 7, 17).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series2.add(new Task("Coding",
                Date.from(LocalDate.of(2017, 7, 18).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 7, 27).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series2.add(new Task("Testing",
                Date.from(LocalDate.of(2017, 7, 28).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 8, 1).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        series2.add(new Task("Deployment",
                Date.from(LocalDate.of(2017, 8, 2).atStartOfDay().toInstant(ZoneOffset.UTC)),
                Date.from(LocalDate.of(2017, 8, 4).atStartOfDay().toInstant(ZoneOffset.UTC))
        ));

        TaskSeriesCollection dataset = new TaskSeriesCollection();
        dataset.add(series1);
        dataset.add(series2);
        return dataset;
    }

    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            GanttChartDemo example = new GanttChartDemo("Gantt Chart Example");
            example.setSize(800, 400);
            example.setLocationRelativeTo(null);
            example.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
            example.setVisible(true);
        });
    }
}
