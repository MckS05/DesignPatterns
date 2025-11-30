package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;

// Interfejs dla buildera raportów
public interface ReportBuilder {
    Report buildReport(SaleEntry saleEntry);
}