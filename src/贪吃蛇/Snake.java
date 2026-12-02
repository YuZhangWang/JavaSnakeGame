/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package 贪吃蛇;

import java.awt.Color;
import java.awt.Graphics;
import java.util.LinkedList;

public class Snake
{
    // private  int[][] snakeMap = new int[45][30];      45行30列
    // 将蛇身的坐标加入一个队列，从蛇尾巴开始加
    public LinkedList<Location> SnakeSegments = new LinkedList<>();
    // 方向数组，用来确定蛇尾巴的方向  ,每次Frame监听到有效的方向按键，则记录位置并记录方向
    public LinkedList<Location> OritentionValue = new LinkedList<>();
    private boolean HasCrawl = true;
    private OritentionEum Oe = OritentionEum.RIGHT; // 方向默认开始向右
    private Location SnakeHead = SnakeSegments.getLast();
    private boolean IsEat = false; // 是否吃到

    // 初始化数组，
    {
        SnakeSegments.add(new Location(2, 3)); // First remove
        SnakeSegments.add(new Location(2, 4));
        SnakeSegments.add(new Location(2, 5));
        SnakeSegments.add(new Location(2, 6));
        SnakeSegments.add(new Location(2, 7)); // Last 蛇头
    }

    public static void main(String[] args)
    {
        Snake Sk = new Snake();
        for (Location Index : Sk.SnakeSegments)
        {
            System.out.println(Index.getX() + " " + Index.getY());
        }
        System.out.println(Sk.SnakeSegments.getLast().getY());
    }

    // 获取蛇身,将蛇尾是否增长计入里面
    public LinkedList<Location> getSnake()
    {
        this.GrowTail();
        return SnakeSegments;
    }

    // 获取蛇尾位置
    public Location getSnakeTail()
    {
        return SnakeSegments.getFirst();
    }

    // 获取蛇头位置
    public Location getSnakeHead()
    {
        return SnakeSegments.getLast();
    }

    // 设置蛇头
    public void setSnakeHead(Location Loc)
    {
        this.SnakeHead = Loc;
    }

    // 蛇运动, Location的数组行索引其实对应的是画布的Y坐标
    public void SnakeCrawl()
    {
        OritentionEum Oe = this.getHeadOritention();
        Location SnakeHead = this.getSnakeHead();
        switch (Oe)
        {
        case DOWN:
            SnakeSegments.addLast(new Location(SnakeHead.getX() + 1, SnakeHead.getY()));
            break;
        case UP:
            SnakeSegments.addLast(new Location(SnakeHead.getX() - 1, SnakeHead.getY()));
            break;
        case RIGHT:
            SnakeSegments.addLast(new Location(SnakeHead.getX(), SnakeHead.getY() + 1));
            break;
        case LEFT:
            SnakeSegments.addLast(new Location(SnakeHead.getX(), SnakeHead.getY() - 1));
            break;
        }
        SnakeSegments.remove();
        this.HasCrawl = true; // 蛇走完一部才设置为true，这样才允许方向的设置
        if (!OritentionValue.isEmpty())
        {
            Location Tail = this.getSnakeTail();
            Location La = OritentionValue.getFirst(); // 蛇头转向的标记点
            if (Tail.getX() == La.getX() && Tail.getY() == La.getY())
            { // 蛇尾走到拐点
                OritentionValue.remove();
            }
        }
    }

    // 画蛇
    public void DrawSnake(Graphics SeventhValue, int Rate)
    {
        SeventhValue.setColor(Color.YELLOW);
        for (Location Index : SnakeSegments)
        {
            // g.fillRect(i.getX()*rate, i.getY()*rate, rate, rate);
            SeventhValue.fillRect(Index.getY() * Rate + 10, Index.getX() * Rate + 50, Rate, Rate);
        }
        this.SnakeCrawl();
    }

