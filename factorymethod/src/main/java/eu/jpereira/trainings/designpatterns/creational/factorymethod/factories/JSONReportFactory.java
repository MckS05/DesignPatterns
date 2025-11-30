package eu.jpereira.trainings.designpatterns.creational.factorymethod.factories;

import eu.jpereira.trainings.designpatterns.creational.factorymethod.JSONReport;
import eu.jpereira.trainings.designpatterns.creational.factorymethod.Report;


public class JSONReportFactory implements ReportFactory {
    @Override
    public Report createReport() {
        return new JSONReport();
    }
}