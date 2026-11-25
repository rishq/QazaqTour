package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fgt extends bl20 implements a6x {
    public final /* synthetic */ b6x c;
    public final long d;
    public final s0o e;
    public final ast f;
    public final hgt g;

    public fgt(long j, s0o s0oVar, ast astVar, hgt hgtVar) {
        s0oVar.getClass();
        astVar.getClass();
        hgtVar.getClass();
        this.c = new b6x(ggt.c);
        this.d = j;
        this.e = s0oVar;
        this.f = astVar;
        this.g = hgtVar;
        ln1.f0(a930.G(this), null, null, new egt(this, null, (byte) 0), 3);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final ggt U4() {
        return (ggt) this.c.U4();
    }

    public final void C6() {
        Object value;
        ggt ggtVarU4;
        nyi nyiVar;
        if (this.e.isConnected()) {
            b6x b6xVar = this.c;
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
                ((ggt) b6xVar.U4()).getClass();
                ggtVarU4 = U4();
                nyiVar = new nyi();
                this.g.getClass();
            } while (!e6xVar.k(value, hgt.a(ggtVarU4, nyiVar)));
            ln1.f0(a930.G(this), null, null, new egt(this, null, (byte) 0), 3);
        }
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.c.I4(function1);
    }
}