    // 设置方向，方向为右的时候只能设置方向为上下，为上下的时候只能设置方向为左右
    // 设置方向的时候同时将将方向加入方向队列用来对蛇尾方向进行标记
    // 存在一种情况，方向已经设置但是由于线程更新间隔大于按键监听间隔，
    // 所以可能存在当蛇在横着走的时候可能先设置上或者下成功，但这时候绘画线程却没有更新（），在这极短的时间内又重新设置了左或者右
    // 这时候就会发现蛇可能在水平方向来回运动的情况
    // 设置一个标识变量 flag 设置方向的时候将其设置为false，蛇crawl之后设置为true
    public void setOritention(OritentionEum Oe)
    {
        if (this.HasCrawl)
        {
            OritentionEum CurrentOe = this.getHeadOritention(); // 获取当前蛇的方向
            if (CurrentOe == OritentionEum.RIGHT || CurrentOe == OritentionEum.LEFT)
            {
                if (Oe == OritentionEum.UP || Oe == OritentionEum.DOWN)
                {
                    OritentionValue.add(new Location(this.getSnakeHead(), this.getHeadOritention()));
                    this.Oe = Oe;
                    this.HasCrawl = false;
                }
            }
            else
            {
                if (Oe == OritentionEum.RIGHT || Oe == OritentionEum.LEFT)
                {
                    OritentionValue.add(new Location(this.getSnakeHead(), this.getHeadOritention()));
                    this.Oe = Oe;
                    this.HasCrawl = false;
                }
            }
        }
    }

    // 获取当前蛇头的方向
    public OritentionEum getHeadOritention()
    {
        return Oe;
    }

    // 获取蛇尾方向,方向队列不为空，就按照队列First方向，否则就按照蛇头方向
    public OritentionEum getTailOritention()
    {
        if (!OritentionValue.isEmpty())
        {
            Location La = OritentionValue.getFirst(); // 蛇头转向的标记点
            // Location tail = this.getSnakeTail();
            return La.getRecordOritention();
        }
        else
            return this.getHeadOritention();
    }

    // 蛇吃食物,同时在蛇尾增加长度（需要根据方向来确定增加在哪里）
    public boolean EatFood(Food FourthValue)
    {
        Location Fla = FourthValue.getFoodLocation(); // 食物坐标
        Location Sla = this.getSnakeHead();           // 蛇头坐标
        if (Sla.getX() == Fla.getX() && Fla.getY() == Sla.getY())
        {
            IsEat = true;
            FourthValue.setEat(true); // 更新食物里面是否被吃的状态
            return true;
        }
        return false;
    }

    // 在蛇尾增加一个单位的长度
    // 如果方向队列为空，则按照当前蛇前进的方向来反向增加
    // 否则就按照蛇尾方向队列oritention的First元素来反向增加蛇尾长度
    public void GrowTail()
    {
        if (this.IsEat)
        {
            OritentionEum Oe = this.getTailOritention();
            // System.out.println(oe);
            Location La = this.getSnakeTail();
            switch (Oe)
            {
            case UP:
                SnakeSegments.addFirst(new Location(La.getX() + 1, La.getY()));
                break;
            case DOWN:
                SnakeSegments.addFirst(new Location(La.getX() - 1, La.getY()));
                break;
            case LEFT:
                SnakeSegments.addFirst(new Location(La.getX(), La.getY() + 1));
                break;
            case RIGHT:
                SnakeSegments.addFirst(new Location(La.getX(), La.getY() - 1));
                break;
            }
            // 增长完后复位
            this.IsEat = false;
        }
    }

    // 碰撞游戏结束
    public boolean Crashed()
    {
        Location La = this.getSnakeHead();
        int XValue = La.getX(), YValue = La.getY();
        // 只要蛇头没撞上就OK
        // 分为撞墙和撞蛇身
        if (XValue >= 0 && XValue <= 69 && YValue >= 0 && YValue <= 49)
        { // 在画布范围里
            boolean Flag = false;
            for (int Index = 0; Index < SnakeSegments.size() - 1; Index++)
            {
                Location Sla = SnakeSegments.get(Index);
                if (Sla.getX() == XValue && Sla.getY() == YValue) // 蛇与自身碰撞了
                    Flag = true;
            }
            return Flag;
        }
        else
            return true;
    }

    // 蛇运行方向枚举类
    enum OritentionEum
    {
        // 4个枚举方向的枚举实例
        UP,
        DOWN,
        LEFT,
        RIGHT;
    }
}
