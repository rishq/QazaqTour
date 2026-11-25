package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class t0i implements nzh {
    public final int a;
    public final List b;
    public final boolean c;
    public final yy d;
    public final ja3 e;
    public final huh f;
    public final int g;
    public final int h;
    public final int i;
    public final long j;
    public final Object k;
    public final Object l;
    public final fzh m;
    public final long n;
    public int o;
    public final int p;
    public final int q;
    public final int r;
    public boolean s;
    public int t = Level.ALL_INT;
    public int u;
    public int v;
    public final int[] w;

    public t0i(int i, List list, boolean z, yy yyVar, ja3 ja3Var, huh huhVar, int i2, int i3, int i4, long j, Object obj, Object obj2, fzh fzhVar, long j2) {
        this.a = i;
        this.b = list;
        this.c = z;
        this.d = yyVar;
        this.e = ja3Var;
        this.f = huhVar;
        this.g = i2;
        this.h = i3;
        this.i = i4;
        this.j = j;
        this.k = obj;
        this.l = obj2;
        this.m = fzhVar;
        this.n = j2;
        int size = list.size();
        int i5 = 0;
        int iMax = 0;
        for (int i6 = 0; i6 < size; i6++) {
            jdq jdqVar = (jdq) list.get(i6);
            boolean z2 = this.c;
            i5 += z2 ? jdqVar.c : jdqVar.b;
            iMax = Math.max(iMax, !z2 ? jdqVar.c : jdqVar.b);
        }
        this.p = i5;
        int i7 = i5 + this.i;
        this.q = i7 >= 0 ? i7 : 0;
        this.r = iMax;
        this.w = new int[this.b.size() * 2];
    }

    @Override // defpackage.nzh
    public final int a() {
        return this.b.size();
    }

    @Override // defpackage.nzh
    public final int b() {
        return 1;
    }

    @Override // defpackage.nzh
    public final long c() {
        return this.n;
    }

    @Override // defpackage.nzh
    public final boolean d() {
        return this.c;
    }

    @Override // defpackage.nzh
    public final void e(int i, int i2, int i3, int i4) {
        m(i, i3, i4);
    }

    @Override // defpackage.nzh
    public final int f() {
        return this.q;
    }

    @Override // defpackage.nzh
    public final Object g(int i) {
        return ((jdq) this.b.get(i)).r();
    }

    @Override // defpackage.nzh
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.nzh
    public final Object getKey() {
        return this.k;
    }

    @Override // defpackage.nzh
    public final void h() {
        this.s = true;
    }

    @Override // defpackage.nzh
    public final long i(int i) {
        if (i == 0 && this.b.size() == 0) {
            int i2 = this.o;
            return this.c ? ((long) i2) & 4294967295L : ((long) i2) << 32;
        }
        int i3 = i * 2;
        int[] iArr = this.w;
        return (((long) iArr[i3 + 1]) & 4294967295L) | (((long) iArr[i3]) << 32);
    }

    @Override // defpackage.nzh
    public final int j() {
        return 0;
    }

    public final int k(long j) {
        return (int) (this.c ? j & 4294967295L : j >> 32);
    }

    public final void l(idq idqVar, boolean z) {
        m4f m4fVarC;
        if (this.t == Integer.MIN_VALUE) {
            jmg.a("position() should be called first");
        }
        List list = this.b;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jdq jdqVar = (jdq) list.get(i);
            int i2 = this.u;
            boolean z2 = this.c;
            int i3 = i2 - (z2 ? jdqVar.c : jdqVar.b);
            int i4 = this.v;
            long jI = i(i);
            zyh zyhVarA = this.m.a(i, this.k);
            if (zyhVarA != null) {
                if (z) {
                    zyhVarA.j(jI);
                } else {
                    if (!mug.b(zyhVarA.d(), 9223372034707292159L)) {
                        jI = zyhVarA.d();
                    }
                    long jD = mug.d(jI, zyhVarA.e());
                    if ((k(jI) <= i3 && k(jD) <= i3) || (k(jI) >= i4 && k(jD) >= i4)) {
                        zyhVarA.b();
                    }
                    jI = jD;
                }
                m4fVarC = zyhVarA.c();
            } else {
                m4fVarC = null;
            }
            long jD2 = mug.d(jI, this.j);
            if (!z && zyhVarA != null) {
                zyhVarA.i(jD2);
            }
            if (z2) {
                if (m4fVarC != null) {
                    idqVar.g(jdqVar);
                    jdqVar.h0(mug.d(jD2, jdqVar.f), 0.0f, m4fVarC);
                } else {
                    idq.A(idqVar, jdqVar, jD2);
                }
            } else if (m4fVarC == null) {
                idq.w(idqVar, jdqVar, jD2);
            } else if (idqVar.d() == huh.Ltr || idqVar.f() == 0) {
                idqVar.g(jdqVar);
                jdqVar.h0(mug.d(jD2, jdqVar.f), 0.0f, m4fVarC);
            } else {
                long jF = ((long) ((idqVar.f() - jdqVar.b) - ((int) (jD2 >> 32)))) << 32;
                idqVar.g(jdqVar);
                jdqVar.h0(mug.d((((long) ((int) (jD2 & 4294967295L))) & 4294967295L) | jF, jdqVar.f), 0.0f, m4fVarC);
            }
        }
    }

    public final void m(int i, int i2, int i3) {
        int i4;
        this.o = i;
        boolean z = this.c;
        this.t = z ? i3 : i2;
        List list = this.b;
        int size = list.size();
        for (int i5 = 0; i5 < size; i5++) {
            jdq jdqVar = (jdq) list.get(i5);
            int i6 = i5 * 2;
            int[] iArr = this.w;
            if (z) {
                yy yyVar = this.d;
                if (yyVar == null) {
                    throw d6e.x("null horizontalAlignment when isVertical == true");
                }
                iArr[i6] = ((ia3) yyVar).a(jdqVar.b, i2, this.f);
                iArr[i6 + 1] = i;
                i4 = jdqVar.c;
            } else {
                iArr[i6] = i;
                int i7 = i6 + 1;
                ja3 ja3Var = this.e;
                if (ja3Var == null) {
                    throw d6e.x("null verticalAlignment when isVertical == false");
                }
                iArr[i7] = ja3Var.a(jdqVar.c, i3);
                i4 = jdqVar.b;
            }
            i += i4;
        }
        this.u = -this.g;
        this.v = this.t + this.h;
    }
}
