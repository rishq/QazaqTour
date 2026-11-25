package defpackage;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import io.netty.util.internal.StringUtil;
import java.util.Arrays;
import org.jsoup.helper.ValidationException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class qxy {
    public static final char[] t;
    public static final int[] u;
    public final vi4 a;
    public final g0a b;
    public g0z c = g0z.Data;
    public x0 d = null;
    public boolean e = false;
    public String f = null;
    public final StringBuilder g = new StringBuilder(1024);
    public final StringBuilder h = new StringBuilder(1024);
    public final ixy i;
    public final hxy j;
    public jxy k;
    public final dxy l;
    public final fxy m;
    public final exy n;
    public String o;
    public String p;
    public int q;
    public final int[] r;
    public final int[] s;

    static {
        char[] cArr = {'\t', '\n', StringUtil.CARRIAGE_RETURN, '\f', ' ', '<', '&'};
        t = cArr;
        u = new int[]{8364, 129, 8218, 402, 8222, 8230, 8224, 8225, 710, 8240, 352, 8249, 338, 141, 381, 143, SyslogConstants.LOG_LOCAL2, 8216, 8217, 8220, 8221, 8226, 8211, 8212, 732, 8482, 353, 8250, 339, 157, 382, 376};
        Arrays.sort(cArr);
    }

    public qxy(vi4 vi4Var, g0a g0aVar) {
        ixy ixyVar = new ixy();
        this.i = ixyVar;
        this.j = new hxy();
        this.k = ixyVar;
        this.l = new dxy();
        this.m = new fxy();
        this.n = new exy();
        this.q = -1;
        this.r = new int[1];
        this.s = new int[2];
        this.a = vi4Var;
        this.b = g0aVar;
    }

    public final void a(g0z g0zVar) {
        p(g0zVar);
        this.a.a();
    }

    public final void b(String str, Object... objArr) {
        g0a g0aVar = this.b;
        if (g0aVar.d()) {
            String str2 = String.format("Invalid character reference: ".concat(str), objArr);
            ssg ssgVar = new ssg();
            vi4 vi4Var = this.a;
            vi4Var.getClass();
            ssgVar.b = vi4Var.m();
            ssgVar.c = str2;
            g0aVar.add(ssgVar);
        }
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0191  */
    /* JADX WARN: Code duplicated, block: B:101:0x0196  */
    /* JADX WARN: Code duplicated, block: B:120:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:123:0x01e3  */
    /* JADX WARN: Code duplicated, block: B:124:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:126:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:127:0x0200  */
    /* JADX WARN: Code duplicated, block: B:129:0x0203  */
    /* JADX WARN: Code duplicated, block: B:130:0x0207  */
    /* JADX WARN: Code duplicated, block: B:132:0x020a  */
    /* JADX WARN: Code duplicated, block: B:134:0x020f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:135:0x0211 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:136:0x0212  */
    /* JADX WARN: Code duplicated, block: B:140:0x0223  */
    /* JADX WARN: Code duplicated, block: B:14:0x0032  */
    /* JADX WARN: Code duplicated, block: B:16:0x003c  */
    /* JADX WARN: Code duplicated, block: B:19:0x005a  */
    /* JADX WARN: Code duplicated, block: B:21:0x0062  */
    /* JADX WARN: Code duplicated, block: B:35:0x0090  */
    /* JADX WARN: Code duplicated, block: B:45:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:49:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:52:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:70:0x0114  */
    /* JADX WARN: Code duplicated, block: B:72:0x0127  */
    /* JADX WARN: Code duplicated, block: B:94:0x017e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0183  */
    /* JADX WARN: Code duplicated, block: B:98:0x0187  */
    public final int[] c(Character ch2, boolean z) {
        boolean zP;
        int[] iArr;
        int i;
        int i2;
        String strC;
        boolean zR;
        lpa lpaVar;
        int iBinarySearch;
        int i3;
        String str;
        int[] iArr2;
        lpa lpaVar2;
        int iBinarySearch2;
        int i4;
        char c;
        char c2;
        lpa lpaVar3;
        int iBinarySearch3;
        int i5;
        char c3;
        char c4;
        boolean zQ;
        int i6;
        String strC2;
        char c5;
        int i7;
        int iIntValue;
        int i8;
        char c6;
        vi4 vi4Var = this.a;
        if (!vi4Var.n() && (ch2 == null || ch2.charValue() != vi4Var.l())) {
            vi4Var.b();
            if (vi4Var.n()) {
                if (vi4Var.c - vi4Var.e < 1024) {
                    vi4Var.d = 0;
                }
                vi4Var.b();
                vi4Var.g = vi4Var.e;
                zP = vi4Var.p("#");
                iArr = this.r;
                if (zP) {
                    zQ = vi4Var.q("X");
                    if (zQ) {
                        vi4Var.b();
                        int i9 = vi4Var.e;
                        while (true) {
                            i8 = vi4Var.e;
                            if (i8 >= vi4Var.c) {
                                break;
                            }
                            break;
                            vi4Var.e = i8 + 1;
                        }
                        strC2 = vi4.c(vi4Var.a, vi4Var.h, i9, i8 - i9);
                    } else {
                        vi4Var.b();
                        int i10 = vi4Var.e;
                        while (true) {
                            i6 = vi4Var.e;
                            if (i6 >= vi4Var.c) {
                                break;
                            }
                            break;
                            vi4Var.e = i6 + 1;
                        }
                        strC2 = vi4.c(vi4Var.a, vi4Var.h, i10, i6 - i10);
                    }
                    if (strC2.length() == 0) {
                        b("numeric reference with no numerals", new Object[0]);
                        vi4Var.x();
                        return null;
                    }
                    vi4Var.g = -1;
                    if (!vi4Var.p(";")) {
                        b("missing semicolon on [&#%s]", strC2);
                    }
                    if (zQ) {
                        i7 = 16;
                    } else {
                        i7 = 10;
                    }
                    iIntValue = Integer.valueOf(strC2, i7).intValue();
                    if (iIntValue != -1) {
                        b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                        iArr[0] = 65533;
                    } else {
                        b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                        iArr[0] = 65533;
                    }
                    return iArr;
                }
                vi4Var.b();
                int i11 = vi4Var.e;
                while (true) {
                    i = vi4Var.e;
                    if (i >= vi4Var.c) {
                        break;
                    }
                    break;
                    break;
                    vi4Var.e++;
                }
                while (true) {
                    i2 = vi4Var.e;
                    if (i2 < vi4Var.c) {
                        break;
                    }
                    vi4Var.e = i2 + 1;
                }
                strC = vi4.c(vi4Var.a, vi4Var.h, i11, i2 - i11);
                zR = vi4Var.r(';');
                char[] cArr = mpa.a;
                lpaVar = lpa.base;
                iBinarySearch = Arrays.binarySearch(lpaVar.b, strC);
                if (iBinarySearch >= 0) {
                    i3 = lpaVar.c[iBinarySearch];
                } else {
                    i3 = -1;
                }
                if (i3 == -1) {
                    lpaVar3 = lpa.extended;
                    iBinarySearch3 = Arrays.binarySearch(lpaVar3.b, strC);
                    if (iBinarySearch3 >= 0) {
                        i5 = lpaVar3.c[iBinarySearch3];
                    } else {
                        i5 = -1;
                    }
                    if (i5 != -1) {
                    }
                    vi4Var.x();
                    if (zR) {
                        b("invalid named reference [%s]", strC);
                    }
                }
                if (!z) {
                }
                vi4Var.g = -1;
                if (!vi4Var.p(";")) {
                    b("missing semicolon on [&%s]", strC);
                }
                str = (String) mpa.b.get(strC);
                iArr2 = this.s;
                if (str != null) {
                    iArr2[0] = str.codePointAt(0);
                    iArr2[1] = str.codePointAt(1);
                    c = 2;
                } else {
                    lpaVar2 = lpa.extended;
                    iBinarySearch2 = Arrays.binarySearch(lpaVar2.b, strC);
                    if (iBinarySearch2 >= 0) {
                        i4 = lpaVar2.c[iBinarySearch2];
                    } else {
                        i4 = -1;
                    }
                    if (i4 != -1) {
                        iArr2[0] = i4;
                        c = 1;
                    } else {
                        c = 0;
                    }
                }
                if (c == 1) {
                    iArr[0] = iArr2[0];
                    return iArr;
                }
                if (c == 2) {
                    return iArr2;
                }
                throw new ValidationException("Unexpected characters returned for ".concat(strC));
            }
            if (Arrays.binarySearch(t, vi4Var.a[vi4Var.e]) < 0) {
                if (vi4Var.c - vi4Var.e < 1024) {
                    vi4Var.d = 0;
                }
                vi4Var.b();
                vi4Var.g = vi4Var.e;
                zP = vi4Var.p("#");
                iArr = this.r;
                if (zP) {
                    zQ = vi4Var.q("X");
                    if (zQ) {
                        vi4Var.b();
                        int i12 = vi4Var.e;
                        while (true) {
                            i8 = vi4Var.e;
                            if (i8 >= vi4Var.c || (((c6 = vi4Var.a[i8]) < '0' || c6 > '9') && ((c6 < 'A' || c6 > 'F') && (c6 < 'a' || c6 > 'f')))) {
                                break;
                            }
                            vi4Var.e = i8 + 1;
                        }
                        strC2 = vi4.c(vi4Var.a, vi4Var.h, i12, i8 - i12);
                    } else {
                        vi4Var.b();
                        int i13 = vi4Var.e;
                        while (true) {
                            i6 = vi4Var.e;
                            if (i6 >= vi4Var.c || (c5 = vi4Var.a[i6]) < '0' || c5 > '9') {
                                break;
                            }
                            vi4Var.e = i6 + 1;
                        }
                        strC2 = vi4.c(vi4Var.a, vi4Var.h, i13, i6 - i13);
                    }
                    if (strC2.length() == 0) {
                        b("numeric reference with no numerals", new Object[0]);
                        vi4Var.x();
                        return null;
                    }
                    vi4Var.g = -1;
                    if (!vi4Var.p(";")) {
                        b("missing semicolon on [&#%s]", strC2);
                    }
                    if (zQ) {
                        i7 = 16;
                    } else {
                        i7 = 10;
                    }
                    try {
                        iIntValue = Integer.valueOf(strC2, i7).intValue();
                    } catch (NumberFormatException unused) {
                        iIntValue = -1;
                    }
                    if (iIntValue != -1 || ((iIntValue >= 55296 && iIntValue <= 57343) || iIntValue > 1114111)) {
                        b("character [%s] outside of valid range", Integer.valueOf(iIntValue));
                        iArr[0] = 65533;
                    } else {
                        if (iIntValue >= 128 && iIntValue < 160) {
                            b("character [%s] is not a valid unicode code point", Integer.valueOf(iIntValue));
                            iIntValue = u[iIntValue - 128];
                        }
                        iArr[0] = iIntValue;
                    }
                    return iArr;
                }
                vi4Var.b();
                int i14 = vi4Var.e;
                while (true) {
                    i = vi4Var.e;
                    if (i >= vi4Var.c || (((c4 = vi4Var.a[i]) < 'A' || c4 > 'Z') && ((c4 < 'a' || c4 > 'z') && !Character.isLetter(c4)))) {
                        break;
                    }
                    vi4Var.e++;
                }
                while (true) {
                    i2 = vi4Var.e;
                    if (i2 < vi4Var.c || (c3 = vi4Var.a[i2]) < '0' || c3 > '9') {
                        break;
                    }
                    vi4Var.e = i2 + 1;
                }
                strC = vi4.c(vi4Var.a, vi4Var.h, i14, i2 - i14);
                zR = vi4Var.r(';');
                char[] cArr2 = mpa.a;
                lpaVar = lpa.base;
                iBinarySearch = Arrays.binarySearch(lpaVar.b, strC);
                if (iBinarySearch >= 0) {
                    i3 = lpaVar.c[iBinarySearch];
                } else {
                    i3 = -1;
                }
                if (i3 == -1) {
                    lpaVar3 = lpa.extended;
                    iBinarySearch3 = Arrays.binarySearch(lpaVar3.b, strC);
                    if (iBinarySearch3 >= 0) {
                        i5 = lpaVar3.c[iBinarySearch3];
                    } else {
                        i5 = -1;
                    }
                    if (i5 != -1 || !zR) {
                        vi4Var.x();
                        if (zR) {
                            b("invalid named reference [%s]", strC);
                        }
                    }
                }
                if (!z && (vi4Var.u() || ((!vi4Var.n() && (c2 = vi4Var.a[vi4Var.e]) >= '0' && c2 <= '9') || vi4Var.s('=', CoreConstants.DASH_CHAR, '_')))) {
                    vi4Var.x();
                    return null;
                }
                vi4Var.g = -1;
                if (!vi4Var.p(";")) {
                    b("missing semicolon on [&%s]", strC);
                }
                str = (String) mpa.b.get(strC);
                iArr2 = this.s;
                if (str != null) {
                    iArr2[0] = str.codePointAt(0);
                    iArr2[1] = str.codePointAt(1);
                    c = 2;
                } else {
                    lpaVar2 = lpa.extended;
                    iBinarySearch2 = Arrays.binarySearch(lpaVar2.b, strC);
                    if (iBinarySearch2 >= 0) {
                        i4 = lpaVar2.c[iBinarySearch2];
                    } else {
                        i4 = -1;
                    }
                    if (i4 != -1) {
                        iArr2[0] = i4;
                        c = 1;
                    } else {
                        c = 0;
                    }
                }
                if (c == 1) {
                    iArr[0] = iArr2[0];
                    return iArr;
                }
                if (c == 2) {
                    return iArr2;
                }
                throw new ValidationException("Unexpected characters returned for ".concat(strC));
            }
        }
        return null;
    }

    public final jxy d(boolean z) {
        jxy jxyVar;
        if (z) {
            jxyVar = this.i;
            jxyVar.x1();
        } else {
            jxyVar = this.j;
            jxyVar.x1();
        }
        this.k = jxyVar;
        return jxyVar;
    }

    public final void e() {
        x0.y1(this.h);
    }

    public final void f(char c) {
        if (this.f == null) {
            this.f = String.valueOf(c);
        } else {
            StringBuilder sb = this.g;
            if (sb.length() == 0) {
                sb.append(this.f);
            }
            sb.append(c);
        }
        this.a.getClass();
    }

    public final void g(x0 x0Var) {
        if (this.e) {
            throw new ValidationException("Must be false");
        }
        this.d = x0Var;
        this.e = true;
        x0Var.getClass();
        vi4 vi4Var = this.a;
        vi4Var.getClass();
        this.q = -1;
        kxy kxyVar = (kxy) x0Var.c;
        if (kxyVar == kxy.StartTag) {
            this.o = ((ixy) x0Var).d;
            this.p = null;
        } else if (kxyVar == kxy.EndTag) {
            hxy hxyVar = (hxy) x0Var;
            if (hxyVar.Z1()) {
                Object[] objArr = {hxyVar.e};
                g0a g0aVar = this.b;
                if (g0aVar.d()) {
                    g0aVar.add(new ssg(vi4Var, "Attributes incorrectly present on end tag [/%s]", objArr));
                }
            }
        }
    }

    public final void h(String str) {
        if (this.f == null) {
            this.f = str;
        } else {
            StringBuilder sb = this.g;
            if (sb.length() == 0) {
                sb.append(this.f);
            }
            sb.append(str);
        }
        this.a.getClass();
    }

    public final void i(StringBuilder sb) {
        if (this.f == null) {
            this.f = sb.toString();
        } else {
            StringBuilder sb2 = this.g;
            if (sb2.length() == 0) {
                sb2.append(this.f);
            }
            sb2.append((CharSequence) sb);
        }
        this.a.getClass();
    }

    public final void j() {
        g(this.n);
    }

    public final void k() {
        g(this.m);
    }

    public final void l() {
        jxy jxyVar = this.k;
        if (jxyVar.h) {
            jxyVar.c2();
        }
        g(this.k);
    }

    public final void m(g0z g0zVar) {
        g0a g0aVar = this.b;
        if (g0aVar.d()) {
            g0aVar.add(new ssg(this.a, "Unexpectedly reached end of file (EOF) in input state [%s]", new Object[]{g0zVar}));
        }
    }

    public final void n(g0z g0zVar) {
        g0a g0aVar = this.b;
        if (g0aVar.d()) {
            vi4 vi4Var = this.a;
            g0aVar.add(new ssg(vi4Var, "Unexpected character '%s' in input state [%s]", new Object[]{Character.valueOf(vi4Var.l()), g0zVar}));
        }
    }

    public final boolean o() {
        return this.o != null && this.k.a2().equalsIgnoreCase(this.o);
    }

    public final void p(g0z g0zVar) {
        int i = pxy.a[g0zVar.ordinal()];
        vi4 vi4Var = this.a;
        if (i == 1) {
            vi4Var.w();
        } else if (i == 2 && this.q == -1) {
            this.q = vi4Var.w();
        }
        this.c = g0zVar;
    }
}
