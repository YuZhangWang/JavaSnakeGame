/*
 * @author: YuZhangWang
 * @date: 2026-12-03 03:31:49
 * @link: https://yuzhang.wang/
 */

package 贪吃蛇;

import 贪吃蛇.Snake.OritentionEum;

public class Location
{
    // 坐标类，不光记录坐标位置，必要的时候还记录方向信息
    private int XValue;
    private int YValue;
    private OritentionEum OritentionValue;

    public Location(int XValue, int YValue)
    {
        this.XValue = XValue;
        this.YValue = YValue;
    }

    public Location(int XValue, int YValue, OritentionEum Oritention)
    {
        this(XValue, YValue);
        this.OritentionValue = Oritention;
    }

    public Location(Location La, OritentionEum Oritention)
    {
        this(La.getX(), La.getY());
        this.OritentionValue = Oritention;
    }

    public int getX()
    {
        return XValue;
    }

    public int getY()
    {
        return YValue;
    }

    public void RecordOritention(OritentionEum Oritention)
    {
        this.OritentionValue = Oritention;
    }

    public OritentionEum getRecordOritention()
    {
        return this.OritentionValue;
    }
}
