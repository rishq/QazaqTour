package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nr7 {
    public final int a;
    public final hpf b;
    public final boolean c;

    public nr7(int i, hpf hpfVar) {
        hpfVar.getClass();
        this.a = i;
        this.b = hpfVar;
        this.c = i > 3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof nr7)) {
            return false;
        }
        nr7 nr7Var = (nr7) obj;
        return this.a == nr7Var.a && Intrinsics.f(this.b, nr7Var.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "CustomRouteHeroImageCarouselViewState(photoCount=" + this.a + ", heroImageViewState=" + this.b + ")";
    }
}
