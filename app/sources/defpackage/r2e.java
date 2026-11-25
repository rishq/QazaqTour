package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r2e extends bl20 implements a6x {
    public final /* synthetic */ d0e c;
    public final /* synthetic */ b6x d;
    public final spu e;
    public final c06 f;
    public final hz0 g;

    public r2e(n2e n2eVar, ir5 ir5Var, spu spuVar, io6 io6Var, c06 c06Var, hz0 hz0Var) {
        io6Var.getClass();
        hz0Var.getClass();
        this.c = new d0e(n2eVar);
        this.d = new b6x(new s2e(z5j.a, "", new bwc(HttpConstants.CR), false, new bwc((byte) 14)));
        this.e = spuVar;
        this.f = c06Var;
        this.g = hz0Var;
        ln1.f0(a930.G(this), io6Var, null, new hkd(this, ir5Var, null, (byte) 7), 2);
    }

    @Override // defpackage.a6x
    /* JADX INFO: renamed from: B6, reason: merged with bridge method [inline-methods] */
    public final s2e U4() {
        return (s2e) this.d.U4();
    }

    @Override // defpackage.a6x
    public final void I4(Function1 function1) {
        this.d.I4(function1);
    }
}
