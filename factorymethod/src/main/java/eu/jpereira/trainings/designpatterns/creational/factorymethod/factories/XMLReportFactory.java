package eu.jpereira.trainings.designpatterns.creational.factorymethod.factories;

import eu.jpereira.trainings.designpatterns.creational.factorymethod.Report;
import eu.jpereira.trainings.designpatterns.creational.factorymethod.XMLReport;

public class XMLReportFactory implements ReportFactory {
    @Override
    public Report createReport() {
        return new XMLReport();
    }
}