package defpackage;

import java.io.IOException;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class knk implements e2l {
    public final String a;
    public final byte[] b;
    public final int c;
    public final int d;

    public knk(String str, byte[] bArr, int i, int i2) {
        byte b;
        str.getClass();
        boolean z = false;
        switch (str) {
            case "com.android.capture.fps":
                if (i2 == 23 && bArr.length == 4) {
                    z = true;
                }
                ln1.w(z);
                break;
            case "auxiliary.tracks.interleaved":
                if (i2 == 75 && bArr.length == 1 && ((b = bArr[0]) == 0 || b == 1)) {
                    z = true;
                }
                ln1.w(z);
                break;
            case "auxiliary.tracks.length":
            case "auxiliary.tracks.offset":
                if (i2 == 78 && bArr.length == 8) {
                    z = true;
                }
                ln1.w(z);
                break;
            case "auxiliary.tracks.map":
                ln1.w(i2 == 0);
                break;
        }
        this.a = str;
        this.b = bArr;
        this.c = i;
        this.d = i2;
    }

    public final ArrayList d() {
        ln1.E("Metadata is not an auxiliary tracks map", this.a.equals("auxiliary.tracks.map"));
        byte[] bArr = this.b;
        byte b = bArr[1];
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < b; i++) {
            arrayList.add(Integer.valueOf(bArr[i + 2] & 255));
        }
        return arrayList;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || knk.class != obj.getClass()) {
            return false;
        }
        knk knkVar = (knk) obj;
        return this.a.equals(knkVar.a) && Arrays.equals(this.b, knkVar.b) && this.c == knkVar.c && this.d == knkVar.d;
    }

    public final int hashCode() {
        return ((((Arrays.hashCode(this.b) + fbu.a(527, 31, this.a)) * 31) + this.c) * 31) + this.d;
    }

    /* JADX WARN: Code duplicated, block: B:30:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:34:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:38:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:54:0x011b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0122  */
    /* JADX WARN: Code duplicated, block: B:60:0x012d  */
    /* JADX WARN: Code duplicated, block: B:62:0x0136  */
    /* JADX WARN: Code duplicated, block: B:63:0x0139 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:65:0x013d  */
    /* JADX WARN: Code duplicated, block: B:68:0x0142  */
    /* JADX WARN: Code duplicated, block: B:73:0x0172 A[EDGE_INSN: B:73:0x0172->B:75:0x0178 BREAK  A[LOOP:0: B:33:0x00ca->B:74:0x0174]] */
    /* JADX WARN: Code duplicated, block: B:74:0x0174 A[LOOP:0: B:33:0x00ca->B:74:0x0174, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x017c  */
    /* JADX WARN: Code duplicated, block: B:78:0x017e  */
    /* JADX WARN: Code duplicated, block: B:91:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0100 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x0147 A[SYNTHETIC] */
    /* JADX WARN: Instruction removed from duplicated block: B:32:0x00c4, please report this as an issue */
    public final String toString() {
        String string;
        a33 a33Var;
        c33 a33Var2;
        z23 z23Var;
        char[] cArr;
        int i;
        int length;
        int i2;
        boolean z;
        char[] cArr2;
        int i3;
        z23 z23Var2;
        byte[] bArr;
        byte[] bArrCopyOf;
        int i4;
        int i5;
        byte b;
        byte b2;
        boolean z2;
        char c;
        char c2;
        char c3;
        char c4;
        int i6 = this.d;
        if (i6 != 0) {
            if (i6 == 1) {
                byte[] bArr2 = this.b;
                String str = va20.a;
                string = new String(bArr2, StandardCharsets.UTF_8);
            } else if (i6 == 23) {
                byte[] bArr3 = this.b;
                ln1.t("array too small: %s < %s", bArr3.length, 4, bArr3.length >= 4);
                string = String.valueOf(Float.intBitsToFloat(j62.K(bArr3[0], bArr3[1], bArr3[2], bArr3[3])));
            } else if (i6 == 67) {
                byte[] bArr4 = this.b;
                ln1.t("array too small: %s < %s", bArr4.length, 4, bArr4.length >= 4);
                string = String.valueOf(j62.K(bArr4[0], bArr4[1], bArr4[2], bArr4[3]));
            } else if (i6 == 75) {
                string = String.valueOf(Byte.toUnsignedInt(this.b[0]));
            } else if (i6 != 78) {
                byte[] bArr5 = this.b;
                String str2 = va20.a;
                int length2 = bArr5.length;
                a33Var = c33.d;
                a33Var2 = a33Var.c;
                if (a33Var2 == null) {
                    z23Var = a33Var.a;
                    cArr = z23Var.b;
                    for (char c5 : cArr) {
                        if (yqk.z(c5)) {
                            length = cArr.length;
                            i2 = 0;
                            while (true) {
                                if (i2 >= length) {
                                    z = false;
                                    break;
                                }
                                c4 = cArr[i2];
                                if (c4 < 'a' && c4 <= 'z') {
                                    z = true;
                                    break;
                                }
                                i2++;
                            }
                            ln1.E("Cannot call lowerCase() on a mixed-case alphabet", !z);
                            cArr2 = new char[cArr.length];
                            for (i3 = 0; i3 < cArr.length; i3++) {
                                c3 = cArr[i3];
                                if (yqk.z(c3)) {
                                    c3 = (char) (c3 ^ ' ');
                                }
                                cArr2[i3] = c3;
                            }
                            z23Var2 = new z23(u.p(new StringBuilder(), z23Var.a, ".lowerCase()"), cArr2);
                            if (z23Var.h) {
                                z23Var = z23Var2;
                                break;
                            }
                            bArr = z23Var2.g;
                            if (z23Var2.h) {
                                bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                                for (i4 = 65; i4 <= 90; i4++) {
                                    i5 = i4 | 32;
                                    b = bArr[i4];
                                    b2 = bArr[i5];
                                    if (b == -1) {
                                        bArrCopyOf[i4] = b2;
                                    } else {
                                        if (b2 == -1) {
                                            z2 = true;
                                        } else {
                                            z2 = false;
                                        }
                                        c = (char) i4;
                                        c2 = (char) i5;
                                        if (z2) {
                                            k530.f(mcj.Z("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c), Character.valueOf(c2)));
                                            return null;
                                        }
                                        bArrCopyOf[i5] = b;
                                    }
                                }
                                z23Var = new z23(u.p(new StringBuilder(), z23Var2.a, ".ignoreCase()"), z23Var2.b, bArrCopyOf, true);
                                break;
                            }
                            z23Var = z23Var2;
                            break;
                        }
                    }
                    if (z23Var == a33Var.a) {
                        a33Var2 = a33Var;
                    } else {
                        a33Var2 = new a33(z23Var);
                    }
                    a33Var.c = a33Var2;
                }
                ln1.D(0, length2, bArr5.length);
                z23 z23Var3 = a33Var2.a;
                int i7 = z23Var3.e;
                int i8 = z23Var3.f;
                RoundingMode roundingMode = RoundingMode.CEILING;
                StringBuilder sb = new StringBuilder(ta20.B(length2, i8) * i7);
                try {
                    a33Var2.b(sb, bArr5, length2);
                    string = sb.toString();
                } catch (IOException e) {
                    k530.h(e);
                    return null;
                }
            } else {
                string = String.valueOf(new lop(this.b).F());
            }
        } else if (this.a.equals("auxiliary.tracks.map")) {
            ArrayList arrayListD = d();
            StringBuilder sbN = coi.n("track types = ");
            new y660(String.valueOf(',')).b(sbN, arrayListD.iterator());
            string = sbN.toString();
        } else {
            byte[] bArr6 = this.b;
            String str3 = va20.a;
            int length3 = bArr6.length;
            a33Var = c33.d;
            a33Var2 = a33Var.c;
            if (a33Var2 == null) {
                z23Var = a33Var.a;
                cArr = z23Var.b;
                while (i < r8) {
                    if (yqk.z(c5)) {
                        length = cArr.length;
                        i2 = 0;
                        while (true) {
                            if (i2 >= length) {
                                z = false;
                                break;
                            }
                            c4 = cArr[i2];
                            if (c4 < 'a') {
                            }
                            i2++;
                        }
                        ln1.E("Cannot call lowerCase() on a mixed-case alphabet", !z);
                        cArr2 = new char[cArr.length];
                        while (i3 < cArr.length) {
                            c3 = cArr[i3];
                            if (yqk.z(c3)) {
                                c3 = (char) (c3 ^ ' ');
                            }
                            cArr2[i3] = c3;
                        }
                        z23Var2 = new z23(u.p(new StringBuilder(), z23Var.a, ".lowerCase()"), cArr2);
                        if (z23Var.h) {
                            z23Var = z23Var2;
                            break;
                        }
                        bArr = z23Var2.g;
                        if (z23Var2.h) {
                            bArrCopyOf = Arrays.copyOf(bArr, bArr.length);
                            while (i4 <= 90) {
                                i5 = i4 | 32;
                                b = bArr[i4];
                                b2 = bArr[i5];
                                if (b == -1) {
                                    bArrCopyOf[i4] = b2;
                                } else {
                                    if (b2 == -1) {
                                        z2 = true;
                                    } else {
                                        z2 = false;
                                    }
                                    c = (char) i4;
                                    c2 = (char) i5;
                                    if (z2) {
                                        k530.f(mcj.Z("Can't ignoreCase() since '%s' and '%s' encode different values", Character.valueOf(c), Character.valueOf(c2)));
                                        return null;
                                    }
                                    bArrCopyOf[i5] = b;
                                }
                            }
                            z23Var = new z23(u.p(new StringBuilder(), z23Var2.a, ".ignoreCase()"), z23Var2.b, bArrCopyOf, true);
                            break;
                        }
                        z23Var = z23Var2;
                        break;
                    }
                }
                if (z23Var == a33Var.a) {
                    a33Var2 = a33Var;
                } else {
                    a33Var2 = new a33(z23Var);
                }
                a33Var.c = a33Var2;
            }
            ln1.D(0, length3, bArr6.length);
            z23 z23Var4 = a33Var2.a;
            int i9 = z23Var4.e;
            int i10 = z23Var4.f;
            RoundingMode roundingMode2 = RoundingMode.CEILING;
            StringBuilder sb2 = new StringBuilder(ta20.B(length3, i10) * i9);
            a33Var2.b(sb2, bArr6, length3);
            string = sb2.toString();
        }
        return u.q(new StringBuilder("mdta: key="), this.a, ", value=", string);
    }
}
