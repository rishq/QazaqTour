package defpackage;

import ch.qos.logback.core.joran.action.ActionConst;
import io.netty.util.internal.StringUtil;
import java.io.EOFException;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vah extends mah {
    public static final cs3 m;
    public static final cs3 n;
    public static final cs3 o;
    public final j1s g;
    public final fm3 h;
    public int i;
    public long j;
    public int k;
    public String l;

    static {
        cs3 cs3Var = cs3.e;
        m = hct.s("'\\");
        n = hct.s("\"\\");
        o = hct.s("{}[]:, \n\t\r\f/\\;#=");
        hct.s("\n\r");
        hct.s("*/");
    }

    public vah(j1s j1sVar) {
        this.c = new int[32];
        this.d = new String[32];
        this.e = new int[32];
        this.i = 0;
        this.g = j1sVar;
        this.h = j1sVar.c;
        q(6);
    }

    public final void B() throws r9h {
        z("Use JsonReader.setLenient(true) to accept malformed JSON");
        throw null;
    }

    /* JADX WARN: Code duplicated, block: B:148:0x01c5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:149:0x01c7  */
    /* JADX WARN: Code duplicated, block: B:162:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:164:0x01e9  */
    /* JADX WARN: Code duplicated, block: B:167:0x01ee  */
    /* JADX WARN: Code duplicated, block: B:172:0x01fa A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:173:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:175:0x0207  */
    /* JADX WARN: Code duplicated, block: B:177:0x020d  */
    /* JADX WARN: Code duplicated, block: B:230:0x0160 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:231:0x01a4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x011f A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:88:0x0120  */
    /* JADX WARN: Code duplicated, block: B:92:0x0132  */
    /* JADX WARN: Code duplicated, block: B:94:0x013b  */
    public final int E() throws r9h, EOFException {
        int i;
        String str;
        String str2;
        long j;
        char cF;
        int i2;
        int i3;
        int i4;
        int i5;
        byte bF;
        int i6;
        int[] iArr = this.c;
        int i7 = this.b - 1;
        int i8 = iArr[i7];
        int i9 = 0;
        fm3 fm3Var = this.h;
        if (i8 == 1) {
            iArr[i7] = 2;
        } else if (i8 == 2) {
            int iQ = Q(true);
            fm3Var.readByte();
            if (iQ != 44) {
                if (iQ == 59) {
                    B();
                    throw null;
                }
                if (iQ == 93) {
                    this.i = 4;
                    return 4;
                }
                z("Unterminated array");
                throw null;
            }
        } else {
            if (i8 == 3 || i8 == 5) {
                iArr[i7] = 4;
                if (i8 == 5) {
                    int iQ2 = Q(true);
                    fm3Var.readByte();
                    if (iQ2 != 44) {
                        if (iQ2 == 59) {
                            B();
                            throw null;
                        }
                        if (iQ2 == 125) {
                            this.i = 2;
                            return 2;
                        }
                        z("Unterminated object");
                        throw null;
                    }
                }
                int iQ3 = Q(true);
                if (iQ3 == 34) {
                    fm3Var.readByte();
                    this.i = 13;
                    return 13;
                }
                if (iQ3 == 39) {
                    fm3Var.readByte();
                    B();
                    throw null;
                }
                if (iQ3 != 125) {
                    B();
                    throw null;
                }
                if (i8 == 5) {
                    z("Expected name");
                    throw null;
                }
                fm3Var.readByte();
                this.i = 2;
                return 2;
            }
            if (i8 == 4) {
                iArr[i7] = 5;
                int iQ4 = Q(true);
                fm3Var.readByte();
                if (iQ4 != 58) {
                    if (iQ4 != 61) {
                        z("Expected ':'");
                        throw null;
                    }
                    B();
                    throw null;
                }
            } else if (i8 == 6) {
                iArr[i7] = 7;
            } else {
                if (i8 == 7) {
                    if (Q(false) == -1) {
                        this.i = 18;
                        return 18;
                    }
                    B();
                    throw null;
                }
                if (i8 == 8) {
                    k530.f("JsonReader is closed");
                    return 0;
                }
            }
        }
        int iQ5 = Q(true);
        if (iQ5 == 34) {
            fm3Var.readByte();
            this.i = 9;
            return 9;
        }
        if (iQ5 == 39) {
            B();
            throw null;
        }
        if (iQ5 != 44 && iQ5 != 59) {
            if (iQ5 == 91) {
                fm3Var.readByte();
                this.i = 3;
                return 3;
            }
            if (iQ5 != 93) {
                if (iQ5 == 123) {
                    fm3Var.readByte();
                    this.i = 1;
                    return 1;
                }
                byte bF2 = fm3Var.f(0L);
                j1s j1sVar = this.g;
                if (bF2 == 116 || bF2 == 84) {
                    i = 5;
                    str2 = "true";
                    str = "TRUE";
                } else {
                    if (bF2 != 102 && bF2 != 70) {
                        if (bF2 == 110 || bF2 == 78) {
                            i = 7;
                            str2 = "null";
                            str = ActionConst.NULL;
                        } else {
                            j = 0;
                            i = 0;
                            i9 = 0;
                        }
                        if (i != 0) {
                            return i;
                        }
                        int i10 = 1;
                        i2 = i9;
                        i3 = i2;
                        int i11 = i3;
                        long j2 = j;
                        while (true) {
                            i4 = i3 + 1;
                            if (j1sVar.request(i4)) {
                                bF = fm3Var.f(i3);
                                if (bF != 43) {
                                    if (bF != 69 || bF == 101) {
                                        i6 = 6;
                                        if (i2 != 2 || i2 == 4) {
                                            i2 = 5;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    } else if (bF == 45) {
                                        i6 = 6;
                                        if (i2 == 0) {
                                            i2 = 1;
                                            i11 = 1;
                                        } else {
                                            if (i2 != 5) {
                                                i5 = i9;
                                            }
                                            i2 = i6;
                                        }
                                        i3 = i4;
                                    } else if (bF != 46) {
                                        if (bF >= 48 && bF <= 57) {
                                            if (i2 == 1 || i2 == 0) {
                                                i6 = 6;
                                                j2 = -(bF - 48);
                                                i2 = 2;
                                            } else {
                                                if (i2 == 2) {
                                                    if (j2 != j) {
                                                        long j3 = (10 * j2) - ((long) (bF - 48));
                                                        i10 &= (j2 > -922337203685477580L || (j2 == -922337203685477580L && j3 < j2)) ? 1 : i9;
                                                        j2 = j3;
                                                    }
                                                } else if (i2 == 3) {
                                                    i2 = 4;
                                                } else {
                                                    i6 = 6;
                                                    if (i2 == 5 || i2 == 6) {
                                                        i2 = 7;
                                                    }
                                                }
                                                i6 = 6;
                                                i3 = i4;
                                            }
                                            i3 = i4;
                                        } else if (!H(bF)) {
                                        }
                                        i5 = i9;
                                    } else {
                                        i6 = 6;
                                        if (i2 == 2) {
                                            i2 = 3;
                                            i3 = i4;
                                        } else {
                                            i5 = i9;
                                        }
                                    }
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (H(fm3Var.f(j))) {
                                        B();
                                        throw null;
                                    }
                                    z("Expected value");
                                    throw null;
                                }
                                i6 = 6;
                                if (i2 != 5) {
                                    i5 = i9;
                                    if (i5 != 0) {
                                        return i5;
                                    }
                                    if (H(fm3Var.f(j))) {
                                        z("Expected value");
                                        throw null;
                                    }
                                    B();
                                    throw null;
                                }
                                i2 = i6;
                                i3 = i4;
                            }
                            if (i2 != 2 && i10 != 0 && ((j2 != Long.MIN_VALUE || i11 != 0) && (j2 != j || i11 == 0))) {
                                if (i11 == 0) {
                                    j2 = -j2;
                                }
                                this.j = j2;
                                fm3Var.skip(i3);
                                i5 = 16;
                                this.i = 16;
                            } else if (i2 != 2 || i2 == 4 || i2 == 7) {
                                this.k = i3;
                                i5 = 17;
                                this.i = 17;
                            } else {
                                i5 = i9;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (H(fm3Var.f(j))) {
                                z("Expected value");
                                throw null;
                            }
                            B();
                            throw null;
                        }
                    }
                    i = 6;
                    str2 = "false";
                    str = "FALSE";
                }
                int length = str2.length();
                j = 0;
                int i12 = 1;
                while (true) {
                    if (i12 >= length) {
                        if (!j1sVar.request(length + 1) || !H(fm3Var.f(length))) {
                            fm3Var.skip(length);
                            this.i = i;
                            break;
                        }
                    } else {
                        int i13 = i12 + 1;
                        if (j1sVar.request(i13) && ((cF = fm3Var.f(i12)) == str2.charAt(i12) || cF == str.charAt(i12))) {
                            i12 = i13;
                        }
                    }
                    i = i9;
                    break;
                }
                if (i != 0) {
                    return i;
                }
                int i14 = 1;
                i2 = i9;
                i3 = i2;
                int i15 = i3;
                long j4 = j;
                while (true) {
                    i4 = i3 + 1;
                    if (j1sVar.request(i4)) {
                        bF = fm3Var.f(i3);
                        if (bF != 43) {
                            if (bF != 69) {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            } else {
                                i6 = 6;
                                if (i2 != 2) {
                                }
                                i2 = 5;
                                i3 = i4;
                            }
                            if (i5 != 0) {
                                return i5;
                            }
                            if (H(fm3Var.f(j))) {
                                z("Expected value");
                                throw null;
                            }
                            B();
                            throw null;
                        }
                        i6 = 6;
                        if (i2 != 5) {
                            i5 = i9;
                            if (i5 != 0) {
                                return i5;
                            }
                            if (H(fm3Var.f(j))) {
                                z("Expected value");
                                throw null;
                            }
                            B();
                            throw null;
                        }
                        i2 = i6;
                        i3 = i4;
                    }
                    if (i2 != 2) {
                        if (i2 != 2) {
                        }
                        this.k = i3;
                        i5 = 17;
                        this.i = 17;
                    } else {
                        if (i2 != 2) {
                        }
                        this.k = i3;
                        i5 = 17;
                        this.i = 17;
                    }
                    if (i5 != 0) {
                        return i5;
                    }
                    if (H(fm3Var.f(j))) {
                        z("Expected value");
                        throw null;
                    }
                    B();
                    throw null;
                }
            }
            if (i8 == 1) {
                fm3Var.readByte();
                this.i = 4;
                return 4;
            }
        }
        if (i8 == 1 || i8 == 2) {
            B();
            throw null;
        }
        z("Unexpected value");
        throw null;
    }

    public final int G(String str, fzq fzqVar) {
        int length = ((String[]) fzqVar.c).length;
        for (int i = 0; i < length; i++) {
            if (str.equals(((String[]) fzqVar.c)[i])) {
                this.i = 0;
                this.d[this.b - 1] = str;
                return i;
            }
        }
        return -1;
    }

    public final boolean H(int i) throws r9h {
        if (i == 9 || i == 10 || i == 12 || i == 13 || i == 32) {
            return false;
        }
        if (i != 35) {
            if (i == 44) {
                return false;
            }
            if (i != 47 && i != 61) {
                if (i == 123 || i == 125 || i == 58) {
                    return false;
                }
                if (i != 59) {
                    switch (i) {
                        case 91:
                        case 93:
                            return false;
                        case 92:
                            break;
                        default:
                            return true;
                    }
                }
            }
        }
        B();
        throw null;
    }

    public final String P() {
        String strR;
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 14) {
            strR = T();
        } else if (iE == 13) {
            strR = R(n);
        } else if (iE == 12) {
            strR = R(m);
        } else {
            if (iE != 15) {
                StringBuilder sb = new StringBuilder("Expected a name but was ");
                sb.append(o());
                i1f.p(sb, f());
                return null;
            }
            strR = this.l;
        }
        this.i = 0;
        this.d[this.b - 1] = strR;
        return strR;
    }

    public final int Q(boolean z) throws r9h, EOFException {
        int i = 0;
        while (true) {
            int i2 = i + 1;
            j1s j1sVar = this.g;
            if (!j1sVar.request(i2)) {
                if (z) {
                    throw new EOFException("End of input");
                }
                return -1;
            }
            long j = i;
            fm3 fm3Var = this.h;
            byte bF = fm3Var.f(j);
            if (bF != 10 && bF != 32 && bF != 13 && bF != 9) {
                fm3Var.skip(j);
                if (bF == 47) {
                    if (j1sVar.request(2L)) {
                        B();
                        throw null;
                    }
                } else if (bF == 35) {
                    B();
                    throw null;
                }
                return bF;
            }
            i = i2;
        }
    }

    public final String R(cs3 cs3Var) throws r9h, EOFException {
        StringBuilder sb = null;
        while (true) {
            long jC = this.g.C(cs3Var);
            if (jC == -1) {
                z("Unterminated string");
                throw null;
            }
            fm3 fm3Var = this.h;
            if (fm3Var.f(jC) != 92) {
                if (sb == null) {
                    String strR = fm3Var.r(jC, Charsets.UTF_8);
                    fm3Var.readByte();
                    return strR;
                }
                sb.append(fm3Var.r(jC, Charsets.UTF_8));
                fm3Var.readByte();
                return sb.toString();
            }
            if (sb == null) {
                sb = new StringBuilder();
            }
            sb.append(fm3Var.r(jC, Charsets.UTF_8));
            fm3Var.readByte();
            sb.append(X());
        }
    }

    public final String T() {
        long jC = this.g.C(o);
        fm3 fm3Var = this.h;
        if (jC == -1) {
            return fm3Var.w();
        }
        fm3Var.getClass();
        return fm3Var.r(jC, Charsets.UTF_8);
    }

    public final char X() throws r9h, EOFException {
        int i;
        j1s j1sVar = this.g;
        if (!j1sVar.request(1L)) {
            z("Unterminated escape sequence");
            throw null;
        }
        fm3 fm3Var = this.h;
        byte b = fm3Var.readByte();
        if (b == 10 || b == 34 || b == 39 || b == 47 || b == 92) {
            return (char) b;
        }
        if (b == 98) {
            return '\b';
        }
        if (b == 102) {
            return '\f';
        }
        if (b == 110) {
            return '\n';
        }
        if (b == 114) {
            return StringUtil.CARRIAGE_RETURN;
        }
        if (b == 116) {
            return '\t';
        }
        if (b != 117) {
            z("Invalid escape sequence: \\" + ((char) b));
            throw null;
        }
        if (!j1sVar.request(4L)) {
            throw new EOFException("Unterminated escape sequence at path ".concat(f()));
        }
        char c = 0;
        for (int i2 = 0; i2 < 4; i2++) {
            byte bF = fm3Var.f(i2);
            char c2 = (char) (c << 4);
            if (bF >= 48 && bF <= 57) {
                i = bF - 48;
            } else if (bF >= 97 && bF <= 102) {
                i = bF - 87;
            } else {
                if (bF < 65 || bF > 70) {
                    z("\\u".concat(fm3Var.r(4L, Charsets.UTF_8)));
                    throw null;
                }
                i = bF - 55;
            }
            c = (char) (i + c2);
        }
        fm3Var.skip(4L);
        return c;
    }

    public final void Y(cs3 cs3Var) throws r9h, EOFException {
        while (true) {
            long jC = this.g.C(cs3Var);
            if (jC == -1) {
                z("Unterminated string");
                throw null;
            }
            fm3 fm3Var = this.h;
            if (fm3Var.f(jC) != 92) {
                fm3Var.skip(jC + 1);
                return;
            } else {
                fm3Var.skip(jC + 1);
                X();
            }
        }
    }

    @Override // defpackage.mah
    public final void a() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 3) {
            q(1);
            this.e[this.b - 1] = 0;
            this.i = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_ARRAY but was ");
            sb.append(o());
            i1f.p(sb, f());
        }
    }

    @Override // defpackage.mah
    public final void b() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 1) {
            q(3);
            this.i = 0;
        } else {
            StringBuilder sb = new StringBuilder("Expected BEGIN_OBJECT but was ");
            sb.append(o());
            i1f.p(sb, f());
        }
    }

    @Override // defpackage.mah
    public final void c() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE != 4) {
            StringBuilder sb = new StringBuilder("Expected END_ARRAY but was ");
            sb.append(o());
            i1f.p(sb, f());
        } else {
            int i = this.b;
            this.b = i - 1;
            int[] iArr = this.e;
            int i2 = i - 2;
            iArr[i2] = iArr[i2] + 1;
            this.i = 0;
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() throws EOFException {
        this.i = 0;
        this.c[0] = 8;
        this.b = 1;
        this.h.a();
        this.g.close();
    }

    @Override // defpackage.mah
    public final void e() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE != 2) {
            StringBuilder sb = new StringBuilder("Expected END_OBJECT but was ");
            sb.append(o());
            i1f.p(sb, f());
            return;
        }
        int i = this.b;
        int i2 = i - 1;
        this.b = i2;
        this.d[i2] = null;
        int[] iArr = this.e;
        int i3 = i - 2;
        iArr[i3] = iArr[i3] + 1;
        this.i = 0;
    }

    @Override // defpackage.mah
    public final boolean g() throws r9h, EOFException {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        return (iE == 2 || iE == 4 || iE == 18) ? false : true;
    }

    @Override // defpackage.mah
    public final boolean h() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 5) {
            this.i = 0;
            int[] iArr = this.e;
            int i = this.b - 1;
            iArr[i] = iArr[i] + 1;
            return true;
        }
        if (iE != 6) {
            StringBuilder sb = new StringBuilder("Expected a boolean but was ");
            sb.append(o());
            i1f.p(sb, f());
            return false;
        }
        this.i = 0;
        int[] iArr2 = this.e;
        int i2 = this.b - 1;
        iArr2[i2] = iArr2[i2] + 1;
        return false;
    }

    @Override // defpackage.mah
    public final double i() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 16) {
            this.i = 0;
            int[] iArr = this.e;
            int i = this.b - 1;
            iArr[i] = iArr[i] + 1;
            return this.j;
        }
        if (iE == 17) {
            long j = this.k;
            fm3 fm3Var = this.h;
            fm3Var.getClass();
            this.l = fm3Var.r(j, Charsets.UTF_8);
        } else if (iE == 9) {
            this.l = R(n);
        } else if (iE == 8) {
            this.l = R(m);
        } else if (iE == 10) {
            this.l = T();
        } else if (iE != 11) {
            StringBuilder sb = new StringBuilder("Expected a double but was ");
            sb.append(o());
            i1f.p(sb, f());
            return 0.0d;
        }
        this.i = 11;
        try {
            double d = Double.parseDouble(this.l);
            if (Double.isNaN(d) || Double.isInfinite(d)) {
                StringBuilder sbT = rr4.t("JSON forbids NaN and infinities: ", d, " at path ");
                sbT.append(f());
                throw new r9h(sbT.toString());
            }
            this.l = null;
            this.i = 0;
            int[] iArr2 = this.e;
            int i2 = this.b - 1;
            iArr2[i2] = iArr2[i2] + 1;
            return d;
        } catch (NumberFormatException unused) {
            throw new cl5("Expected a double but was " + this.l + " at path " + f(), (byte) 2);
        }
    }

    @Override // defpackage.mah
    public final int j() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 16) {
            long j = this.j;
            int i = (int) j;
            if (j == i) {
                this.i = 0;
                int[] iArr = this.e;
                int i2 = this.b - 1;
                iArr[i2] = iArr[i2] + 1;
                return i;
            }
            throw new cl5("Expected an int but was " + this.j + " at path " + f(), (byte) 2);
        }
        if (iE == 17) {
            long j2 = this.k;
            fm3 fm3Var = this.h;
            fm3Var.getClass();
            this.l = fm3Var.r(j2, Charsets.UTF_8);
        } else if (iE == 9 || iE == 8) {
            String strR = iE == 9 ? R(n) : R(m);
            this.l = strR;
            try {
                int i3 = Integer.parseInt(strR);
                this.i = 0;
                int[] iArr2 = this.e;
                int i4 = this.b - 1;
                iArr2[i4] = iArr2[i4] + 1;
                return i3;
            } catch (NumberFormatException unused) {
            }
        } else if (iE != 11) {
            StringBuilder sb = new StringBuilder("Expected an int but was ");
            sb.append(o());
            i1f.p(sb, f());
            return 0;
        }
        this.i = 11;
        try {
            double d = Double.parseDouble(this.l);
            int i5 = (int) d;
            if (i5 == d) {
                this.l = null;
                this.i = 0;
                int[] iArr3 = this.e;
                int i6 = this.b - 1;
                iArr3[i6] = iArr3[i6] + 1;
                return i5;
            }
            throw new cl5("Expected an int but was " + this.l + " at path " + f(), (byte) 2);
        } catch (NumberFormatException unused2) {
            throw new cl5("Expected an int but was " + this.l + " at path " + f(), (byte) 2);
        }
    }

    @Override // defpackage.mah
    public final String m() {
        String strR;
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 10) {
            strR = T();
        } else if (iE == 9) {
            strR = R(n);
        } else if (iE == 8) {
            strR = R(m);
        } else if (iE == 11) {
            strR = this.l;
            this.l = null;
        } else if (iE == 16) {
            strR = Long.toString(this.j);
        } else {
            if (iE != 17) {
                StringBuilder sb = new StringBuilder("Expected a string but was ");
                sb.append(o());
                i1f.p(sb, f());
                return null;
            }
            long j = this.k;
            fm3 fm3Var = this.h;
            fm3Var.getClass();
            strR = fm3Var.r(j, Charsets.UTF_8);
        }
        this.i = 0;
        int[] iArr = this.e;
        int i = this.b - 1;
        iArr[i] = iArr[i] + 1;
        return strR;
    }

    @Override // defpackage.mah
    public final lah o() throws r9h, EOFException {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        switch (iE) {
            case 1:
                return lah.BEGIN_OBJECT;
            case 2:
                return lah.END_OBJECT;
            case 3:
                return lah.BEGIN_ARRAY;
            case 4:
                return lah.END_ARRAY;
            case 5:
            case 6:
                return lah.BOOLEAN;
            case 7:
                return lah.NULL;
            case 8:
            case 9:
            case 10:
            case 11:
                return lah.STRING;
            case 12:
            case 13:
            case 14:
            case 15:
                return lah.NAME;
            case 16:
            case 17:
                return lah.NUMBER;
            case 18:
                return lah.END_DOCUMENT;
            default:
                throw new AssertionError();
        }
    }

    @Override // defpackage.mah
    public final int r(fzq fzqVar) {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE < 12 || iE > 15) {
            return -1;
        }
        if (iE == 15) {
            return G(this.l, fzqVar);
        }
        int iT0 = this.g.t0((cbo) fzqVar.d);
        if (iT0 != -1) {
            this.i = 0;
            this.d[this.b - 1] = ((String[]) fzqVar.c)[iT0];
            return iT0;
        }
        String str = this.d[this.b - 1];
        String strP = P();
        int iG = G(strP, fzqVar);
        if (iG == -1) {
            this.i = 15;
            this.l = strP;
            this.d[this.b - 1] = str;
        }
        return iG;
    }

    public final String toString() {
        return "JsonReader(" + this.g + ")";
    }

    @Override // defpackage.mah
    public final void w() {
        int iE = this.i;
        if (iE == 0) {
            iE = E();
        }
        if (iE == 14) {
            long jC = this.g.C(o);
            fm3 fm3Var = this.h;
            if (jC == -1) {
                jC = fm3Var.c;
            }
            fm3Var.skip(jC);
        } else if (iE == 13) {
            Y(n);
        } else if (iE == 12) {
            Y(m);
        } else if (iE != 15) {
            StringBuilder sb = new StringBuilder("Expected a name but was ");
            sb.append(o());
            i1f.p(sb, f());
            return;
        }
        this.i = 0;
        this.d[this.b - 1] = "null";
    }

    @Override // defpackage.mah
    public final void y() {
        int i = 0;
        do {
            int iE = this.i;
            if (iE == 0) {
                iE = E();
            }
            if (iE == 3) {
                q(1);
            } else {
                if (iE == 1) {
                    q(3);
                } else if (iE == 4) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb = new StringBuilder("Expected a value but was ");
                        sb.append(o());
                        i1f.p(sb, f());
                        return;
                    }
                    this.b--;
                } else if (iE == 2) {
                    i--;
                    if (i < 0) {
                        StringBuilder sb2 = new StringBuilder("Expected a value but was ");
                        sb2.append(o());
                        i1f.p(sb2, f());
                        return;
                    }
                    this.b--;
                } else {
                    fm3 fm3Var = this.h;
                    if (iE == 14 || iE == 10) {
                        long jC = this.g.C(o);
                        if (jC == -1) {
                            jC = fm3Var.c;
                        }
                        fm3Var.skip(jC);
                    } else if (iE == 9 || iE == 13) {
                        Y(n);
                    } else if (iE == 8 || iE == 12) {
                        Y(m);
                    } else if (iE == 17) {
                        fm3Var.skip(this.k);
                    } else if (iE == 18) {
                        StringBuilder sb3 = new StringBuilder("Expected a value but was ");
                        sb3.append(o());
                        i1f.p(sb3, f());
                        return;
                    }
                }
                this.i = 0;
            }
            i++;
            this.i = 0;
        } while (i != 0);
        int[] iArr = this.e;
        int i2 = this.b - 1;
        iArr[i2] = iArr[i2] + 1;
        this.d[i2] = "null";
    }
}
