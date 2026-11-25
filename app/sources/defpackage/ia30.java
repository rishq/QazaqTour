package defpackage;

import java.util.Collections;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ia30 {
    public final jal a;
    public final short b;
    public final nyq c;
    public final r96 d;
    public final r96 e;
    public al5 f;

    /* JADX WARN: Multi-variable type inference failed */
    public ia30(jal jalVar, nyq nyqVar, r96 r96Var, r96 r96Var2, int i) {
        this.a = jalVar;
        if (nyqVar == null) {
            this.c = new k530((byte) 2);
        } else {
            this.c = nyqVar;
        }
        this.d = r96Var;
        this.e = r96Var2;
        this.b = i;
    }

    public final void a() {
        al5 al5Var = this.f;
        if (al5Var != null) {
            al5Var.dispose();
            this.f = null;
        }
    }

    public final void b() {
        r96 r96Var = this.d;
        if (r96Var != null) {
            try {
                r96Var.accept(this.a);
            } catch (Exception e) {
                y.b("WorkerMonitor", "Error during refresh", e);
            }
        }
        r96 r96Var2 = this.e;
        if (r96Var2 != null) {
            try {
                r96Var2.accept(Collections.EMPTY_LIST);
            } catch (Exception e2) {
                y.b("WorkerMonitor", "Error during refresh", e2);
            }
        }
    }

    public final void c() {
        al5 al5Var = this.f;
        if (al5Var == null || al5Var.c) {
            this.f = new al5();
        }
        this.f.a(this.a.o.h(this.c).d(this.b).h(new k530((byte) 1)).j(tvu.e).n(new qo4(this, (byte) 7), new pnk("WorkerMonitor", "Error being handled by logging handler", (byte) 1), cn1.e, aid.INSTANCE));
    }

    public ia30(jal jalVar, nyq nyqVar, r96 r96Var, wyj wyjVar) {
        this(jalVar, nyqVar, r96Var, wyjVar, 200);
    }
}
