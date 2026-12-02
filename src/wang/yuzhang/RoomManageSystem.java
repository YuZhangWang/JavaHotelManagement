package wang.yuzhang;

import java.util.Scanner;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/12 17:02
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class RoomManageSystem
{
    // 被系统管理的酒店
    private Hotel ManagedHotel;

    private boolean Running;

    public RoomManageSystem(Hotel HotelInstance)
    {
        this.ManagedHotel = HotelInstance;
    }

    public boolean isRunning()
    {
        return Running;
    }

    public void start()
    {
        Scanner Sc = new Scanner(System.in);
        System.out.println("系统正在启动中...");
        Running = true;
        System.out.println("系统启动成功");

        while (this.isRunning())
        {
            this.ShowMenu();
            System.out.println("请选择对应的菜单:");
            int MenuNo = Sc.nextInt();
            this.DoMenu(MenuNo);
        }

        System.out.println("系统正在关闭...");
        System.out.println("系统已关闭, 欢迎再次使用本系统");
    }

    public void close()
    {
        Running = false;
    }

    public void ShowMenu()
    {
        // 显示菜单
        System.out.println("===========菜单============");
        System.out.println("1.入住");
        System.out.println("2.退房");
        System.out.println("3.房间状态");
        System.out.println("4.退出系统");
    }

    public void DoMenu(int MenuNo)
    {
        // 根据用户选择的菜单执行对应的操作
        Room[][] Rooms = ManagedHotel.getRooms();
        if (MenuNo == 1)
        {
            Scanner Sc = new Scanner(System.in);
            System.out.println("请输入楼层");
            int Row = Sc.nextInt();
            System.out.println("请输入房间号");
            int Column = Sc.nextInt();
            Room Room1 = new Room(Row, Column);
            if (!Room1.isEmpty())
                System.out.println("房间有人");
            else
            {
                System.out.println("输入名字");
                String Name = Sc.next();
                Room1.In(Name);
                System.out.println("入住成功");
                Rooms[Row][Column] = Room1;
            }
        }
        if (MenuNo == 2)
        {
            Scanner Sc = new Scanner(System.in);
            System.out.println("请输入楼层");
            int Row = Sc.nextInt();
            System.out.println("请输入房间号");
            int Column = Sc.nextInt();
            Room RoomValue = new Room(Row, Column);
            if (RoomValue.isEmpty())
                System.out.println("房间已经空");
            else
            {
                RoomValue.Out();
                Rooms[Row][Column] = RoomValue;
            }
        }
        if (MenuNo == 3)
        {
            for (int Index = 0; Index < ManagedHotel.getRooms().length; Index++)
            {
                for (int InnerIndex = 0; InnerIndex < ManagedHotel.getRooms()[Index].length; InnerIndex++)
                {

                    String Status = Rooms[Index][InnerIndex].Status();
                    System.out.println(Status);
                }
            }
        }
        if (MenuNo == 4)
        {
            close();
        }
        else
            System.out.println("暂无此功能!");
    }
}
