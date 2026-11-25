package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mdf extends t230 {
    public mdf(ldf ldfVar) {
        super(ldfVar);
        ldfVar.d.f();
        ldfVar.e.f();
        this.f = ldfVar.y0;
    }

    @Override // defpackage.q39
    public final void a(q39 q39Var) {
        u39 u39Var = this.h;
        if (u39Var.c && !u39Var.j) {
            u39Var.d((int) ((((u39) u39Var.l.get(0)).g * ((ldf) this.b).u0) + 0.5f));
        }
    }

    @Override // defpackage.t230
    public final void d() {
        w86 w86Var = this.b;
        ldf ldfVar = (ldf) w86Var;
        int i = ldfVar.v0;
        int i2 = ldfVar.w0;
        int i3 = ldfVar.y0;
        u39 u39Var = this.h;
        if (i3 == 1) {
            if (i != -1) {
                u39Var.l.add(w86Var.V.d.h);
                this.b.V.d.h.k.add(u39Var);
                u39Var.f = i;
            } else if (i2 != -1) {
                u39Var.l.add(w86Var.V.d.i);
                this.b.V.d.i.k.add(u39Var);
                u39Var.f = -i2;
            } else {
                u39Var.b = true;
                u39Var.l.add(w86Var.V.d.i);
                this.b.V.d.i.k.add(u39Var);
            }
            m(this.b.d.h);
            m(this.b.d.i);
            return;
        }
        if (i != -1) {
            u39Var.l.add(w86Var.V.e.h);
            this.b.V.e.h.k.add(u39Var);
            u39Var.f = i;
        } else if (i2 != -1) {
            u39Var.l.add(w86Var.V.e.i);
            this.b.V.e.i.k.add(u39Var);
            u39Var.f = -i2;
        } else {
            u39Var.b = true;
            u39Var.l.add(w86Var.V.e.i);
            this.b.V.e.i.k.add(u39Var);
        }
        m(this.b.e.h);
        m(this.b.e.i);
    }

    public final void m(u39 u39Var) {
        u39 u39Var2 = this.h;
        u39Var2.k.add(u39Var);
        u39Var.l.add(u39Var2);
    }
}
