/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package 贪吃蛇;

import java.awt.Color;
import java.awt.Graphics;
import java.util.Random;

// 定义食物的类，显示和随机生成
public class Food
{
    Location FoodLocation = new Location(20, 20); // 食物的初始位置
    private boolean Iseat = false;                // 默认没有被吃

    public void DrawFood(Graphics SeventhValue, int Rate)
    {
        SeventhValue.setColor(Color.RED);
        SeventhValue.fillRect(FoodLocation.getY() * Rate + 10, FoodLocation.getX() * Rate + 50, Rate, Rate);
    }

    // 获取食物的坐标
    public Location getFoodLocation()
    {
        return FoodLocation;
    }

    // 设定食物坐标
    public void setLocation(Location XValue)
    {
        this.FoodLocation = XValue;
    }

    // 食物是否被吃
    public boolean isEat()
    {
        return Iseat;
    }

    // 设定食物是否被吃状态
    public void setEat(boolean SecondValue)
    {
        this.Iseat = SecondValue;
    }

    // 如果食物被吃了，就更新食物坐标,食物坐标在（90,60）的范围且不与蛇身重合
    public void UpdateFood()
    {
        // 这里只是随机产生的坐标，有可能食物在蛇身子上，因为不想用遍历的方式来获取哪些坐标是空白的，有时间记得回来改
        Random Am = new Random();
        FoodLocation = new Location(Am.nextInt(70), Am.nextInt(50));
    }
}