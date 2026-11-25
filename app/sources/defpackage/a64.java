package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a64 {
    public final s9 a;

    public a64(s9 s9Var) {
        s9Var.getClass();
        this.a = s9Var;
    }

    public final boolean a(b40 b40Var) {
        wq10 user;
        ws10 ws10Var = this.a.a.k;
        ws10Var.getClass();
        return (b40Var == null || (user = b40Var.getUser()) == null || user.getRemoteId() != ws10Var.p()) ? false : true;
    }
}
