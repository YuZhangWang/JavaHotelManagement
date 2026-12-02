package wang.yuzhang;

/***********************************
 * @author: YuZhangWang
 * @date: 2021/9/12 17:01
 * @link: https://www.yuzhang.wang/
 ***********************************/
public class Room
{
    // 层数
    private int Row;
    // 第几个(下标)
    private int Column;
    // 入住的用户名称
    private String Username;

    public Room()
    {
    }

    public Room(int Row, int Column)
    {
        this.Row = Row;
        this.Column = Column;
    }

    public int getRow()
    {
        return Row;
    }

    public void setRow(int Row)
    {
        this.Row = Row;
    }

    public int getCol()
    {
        return Column;
    }

    public void setCol(int Column)
    {
        this.Column = Column;
    }

    public String getUsername()
    {
        return Username;
    }

    public void setUsername(String Username)
    {
        this.Username = Username;
    }

    /**
     * 入住
     *
     * @param username
     */
    public void In(String Username)
    {
        if (isEmpty())
        {
            this.Username = Username;
            System.out.println(Username + "入住成功");
        }
        else
            System.out.println(Username + "");
    }

    /**
     * 退房
     *
     * @return 返回退房的用户名
     */
    public String Out()
    {
        if (this.Username == null)
        {
            System.out.println("房间本来就是空");
            return null;
        }
        else
        {
            String Text = this.Username;
            this.Username = null;
            return Text;
        }
    }

    /**
     * 是否是空房间
     *
     * @return true表示是空房间
     */
    public boolean isEmpty()
    {
        if (this.Username == null)
        {
            System.out.println("房间空");
            return true;
        }
        else
        {
            System.out.println("房间不空");
            return false;
        }
    }

    /**
     * 返回房间的状态
     *
     * @return 由房间编号和用户姓名组成
     */
    public String Status()
    {
        String Status = "Room[" + Row + " " + Column + "]:" + (isEmpty() ? "空" : this.Username);
        return Status;
    }
}
