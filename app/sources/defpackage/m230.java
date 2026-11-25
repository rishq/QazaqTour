package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class m230 extends bl20 implements pyb {
    public final ov9 c;
    public final ybp d;
    public final xib e;
    public s30 f;
    public final m4w g;
    public final m4w h;
    public final e6x i;
    public final g1s j;

    public m230(ov9 ov9Var, ybp ybpVar, xib xibVar) {
        ybpVar.getClass();
        this.c = ov9Var;
        this.d = ybpVar;
        this.e = xibVar;
        m4w m4wVarC = cn1.c(0, 0, null, 7);
        this.g = m4wVarC;
        this.h = m4wVarC;
        e6x e6xVarO = al6.O(uyb.h);
        this.i = e6xVarO;
        this.j = oo3.s(e6xVarO);
    }

    @Override // defpackage.pyb
    public final void C1(long j) {
        s30 s30Var = this.f;
        if (s30Var != null) {
            long j2 = s30Var.a;
            wl0 wl0Var = wl0.ExplorePark;
            xib xibVar = this.e;
            xibVar.a.b(new lnp(wl0Var, String.valueOf(j2)));
            xibVar.a(j2, gh0.Cta);
            ln1.f0(a930.G(this), null, null, new l230(this, j2, null, (byte) 1), 3);
        }
    }

    @Override // defpackage.pyb
    public final void q2() {
        s30 s30Var = this.f;
        if (s30Var != null) {
            long j = s30Var.a;
            wl0 wl0Var = wl0.DownloadPark;
            xib xibVar = this.e;
            xibVar.a.b(new lnp(wl0Var, String.valueOf(j)));
            xibVar.a(j, gh0.Cta);
            ln1.f0(a930.G(this), null, null, new l230(this, j, null, (byte) 0), 3);
        }
    }

    @Override // defpackage.pyb
    public final void P5(long j) {
    }

    @Override // defpackage.pyb
    public final void V0(long j) {
    }

    @Override // defpackage.pyb
    public final void j1(long j) {
    }
}
