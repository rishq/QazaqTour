package defpackage;

import androidx.media3.common.ParserException;
import java.io.EOFException;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class dc0 implements c7c {
    public static final int[] q = {13, 14, 16, 18, 20, 21, 27, 32, 6, 7, 6, 6, 1, 1, 1, 1};
    public static final int[] r = {18, 24, 33, 37, 41, 47, 51, 59, 61, 6, 1, 1, 1, 1, 1, 1};
    public static final byte[] s;
    public static final byte[] t;
    public final eh9 b;
    public boolean c;
    public long d;
    public int e;
    public int f;
    public int h;
    public long i;
    public e7c j;
    public jbz k;
    public jbz l;
    public vav m;
    public boolean n;
    public long o;
    public boolean p;
    public final byte[] a = new byte[1];
    public int g = -1;

    static {
        String str = va20.a;
        Charset charset = StandardCharsets.UTF_8;
        s = "#!AMR\n".getBytes(charset);
        t = "#!AMR-WB\n".getBytes(charset);
    }

    public dc0() {
        eh9 eh9Var = new eh9();
        this.b = eh9Var;
        this.l = eh9Var;
    }

    /* JADX WARN: Code duplicated, block: B:53:0x00e8 A[PHI: r4
  0x00e8: PHI (r4v1 d7c) = (r4v0 d7c), (r4v6 d7c) binds: [B:52:0x00e6, B:55:0x00f4] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:57:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00ff  */
    @Override // defpackage.c7c
    public final int a(d7c d7cVar, s5d s5dVar) throws ParserException {
        d7c d7cVar2;
        int iC;
        int i;
        this.k.getClass();
        String str = va20.a;
        if (d7cVar.getPosition() == 0 && !h(d7cVar)) {
            throw ParserException.a("Could not find AMR header.", null);
        }
        if (!this.p) {
            this.p = true;
            boolean z = this.c;
            String str2 = z ? "audio/amr-wb" : "audio/amr";
            String str3 = z ? "audio/amr-wb" : "audio/3gpp";
            int i2 = z ? 16000 : 8000;
            int i3 = z ? r[8] : q[7];
            jbz jbzVar = this.k;
            nud nudVar = new nud();
            nudVar.n = b4l.n(str2);
            nudVar.o = b4l.n(str3);
            nudVar.p = i3;
            nudVar.I = 1;
            nudVar.K = i2;
            yjx.s(nudVar, jbzVar);
        }
        int i4 = 0;
        if (this.f == 0) {
            try {
                int iG = g(d7cVar);
                this.e = iG;
                this.f = iG;
                int i5 = this.g;
                if (i5 == -1) {
                    d7cVar.getPosition();
                    iG = this.e;
                    this.g = iG;
                    i5 = iG;
                }
                if (i5 == iG) {
                    this.h++;
                }
                vav vavVar = this.m;
                if (vavVar instanceof iig) {
                    iig iigVar = (iig) vavVar;
                    long j = this.i + this.d + 20000;
                    long position = d7cVar.getPosition() + ((long) this.e);
                    oij oijVar = iigVar.b;
                    int i6 = oijVar.a;
                    if (i6 == 0 || j - oijVar.c(i6 - 1) >= 100000) {
                        oij oijVar2 = iigVar.a;
                        oij oijVar3 = iigVar.b;
                        if (oijVar3.a == 0 && j > 0) {
                            oijVar2.a(0L);
                            oijVar3.a(0L);
                        }
                        oijVar2.a(position);
                        oijVar3.a(j);
                    }
                    if (this.n && Math.abs(this.o - j) < 20000) {
                        this.n = false;
                        this.l = this.k;
                    }
                }
                d7cVar2 = d7cVar;
                iC = this.l.c(d7cVar2, this.f, true);
                if (iC == -1) {
                    i4 = -1;
                } else {
                    i = this.f - iC;
                    this.f = i;
                    if (i <= 0) {
                        this.l.a(this.d + this.i, 1, this.e, 0, null);
                        this.d += 20000;
                    }
                }
            } catch (EOFException unused) {
                d7cVar2 = d7cVar;
            }
        } else {
            d7cVar2 = d7cVar;
            iC = this.l.c(d7cVar2, this.f, true);
            if (iC == -1) {
                i4 = -1;
            } else {
                i = this.f - iC;
                this.f = i;
                if (i <= 0) {
                    this.l.a(this.d + this.i, 1, this.e, 0, null);
                    this.d += 20000;
                }
            }
        }
        d7cVar2.getLength();
        if (this.m == null) {
            yw2 yw2Var = new yw2(-9223372036854775807L);
            this.m = yw2Var;
            this.j.m(yw2Var);
        }
        if (i4 == -1) {
            vav vavVar2 = this.m;
            if (vavVar2 instanceof iig) {
                long j2 = this.i + this.d;
                ((iig) vavVar2).c = j2;
                this.j.m(vavVar2);
                this.k.f(j2);
            }
        }
        return i4;
    }

    @Override // defpackage.c7c
    public final boolean b(d7c d7cVar) {
        return h(d7cVar);
    }

    @Override // defpackage.c7c
    public final void c(long j, long j2) {
        this.d = 0L;
        this.e = 0;
        this.f = 0;
        this.o = j2;
        vav vavVar = this.m;
        if (!(vavVar instanceof iig)) {
            if (j == 0 || !(vavVar instanceof y66)) {
                this.i = 0L;
                return;
            } else {
                y66 y66Var = (y66) vavVar;
                this.i = (Math.max(0L, j - y66Var.b) * 8000000) / ((long) y66Var.e);
                return;
            }
        }
        iig iigVar = (iig) vavVar;
        oij oijVar = iigVar.b;
        long jC = oijVar.a == 0 ? -9223372036854775807L : oijVar.c(va20.c(iigVar.a, j));
        this.i = jC;
        if (Math.abs(this.o - jC) < 20000) {
            return;
        }
        this.n = true;
        this.l = this.b;
    }

    @Override // defpackage.c7c
    public final void f(e7c e7cVar) {
        this.j = e7cVar;
        jbz jbzVarI = e7cVar.I(0, 1);
        this.k = jbzVarI;
        this.l = jbzVarI;
        e7cVar.E();
    }

    public final int g(d7c d7cVar) throws ParserException {
        boolean z;
        d7cVar.l();
        byte[] bArr = this.a;
        d7cVar.J(bArr, 0, 1);
        byte b = bArr[0];
        if ((b & 131) > 0) {
            throw ParserException.a("Invalid padding bits for frame header " + ((int) b), null);
        }
        int i = (b >> 3) & 15;
        if (i >= 0 && i <= 15 && (((z = this.c) && (i < 10 || i > 13)) || (!z && (i < 12 || i > 14)))) {
            return z ? r[i] : q[i];
        }
        StringBuilder sb = new StringBuilder("Illegal AMR ");
        sb.append(this.c ? "WB" : "NB");
        sb.append(" frame type ");
        sb.append(i);
        throw ParserException.a(sb.toString(), null);
    }

    public final boolean h(d7c d7cVar) {
        d7cVar.l();
        byte[] bArr = s;
        byte[] bArr2 = new byte[bArr.length];
        d7cVar.J(bArr2, 0, bArr.length);
        if (Arrays.equals(bArr2, bArr)) {
            this.c = false;
            d7cVar.H(bArr.length);
            return true;
        }
        d7cVar.l();
        byte[] bArr3 = t;
        byte[] bArr4 = new byte[bArr3.length];
        d7cVar.J(bArr4, 0, bArr3.length);
        if (!Arrays.equals(bArr4, bArr3)) {
            return false;
        }
        this.c = true;
        d7cVar.H(bArr3.length);
        return true;
    }

    @Override // defpackage.c7c
    public final void release() {
    }
}
