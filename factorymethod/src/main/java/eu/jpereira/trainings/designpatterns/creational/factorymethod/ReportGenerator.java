package eu.jpereira.trainings.designpatterns.creational.factorymethod;

import eu.jpereira.trainings.designpatterns.creational.factorymethod.factories.*;
import java.util.HashMap;
import java.util.Map;

public class ReportGenerator {
    
    private static final Map<String, ReportFactory> factories = new HashMap<>();
    
    static {
        registerFactory("JSON", new JSONReportFactory());
        registerFactory("XML", new XMLReportFactory());
        registerFactory("HTML", new HTMLReportFactory());
        registerFactory("PDF", new PDFReportFactory());
    }
    
    //extension hook - pozwala na rejestrację nowych fabryk raportów
    public static void registerFactory(String type, ReportFactory factory) {
        factories.put(type, factory);
    }
    
    
    public Report generateReport(ReportData data, String type) {
        ReportFactory factory = factories.get(type);
        if (factory == null) {
            return null;
        }
        
        Report generatedReport = factory.createReport();
        generatedReport.generateReport(data);
        return generatedReport;
    }
}