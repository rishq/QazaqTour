package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mi60 implements xi60 {
    public final rg60 a;
    public final evg b;

    public mi60(evg evgVar, rg60 rg60Var) {
        a960 a960Var = kh60.a;
        this.b = evgVar;
        this.a = rg60Var;
    }

    @Override // defpackage.xi60
    public final void a(Object obj) {
        this.b.getClass();
        zi60 zi60Var = ((rh60) obj).zzt;
        if (zi60Var.e) {
            zi60Var.e = false;
        }
        a960 a960Var = kh60.a;
        throw jwo.i(obj);
    }

    @Override // defpackage.xi60
    public final void b(Object obj, Object obj2) {
        yi60.s(obj, obj2);
    }

    @Override // defpackage.xi60
    public final rh60 c() {
        rg60 rg60Var = this.a;
        if (rg60Var instanceof rh60) {
            return ((rh60) rg60Var).p();
        }
        oh60 oh60Var = (oh60) ((rh60) rg60Var).v(qh60.zze, null);
        boolean zU = oh60Var.c.u();
        rh60 rh60Var = oh60Var.c;
        if (!zU) {
            return rh60Var;
        }
        rh60Var.getClass();
        si60.c.a(rh60Var.getClass()).a(rh60Var);
        rh60Var.l();
        return oh60Var.c;
    }

    @Override // defpackage.xi60
    public final void d(Object obj, m13 m13Var, jh60 jh60Var) {
        this.b.getClass();
        evg.V(obj);
        obj.getClass();
        throw new ClassCastException();
    }

    @Override // defpackage.xi60
    public final void e(Object obj, w030 w030Var) {
        throw jwo.i(obj);
    }

    @Override // defpackage.xi60
    public final boolean f(Object obj) {
        throw jwo.i(obj);
    }

    @Override // defpackage.xi60
    public final int g(rh60 rh60Var) {
        return rh60Var.zzt.hashCode();
    }

    @Override // defpackage.xi60
    public final int h(rh60 rh60Var) {
        zi60 zi60Var = rh60Var.zzt;
        int i = zi60Var.d;
        if (i != -1) {
            return i;
        }
        int iS = 0;
        for (int i2 = 0; i2 < zi60Var.a; i2++) {
            int i3 = zi60Var.b[i2] >>> 3;
            bh60 bh60Var = (bh60) zi60Var.c[i2];
            int iB = hh60.b(8);
            int iB2 = hh60.b(i3) + hh60.b(16);
            int iB3 = hh60.b(24);
            int iN = bh60Var.n();
            iS += iB + iB + iB2 + n830.s(iN, iN, iB3);
        }
        zi60Var.d = iS;
        return iS;
    }

    @Override // defpackage.xi60
    public final void i(Object obj, byte[] bArr, int i, int i2, u42 u42Var) {
        rh60 rh60Var = (rh60) obj;
        if (rh60Var.zzt == zi60.f) {
            rh60Var.zzt = zi60.b();
        }
        throw jwo.i(obj);
    }

    @Override // defpackage.xi60
    public final boolean j(rh60 rh60Var, rh60 rh60Var2) {
        return rh60Var.zzt.equals(rh60Var2.zzt);
    }
}
