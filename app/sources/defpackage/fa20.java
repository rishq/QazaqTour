package defpackage;

import androidx.health.platform.client.proto.InvalidProtocolBufferException;
import java.nio.charset.Charset;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class fa20 extends wgj {
    public final /* synthetic */ byte c;

    public /* synthetic */ fa20(byte b) {
        this.c = b;
    }

    public static int a0(int i, long j, int i2, byte[] bArr) {
        if (i2 == 0) {
            wgj wgjVar = la20.a;
            if (i > -12) {
                return -1;
            }
            return i;
        }
        if (i2 == 1) {
            return la20.b(i, fd10.e(bArr, j));
        }
        if (i2 == 2) {
            return la20.c(i, fd10.e(bArr, j), fd10.e(bArr, j + 1));
        }
        throw new AssertionError();
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0063 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x0049  */
    /* JADX WARN: Code duplicated, block: B:24:0x0056  */
    /* JADX WARN: Code duplicated, block: B:26:0x005a A[LOOP:2: B:23:0x0054->B:26:0x005a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006c  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:80:0x0066 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:83:0x004f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0092 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x008d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x00d8 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x006a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:96:0x0096 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0131 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x012c A[SYNTHETIC] */
    @Override // defpackage.wgj
    public final String E(byte[] bArr, int i, int i2) throws InvalidProtocolBufferException {
        int i3;
        byte b;
        int i4;
        byte b2;
        byte b3;
        byte b4;
        switch (this.c) {
            case 0:
                if ((i | i2 | ((bArr.length - i) - i2)) < 0) {
                    ea20.k("buffer length=%d, index=%d, size=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i), Integer.valueOf(i2)});
                    return null;
                }
                int i5 = i + i2;
                char[] cArr = new char[i2];
                int i6 = 0;
                while (i < i5) {
                    byte b5 = bArr[i];
                    if (b5 < 0) {
                        while (i < i5) {
                            i3 = i + 1;
                            b = bArr[i];
                            if (b < 0) {
                                i4 = i6 + 1;
                                cArr[i6] = (char) b;
                                while (i3 < i5) {
                                    b2 = bArr[i3];
                                    if (b2 >= 0) {
                                        i3++;
                                        cArr[i4] = (char) b2;
                                        i4++;
                                    } else {
                                        i6 = i4;
                                        i = i3;
                                    }
                                }
                                i6 = i4;
                                i = i3;
                            } else if (b < -32) {
                                if (i3 < i5) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                i += 2;
                                byte b6 = bArr[i3];
                                int i7 = i6 + 1;
                                if (b >= -62 || pgj.J(b6)) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                cArr[i6] = (char) ((b6 & 63) | ((b & 31) << 6));
                                i6 = i7;
                            } else {
                                if (b >= -16) {
                                    if (i3 < i5 - 2) {
                                        throw InvalidProtocolBufferException.a();
                                    }
                                    b4 = bArr[i3];
                                    int i8 = i + 3;
                                    byte b7 = bArr[i + 2];
                                    i += 4;
                                    byte b8 = bArr[i8];
                                    int i9 = i6 + 1;
                                    if (!pgj.J(b4)) {
                                        if ((((b4 + 112) + (b << 28)) >> 30) != 0 && !pgj.J(b7) && !pgj.J(b8)) {
                                            int i10 = ((b4 & 63) << 12) | ((b & 7) << 18) | ((b7 & 63) << 6) | (b8 & 63);
                                            cArr[i6] = (char) ((i10 >>> 10) + 55232);
                                            cArr[i9] = (char) ((i10 & 1023) + 56320);
                                            i6 += 2;
                                        }
                                    }
                                    throw InvalidProtocolBufferException.a();
                                }
                                if (i3 < i5 - 1) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                int i11 = i + 2;
                                b3 = bArr[i3];
                                i += 3;
                                byte b9 = bArr[i11];
                                int i12 = i6 + 1;
                                if (!pgj.J(b3) || ((b == -32 && b3 < -96) || ((b == -19 && b3 >= -96) || pgj.J(b9)))) {
                                    throw InvalidProtocolBufferException.a();
                                }
                                cArr[i6] = (char) (((b3 & 63) << 6) | ((b & 15) << 12) | (b9 & 63));
                                i6 = i12;
                            }
                        }
                        return new String(cArr, 0, i6);
                    }
                    i++;
                    cArr[i6] = (char) b5;
                    i6++;
                }
                while (i < i5) {
                    i3 = i + 1;
                    b = bArr[i];
                    if (b < 0) {
                        if (b < -32) {
                            if (i3 < i5) {
                                throw InvalidProtocolBufferException.a();
                            }
                            i += 2;
                            byte b10 = bArr[i3];
                            int i13 = i6 + 1;
                            if (b >= -62) {
                            }
                            throw InvalidProtocolBufferException.a();
                        }
                        if (b >= -16) {
                            if (i3 < i5 - 1) {
                                throw InvalidProtocolBufferException.a();
                            }
                            int i14 = i + 2;
                            b3 = bArr[i3];
                            i += 3;
                            byte b11 = bArr[i14];
                            int i15 = i6 + 1;
                            if (pgj.J(b3)) {
                            }
                            throw InvalidProtocolBufferException.a();
                        }
                        if (i3 < i5 - 2) {
                            throw InvalidProtocolBufferException.a();
                        }
                        b4 = bArr[i3];
                        int i16 = i + 3;
                        byte b12 = bArr[i + 2];
                        i += 4;
                        byte b13 = bArr[i16];
                        int i17 = i6 + 1;
                        if (!pgj.J(b4)) {
                            if ((((b4 + 112) + (b << 28)) >> 30) != 0) {
                            }
                        }
                        throw InvalidProtocolBufferException.a();
                    }
                    i4 = i6 + 1;
                    cArr[i6] = (char) b;
                    while (i3 < i5) {
                        b2 = bArr[i3];
                        if (b2 >= 0) {
                            i3++;
                            cArr[i4] = (char) b2;
                            i4++;
                        } else {
                            i6 = i4;
                            i = i3;
                        }
                    }
                    i6 = i4;
                    i = i3;
                }
                return new String(cArr, 0, i6);
            default:
                Charset charset = cwg.a;
                String str = new String(bArr, i, i2, charset);
                if (str.contains("�") && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i, i2 + i))) {
                    throw InvalidProtocolBufferException.a();
                }
                return str;
        }
    }

    /* JADX WARN: Code duplicated, block: B:68:0x014d  */
    /* JADX WARN: Code duplicated, block: B:69:0x0151  */
    /* JADX WARN: Code duplicated, block: B:71:0x0154  */
    /* JADX WARN: Code duplicated, block: B:75:0x0166  */
    /* JADX WARN: Code duplicated, block: B:77:0x016a  */
    /* JADX WARN: Code duplicated, block: B:80:0x0180 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:81:0x0182  */
    /* JADX WARN: Code duplicated, block: B:83:0x0187  */
    @Override // defpackage.wgj
    public final int G(String str, byte[] bArr, int i, int i2) {
        int i3;
        char cCharAt;
        int i4;
        char cCharAt2;
        long j;
        long j2;
        int i5;
        char cCharAt3;
        char c = 2048;
        char c2 = 57343;
        switch (this.c) {
            case 0:
                int length = str.length();
                int i6 = i2 + i;
                int i7 = 0;
                while (i7 < length) {
                    int i8 = i7 + i;
                    if (i8 >= i6 || (cCharAt2 = str.charAt(i7)) >= 128) {
                        if (i7 == length) {
                            return i + length;
                        }
                        i3 = i + i7;
                        while (i7 < length) {
                            cCharAt = str.charAt(i7);
                            if (cCharAt >= 128 && i3 < i6) {
                                bArr[i3] = (byte) cCharAt;
                                i3++;
                            } else if (cCharAt >= 2048 && i3 <= i6 - 2) {
                                int i9 = i3 + 1;
                                bArr[i3] = (byte) ((cCharAt >>> 6) | 960);
                                i3 += 2;
                                bArr[i9] = (byte) ((cCharAt & '?') | 128);
                            } else {
                                if ((cCharAt < 55296 && 57343 >= cCharAt) || i3 > i6 - 3) {
                                    if (i3 > i6 - 4) {
                                        if (55296 <= cCharAt && cCharAt <= 57343 && ((i4 = i7 + 1) == str.length() || !Character.isSurrogatePair(cCharAt, str.charAt(i4)))) {
                                            throw new ia20(i7, length);
                                        }
                                        ea20.g(cCharAt, i3);
                                        return 0;
                                    }
                                    int i10 = i7 + 1;
                                    if (i10 != str.length()) {
                                        char cCharAt4 = str.charAt(i10);
                                        if (Character.isSurrogatePair(cCharAt, cCharAt4)) {
                                            int codePoint = Character.toCodePoint(cCharAt, cCharAt4);
                                            bArr[i3] = (byte) ((codePoint >>> 18) | 240);
                                            bArr[i3 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                            int i11 = i3 + 3;
                                            bArr[i3 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                            i3 += 4;
                                            bArr[i11] = (byte) ((codePoint & 63) | 128);
                                            i7 = i10;
                                        } else {
                                            i7 = i10;
                                        }
                                    }
                                    throw new ia20(i7 - 1, length);
                                }
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i12 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i12] = (byte) ((cCharAt & '?') | 128);
                            }
                            i7++;
                        }
                        return i3;
                    }
                    bArr[i8] = (byte) cCharAt2;
                    i7++;
                }
                if (i7 == length) {
                    return i + length;
                }
                i3 = i + i7;
                while (i7 < length) {
                    cCharAt = str.charAt(i7);
                    if (cCharAt >= 128) {
                        if (cCharAt >= 2048) {
                            if (cCharAt < 55296) {
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i13 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i13] = (byte) ((cCharAt & '?') | 128);
                            } else {
                                bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                                int i14 = i3 + 2;
                                bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                                i3 += 3;
                                bArr[i14] = (byte) ((cCharAt & '?') | 128);
                            }
                        } else if (cCharAt < 55296) {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i15 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i15] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i16 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i16] = (byte) ((cCharAt & '?') | 128);
                        }
                    } else if (cCharAt >= 2048) {
                        if (cCharAt < 55296) {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i17 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i17] = (byte) ((cCharAt & '?') | 128);
                        } else {
                            bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                            int i18 = i3 + 2;
                            bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                            i3 += 3;
                            bArr[i18] = (byte) ((cCharAt & '?') | 128);
                        }
                    } else if (cCharAt < 55296) {
                        bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                        int i19 = i3 + 2;
                        bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i3 += 3;
                        bArr[i19] = (byte) ((cCharAt & '?') | 128);
                    } else {
                        bArr[i3] = (byte) ((cCharAt >>> '\f') | 480);
                        int i110 = i3 + 2;
                        bArr[i3 + 1] = (byte) (((cCharAt >>> 6) & 63) | 128);
                        i3 += 3;
                        bArr[i110] = (byte) ((cCharAt & '?') | 128);
                    }
                    i7++;
                }
                return i3;
            default:
                long j3 = i;
                long j4 = ((long) i2) + j3;
                int length2 = str.length();
                if (length2 <= i2 && bArr.length - i2 >= i) {
                    int i20 = 0;
                    while (true) {
                        j = 1;
                        if (i20 < length2 && (cCharAt3 = str.charAt(i20)) < 128) {
                            fd10.l(bArr, j3, (byte) cCharAt3);
                            i20++;
                            j3 = 1 + j3;
                        }
                    }
                    if (i20 != length2) {
                        while (i20 < length2) {
                            char cCharAt5 = str.charAt(i20);
                            if (cCharAt5 < 128 && j3 < j4) {
                                fd10.l(bArr, j3, (byte) cCharAt5);
                                j2 = j;
                                j3 += j;
                            } else if (cCharAt5 >= c || j3 > j4 - 2) {
                                j2 = j;
                                if ((cCharAt5 < 55296 || c2 < cCharAt5) && j3 <= j4 - 3) {
                                    fd10.l(bArr, j3, (byte) ((cCharAt5 >>> '\f') | 480));
                                    long j5 = j3 + 2;
                                    fd10.l(bArr, j3 + j2, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                                    j3 += 3;
                                    fd10.l(bArr, j5, (byte) ((cCharAt5 & '?') | 128));
                                } else {
                                    if (j3 <= j4 - 4) {
                                        int i21 = i20 + 1;
                                        if (i21 != length2) {
                                            char cCharAt6 = str.charAt(i21);
                                            if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                                int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                                fd10.l(bArr, j3, (byte) ((codePoint2 >>> 18) | 240));
                                                fd10.l(bArr, j3 + j2, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                                long j6 = j3 + 3;
                                                fd10.l(bArr, j3 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                                j3 += 4;
                                                fd10.l(bArr, j6, (byte) ((codePoint2 & 63) | 128));
                                                i20 = i21;
                                            } else {
                                                i20 = i21;
                                            }
                                        }
                                        throw new ia20(i20 - 1, length2);
                                    }
                                    if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i5 = i20 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i5)))) {
                                        throw new ia20(i20, length2);
                                    }
                                    vaz.j(cCharAt5, j3);
                                }
                            } else {
                                j2 = j;
                                long j7 = j3 + j2;
                                fd10.l(bArr, j3, (byte) ((cCharAt5 >>> 6) | 960));
                                j3 += 2;
                                fd10.l(bArr, j7, (byte) ((cCharAt5 & '?') | 128));
                            }
                            i20++;
                            j = j2;
                            c = 2048;
                            c2 = 57343;
                        }
                    }
                    return (int) j3;
                }
                vaz.h(str.charAt(length2 - 1), i + i2);
                return 0;
        }
    }

    /* JADX WARN: Code duplicated, block: B:116:0x0095 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x009e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:120:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x009c A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00d7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x00b6 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:124:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:129:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00b3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00dc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:133:0x011e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:135:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x007b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:36:0x0098  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:42:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:45:0x00af  */
    /* JADX WARN: Code duplicated, block: B:50:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:52:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:66:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:68:0x00fc  */
    @Override // defpackage.wgj
    public final int O(byte[] bArr, int i, int i2) {
        long j;
        int i3;
        int i4;
        long j2;
        long j3;
        byte bE;
        long j4;
        byte bE2;
        long j5;
        int i5 = i;
        switch (this.c) {
            case 0:
                break;
            default:
                if ((i5 | i2 | (bArr.length - i2)) >= 0) {
                    long j6 = i5;
                    int i6 = (int) (((long) i2) - j6);
                    if (i6 < 16) {
                        j = 1;
                        i3 = 0;
                    } else {
                        int i7 = 8 - (((int) j6) & 7);
                        long j7 = j6;
                        j = 1;
                        i3 = 0;
                        while (true) {
                            if (i3 < i7) {
                                long j8 = j7 + 1;
                                if (fd10.e(bArr, j7) >= 0) {
                                    i3++;
                                    j7 = j8;
                                }
                            } else {
                                while (true) {
                                    int i8 = i3 + 8;
                                    if (i8 <= i6 && (fd10.i(bArr, fd10.f + j7) & (-9187201950435737472L)) == 0) {
                                        j7 += 8;
                                        i3 = i8;
                                    }
                                }
                                while (true) {
                                    if (i3 < i6) {
                                        long j9 = j7 + 1;
                                        if (fd10.e(bArr, j7) >= 0) {
                                            i3++;
                                            j7 = j9;
                                        }
                                    } else {
                                        i3 = i6;
                                    }
                                }
                            }
                        }
                    }
                    int i9 = i6 - i3;
                    long j10 = j6 + ((long) i3);
                    while (true) {
                        byte b = 0;
                        while (i9 > 0) {
                            long j11 = j10 + j;
                            byte bE3 = fd10.e(bArr, j10);
                            if (bE3 >= 0) {
                                i9--;
                                b = bE3;
                                j10 = j11;
                            } else {
                                b = bE3;
                                j10 = j11;
                                if (i9 == 0) {
                                    i4 = i9 - 1;
                                    if (b < -32) {
                                        if (i4 == 0) {
                                            return b;
                                        }
                                        i9 -= 2;
                                        if (b >= -62) {
                                            return -1;
                                        }
                                        j2 = j10 + j;
                                        if (fd10.e(bArr, j10) > -65) {
                                            return -1;
                                        }
                                        j10 = j2;
                                    } else if (b < -16) {
                                        if (i4 < 2) {
                                            return a0(b, j10, i4, bArr);
                                        }
                                        i9 -= 3;
                                        j3 = j10 + j;
                                        bE = fd10.e(bArr, j10);
                                        if (bE <= -65) {
                                            return -1;
                                        }
                                        if (b != -32 && bE < -96) {
                                            return -1;
                                        }
                                        if (b != -19 && bE >= -96) {
                                            return -1;
                                        }
                                        j10 += 2;
                                        if (fd10.e(bArr, j3) > -65) {
                                            return -1;
                                        }
                                    } else {
                                        if (i4 < 3) {
                                            return a0(b, j10, i4, bArr);
                                        }
                                        i9 -= 4;
                                        j4 = j10 + j;
                                        bE2 = fd10.e(bArr, j10);
                                        if (bE2 <= -65) {
                                            return -1;
                                        }
                                        if ((((bE2 + 112) + (b << 28)) >> 30) == 0) {
                                            return -1;
                                        }
                                        j5 = j10 + 2;
                                        if (fd10.e(bArr, j4) <= -65) {
                                            return -1;
                                        }
                                        j10 += 3;
                                        if (fd10.e(bArr, j5) > -65) {
                                            return -1;
                                        }
                                    }
                                }
                            }
                        }
                        if (i9 == 0) {
                            i4 = i9 - 1;
                            if (b < -32) {
                                if (i4 == 0) {
                                    return b;
                                }
                                i9 -= 2;
                                if (b >= -62) {
                                    return -1;
                                }
                                j2 = j10 + j;
                                if (fd10.e(bArr, j10) > -65) {
                                    return -1;
                                }
                                j10 = j2;
                            } else if (b < -16) {
                                if (i4 < 2) {
                                    return a0(b, j10, i4, bArr);
                                }
                                i9 -= 3;
                                j3 = j10 + j;
                                bE = fd10.e(bArr, j10);
                                if (bE <= -65) {
                                    return -1;
                                }
                                if (b != -32) {
                                }
                                if (b != -19) {
                                }
                                j10 += 2;
                                if (fd10.e(bArr, j3) > -65) {
                                    return -1;
                                }
                            } else {
                                if (i4 < 3) {
                                    return a0(b, j10, i4, bArr);
                                }
                                i9 -= 4;
                                j4 = j10 + j;
                                bE2 = fd10.e(bArr, j10);
                                if (bE2 <= -65) {
                                    return -1;
                                }
                                if ((((bE2 + 112) + (b << 28)) >> 30) == 0) {
                                    return -1;
                                }
                                j5 = j10 + 2;
                                if (fd10.e(bArr, j4) <= -65) {
                                    return -1;
                                }
                                j10 += 3;
                                if (fd10.e(bArr, j5) > -65) {
                                    return -1;
                                }
                            }
                        }
                    }
                } else {
                    ea20.k("Array length=%d, index=%d, limit=%d", new Object[]{Integer.valueOf(bArr.length), Integer.valueOf(i5), Integer.valueOf(i2)});
                }
                return 0;
        }
        while (i5 < i2 && bArr[i5] >= 0) {
            i5++;
        }
        if (i5 < i2) {
            while (i5 < i2) {
                int i10 = i5 + 1;
                byte b2 = bArr[i5];
                if (b2 >= 0) {
                    i5 = i10;
                } else if (b2 < -32) {
                    if (i10 >= i2) {
                        return b2;
                    }
                    if (b2 < -62) {
                        return -1;
                    }
                    i5 += 2;
                    if (bArr[i10] > -65) {
                        return -1;
                    }
                } else if (b2 < -16) {
                    if (i10 >= i2 - 1) {
                        return la20.d(bArr, i10, i2);
                    }
                    int i11 = i5 + 2;
                    byte b3 = bArr[i10];
                    if (b3 > -65) {
                        return -1;
                    }
                    if (b2 == -32 && b3 < -96) {
                        return -1;
                    }
                    if (b2 == -19 && b3 >= -96) {
                        return -1;
                    }
                    i5 += 3;
                    if (bArr[i11] > -65) {
                        return -1;
                    }
                } else {
                    if (i10 >= i2 - 2) {
                        return la20.d(bArr, i10, i2);
                    }
                    int i12 = i5 + 2;
                    byte b4 = bArr[i10];
                    if (b4 > -65) {
                        return -1;
                    }
                    if ((((b4 + 112) + (b2 << 28)) >> 30) != 0) {
                        return -1;
                    }
                    int i13 = i5 + 3;
                    if (bArr[i12] > -65) {
                        return -1;
                    }
                    i5 += 4;
                    if (bArr[i13] > -65) {
                        return -1;
                    }
                }
            }
        }
        return 0;
    }
}
