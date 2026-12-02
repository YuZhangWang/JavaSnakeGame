/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:34:04
 * @link: https://yuzhang.wang/
 */

package 贪吃蛇;

import java.awt.Canvas;
import java.awt.Color;
import java.awt.Font;
import java.awt.Frame;
import java.awt.Graphics;
import java.awt.Image;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

import 贪吃蛇.Snake.OritentionEum;

// 游戏的主窗口
public class GameFrame
{
    private Frame SixthValue; // 其实GameFrame直接继承Frame窗口就好
    private int FLocationX = 300;
    private int FLocationY = 50;
    private int FWidth = 450;  // 窗口宽
    private int FHeight = 450; // 窗口高
    private StartPanel Sp;     // 开始界面Panel
    private GameCanvas Gc;     // 贪吃蛇画布
    private OerationList Ol;   // 相关信息
    private int Rate = 5;
    private Snake Sk;
    private Food Fd;

    public static void main(String[] args)
    {
        GameFrame Game = new GameFrame();
        Game.Frameinit();
    }

    // 窗口初始化
    public void Frameinit()
    {
        SixthValue = new Frame("游戏窗口");
        SixthValue.setLayout(null); // 不使用布局管理，Panel用绝对定位
        Sp = new StartPanel(this).PanelInit();
        // sp =sp.panelInit();
        Sp.setBounds(FWidth / 3, 100, FWidth / 3, FHeight / 2); // 这个是相对于sp的上一级的component的
        SixthValue.add(Sp);
        this.setAtt(FLocationX, FLocationY);
    }

    // 窗口的属性，单独拿出来，在切换到游戏运行时还要用
    public void setAtt(int XValue, int YValue)
    {
        if (SixthValue != null)
        {
            SixthValue.addWindowListener(new WindowAdapter() {
                public void windowClosing(WindowEvent FifthValue)
                {
                    System.exit(0);
                }
            });
            SixthValue.setLocation(XValue, YValue); // 设置组件在桌面显示的位置
            SixthValue.setSize(FWidth, FHeight);    // 设置组件的大小 ，也可用setBounds同时设置位置和大小
            SixthValue.setVisible(true);
        }
    }

    // 游戏开始窗口
    public void CreateGame()
    {
        SixthValue.setVisible(false);
        int XValue = SixthValue.getX();
        int YValue = SixthValue.getY();
        SixthValue = new Frame("贪吃蛇游戏开始");
        Sk = new Snake(); // 蛇
        Fd = new Food();
        this.setAtt(XValue, YValue); // 为了随时更新位置
        SixthValue.setLayout(null);
        Gc = new GameCanvas();
        Gc.CanvasInit();                             // 所以
        Gc.setBounds(0, 0, FWidth * 2 / 3, FHeight); // gc宽度为300，高度为450
        Gc.addKeyListener(new KeyAdapter() {
            public void keyPressed(KeyEvent FifthValue)
            {
                switch (FifthValue.getKeyCode())
                {
                case KeyEvent.VK_UP:
                    Sk.setOritention(OritentionEum.UP);
                    break;
                case KeyEvent.VK_DOWN:
                    Sk.setOritention(OritentionEum.DOWN);
                    break;
                case KeyEvent.VK_LEFT:
                    Sk.setOritention(OritentionEum.LEFT);
                    break;
                case KeyEvent.VK_RIGHT:
                    Sk.setOritention(OritentionEum.RIGHT);
                    break;
                }
            }
        });
        Gc.setFocusable(true); // 画布获取焦点
        SixthValue.add(Gc);
        Ol = new OerationList().ListInit();
        Ol.setBounds(310, 75, FWidth / 4, FHeight * 2 / 3);
        SixthValue.add(Ol);
        new UpdateTimeThread().start();   // 更新时间线程
        new UpdateCanvasThread().start(); // 绘画线程更新
    }

    public int getWidth()
    {
        return SixthValue.getWidth();
    }

    public int getHeight()
    {
        return SixthValue.getHeight();
    }

    public int getX()
    { // 返回当前窗口的X坐标
        return SixthValue.getX();
    }

    public int getY()
    {
        return SixthValue.getY();
    }

    // 绘画线程
    class UpdateCanvasThread extends Thread
    {
        public void run()
        {
            while (true)
            {
                Gc.repaint();
                String Sp = Ol.getSpeed();
                try
                {
                    switch (Sp)
                    {
                    case "一级":
                        Thread.sleep(100);
                        break;
                    case "二级":
                        Thread.sleep(300);
                        break;
                    case "三级":
                        Thread.sleep(500);
                        break;
                    }
                }
                catch (Exception FifthValue)
                {
                    FifthValue.printStackTrace();
                }
            }
        }
    }

    // 更新界面线程
    class UpdateTimeThread extends Thread
    {
        public void run()
        {
            while (true)
            {
                try
                {
                    Thread.sleep(1000);
                }
                catch (InterruptedException FifthValue)
                {
                    FifthValue.printStackTrace();
                }
                Ol.UpdateTime();
            }
        }
    }

    // 画布
    class GameCanvas extends Canvas
    {
        public GameCanvas CanvasInit()
        {
            this.setVisible(true);
            return this;
        }

        public void update(Graphics SeventhValue)
        {
            Image ImageValue = this.createImage(FWidth * 2 / 3, FHeight); // 不能直接创建Image对象
            Graphics Gg = ImageValue.getGraphics();
            Gg.setColor(Color.GRAY); // 灰色
            Gg.fillRect(0, 0, FWidth * 2 / 3, FHeight);
            Gg.setColor(Color.BLACK);
            Gg.drawRect(10, 50, 250, 350); // 起点10，,50，宽 250 高350  70行 50列的矩阵
            if (!Sk.Crashed())
            {
                if (Sk.EatFood(Fd))
                { // 蛇如果吃到食物就尾部增长
                    Fd.UpdateFood();
                    Sk.GrowTail();
                    Ol.UpdateScore();
                }
                Sk.DrawSnake(Gg, Rate); // 画蛇的时候传入一个rate来控制大小
                Fd.DrawFood(Gg, Rate);
            }
            else
            {                                            // 游戏结束画面
                Gg.setFont(new Font("微软雅黑", 2, 15)); // 设置字体
                Gg.setColor(Color.WHITE);
                Gg.fillRect(60, 175, 150, 40);
                Gg.setColor(Color.RED);
                Gg.drawString("游戏结束  得分" + Ol.getScore(), 80, 200);
            }
            SeventhValue.drawImage(ImageValue, 0, 0, this);
            paint(SeventhValue);
        }

        public void paint(Graphics SeventhValue)
        {
        }
    }
}