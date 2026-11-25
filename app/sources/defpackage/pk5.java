package defpackage;

import android.content.Context;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.ranges.a;
import kotlin.text.StringsKt;
import org.slf4j.Marker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pk5 implements vl6, eml, zta, ksx, swc, d0x, tvg, s4n, hdr, ysw {
    public final /* synthetic */ byte b;

    public /* synthetic */ pk5(byte b) {
        this.b = b;
    }

    public static String A(int i, int i2, int i3, String str, String str2, boolean z) {
        int i4 = (i3 & 1) != 0 ? 0 : i;
        int length = (i3 & 2) != 0 ? str.length() : i2;
        boolean z2 = (i3 & 8) != 0 ? false : z;
        boolean z3 = (i3 & 16) == 0;
        boolean z4 = (i3 & 32) == 0;
        boolean z5 = (i3 & 64) == 0;
        str.getClass();
        int iCharCount = i4;
        while (iCharCount < length) {
            int iCodePointAt = str.codePointAt(iCharCount);
            int i5 = 128;
            int i6 = 32;
            if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z5) || StringsKt.M(str2, (char) iCodePointAt) || ((iCodePointAt == 37 && (!z2 || (z3 && !H(iCharCount, length, str)))) || (iCodePointAt == 43 && z4)))) {
                fm3 fm3Var = new fm3();
                fm3Var.X(i4, iCharCount, str);
                fm3 fm3Var2 = null;
                while (iCharCount < length) {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!z2 || (iCodePointAt2 != 9 && iCodePointAt2 != 10 && iCodePointAt2 != 12 && iCodePointAt2 != 13)) {
                        if (iCodePointAt2 == 43 && z4) {
                            fm3Var.Y(z2 ? Marker.ANY_NON_NULL_MARKER : "%2B");
                        } else if (iCodePointAt2 < i6 || iCodePointAt2 == 127 || ((iCodePointAt2 >= i5 && !z5) || StringsKt.M(str2, (char) iCodePointAt2) || (iCodePointAt2 == 37 && (!z2 || (z3 && !H(iCharCount, length, str)))))) {
                            if (fm3Var2 == null) {
                                fm3Var2 = new fm3();
                            }
                            fm3Var2.Z(iCodePointAt2);
                            while (!fm3Var2.x0()) {
                                byte b = fm3Var2.readByte();
                                fm3Var.H(37);
                                char[] cArr = n5g.k;
                                fm3Var.H(cArr[((b & 255) >> 4) & 15]);
                                fm3Var.H(cArr[b & 15]);
                            }
                        } else {
                            fm3Var.Z(iCodePointAt2);
                        }
                    }
                    iCharCount += Character.charCount(iCodePointAt2);
                    i5 = 128;
                    i6 = 32;
                }
                return fm3Var.w();
            }
            iCharCount += Character.charCount(iCodePointAt);
        }
        return str.substring(i4, length);
    }

    public static c410 B(t310 t310Var, z6h z6hVar, s39 s39Var, vmh vmhVar) {
        z6hVar.getClass();
        vmhVar.getClass();
        if (!z6hVar.g()) {
            z6hVar = z6hVar.i(a7h.INFLEXIBLE);
        }
        int i = jzr.a[z6hVar.c().ordinal()];
        if (i == 1) {
            return new d410(vmhVar, sc20.INVARIANT);
        }
        if (i != 2 && i != 3) {
            k530.a();
            return null;
        }
        if (t310Var.s().getAllowsOutPosition()) {
            List parameters = vmhVar.c0().getParameters();
            parameters.getClass();
            return !parameters.isEmpty() ? new d410(vmhVar, sc20.OUT_VARIANCE) : t410.l(t310Var, z6hVar);
        }
        sc20 sc20Var = sc20.INVARIANT;
        int i2 = y69.a;
        z9l z9lVarC = w69.c(t310Var);
        z9lVarC.getClass();
        return new d410(z9lVarC.d().o(), sc20Var);
    }

    public static n5g C(String str) {
        m5g m5gVar = new m5g();
        m5gVar.f(null, str);
        return m5gVar.c();
    }

    public static oqp E(String str, boolean z) {
        str.getClass();
        cs3 cs3Var = e.a;
        fm3 fm3Var = new fm3();
        fm3Var.Y(str);
        return e.d(fm3Var, z);
    }

    public static oqp F(File file) {
        String str = oqp.c;
        file.getClass();
        String string = file.toString();
        string.getClass();
        return E(string, false);
    }

    public static boolean H(int i, int i2, String str) {
        int i3 = i + 2;
        return i3 < i2 && str.charAt(i) == '%' && ua20.r(str.charAt(i + 1)) != -1 && ua20.r(str.charAt(i3)) != -1;
    }

    public static String I(int i, int i2, int i3, String str) {
        int i4;
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = str.length();
        }
        boolean z = (i3 & 4) == 0;
        str.getClass();
        int iCharCount = i;
        while (iCharCount < i2) {
            char cCharAt = str.charAt(iCharCount);
            if (cCharAt == '%' || (cCharAt == '+' && z)) {
                fm3 fm3Var = new fm3();
                fm3Var.X(i, iCharCount, str);
                while (iCharCount < i2) {
                    int iCodePointAt = str.codePointAt(iCharCount);
                    if (iCodePointAt == 37 && (i4 = iCharCount + 2) < i2) {
                        int iR = ua20.r(str.charAt(iCharCount + 1));
                        int iR2 = ua20.r(str.charAt(i4));
                        if (iR == -1 || iR2 == -1) {
                            fm3Var.Z(iCodePointAt);
                            iCharCount += Character.charCount(iCodePointAt);
                        } else {
                            fm3Var.H((iR << 4) + iR2);
                            iCharCount = Character.charCount(iCodePointAt) + i4;
                        }
                    } else if (iCodePointAt == 43 && z) {
                        fm3Var.H(32);
                        iCharCount++;
                    } else {
                        fm3Var.Z(iCodePointAt);
                        iCharCount += Character.charCount(iCodePointAt);
                    }
                }
                return fm3Var.w();
            }
            iCharCount++;
        }
        return str.substring(i, i2);
    }

    public static ArrayList J(String str) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        while (i <= str.length()) {
            int iQ = StringsKt.Q(str, '&', i, 4);
            if (iQ == -1) {
                iQ = str.length();
            }
            int iQ2 = StringsKt.Q(str, '=', i, 4);
            if (iQ2 == -1 || iQ2 > iQ) {
                arrayList.add(str.substring(i, iQ));
                arrayList.add(null);
            } else {
                arrayList.add(str.substring(i, iQ2));
                arrayList.add(str.substring(iQ2 + 1, iQ));
            }
            i = iQ + 1;
        }
        return arrayList;
    }

    public static void K(StringBuilder sb, List list) {
        list.getClass();
        a aVarK = ixr.k(2, ixr.l(0, list.size()));
        int i = aVarK.b;
        int i2 = aVarK.c;
        int i3 = aVarK.d;
        if ((i3 <= 0 || i > i2) && (i3 >= 0 || i2 > i)) {
            return;
        }
        while (true) {
            String str = (String) list.get(i);
            String str2 = (String) list.get(i + 1);
            if (i > 0) {
                sb.append('&');
            }
            sb.append(str);
            if (str2 != null) {
                sb.append('=');
                sb.append(str2);
            }
            if (i == i2) {
                return;
            } else {
                i += i3;
            }
        }
    }

    @Override // defpackage.eml
    public File D() {
        return null;
    }

    public synchronized rt60 G() {
        avc avcVar = avc.a;
        xuc xucVarB = avc.b(y8c.b());
        if (xucVarB == null) {
            return rt60.h.d();
        }
        return xucVarB.e;
    }

    @Override // defpackage.s4n
    public boolean b(n7l n7lVar) {
        return false;
    }

    @Override // defpackage.ksx
    public lsx c(tin tinVar) {
        return new w0e((Context) tinVar.d, (String) tinVar.e, (jsx) tinVar.f, tinVar.b, tinVar.c);
    }

    @Override // defpackage.s4n
    public int d() {
        return 8;
    }

    @Override // defpackage.eml
    public File e() {
        return null;
    }

    @Override // defpackage.eml
    public fq6 f() {
        return null;
    }

    @Override // defpackage.vl6
    public void g(n5g n5gVar, List list) {
        n5gVar.getClass();
    }

    @Override // defpackage.vl6
    public List k(n5g n5gVar) {
        n5gVar.getClass();
        return y9a.b;
    }

    @Override // defpackage.swc
    public String l() {
        return null;
    }

    @Override // defpackage.s4n
    public boolean m(n7l n7lVar) {
        return b0f.y(oo3.m(ln1.y0(n7lVar), false));
    }

    @Override // defpackage.swc
    public byte[] n() {
        return null;
    }

    @Override // defpackage.eml
    public File o() {
        return null;
    }

    @Override // defpackage.eml
    public File p() {
        return null;
    }

    @Override // defpackage.s4n
    public void r(bvh bvhVar, long j, bvf bvfVar, int i, boolean z) {
        xs2 xs2Var = bvhVar.G;
        w4n w4nVar = (w4n) xs2Var.e;
        rdt rdtVar = w4n.O;
        ((w4n) xs2Var.e).n1(w4n.S, w4nVar.f1(j), bvfVar, 1, z);
    }

    @Override // defpackage.eml
    public File t() {
        return null;
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return "Empty";
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return "NO_SOURCE";
            default:
                return super.toString();
        }
    }

    @Override // defpackage.eml
    public File u() {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:22:0x0054  */
    @Override // defpackage.d0x
    public StackTraceElement[] v(StackTraceElement[] stackTraceElementArr) {
        int i;
        switch (this.b) {
            case 17:
                if (stackTraceElementArr.length <= 1024) {
                    return stackTraceElementArr;
                }
                StackTraceElement[] stackTraceElementArr2 = new StackTraceElement[1024];
                System.arraycopy(stackTraceElementArr, 0, stackTraceElementArr2, 0, 512);
                System.arraycopy(stackTraceElementArr, stackTraceElementArr.length - 512, stackTraceElementArr2, 512, 512);
                return stackTraceElementArr2;
            default:
                HashMap map = new HashMap();
                StackTraceElement[] stackTraceElementArr3 = new StackTraceElement[stackTraceElementArr.length];
                int i2 = 0;
                int i3 = 0;
                int i4 = 1;
                while (i2 < stackTraceElementArr.length) {
                    StackTraceElement stackTraceElement = stackTraceElementArr[i2];
                    Integer num = (Integer) map.get(stackTraceElement);
                    if (num == null) {
                        stackTraceElementArr3[i3] = stackTraceElementArr[i2];
                        i3++;
                        i4 = 1;
                        i = i2;
                    }
                    int iIntValue = num.intValue();
                    int i5 = i2 - iIntValue;
                    if (i2 + i5 <= stackTraceElementArr.length) {
                        int i6 = 0;
                        while (true) {
                            if (i6 >= i5) {
                                int iIntValue2 = i2 - num.intValue();
                                if (i4 < 10) {
                                    System.arraycopy(stackTraceElementArr, i2, stackTraceElementArr3, i3, iIntValue2);
                                    i3 += iIntValue2;
                                    i4++;
                                }
                                i = (iIntValue2 - 1) + i2;
                            }
                            if (!stackTraceElementArr[iIntValue + i6].equals(stackTraceElementArr[i2 + i6])) {
                                stackTraceElementArr3[i3] = stackTraceElementArr[i2];
                                i3++;
                                i4 = 1;
                                i = i2;
                            }
                            i6++;
                            break;
                        }
                    } else {
                        stackTraceElementArr3[i3] = stackTraceElementArr[i2];
                        i3++;
                        i4 = 1;
                        i = i2;
                    }
                    break;
                    break;
                    map.put(stackTraceElement, Integer.valueOf(i2));
                    i2 = i + 1;
                }
                StackTraceElement[] stackTraceElementArr4 = new StackTraceElement[i3];
                System.arraycopy(stackTraceElementArr3, 0, stackTraceElementArr4, 0, i3);
                return i3 < stackTraceElementArr.length ? stackTraceElementArr4 : stackTraceElementArr;
        }
    }

    @Override // defpackage.s4n
    public boolean w(bvf bvfVar, bvh bvhVar) {
        return false;
    }

    @Override // defpackage.s4n
    public boolean x(bvh bvhVar) {
        whv whvVarY = bvhVar.y();
        boolean z = false;
        if (whvVarY != null && whvVarY.e) {
            z = true;
        }
        return !z;
    }

    @Override // defpackage.swc
    public void a() {
    }

    @Override // defpackage.hdr
    public void h() {
    }

    @Override // defpackage.swc
    public void s() {
    }

    @Override // defpackage.zta
    public void y(fw3 fw3Var) {
    }

    @Override // defpackage.hdr
    public void i(int i, Object obj) {
    }

    @Override // defpackage.zta
    public void q(x9l x9lVar, ArrayList arrayList) {
    }

    @Override // defpackage.swc
    public void z(long j, String str) {
    }
}
