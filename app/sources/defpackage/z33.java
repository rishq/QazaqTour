package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z33 implements r2k {
    public final ith b;
    public final String c;

    public z33(ith ithVar, String str) {
        str.getClass();
        this.b = ithVar;
        this.c = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z33)) {
            return false;
        }
        z33 z33Var = (z33) obj;
        return this.b.equals(z33Var.b) && Intrinsics.f(this.c, z33Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    @Override // defpackage.r2k
    public final ith toLayerMenuItemViewState(boolean z, boolean z2) {
        return this.b.o();
    }

    public final String toString() {
        return "BaseLayerMenuOption(layerMenuItemViewState=" + this.b + ", baseLayerUid=" + this.c + ")";
    }
}
