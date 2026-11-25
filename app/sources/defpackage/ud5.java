package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ud5 implements vuw {
    public final lx9 a;
    public int b;
    public int c;
    public int d;

    public ud5() {
        lx9 lx9Var = new lx9();
        lx9Var.a = 128;
        lx9Var.b = 128;
        lx9Var.c = 128;
        this.a = lx9Var;
        this.b = 128;
        this.c = 128;
        this.d = 128;
    }

    @Override // defpackage.ma2
    public final void a(int i) {
        this.b = i;
        uny.b("maxNumberOfAttributes must be non-negative", i >= 0);
        this.a.a = i;
    }

    @Override // defpackage.vuw
    public final void b(int i) {
        this.d = i;
        uny.b("maxNumberOfEvents must be non-negative", i >= 0);
        this.a.b = i;
    }

    @Override // defpackage.vuw
    public final void c(int i) {
        this.c = i;
        uny.b("maxNumberOfLinks must be non-negative", i >= 0);
        this.a.c = i;
    }
}
