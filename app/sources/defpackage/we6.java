package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class we6 implements i4e {
    public final /* synthetic */ zb6 b;

    public we6(zb6 zb6Var) {
        this.b = zb6Var;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof we6) {
            return Intrinsics.f(getFunctionDelegate(), ((i4e) obj).getFunctionDelegate());
        }
        return false;
    }

    @Override // defpackage.i4e
    public final b4e getFunctionDelegate() {
        return new v4e(1, this.b, zb6.class, "navigateClicked", "navigateClicked(Lcom/qazaqtour/model/MapIdentifier;)V", 0);
    }

    public final int hashCode() {
        return getFunctionDelegate().hashCode();
    }
}
