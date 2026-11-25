package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class yp6 implements Runnable {
    public final /* synthetic */ aq6 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ String d;

    public /* synthetic */ yp6(aq6 aq6Var, long j, String str) {
        this.b = aq6Var;
        this.c = j;
        this.d = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        aq6 aq6Var = this.b;
        ((jr6) aq6Var.p.d).b(new li(aq6Var, this.c, this.d));
    }
}
