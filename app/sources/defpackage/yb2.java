package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yb2 implements d9k {
    public uoj b;

    public final uoj a() {
        uoj uojVar = this.b;
        if (uojVar != null) {
            return uojVar;
        }
        Intrinsics.l("mapAttributionDelegate");
        throw null;
    }

    @Override // defpackage.d9k
    public final void g(xs2 xs2Var) {
        uoj uojVar = (uoj) ((v2y) xs2Var.f).getValue();
        uojVar.getClass();
        this.b = uojVar;
    }

    @Override // defpackage.d9k
    public final void c() {
    }

    @Override // defpackage.d9k
    public final void initialize() {
    }
}
