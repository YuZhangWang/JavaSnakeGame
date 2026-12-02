/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package 贪吃蛇;

import java.awt.Button;
import java.awt.GridLayout;
// panel是容器，默认为FlowLayout布局，不能独立存在
// 该Panel主要容纳三个button，分别是  开始游戏  帮助  关于
// Panel最后会被加入Frame
// 使用了布局管理，就不能使用绝对定位了。
import java.awt.Panel;

@SuppressWarnings("serial") public class StartPanel extends Panel
{
    private Button StartGame;
    private Button Help;
    private Button InformationValue;
    private GameHelp Gh;     // 点击帮助按钮弹出的Frame
    private Information Ifo; // 关于的窗口
    private GameFrame Gf;    // 与主窗口关联，游戏开始按钮 的时间监听 执行的动作 与其相关

    public StartPanel(GameFrame Game)
    {
        super();
        Gf = Game;
    }

    public StartPanel PanelInit()
    {
        StartGame = new Button("开始游戏");
        Help = new Button("帮助");
        // 因为 startPanel已经设置了布局管理，所以setSize，setLocation，setBounds就失效了。
        // 给startGame 按钮增加监听,直接用lambda ，ActionListener是个函数式接口
        StartGame.addActionListener(e -> { Gf.CreateGame(); });
        // 给“帮助”按钮加上点击监听
        Help.addActionListener(e -> {
            if (Gh == null)
            {
                Gh = new GameHelp();
                Gh.HelpInit(Gf.getX(), Gf.getY(), Gf.getHeight());
            }
            else
                Gh.HelpInit(Gf.getX(), Gf.getY(), Gf.getHeight());
        });
        InformationValue = new Button("关于");
        // 给关于按钮添加监听
        InformationValue.addActionListener(e -> {
            if (Ifo == null)
            {
                Ifo = new Information();
                Ifo.InformationInit(Gf.getX(), Gf.getY(), Gf.getHeight());
            }
            else
                Ifo.InformationInit(Gf.getX(), Gf.getY(), Gf.getHeight());
        });
        this.setLayout(new GridLayout(3, 1, 25, 25)); // 网格布局，三行一列
        this.add(StartGame);
        this.add(Help);
        this.add(InformationValue);

        this.setVisible(true);
        return this;
    }
}