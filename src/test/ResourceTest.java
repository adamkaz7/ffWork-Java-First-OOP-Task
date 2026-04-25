package test;

import ffWork.domain.resource.Desk;
import ffWork.domain.resource.Device;
import ffWork.domain.resource.Room;

import java.util.Set;

class ResourceTest {
    public static void main(String[] args) {
        Room room = new Room(
                "Conference room",
                null,
                10,
                Set.of("TV", "Whiteboard")
                );


        Desk desk1 = new Desk(
                "Desk 1",
                null,
                Desk.DeskType.HOT
        );

        Desk desk2 = new Desk(
                "Desk 2",
                null,
                Desk.DeskType.FIXED
        );

        Device projector = new Device(
                "Projector",
                null,
                2
        );

        System.out.println(room.describe());
        System.out.println(room.hourlyRate());

        System.out.println(desk1.describe());
        System.out.println(desk1.hourlyRate());

        System.out.println(desk2.describe());
        System.out.println(desk2.hourlyRate());

        System.out.println(projector.describe());
        System.out.println(projector.hourlyRate());
    }
}
