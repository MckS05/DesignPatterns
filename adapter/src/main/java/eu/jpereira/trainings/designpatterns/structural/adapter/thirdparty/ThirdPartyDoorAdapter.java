package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.*;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.*;

public class ThirdPartyDoorAdapter extends ThirdPartyDoor implements Door {
    
    @Override
    public void open(String code) throws IncorrectDoorCodeException {
        try {
            this.unlock(code);
            this.setState(DoorState.OPEN);
        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException();
        } catch (CannotChangeStateOfLockedDoor e) {
            throw new IncorrectDoorCodeException();
        }
    }
    
    @Override
    public void close() {
        try {
            // Najpierw zamykamy drzwi, potem blokujemy
            this.setState(DoorState.CLOSED);
            this.lock();
        } catch (CannotChangeStateOfLockedDoor e) {
            
        }
    }
    
    @Override
    public boolean isOpen() {
        return this.getState() == DoorState.OPEN;
    }
    
    @Override
    public void changeCode(String oldCode, String newCode, String newCodeConfirmation) 
            throws IncorrectDoorCodeException, CodeMismatchException {
        
        if (!newCode.equals(newCodeConfirmation)) {
            throw new CodeMismatchException();
        }
        
        try {
            this.unlock(oldCode);
        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException();
        }
        
        try {
            this.setNewLockCode(newCode);
        } catch (eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeCodeForUnlockedDoor e) {
            throw new IncorrectDoorCodeException();
        }
    }
    
    @Override
    public boolean testCode(String code) {
        try {
            this.unlock(code);
            this.lock();
            return true;
        } catch (CannotUnlockDoorException e) {
            return false;
        }
    }
}