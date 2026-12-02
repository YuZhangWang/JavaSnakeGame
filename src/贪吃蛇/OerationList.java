/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package 贪吃蛇;

import java.awt.Choice;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.Label;
import java.awt.Panel;
import java.awt.TextField;
import java.time.LocalTime;

@SuppressWarnings("serial") public class OerationList extends Panel
{
    private Label L = new Label("时间：");
    private TextField Time = new TextField(15);
    private Label L1 = new Label("得分:");
    private TextField Score = new TextField("0", 15);
    private Label L2 = new Label("速度:");
    private Choice Speed = new Choice();

    // private LocalTime lt = LocalTime.now();                //获取当前时间 ，java8最新时间包Time
    public OerationList ListInit()
    {
        L.setFont(new Font("宋体", Font.PLAIN, 15));
        L1.setFont(new Font("宋体", Font.PLAIN, 15));
        L2.setFont(new Font("宋体", Font.PLAIN, 15));
        Time.setFont(new Font("宋体", Font.PLAIN, 15));
        Score.setFont(new Font("宋体", Font.PLAIN, 15));
        Speed.setFont(new Font("宋体", Font.PLAIN, 15));
        // 游戏速度选择框
        Speed.add("一级");
        Speed.add("二级");
        Speed.add("三级");
        // 时间框显示
        this.UpdateTime();
        // 得分要根据吃食物数量来定
        // 全部加到ol中
        this.add(L);
        this.add(Time);
        this.add(L1);
        this.add(Score);
        this.add(L2);
        this.add(Speed);
        // this.setBounds((int)(grWidth*0.75), 0, (int)(grWidth*0.25), grHeight);
        this.setLayout(new GridLayout(6, 1, 0, 25)); // 6行一列，水平间距50 ，垂直间距60
        this.setVisible(true);
        return this;
    }

    public String getScore()
    {
        return Score.getText();
    }

    public String getSpeed()
    {
        return Speed.getSelectedItem();
    }

    public void UpdateScore()
    {
        int Index = Integer.parseInt(Score.getText());
        Index += 5;
        Score.setText(String.valueOf(Index));
    }

    public void UpdateTime()
    {
        Time.setText(LocalTime.now().toString().split("\\.")[0]);
        // split是用正则表达式的 其中.表示任意字符  所以   .要用两个转义字符才能表示.本身
    }
}