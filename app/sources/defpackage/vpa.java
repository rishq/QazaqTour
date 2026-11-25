package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vpa {
    public final eqa a;
    public final Long b;

    public vpa(eqa eqaVar, Long l) {
        this.a = eqaVar;
        this.b = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vpa)) {
            return false;
        }
        vpa vpaVar = (vpa) obj;
        return this.a == vpaVar.a && Intrinsics.f(this.b, vpaVar.b);
    }

    public final int hashCode() {
        eqa eqaVar = this.a;
        int iHashCode = (eqaVar == null ? 0 : eqaVar.hashCode()) * 31;
        Long l = this.b;
        return iHashCode + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        return "EntityCueType(navigationType=" + this.a + ", poiCanonicalId=" + this.b + ")";
    }
}
