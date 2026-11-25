package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gv10 implements z85 {
    public final hz0 a;
    public final yle b;

    public gv10(hz0 hz0Var, yle yleVar) {
        hz0Var.getClass();
        yleVar.getClass();
        this.a = hz0Var;
        this.b = yleVar;
    }

    @Override // defpackage.z85
    public final void a(if0 if0Var, kf0 kf0Var) {
        if0Var.getClass();
        kf0Var.getClass();
        if (if0Var != if0.Unknown) {
            uo1 uo1VarA = this.b.a();
            this.a.b(new c95(if0Var, kf0Var, uo1VarA != null ? uo1VarA.getAnalyticsId() : null));
        }
    }

    @Override // defpackage.z85
    public final void b(if0 if0Var, kf0 kf0Var, gf0 gf0Var) {
        if0Var.getClass();
        kf0Var.getClass();
        gf0Var.getClass();
        if (if0Var != if0.Unknown) {
            uo1 uo1VarA = this.b.a();
            this.a.b(new a95(gf0Var, if0Var, kf0Var, uo1VarA != null ? uo1VarA.getAnalyticsId() : null));
        }
    }
}
