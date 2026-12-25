package org.example.reports;

public class AreaReportSink implements ReportSink {

    @Override
    public void report(String report) {
        System.out.println(report);
    }
}
