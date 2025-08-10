package Main;

import dz2.tasks.Interior;
import dz2.tasks.Room;
import dz2.tasks.Small_interior;
import dz2.tasks.Wall;

public class Main {
    public static void main(String[] args) {

        Room room = new Room();
        room.door="norm dver";
        room.door_number=77;
        room.floor = 5;
        room.ceiling = "white";

        Small_interior small_interior = new Small_interior();
        small_interior.pen = "blue";
        small_interior.pencil = "standart";
        small_interior.flash_drive = "basic";
        room.small_interior = small_interior;

        Interior interior = new Interior();
        interior.bed = "Ikea standart";
        interior.sofa="1985 fashion";
        interior.chair="also ikea standart";
        room.interior = interior;

        room.wall = new Wall[4];
        for(int i=0;i<room.wall.length;i++){
            Wall wall = new Wall();
            wall.number=4;
            wall.color="white";
            wall.length=250;

            room.wall[i]=wall;
        }

        room.description();
    }
}