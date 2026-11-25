package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class au60 implements qu60 {
    public final vn60 a;

    public au60(vn60 vn60Var) {
        this.a = vn60Var;
    }

    @Override // defpackage.qu60
    public final boolean a(Object obj) {
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.qu60
    public final dr60 b() {
        vn60 vn60Var = this.a;
        if (vn60Var instanceof dr60) {
            return (dr60) ((dr60) vn60Var).c(4);
        }
        cr60 cr60Var = (cr60) ((dr60) vn60Var).c(5);
        boolean zL = cr60Var.c.l();
        dr60 dr60Var = cr60Var.c;
        if (!zL) {
            return dr60Var;
        }
        dr60Var.j();
        return cr60Var.c;
    }

    @Override // defpackage.qu60
    public final boolean c(dr60 dr60Var, dr60 dr60Var2) {
        return dr60Var.zzb.equals(dr60Var2.zzb);
    }

    @Override // defpackage.qu60
    public final void d(Object obj) {
        dv60 dv60Var = ((dr60) obj).zzb;
        if (dv60Var.e) {
            dv60Var.e = false;
        }
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.qu60
    public final void e(Object obj, byte[] bArr, int i, int i2, u42 u42Var) {
        dr60 dr60Var = (dr60) obj;
        if (dr60Var.zzb == dv60.f) {
            dr60Var.zzb = dv60.e();
        }
        throw jwo.i(obj);
    }

    @Override // defpackage.qu60
    public final int f(dr60 dr60Var) {
        return dr60Var.zzb.hashCode();
    }

    @Override // defpackage.qu60
    public final int g(dr60 dr60Var) {
        dv60 dv60Var = dr60Var.zzb;
        int i = dv60Var.d;
        if (i != -1) {
            return i;
        }
        int iM = 0;
        for (int i2 = 0; i2 < dv60Var.a; i2++) {
            int i3 = dv60Var.b[i2] >>> 3;
            iM += rp60.m(3, (yo60) dv60Var.c[i2]) + n830.t(i3, rp60.t(16), rp60.t(8) << 1);
        }
        dv60Var.d = iM;
        return iM;
    }

    @Override // defpackage.qu60
    public final void h(Object obj, w030 w030Var) {
        fbu.u(obj);
        throw null;
    }

    @Override // defpackage.qu60
    public final void i(Object obj, Object obj2) {
        ml6.U(obj, obj2);
    }
}
