package defpackage;

import com.google.android.gms.internal.ads.zzfyg;
import java.io.IOException;
import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class z360 {
    public static final x360 d;
    public final w360 a;
    public final Character b;
    public volatile z360 c;

    static {
        new y360("base64()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789+/");
        new y360("base64Url()", "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789-_");
        new z360("base32()", "ABCDEFGHIJKLMNOPQRSTUVWXYZ234567");
        new z360("base32Hex()", "0123456789ABCDEFGHIJKLMNOPQRSTUV");
        d = new x360(new w360("base16()", new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'}));
    }

    public z360(w360 w360Var, Character ch2) {
        this.a = w360Var;
        boolean z = true;
        if (ch2 != null) {
            byte[] bArr = w360Var.g;
            if (bArr.length > 61 && bArr[61] != -1) {
                z = false;
            }
        }
        oz50.m("Padding character %s was already in alphabet", ch2, z);
        this.b = ch2;
    }

    public int a(byte[] bArr, CharSequence charSequence) throws zzfyg {
        int i;
        CharSequence charSequenceE = e(charSequence);
        int length = charSequenceE.length();
        w360 w360Var = this.a;
        int i2 = w360Var.e;
        int i3 = w360Var.e;
        if (!w360Var.h[length % i2]) {
            throw new zzfyg(fbu.f(charSequenceE.length(), "Invalid input length "));
        }
        int i4 = 0;
        for (int i5 = 0; i5 < charSequenceE.length(); i5 += i3) {
            long jA = 0;
            int i6 = 0;
            int i7 = 0;
            while (true) {
                i = w360Var.d;
                if (i6 >= i3) {
                    break;
                }
                jA <<= i;
                if (i5 + i6 < charSequenceE.length()) {
                    jA |= (long) w360Var.a(charSequenceE.charAt(i7 + i5));
                    i7++;
                }
                i6++;
            }
            int i8 = w360Var.f;
            int i9 = i7 * i;
            int i10 = (i8 - 1) * 8;
            while (i10 >= (i8 * 8) - i9) {
                bArr[i4] = (byte) ((jA >>> i10) & 255);
                i10 -= 8;
                i4++;
            }
        }
        return i4;
    }

    public z360 b(w360 w360Var, Character ch2) {
        return new z360(w360Var, ch2);
    }

    public void c(StringBuilder sb, byte[] bArr, int i) {
        int i2 = 0;
        oz50.n(0, i, bArr.length);
        while (i2 < i) {
            w360 w360Var = this.a;
            f(i2, Math.min(w360Var.f, i - i2), sb, bArr);
            i2 += w360Var.f;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v14 */
    public final z360 d() {
        w360 w360Var;
        boolean z;
        z360 z360VarB = this.c;
        if (z360VarB == null) {
            w360 w360Var2 = this.a;
            char[] cArr = w360Var2.b;
            int i = 0;
            while (true) {
                if (i >= cArr.length) {
                    w360Var = w360Var2;
                    break;
                }
                if (gz50.f(cArr[i])) {
                    int i2 = 0;
                    while (true) {
                        if (i2 >= cArr.length) {
                            z = false;
                            break;
                        }
                        char c = cArr[i2];
                        if (c >= 'a' && c <= 'z') {
                            z = true;
                            break;
                        }
                        i2++;
                    }
                    oz50.o("Cannot call lowerCase() on a mixed-case alphabet", !z);
                    char[] cArr2 = new char[cArr.length];
                    for (int i3 = 0; i3 < cArr.length; i3++) {
                        char c2 = cArr[i3];
                        if (gz50.f(c2)) {
                            c2 ^= 32;
                        }
                        cArr2[i3] = (char) c2;
                    }
                    w360Var = new w360(w360Var2.a.concat(".lowerCase()"), cArr2);
                    byte[] bArr = w360Var.g;
                    if (!w360Var2.i || w360Var.i) {
                        break;
                        break;
                    }
                    byte[] bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                    for (int i4 = 65; i4 <= 90; i4++) {
                        int i5 = i4 | 32;
                        byte b = bArr[i4];
                        byte b2 = bArr[i5];
                        if (b == -1) {
                            bArrCopyOf[i4] = b2;
                        } else {
                            char c3 = (char) i4;
                            char c4 = (char) i5;
                            if (b2 != -1) {
                                k530.f(b060.b("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c3), Character.valueOf(c4)));
                                return null;
                            }
                            bArrCopyOf[i5] = b;
                        }
                    }
                    w360Var = new w360(w360Var.a.concat(".ignoreCase()"), w360Var.b, bArrCopyOf, true);
                    break;
                }
                i++;
            }
            z360VarB = w360Var == w360Var2 ? this : b(w360Var, this.b);
            this.c = z360VarB;
        }
        return z360VarB;
    }

    public final CharSequence e(CharSequence charSequence) {
        if (this.b == null) {
            return charSequence;
        }
        int length = charSequence.length();
        do {
            length--;
            if (length < 0) {
                break;
            }
        } while (charSequence.charAt(length) == '=');
        return charSequence.subSequence(0, length + 1);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof z360) {
            z360 z360Var = (z360) obj;
            if (this.a.equals(z360Var.a) && Objects.equals(this.b, z360Var.b)) {
                return true;
            }
        }
        return false;
    }

    public final void f(int i, int i2, StringBuilder sb, byte[] bArr) {
        oz50.n(i, i + i2, bArr.length);
        w360 w360Var = this.a;
        int i3 = w360Var.f;
        int i4 = w360Var.d;
        int i5 = 0;
        oz50.i(i2 <= i3);
        long j = 0;
        for (int i6 = 0; i6 < i2; i6++) {
            j = (j | ((long) (bArr[i + i6] & 255))) << 8;
        }
        int i7 = (i2 + 1) * 8;
        while (i5 < i2 * 8) {
            sb.append(w360Var.b[((int) (j >>> ((i7 - i4) - i5))) & w360Var.c]);
            i5 += i4;
        }
        if (this.b != null) {
            while (i5 < w360Var.f * 8) {
                sb.append('=');
                i5 += i4;
            }
        }
    }

    public final String g(int i, byte[] bArr) {
        oz50.n(0, i, bArr.length);
        w360 w360Var = this.a;
        int i2 = w360Var.f;
        RoundingMode roundingMode = RoundingMode.CEILING;
        StringBuilder sb = new StringBuilder(w360Var.e * zs40.c(i, i2));
        try {
            c(sb, bArr, i);
            return sb.toString();
        } catch (IOException e) {
            k530.h(e);
            return null;
        }
    }

    public final byte[] h(String str) {
        try {
            CharSequence charSequenceE = e(str);
            int length = (int) (((((long) this.a.d) * ((long) charSequenceE.length())) + 7) / 8);
            byte[] bArr = new byte[length];
            int iA = a(bArr, charSequenceE);
            if (iA == length) {
                return bArr;
            }
            byte[] bArr2 = new byte[iA];
            System.arraycopy(bArr, 0, bArr2, 0, iA);
            return bArr2;
        } catch (zzfyg e) {
            throw new IllegalArgumentException(e);
        }
    }

    public final int hashCode() {
        return Objects.hashCode(this.b) ^ this.a.hashCode();
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("BaseEncoding.");
        w360 w360Var = this.a;
        sb.append(w360Var);
        if (8 % w360Var.d != 0) {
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

    public z360(String str, String str2) {
        this(new w360(str, str2.toCharArray()), (Character) '=');
    }
}
