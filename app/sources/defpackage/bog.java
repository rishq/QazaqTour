package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class bog extends n7l implements fr00 {
    public g430 p;
    public g430 q;

    public bog() {
        j5d j5dVar = uq50.f;
        this.p = j5dVar;
        this.q = j5dVar;
    }

    @Override // defpackage.n7l
    public void U0() {
        gr00.d(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new aog(this, (byte) 1));
        d1();
    }

    @Override // defpackage.n7l
    public void V0() {
        this.q = this.p;
        gr00.f(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new aog(this, (byte) 0));
    }

    @Override // defpackage.n7l
    public final void W0() {
        this.p = uq50.f;
    }

    public void d1() {
        this.q = c1(this.p);
        gr00.f(this, "androidx.compose.foundation.layout.ConsumedInsetsProvider", new aog(this, (byte) 0));
    }

    @Override // defpackage.fr00
    public final Object i() {
        return "androidx.compose.foundation.layout.ConsumedInsetsProvider";
    }

    public g430 c1(g430 g430Var) {
        return g430Var;
    }
}
