package eu.jpereira.trainings.designpatterns.creational.abstractfactory.xml;

import eu.jpereira.trainings.designpatterns.creational.abstractfactory.*;

public class XMLReportElementsFactory implements ReportElementsFactory {
    
    @Override
    public ReportBody createBody() {
        return new XMLReportBody();
    }
    
    @Override
    public ReportHeader createHeader() {
        return new XMLReportHeader();
    }
    
    @Override
    public ReportFooter createFooter() {
        return new XMLReportFooter();
    }
}