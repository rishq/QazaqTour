package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ug20 implements xhq {
    public final /* synthetic */ x2t b;
    public final /* synthetic */ m2b c;
    public final /* synthetic */ uhl d;
    public final /* synthetic */ uhl e;
    public final /* synthetic */ uhl f;
    public final /* synthetic */ uhl g;

    public ug20(x2t x2tVar, m2b m2bVar, uhl uhlVar, uhl uhlVar2, uhl uhlVar3, uhl uhlVar4) {
        this.b = x2tVar;
        this.c = m2bVar;
        this.d = uhlVar;
        this.e = uhlVar2;
        this.f = uhlVar3;
        this.g = uhlVar4;
    }

    @Override // defpackage.xhq
    public final void M(boolean z) {
        this.g.setValue(Boolean.valueOf(z));
    }

    @Override // defpackage.xhq
    public final void g(int i) {
        if (this.b == x2t.ResetAndPause && i == 4) {
            Boolean bool = Boolean.TRUE;
            this.d.setValue(bool);
            m2b m2bVar = this.c;
            m2bVar.F(m2bVar.h(), 0L, false);
            m2bVar.M(false);
            this.e.setValue(ugq.a);
            this.f.setValue(bool);
        }
    }
}
