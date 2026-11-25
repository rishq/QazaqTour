package defpackage;

import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ihs extends bl20 {
    public final eit c;
    public final shs d;
    public Long e;
    public final mgl f;
    public final mgl g;
    public final hpr h;
    public final nhn i;

    public ihs(eit eitVar, shs shsVar) {
        eitVar.getClass();
        shsVar.getClass();
        this.c = eitVar;
        this.d = shsVar;
        this.f = new mgl(Float.valueOf(0.0f));
        this.g = new mgl("");
        hpr hprVar = new hpr();
        this.h = hprVar;
        this.i = new nhn(hprVar, (byte) 1);
        ln1.f0(a930.G(this), null, null, new bio((Object) this, (Continuation) null, (byte) 24), 3);
    }

    public final void B6(pjt pjtVar, Long l, Long l2, qr0 qr0Var) {
        pjtVar.getClass();
        qr0Var.getClass();
        this.c.a(pjtVar, l, l2, this.e, (String) this.g.d(), (Float) this.f.d(), qr0Var);
    }

    public final void C6(qr0 qr0Var) {
        qr0Var.getClass();
        Float f = (Float) this.f.d();
        this.c.c(f != null ? (int) f.floatValue() : 0, (String) this.g.d(), this.e, qr0Var, null);
    }
}
