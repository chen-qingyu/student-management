package stuscore.comm;

import javax.crypto.SecretKeyFactory;
import javax.crypto.spec.PBEKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;

/**
 * 密码工具类：PBKDF2-HMAC-SHA256 加盐哈希，并兼容尚未迁移的明文密码
 */
public final class Password
{
    /**
     * 哈希串前缀，格式：pbkdf2$sha256$<迭代次数>$<盐>$<哈希>
     */
    private static final String PREFIX = "pbkdf2$sha256$";

    private static final int ITERATIONS = 100_000;

    private static final int SALT_BYTES = 16;

    private static final int HASH_BITS = 256;

    private static final SecureRandom RANDOM = new SecureRandom();

    private Password()
    {
    }

    /**
     * 生成密码哈希
     */
    public static String hash(String raw)
    {
        if (raw == null || raw.isEmpty())
        {
            throw new IllegalArgumentException("密码不能为空");
        }

        byte[] salt = new byte[SALT_BYTES];

        RANDOM.nextBytes(salt);

        return PREFIX + ITERATIONS + "$" + encode(salt) + "$" + encode(derive(raw, salt, ITERATIONS));
    }

    /**
     * 校验密码，明文存储的旧数据走兼容分支
     */
    public static boolean verify(String raw, String stored)
    {
        if (raw == null || raw.isEmpty() || stored == null)
        {
            return false;
        }

        if (!stored.startsWith(PREFIX))
        {
            return MessageDigest.isEqual(raw.getBytes(StandardCharsets.UTF_8), stored.getBytes(StandardCharsets.UTF_8));
        }

        String[] parts = stored.split("\\$");

        if (parts.length != 5)
        {
            return false;
        }

        try
        {
            int iterations = Integer.parseInt(parts[2]);

            byte[] salt = Base64.getDecoder().decode(parts[3]);

            byte[] expected = Base64.getDecoder().decode(parts[4]);

            return MessageDigest.isEqual(derive(raw, salt, iterations), expected);
        }
        catch (IllegalArgumentException e)
        {
            return false;
        }
    }

    /**
     * 判断字符串是否已经是哈希值
     */
    public static boolean isHashed(String stored)
    {
        return stored != null && stored.startsWith(PREFIX);
    }

    private static byte[] derive(String raw, byte[] salt, int iterations)
    {
        try
        {
            PBEKeySpec spec = new PBEKeySpec(raw.toCharArray(), salt, iterations, HASH_BITS);

            return SecretKeyFactory.getInstance("PBKDF2WithHmacSHA256").generateSecret(spec).getEncoded();
        }
        catch (Exception e)
        {
            throw new IllegalStateException("PBKDF2 不可用", e);
        }
    }

    private static String encode(byte[] bytes)
    {
        return Base64.getEncoder().encodeToString(bytes);
    }
}
