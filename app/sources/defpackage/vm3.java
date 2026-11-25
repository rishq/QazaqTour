package defpackage;

import java.nio.charset.CharacterCodingException;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public class vm3 extends m3 {
    public final gfz f;
    public final char[] g;
    public int h;
    public final di4 i;

    public vm3(gfz gfzVar, char[] cArr, b9h b9hVar) throws CharacterCodingException {
        super(b9hVar);
        this.f = gfzVar;
        this.g = cArr;
        this.h = 128;
        this.i = new di4(cArr);
        D(0);
    }

    public final void D(int i) throws CharacterCodingException {
        di4 di4Var = this.i;
        char[] cArr = di4Var.b;
        if (i != 0) {
            int i2 = this.b;
            System.arraycopy(cArr, i2, cArr, 0, (i2 + i) - i2);
        }
        int i3 = di4Var.c;
        while (i != i3) {
            gfz gfzVar = this.f;
            gfzVar.getClass();
            int iA = ((yi4) gfzVar.c).a(cArr, i, i3 - i);
            if (iA == -1) {
                di4Var.c = Math.min(di4Var.b.length, i);
                this.h = -1;
                break;
            }
            i += iA;
        }
        this.b = 0;
    }

    public final void E() {
        u9h u9hVar = u9h.e;
        u9hVar.getClass();
        char[] cArr = this.g;
        cArr.getClass();
        if (cArr.length == 16384) {
            u9hVar.E(cArr);
            return;
        }
        throw new IllegalArgumentException(("Inconsistent internal invariant: unexpected array size " + cArr.length).toString());
    }

    @Override // defpackage.m3
    public final void b(int i, int i2) {
        this.e.append(this.i.b, i, i2 - i);
    }

    @Override // defpackage.m3
    public boolean c() throws CharacterCodingException {
        n();
        int i = this.b;
        while (true) {
            int iX = x(i);
            if (iX == -1) {
                this.b = iX;
                return false;
            }
            char c = this.i.b[iX];
            if (c != ' ' && c != '\n' && c != '\r' && c != '\t') {
                this.b = iX;
                return m3.t(c);
            }
            i = iX + 1;
        }
    }

    @Override // defpackage.m3
    public final String e() throws CharacterCodingException {
        h('\"');
        int i = this.b;
        di4 di4Var = this.i;
        int i2 = di4Var.c;
        char[] cArr = di4Var.b;
        int i3 = i;
        while (true) {
            if (i3 >= i2) {
                i3 = -1;
                break;
            }
            if (cArr[i3] == '\"') {
                break;
            }
            i3++;
        }
        if (i3 == -1) {
            int iX = x(i);
            int i4 = this.b;
            if (iX != -1) {
                return k(i4, iX, di4Var);
            }
            int i5 = i4 > 0 ? i4 - 1 : i4;
            m3.q(this, d6e.B("Expected quotation mark '\"', but had '", (i4 == di4Var.c || i5 < 0) ? "EOF" : String.valueOf(di4Var.b[i5]), "' instead"), i5, null, 4);
            throw null;
        }
        for (int i6 = i; i6 < i3; i6++) {
            if (cArr[i6] == '\\') {
                return k(this.b, i6, di4Var);
            }
        }
        this.b = i3 + 1;
        return c.i(cArr, i, Math.min(i3, di4Var.c));
    }

    @Override // defpackage.m3
    public byte f() throws CharacterCodingException {
        n();
        int i = this.b;
        while (true) {
            int iX = x(i);
            if (iX == -1) {
                this.b = iX;
                return (byte) 10;
            }
            int i2 = iX + 1;
            byte bK = e78.k(this.i.b[iX]);
            if (bK != 3) {
                this.b = i2;
                return bK;
            }
            i = i2;
        }
    }

    @Override // defpackage.m3
    public void h(char c) throws CharacterCodingException {
        n();
        int i = this.b;
        while (true) {
            int iX = x(i);
            if (iX == -1) {
                this.b = iX;
                C(c);
                throw null;
            }
            int i2 = iX + 1;
            char c2 = this.i.b[iX];
            if (c2 != ' ' && c2 != '\n' && c2 != '\r' && c2 != '\t') {
                this.b = i2;
                if (c2 == c) {
                    return;
                }
                C(c);
                throw null;
            }
            i = i2;
        }
    }

    @Override // defpackage.m3
    public final void n() throws CharacterCodingException {
        int i = this.i.c - this.b;
        if (i > this.h) {
            return;
        }
        D(i);
    }

    @Override // defpackage.m3
    public final CharSequence s() {
        return this.i;
    }

    @Override // defpackage.m3
    public final int x(int i) throws CharacterCodingException {
        di4 di4Var = this.i;
        if (i < di4Var.c) {
            return i;
        }
        this.b = i;
        n();
        return (this.b != 0 || di4Var.length() == 0) ? -1 : 0;
    }

    @Override // defpackage.m3
    public int y() throws CharacterCodingException {
        int iX;
        char c;
        int i = this.b;
        while (true) {
            iX = x(i);
            if (iX == -1 || !((c = this.i.b[iX]) == ' ' || c == '\n' || c == '\r' || c == '\t')) {
                break;
            }
            i = iX + 1;
        }
        this.b = iX;
        return iX;
    }

    @Override // defpackage.m3
    public final String z(int i, int i2) {
        di4 di4Var = this.i;
        return c.i(di4Var.b, i, Math.min(i2, di4Var.c));
    }
}
