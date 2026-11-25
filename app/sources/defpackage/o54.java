package defpackage;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o54 implements lq10 {
    public final zgl b;

    public o54(zgl zglVar) {
        this.b = zglVar;
        er2 er2Var = bey.U0;
        Class cls = (Class) zglVar.b(er2Var, null);
        if (cls != null && !cls.equals(hcx.class)) {
            ea20.i("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        zglVar.n(mq10.g1, oq10.STREAM_SHARING);
        zglVar.n(er2Var, hcx.class);
        er2 er2Var2 = bey.T0;
        if (zglVar.b(er2Var2, null) == null) {
            zglVar.n(er2Var2, hcx.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }

    @Override // defpackage.lq10
    public mq10 N() {
        return new icx(ebo.i(this.b));
    }

    @Override // defpackage.c5c
    public zgl r() {
        return this.b;
    }

    public o54() {
        zgl zglVarJ = zgl.j();
        this.b = zglVarJ;
        er2 er2Var = bey.U0;
        Class cls = (Class) zglVarJ.b(er2Var, null);
        if (cls != null && !cls.equals(n54.class)) {
            ea20.i("Invalid target class configuration for ", this, ": ", cls);
            throw null;
        }
        zglVarJ.n(er2Var, n54.class);
        er2 er2Var2 = bey.T0;
        if (zglVarJ.b(er2Var2, null) == null) {
            zglVarJ.n(er2Var2, n54.class.getCanonicalName() + "-" + UUID.randomUUID());
        }
    }
}
