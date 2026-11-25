package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class w550 implements s540 {
    public final /* synthetic */ String b;
    public final /* synthetic */ x550 c;

    public w550(x550 x550Var, String str) {
        this.b = str;
        this.c = x550Var;
    }

    @Override // defpackage.s540
    public final void H(r540 r540Var) {
        if (!((Boolean) qb40.d.c.a(xa40.I1)).booleanValue()) {
            if (r540Var.j) {
                x550 x550Var = this.c;
                if (x550Var.u != null) {
                    x550Var.E.put(this.b, Boolean.TRUE);
                    x550 x550Var2 = this.c;
                    c750 c750Var = x550Var2.u;
                    if (c750Var == null) {
                        return;
                    }
                    x550Var2.b(c750Var.d(), this.c.u.m(), this.c.u.o(), true);
                    return;
                }
                return;
            }
            return;
        }
        synchronized (this) {
            try {
                if (r540Var.j) {
                    x550 x550Var3 = this.c;
                    if (x550Var3.u != null) {
                        x550Var3.E.put(this.b, Boolean.TRUE);
                        x550 x550Var4 = this.c;
                        c750 c750Var2 = x550Var4.u;
                        if (c750Var2 == null) {
                        } else {
                            x550Var4.b(c750Var2.d(), this.c.u.m(), this.c.u.o(), true);
                        }
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
