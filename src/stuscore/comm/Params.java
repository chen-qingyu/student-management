package stuscore.comm;

/**
 * 请求参数工具类，缺失或非法时回退到默认值，避免直接抛异常
 */
public final class Params
{
    private Params()
    {
    }

    public static String toStr(String value)
    {
        return value == null ? "" : value.trim();
    }

    public static int toInt(String value, int defaultValue)
    {
        try
        {
            return Integer.parseInt(toStr(value));
        }
        catch (NumberFormatException e)
        {
            return defaultValue;
        }
    }

    public static Integer toInteger(String value)
    {
        try
        {
            return Integer.parseInt(toStr(value));
        }
        catch (NumberFormatException e)
        {
            return null;
        }
    }
}
