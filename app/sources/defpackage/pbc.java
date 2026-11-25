package defpackage;

import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class pbc implements sg6 {
    public final jpi a;
    public final hm2 b;
    public final m4w c;

    public pbc(jpi jpiVar, hm2 hm2Var) {
        jpiVar.getClass();
        hm2Var.getClass();
        this.a = jpiVar;
        this.b = hm2Var;
        this.c = cn1.c(1, 0, null, 6);
    }

    @Override // defpackage.sg6
    public final qgn a() {
        long jP = this.b.k.p();
        jpi jpiVar = this.a;
        return new qin(new phn(jpiVar.g0(1000L, jP, false).s(new api(new loi(jpiVar, (byte) 5), (byte) 7), Integer.MAX_VALUE), new m00(new oq9((Object) this, (byte) 22), (byte) 20), cn1.f, cn1.e), new p36(new r36(HttpConstants.CR), (byte) 24), (byte) 0);
    }

    @Override // defpackage.sg6
    public final xd5 b(ji6 ji6Var) {
        return new fin(this.a.g0(1000L, this.b.k.p(), false), new k8c(new b6a((Object) ji6Var, (Object) this, (byte) 22), (byte) 1));
    }

    @Override // defpackage.sg6
    public final ycd c() {
        return w9a.b;
    }

    @Override // defpackage.sg6
    public final qgn touch() {
        return this.a.l0(this.b.k.p());
    }
}
