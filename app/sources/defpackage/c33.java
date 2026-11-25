package defpackage;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class c33 {
    public static final a33 d;
    public final z23 a;
    public final Character b;
    public volatile c33 c;

    static {
        new b33("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new b33("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new c33("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new c33("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new a33(new z23("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0017  */
    public c33(z23 z23Var, Character ch2) {
        boolean z;
        this.a = z23Var;
        if (ch2 != null) {
            char cCharValue = ch2.charValue();
            byte[] bArr = z23Var.g;
            if (cCharValue >= bArr.length || bArr[cCharValue] == -1) {
                z = true;
            } else {
                z = false;
            }
        } else {
            z = true;
        }
        ln1.u("Padding character %s was already in alphabet", ch2, z);
        this.b = ch2;
    }

    public final void a(int i, int i2, StringBuilder sb, byte[] bArr) {
        ln1.D(i, i + i2, bArr.length);
        z23 z23Var = this.a;
        int i3 = z23Var.f;
        int i4 = z23Var.d;
        int i5 = 0;
        ln1.w(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = ((i2 + 1) * 8) - i4;
        while (i5 < i2 * 8) {
            sb.append(z23Var.b[((int) (j >>> (i7 - i5))) & z23Var.c]);
            i5 += i4;
        }
        Character ch2 = this.b;
        if (ch2 != null) {
            while (i5 < z23Var.f * 8) {
                sb.append(ch2.charValue());
                i5 += i4;
            }
        }
    }

    public void b(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        ln1.D(0, i, bArr.length);
        while (i2 < i) {
            z23 z23Var = this.a;
            a(i2, Math.min(z23Var.f, i - i2), sb, bArr);
            i2 += z23Var.f;
        }
    }

    public final boolean equals(Object obj) {
        if (obj instanceof c33) {
            c33 c33Var = (c33) obj;
            if (this.a.equals(c33Var.a) && Objects.equals(this.b, c33Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        z23 z23Var = this.a;
        sb.append(z23Var);
        if (8 % z23Var.d != 0) {
            Character ch2 = this.b;
            if (ch2 == null) {
                sb.append(".omitPadding()");
            } else {
                sb.append(".withPadChar('");
                sb.append(ch2);
                sb.append("')");
            }
        }
        return sb.toString();
    }

    public c33(String str, String str2) {
        this(new z23(str, str2.toCharArray()), (Character) '=');
    }
}
