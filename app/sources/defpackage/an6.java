package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class an6 extends n7l implements zhv {
    public boolean p;
    public final boolean q;
    public Function1 r;

    public an6(boolean z, boolean z2, Function1 function1) {
        this.p = z;
        this.q = z2;
        this.r = function1;
    }

    @Override // defpackage.zhv
    public final boolean N0() {
        return this.p;
    }

    @Override // defpackage.zhv
    public final void T(miv mivVar) {
        this.r.invoke(mivVar);
    }

    @Override // defpackage.zhv
    public final boolean y() {
        return this.q;
    }
}
