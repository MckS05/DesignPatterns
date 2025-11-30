package eu.jpereira.trainings.designpatterns.creational.factorymethod.factories;

import eu.jpereira.trainings.designpatterns.creational.factorymethod.HTMLReport;
import eu.jpereira.trainings.designpatterns.creational.factorymethod.Report;

public class HTMLReportFactory implements ReportFactory {
    @Override
    public Report createReport() {
        return new HTMLReport();
    }
}