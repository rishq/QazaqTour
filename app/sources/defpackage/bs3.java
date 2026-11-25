package defpackage;

import ch.qos.logback.core.CoreConstants;
import io.ktor.util.date.GMTDateParser;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bs3 implements Comparable {
    public static final bs3 d = new bs3(new byte[0]);
    public static final char[] e = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', GMTDateParser.DAY_OF_MONTH, 'e', 'f'};
    public final byte[] b;
    public int c;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public bs3(byte[] bArr, int i, int i2) {
        this(t52.j(bArr, i, i2));
        bArr.getClass();
    }

    public final byte a(int i) {
        byte[] bArr = this.b;
        if (i >= 0 && i < bArr.length) {
            return bArr[i];
        }
        wg3.m(rr4.p(fbu.o(i, "index (", ") is out of byte string bounds: [0.."), bArr.length, CoreConstants.RIGHT_PARENTHESIS_CHAR));
        return (byte) 0;
    }

    @Override // java.lang.Comparable
    public final int compareTo(Object obj) {
        bs3 bs3Var = (bs3) obj;
        bs3Var.getClass();
        byte[] bArr = bs3Var.b;
        if (bs3Var == this) {
            return 0;
        }
        byte[] bArr2 = this.b;
        int iMin = Math.min(bArr2.length, bArr.length);
        for (int i = 0; i < iMin; i++) {
            byte b = bArr2[i];
            u510 u510Var = v510.c;
            int iG = Intrinsics.g(b & 255, bArr[i] & 255);
            if (iG != 0) {
                return iG;
            }
        }
        return Intrinsics.g(bArr2.length, bArr.length);
    }

    public final boolean equals(Object obj) {
        int i;
        if (this == obj) {
            return true;
        }
        if (obj == null || bs3.class != obj.getClass()) {
            return false;
        }
        bs3 bs3Var = (bs3) obj;
        byte[] bArr = bs3Var.b;
        int length = bArr.length;
        byte[] bArr2 = this.b;
        if (length != bArr2.length) {
            return false;
        }
        int i2 = bs3Var.c;
        if (i2 == 0 || (i = this.c) == 0 || i2 == i) {
            return Arrays.equals(bArr2, bArr);
        }
        return false;
    }

    public final int hashCode() {
        int i = this.c;
        if (i != 0) {
            return i;
        }
        int iHashCode = Arrays.hashCode(this.b);
        this.c = iHashCode;
        return iHashCode;
    }

    public final String toString() {
        byte[] bArr = this.b;
        if (bArr.length == 0) {
            return "ByteString(size=0)";
        }
        String strValueOf = String.valueOf(bArr.length);
        StringBuilder sb = new StringBuilder((bArr.length * 2) + strValueOf.length() + 22);
        sb.append("ByteString(size=");
        sb.append(strValueOf);
        sb.append(" hex=");
        for (byte b : bArr) {
            char[] cArr = e;
            sb.append(cArr[(b >>> 4) & 15]);
            sb.append(cArr[b & 15]);
        }
        sb.append(CoreConstants.RIGHT_PARENTHESIS_CHAR);
        return sb.toString();
    }

    public /* synthetic */ bs3(byte[] bArr, int i) {
        this(bArr, 0, bArr.length);
    }

    public bs3(byte[] bArr) {
        this.b = bArr;
    }
}
