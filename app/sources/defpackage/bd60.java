package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class bd60 implements zg60 {
    public final lb50 a;
    public final l060 b;

    public bd60(l060 l060Var, lb50 lb50Var) {
        dwx dwxVar = fo50.a;
        this.b = l060Var;
        this.a = lb50Var;
    }

    @Override // defpackage.zg60
    public final void a(Object obj) {
        this.b.getClass();
        fm60 fm60Var = ((ot50) obj).zzc;
        if (fm60Var.e) {
            fm60Var.e = false;
        }
        dwx dwxVar = fo50.a;
        throw jwo.i(obj);
    }

    @Override // defpackage.zg60
    public final void b(Object obj, Object obj2) {
        bi60.o(obj, obj2);
    }

    @Override // defpackage.zg60
    public final ot50 c() {
        lb50 lb50Var = this.a;
        if (lb50Var instanceof ot50) {
            return ((ot50) lb50Var).k();
        }
        rr50 rr50Var = (rr50) ((ot50) lb50Var).e(5);
        boolean zS = rr50Var.c.s();
        ot50 ot50Var = rr50Var.c;
        if (!zS) {
            return ot50Var;
        }
        ot50Var.o();
        return rr50Var.c;
    }

    @Override // defpackage.zg60
    public final boolean d(Object obj) {
        throw jwo.i(obj);
    }

    @Override // defpackage.zg60
    public final int e(lb50 lb50Var) {
        fm60 fm60Var = ((ot50) lb50Var).zzc;
        int i = fm60Var.d;
        if (i != -1) {
            return i;
        }
        int iQ = 0;
        for (int i2 = 0; i2 < fm60Var.a; i2++) {
            int i3 = fm60Var.b[i2] >>> 3;
            li50 li50Var = (li50) fm60Var.c[i2];
            int iB = yk50.b(8);
            int iB2 = yk50.b(i3) + yk50.b(16);
            int iB3 = yk50.b(24);
            int iK = li50Var.k();
            iQ += iB + iB + iB2 + n830.q(iK, iK, iB3);
        }
        fm60Var.d = iQ;
        return iQ;
    }

    @Override // defpackage.zg60
    public final boolean f(ot50 ot50Var, ot50 ot50Var2) {
        return ot50Var.zzc.equals(ot50Var2.zzc);
    }

    @Override // defpackage.zg60
    public final void g(Object obj, fe20 fe20Var) {
        throw jwo.i(obj);
    }

    @Override // defpackage.zg60
    public final void h(Object obj, byte[] bArr, int i, int i2, u42 u42Var) {
        ot50 ot50Var = (ot50) obj;
        if (ot50Var.zzc == fm60.f) {
            ot50Var.zzc = fm60.b();
        }
        throw jwo.i(obj);
    }

    @Override // defpackage.zg60
    public final int i(ot50 ot50Var) {
        return ot50Var.zzc.hashCode();
    }
}
