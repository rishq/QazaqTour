package defpackage;

import com.google.android.gms.internal.play_billing.zzhg;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class rr50 implements Cloneable {
    public final ot50 b;
    public ot50 c;

    public rr50(ot50 ot50Var) {
        this.b = ot50Var;
        if (ot50Var.s()) {
            k530.l("Default instance must be immutable.");
            throw null;
        }
        this.c = ot50Var.k();
    }

    public final ot50 a() {
        boolean zS = this.c.s();
        ot50 ot50Var = this.c;
        if (zS) {
            ot50Var.o();
            ot50Var = this.c;
        }
        if (ot50Var.g()) {
            return ot50Var;
        }
        throw new zzhg();
    }

    public final void b() {
        if (this.c.s()) {
            return;
        }
        ot50 ot50VarK = this.b.k();
        jf60.a().b(ot50VarK.getClass()).b(ot50VarK, this.c);
        this.c = ot50VarK;
    }

    public final Object clone() {
        rr50 rr50Var = (rr50) this.b.e(5);
        boolean zS = this.c.s();
        ot50 ot50Var = this.c;
        if (zS) {
            ot50Var.o();
            ot50Var = this.c;
        }
        rr50Var.c = ot50Var;
        return rr50Var;
    }
}
