package defpackage;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class s8j extends isp {
    public static final s8j i;
    public static final List j;

    static {
        n8j n8jVar = n8j.d;
        i = new s8j("android-rm-trex-high-accuracy-deferred-batching-window", n8jVar, new n5b(m5b.Remote), null, 50);
        j = iz4.j(n8jVar, p8j.d);
    }

    @Override // defpackage.isp
    public final ptp d(String str, fsp fspVar) {
        fb0 fb0Var = (fb0) fspVar;
        str.getClass();
        fb0Var.getClass();
        return new o8j(str, fb0Var);
    }

    @Override // defpackage.isp
    public final egh e() {
        return fb0.Companion.serializer();
    }

    @Override // defpackage.isp
    public final List g() {
        return j;
    }
}
