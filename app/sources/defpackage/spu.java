package defpackage;

import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class spu {
    public final LinkedHashMap a;
    public final zt9 b;

    public spu() {
        this.a = new LinkedHashMap();
        this.b = new zt9((byte) 24);
    }

    public final g1s a(String str) {
        zt9 zt9Var = this.b;
        return zt9Var.m().containsKey(str) ? oo3.s(zt9Var.n(str)) : zt9Var.s(str);
    }

    public final void b(String str) {
        this.b.L(str);
        fbu.u(this.a.remove(str));
    }

    public final void c(Object obj, String str) {
        if (!vpu.a(obj)) {
            obj.getClass();
            bwm.t("Can't put value with type ", obj.getClass(), " into saved state");
            return;
        }
        Object obj2 = this.a.get(str);
        mgl mglVar = obj2 instanceof mgl ? (mgl) obj2 : null;
        if (mglVar != null) {
            mglVar.k(obj);
        }
        this.b.P(obj, str);
    }

    public spu(bqj bqjVar) {
        this.a = new LinkedHashMap();
        this.b = new zt9(bqjVar);
    }
}
