package Facade.first;

public class DoorFacade {
    DoorBlocker doorBlocker= new DoorBlocker();
    DoorCloser doorCloser = new DoorCloser();
    DoorOpener doorOpener = new DoorOpener();
    public void openDoor() {
        doorOpener.openDoor();
    }
    public void closeDoor() {
        doorCloser.closeDoor();
    }
    public void blockDoor() {
        doorBlocker.blockDoor();
    }
    public void goOut() {
        doorCloser.closeDoor();
        doorBlocker.blockDoor();
    }
}
