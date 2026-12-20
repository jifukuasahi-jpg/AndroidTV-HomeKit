package uk.org.fancy.AndroidTvHomeKit;

import io.github.hapjava.server.HomekitAuthInfo;
import java.math.BigInteger;
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class SimpleAuthInfo implements HomekitAuthInfo {
    private final String pin;
    private final String mac;
    private final byte[] privateKey;
    private final BigInteger salt;
    private final Map<String, byte[]> userMap = new ConcurrentHashMap<>();

    public SimpleAuthInfo(String pin, String mac, byte[] privateKey, BigInteger salt) {
        this.pin = pin;
        this.mac = mac;
        this.privateKey = privateKey;
        this.salt = salt;
    }

    @Override public String getPin() { return pin; }
    @Override public String getMac() { return mac; }
    @Override public byte[] getPrivateKey() { return privateKey; }
    @Override public BigInteger getSalt() { return salt; }

    @Override
    public void createUser(String username, byte[] publicKey) {
        userMap.put(username, publicKey);
    }

    @Override
    public void removeUser(String username) {
        userMap.remove(username);
    }

    @Override
    public byte[] getUserPublicKey(String username) {
        return userMap.get(username);
    }

    @Override
    public boolean hasUser() {
        return !userMap.isEmpty();
    }
}
