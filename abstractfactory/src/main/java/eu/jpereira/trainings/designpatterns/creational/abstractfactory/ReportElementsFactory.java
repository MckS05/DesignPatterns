package eu.jpereira.trainings.designpatterns.creational.abstractfactory;

/**
 * Abstract Factory for creating report elements
 */
public interface ReportElementsFactory {
    ReportBody createBody();
    ReportHeader createHeader();
    ReportFooter createFooter();
}