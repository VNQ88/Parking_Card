package ParkingCard;

import javacard.framework.Util;

public class Image {

    // nh ti a 5 KB
    public static final short MAX_SIZE = (short) 5120;

    // B nh lu nh (có th là plaintext hoc ciphertext tùy giai on)
    public byte[] imageData;

    // Chiu dài nh gc (plaintext thc s)
    public short realLength;

    // Con tr ghi hin ti (cho chunking)
    public short dataLength;

    public Image() {
        imageData = new byte[MAX_SIZE];
        realLength = 0;
        dataLength = 0;
    }

    // CHUNK #1 — START IMAGE
    public void start() {
        Util.arrayFillNonAtomic(imageData, (short) 0, MAX_SIZE, (byte) 0x00);
        realLength = 0;
        dataLength = 0;
    }

    // CHUNK #2, #3 … APPEND
    public void append(byte[] buffer, short offset, short len) {
        Util.arrayCopy(buffer, offset, imageData, dataLength, len);
        dataLength += len;
        realLength += len;
    }

    // Support cho code c (nu còn dùng)
    public void storeImage(byte[] buffer, short offset, short len) {
        Util.arrayCopy(buffer, offset, imageData, dataLength, len);
        dataLength += len;
        realLength += len;
    }

    // Ly nh (plaintext) – dùng khi nh ã c decrypt sn
    public short get(byte[] out, short offset) {
        Util.arrayCopy(imageData, (short)0, out, offset, realLength);
        return realLength;
    }

    public short getImageLength() {
        return realLength;
    }
}
