package defpackage;

import ch.qos.logback.classic.Level;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qwh implements nzh {
    public final int a;
    public final Object b;
    public final int c;
    public final huh d;
    public final int e;
    public final int f;
    public final List g;
    public final long h;
    public final Object i;
    public final fzh j;
    public final long k;
    public final int l;
    public final int m;
    public final int n;
    public final int o;
    public int p = Level.ALL_INT;
    public int q;
    public int r;
    public final long s;
    public long t;
    public int u;
    public int v;
    public boolean w;

    public qwh(int i, Object obj, int i2, int i3, huh huhVar, int i4, int i5, List list, long j, Object obj2, fzh fzhVar, long j2, int i6, int i7) {
        this.a = i;
        this.b = obj;
        this.c = i2;
        this.d = huhVar;
        this.e = i4;
        this.f = i5;
        this.g = list;
        this.h = j;
        this.i = obj2;
        this.j = fzhVar;
        this.k = j2;
        this.l = i6;
        this.m = i7;
        int size = list.size();
        int iMax = 0;
        for (int i8 = 0; i8 < size; i8++) {
            iMax = Math.max(iMax, ((jdq) list.get(i8)).c);
        }
        this.n = iMax;
        int i9 = i3 + iMax;
        this.o = i9 >= 0 ? i9 : 0;
        this.s = (((long) this.c) << 32) | (((long) iMax) & 4294967295L);
        this.t = 0L;
        this.u = -1;
        this.v = -1;
    }

    @Override // defpackage.nzh
    public final int a() {
        return this.g.size();
    }

    @Override // defpackage.nzh
    public final int b() {
        return this.m;
    }

    @Override // defpackage.nzh
    public final long c() {
        return this.k;
    }

    @Override // defpackage.nzh
    public final boolean d() {
        return true;
    }

    @Override // defpackage.nzh
    public final void e(int i, int i2, int i3, int i4) {
        l(i, i2, i3, i4, -1, -1);
    }

    @Override // defpackage.nzh
    public final int f() {
        return this.o;
    }

    @Override // defpackage.nzh
    public final Object g(int i) {
        return ((jdq) this.g.get(i)).r();
    }

    @Override // defpackage.nzh
    public final int getIndex() {
        return this.a;
    }

    @Override // defpackage.nzh
    public final Object getKey() {
        return this.b;
    }

    @Override // defpackage.nzh
    public final void h() {
        this.w = true;
    }

    @Override // defpackage.nzh
    public final long i(int i) {
        return this.t;
    }

    @Override // defpackage.nzh
    public final int j() {
        return this.l;
    }

    public final void k(idq idqVar, boolean z) {
        m4f m4fVar;
        if (this.p == Integer.MIN_VALUE) {
            jmg.a("position() should be called first");
        }
        List list = this.g;
        int size = list.size();
        for (int i = 0; i < size; i++) {
            jdq jdqVar = (jdq) list.get(i);
            int i2 = this.q - jdqVar.c;
            int i3 = this.r;
            long j = this.t;
            zyh zyhVarA = this.j.a(i, this.b);
            if (zyhVarA != null) {
                if (z) {
                    zyhVarA.r = j;
                } else {
                    long jD = mug.d(!mug.b(zyhVarA.r, 9223372034707292159L) ? zyhVarA.r : j, zyhVarA.e());
                    int i4 = (int) (j & 4294967295L);
                    if ((i4 <= i2 && ((int) (jD & 4294967295L)) <= i2) || (i4 >= i3 && ((int) (jD & 4294967295L)) >= i3)) {
                        zyhVarA.b();
                    }
                    j = jD;
                }
                m4fVar = zyhVarA.n;
            } else {
                m4fVar = null;
            }
            long jD2 = mug.d(j, this.h);
            if (!z && zyhVarA != null) {
                zyhVarA.m = jD2;
            }
            if (m4fVar != null) {
                idqVar.g(jdqVar);
                jdqVar.h0(mug.d(jD2, jdqVar.f), 0.0f, m4fVar);
            } else {
                idq.A(idqVar, jdqVar, jD2);
            }
        }
    }

    public final void l(int i, int i2, int i3, int i4, int i5, int i6) {
        this.p = i4;
        if (this.d == huh.Rtl) {
            i2 = (i3 - i2) - this.c;
        }
        this.t = (((long) i2) << 32) | (((long) i) & 4294967295L);
        this.u = i5;
        this.v = i6;
        this.q = -this.e;
        this.r = i4 + this.f;
    }
}
