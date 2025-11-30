package eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty;

import eu.jpereira.trainings.designpatterns.structural.adapter.model.Door;
import eu.jpereira.trainings.designpatterns.structural.adapter.exceptions.*;
import eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.*;

public class ThirdPartyDoorObjectAdapter implements Door {
    
    
    private ThirdPartyDoor thirdPartyDoor;
    
    public ThirdPartyDoorObjectAdapter() {
        this.thirdPartyDoor = new ThirdPartyDoor();
    }
    
    @Override
    public void open(String code) throws IncorrectDoorCodeException {
        try {
            thirdPartyDoor.unlock(code);
            thirdPartyDoor.setState(ThirdPartyDoor.DoorState.OPEN);
        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException();
        } catch (CannotChangeStateOfLockedDoor e) {
            throw new IncorrectDoorCodeException();
        }
    }
    
    @Override
    public void close() {
        try {
            thirdPartyDoor.setState(ThirdPartyDoor.DoorState.CLOSED);
            thirdPartyDoor.lock();
        } catch (CannotChangeStateOfLockedDoor e) {
            // Ignorujemy - drzwi mogą być już zamknięte
        }
    }
    
    @Override
    public boolean isOpen() {
        return thirdPartyDoor.getState() == ThirdPartyDoor.DoorState.OPEN;
    }
    
    @Override
    public void changeCode(String oldCode, String newCode, String newCodeConfirmation) 
            throws IncorrectDoorCodeException, CodeMismatchException {
        
        if (!newCode.equals(newCodeConfirmation)) {
            throw new CodeMismatchException();
        }
        
        try {
            thirdPartyDoor.unlock(oldCode);
        } catch (CannotUnlockDoorException e) {
            throw new IncorrectDoorCodeException();
        }
        
        try {
            thirdPartyDoor.setNewLockCode(newCode);
        } catch (eu.jpereira.trainings.designpatterns.structural.adapter.thirdparty.exceptions.CannotChangeCodeForUnlockedDoor e) {
            throw new IncorrectDoorCodeException();
        }
    }
    
    @Override
    public boolean testCode(String code) {
        try {
            thirdPartyDoor.unlock(code);
            thirdPartyDoor.lock();
            return true;
        } catch (CannotUnlockDoorException e) {
            return false;
        }
    }
}