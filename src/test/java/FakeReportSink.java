import org.example.reports.ReportSink;

import java.util.ArrayList;
import java.util.List;

public class FakeReportSink implements ReportSink {

    private List<String> reportLines = new ArrayList<>();

    @Override
    public void report(String report) {
        this.reportLines = report.lines().toList();
    }

    public List<String> getReportLines() {
        return this.reportLines;
    }

}
