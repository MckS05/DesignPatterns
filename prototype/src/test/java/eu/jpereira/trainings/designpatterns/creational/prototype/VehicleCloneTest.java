package eu.jpereira.trainings.designpatterns.creational.prototype;

import static org.junit.Assert.*;
import org.junit.Test;

import eu.jpereira.trainings.designpatterns.creational.prototype.model.Shell;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.Tire;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.Vehicle;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.VehiclePartEnumeration;
import eu.jpereira.trainings.designpatterns.creational.prototype.model.Window;

import java.util.ArrayList;
import java.util.List;
import java.util.Properties;

/**
 * Test for Vehicle clone functionality
 */
public class VehicleCloneTest {

    @Test
    public void testVehicleClone() throws Exception {
        // Utworz oryginalny pojazd z kilkoma czesciami
        Vehicle original = new Vehicle();
        List<VehiclePart> parts = new ArrayList<VehiclePart>();
        
        
        Properties tireProps = new Properties();
        tireProps.put("size", "16");
        parts.add(new Tire(tireProps));
        
        Properties shellProps = new Properties();
        shellProps.put("color", "red");
        parts.add(new Shell(shellProps));
        
        Properties windowProps = new Properties();
        windowProps.put("width", "50");
        parts.add(new Window(windowProps));
        
        original.setParts(parts);

        // Klonuj pojazd
        Vehicle cloned = (Vehicle) original.clone();
        
        // Sprawdz czy klon jest inny niz oryginal
        assertNotSame(original, cloned);
        
        // Sprawdz czy lista czesci jest inna
        assertNotSame(original.getParts(VehiclePartEnumeration.TIRE), 
                     cloned.getParts(VehiclePartEnumeration.TIRE));
        
        // Sprawdz czy dane sa takie same
        assertEquals(original.countParts(), cloned.countParts());
        
        // Sprawdz czy pojedyncze czesci sa takze sklonowane (nie te same referencje)
        List<VehiclePart> originalTires = original.getParts(VehiclePartEnumeration.TIRE);
        List<VehiclePart> clonedTires = cloned.getParts(VehiclePartEnumeration.TIRE);
        
        if (!originalTires.isEmpty() && !clonedTires.isEmpty()) {
            assertNotSame(originalTires.get(0), clonedTires.get(0));
        }
    }
}