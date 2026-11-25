package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dkp implements qkp {
    public final hpf a;
    public final List b;

    public dkp(hpf hpfVar, List list) {
        list.getClass();
        this.a = hpfVar;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dkp)) {
            return false;
        }
        dkp dkpVar = (dkp) obj;
        return this.a.equals(dkpVar.a) && Intrinsics.f(this.b, dkpVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "HeroImageCarousel(heroImageViewState=" + this.a + ", availableGalleries=" + this.b + ")";
    }
}
