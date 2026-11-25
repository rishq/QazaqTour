package defpackage;

import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d3g implements tsw {
    public final cvd b;
    public boolean c;
    public final /* synthetic */ i3g d;

    public d3g(i3g i3gVar) {
        this.d = i3gVar;
        this.b = new cvd(i3gVar.c.timeout());
    }

    public final void a() {
        i3g i3gVar = this.d;
        byte b = i3gVar.e;
        if (b == 6) {
            return;
        }
        if (b != 5) {
            i1f.s(i3gVar.e, "state: ");
            return;
        }
        cvd cvdVar = this.b;
        evy evyVar = cvdVar.e;
        cvdVar.e = evy.d;
        evyVar.a();
        evyVar.b();
        i3gVar.e = (byte) 6;
    }

    @Override // defpackage.tsw
    public long read(fm3 fm3Var, long j) {
        i3g i3gVar = this.d;
        fm3Var.getClass();
        try {
            return i3gVar.c.read(fm3Var, j);
        } catch (IOException e) {
            i3gVar.b.k();
            a();
            throw e;
        }
    }

    @Override // defpackage.tsw
    public final evy timeout() {
        return this.b;
    }
}
