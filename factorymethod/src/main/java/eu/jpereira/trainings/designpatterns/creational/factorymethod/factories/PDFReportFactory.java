package eu.jpereira.trainings.designpatterns.creational.factorymethod.factories;

import eu.jpereira.trainings.designpatterns.creational.factorymethod.PDFReport;
import eu.jpereira.trainings.designpatterns.creational.factorymethod.Report;

public class PDFReportFactory implements ReportFactory {
    @Override
    public Report createReport() {
        return new PDFReport();
    }
}