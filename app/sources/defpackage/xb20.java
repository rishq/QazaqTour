package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class xb20 extends t33 {
    public final Object i;

    public xb20(s39 s39Var, Object obj) {
        super(Collections.EMPTY_LIST);
        k(s39Var);
        this.i = obj;
    }

    @Override // defpackage.t33
    public final float c() {
        return 1.0f;
    }

    @Override // defpackage.t33
    public final Object f() {
        s39 s39Var = this.e;
        Object obj = this.i;
        float f = this.d;
        return s39Var.E(0.0f, 0.0f, obj, obj, f, f, f);
    }

    @Override // defpackage.t33
    public final Object g(iih iihVar, float f) {
        return f();
    }

    @Override // defpackage.t33
    public final void i() {
        if (this.e != null) {
            super.i();
        }
    }

    @Override // defpackage.t33
    public final void j(float f) {
        this.d = f;
    }
}
