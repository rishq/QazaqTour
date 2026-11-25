package defpackage;

import java.io.Serializable;
import java.util.Set;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class r93 extends bl20 {
    public final thc c;
    public final Set d;
    public final g1s e;

    public r93(thc thcVar) {
        thcVar.getClass();
        this.c = thcVar;
        ggc ggcVar = ggc.NavigatorNetworkTrafficReduced;
        this.d = luv.b(ggcVar);
        this.e = oo3.U(new k0(thcVar.b(ggcVar), (byte) 11), a930.G(this), new t4x(5000L, Long.MAX_VALUE), new ea10(isg.c0(y9a.b)));
    }

    public final void B6(ggc ggcVar, boolean z) {
        ggcVar.getClass();
        ln1.f0(a930.G(this), null, null, new q93((Object) this, (Serializable) ggcVar, z, (Continuation) null, (byte) 0), 3);
    }
}
