package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dd {
    public final ad a;
    public final ad b;

    public dd(ad adVar, ad adVar2) {
        adVar.getClass();
        adVar2.getClass();
        this.a = adVar;
        this.b = adVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dd)) {
            return false;
        }
        dd ddVar = (dd) obj;
        return Intrinsics.f(this.a, ddVar.a) && Intrinsics.f(this.b, ddVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "ActivationSelectionMapAndListsItems(offlineMapsSection=" + this.a + ", myListsSection=" + this.b + ")";
    }
}
