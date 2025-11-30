/**
 * Copyright 2011 Joao Miguel Pereira
 *
 *  Licensed under the Apache License, Version 2.0 (the "License");
 *  you may not use this file except in compliance with the License.
 *  You may obtain a copy of the License at
 *
 *      http://www.apache.org/licenses/LICENSE-2.0
 *
 *  Unless required by applicable law or agreed to in writing, software
 *  distributed under the License is distributed on an "AS IS" BASIS,
 *  WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 *  See the License for the specific language governing permissions and
 *  limitations under the License.
 */
package eu.jpereira.trainings.designpatterns.creational.builder;

import eu.jpereira.trainings.designpatterns.creational.builder.json.*;
import eu.jpereira.trainings.designpatterns.creational.builder.model.Report;
import eu.jpereira.trainings.designpatterns.creational.builder.model.SaleEntry;
import eu.jpereira.trainings.designpatterns.creational.builder.xml.*;

/**
 * @author jpereira
 * 
 */
public class ReportAssembler {
    private SaleEntry saleEntry;

    public void setSaleEntry(SaleEntry saleEntry) {
        this.saleEntry = saleEntry;
    }

    // zachowana metoda getReport, ale korzysta z builderów
    public Report getReport(String type) {
        ReportBuilder builder = createBuilder(type);
        return builder.buildReport(saleEntry);
    }
    
    // extension hook - pozwala na użycie dowolnego buildera
    public Report getReport(ReportBuilder builder) {
        return builder.buildReport(saleEntry);
    }
    
    // Tworzenie buildera na podstawie typu
    private ReportBuilder createBuilder(String type) {
        switch (type) {
            case "JSON":
                return new JSONReportBuilder();
            case "XML":
                return new XMLReportBuilder();
            case "HTML":
                return new HTMLReportBuilder();
            default:
                throw new IllegalArgumentException("Unknown report type: " + type);
        }
    }
}