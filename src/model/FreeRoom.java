package model;

public class FreeRoom extends Room {
    public FreeRoom(String roomNumber, RoomType roomType){
      //super is used for calling parent constructor
        super(roomNumber, 0.0, roomType);
    }
    @Override
    public  String toString(){
        return "Free Room: " + getRoomNumber() +
                "\nRoom Type" + getRoomType() +
                "\nPrice: Free";
    }
}
