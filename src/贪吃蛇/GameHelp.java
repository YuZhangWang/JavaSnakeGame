/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package 贪吃蛇;

import java.awt.Frame;
import java.awt.Graphics;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;

@SuppressWarnings("serial") public class GameHelp extends Frame
{

    public void HelpInit(int XValue, int YValue, int Height)
    {
        this.setBounds(XValue + Height, YValue, Height / 2, Height / 2);
        this.setName("帮助");
        this.addWindowListener(new WindowAdapter() {
            // 重写closing方法
            public void windowClosing(WindowEvent FifthValue)
            {
                setVisible(false); // close();     //匿名内部类也是内部类，可以直接调用外部类的方法和成员
            }
        });
        this.setVisible(true);
        this.repaint(); // paint方法只能是系统调用，我们只能通过repaint来间接调用paint
    }

    // 这里其实应该用一个好的图片（带帮助）直接画上最好
    public void paint(Graphics SeventhValue)
    {
        SeventhValue.drawString("贪吃蛇游戏帮助", 50, 50);
    }
}