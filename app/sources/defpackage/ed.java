package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ed {
    public final ad a;
    public final ad b;
    public final ad c;

    public ed(ad adVar, ad adVar2, ad adVar3) {
        adVar.getClass();
        adVar2.getClass();
        adVar3.getClass();
        this.a = adVar;
        this.b = adVar2;
        this.c = adVar3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ed)) {
            return false;
        }
        ed edVar = (ed) obj;
        return Intrinsics.f(this.a, edVar.a) && Intrinsics.f(this.b, edVar.b) && Intrinsics.f(this.c, edVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "ActivationSelectionSections(offlineMapsSection=" + this.a + ", myListsSection=" + this.b + ", nearbyTrailsSection=" + this.c + ")";
    }
}
