package eu.jpereira.trainings.designpatterns.creational.abstractfactory.json;

import eu.jpereira.trainings.designpatterns.creational.abstractfactory.*;

public class JSONReportElementsFactory implements ReportElementsFactory {
    @Override
    public ReportBody createBody() {
        return new JSONReportBody();
    }
    
    @Override
    public ReportHeader createHeader() {
        return new JSONReportHeader();
    }
    
    @Override
    public ReportFooter createFooter() {
        return new JSONReportFooter();
    }
}