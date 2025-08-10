package dz2.tasks;

public class Room {

    public String door;
    public int door_number;
    public int floor;
    public String ceiling;

    public Wall [] wall;
    public Interior interior;
    public Small_interior small_interior;


    public void description(){

        System.out.println(door+" door");
        System.out.println(door_number+" door_number");
        System.out.println(floor+" floor");
        System.out.println(ceiling+" ceiling");

        System.out.println(small_interior.pen+" pen");
        System.out.println(small_interior.pencil+" pencil");
        System.out.println(small_interior.flash_drive+" flash_drive");

        System.out.println(interior.bed+" bed");
        System.out.println(interior.chair+" chair");
        System.out.println(interior.sofa+" sofa");

        for(Wall wall : wall){
            System.out.println(wall.color+" it's color wall "+wall.number+" it's amount wall"+wall.length+" it's length wall");
        }
    }
}
