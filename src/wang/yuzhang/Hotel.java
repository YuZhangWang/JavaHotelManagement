package wang.yuzhang;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/12 17:00
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Hotel
{
    // 酒店名称
    private String Name;
    // 多层，每层多少个房间
    private Room[][] Rooms;

    public Hotel()
    {
    }

    public Hotel(String Name, int Row, int Column)
    {
        this.Name = Name;
        Room[][] Rooms = new Room[Row][Column];
        for (int Index = 0; Index < Rooms.length; Index++)
        {
            for (int InnerIndex = 0; InnerIndex < Rooms[Index].length; InnerIndex++)
            {
                Rooms[Index][InnerIndex] = new Room(Index, InnerIndex);
            }
        }
        this.Rooms = Rooms;
    }

    // TODO: 扩展功能

    /**
     * TODO: 增多房间，row与col 不能比原来的小，增加房间的操作不能影响已入住的用户
     *
     * @param row
     * @param col
     */
    public void ExpandRooms(int Row, int Column)
    {
        Room[][] Expendrooms = new Room[Row][Column];
        for (int Index = 0; Index < this.Rooms.length; Index++)
        {
            for (int InnerIndex = 0; InnerIndex < this.Rooms[Index].length; InnerIndex++)
            {
                Expendrooms[Index][InnerIndex] = this.Rooms[Index][InnerIndex];
            }
        }
        for (int Index = this.Rooms.length; Index < Row; Index++)
        {
            for (int InnerIndex = this.Rooms[Index].length; InnerIndex < Column; InnerIndex++)
                Expendrooms[Index][InnerIndex] = new Room(Index, InnerIndex);
        }
        this.Rooms = Expendrooms;
    }

    public String getName()
    {
        return Name;
    }

    public void setName(String Name)
    {
        this.Name = Name;
    }

    public Room[][] getRooms()
    {
        return Rooms;
    }

    public void setRooms(Room[][] Rooms)
    {
        this.Rooms = Rooms;
    }
}
