package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t4i {
    public final i1r a;
    public final cpy b;

    public t4i(i1r i1rVar, cpy cpyVar) {
        i1rVar.getClass();
        this.a = i1rVar;
        this.b = cpyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t4i)) {
            return false;
        }
        t4i t4iVar = (t4i) obj;
        return this.a == t4iVar.a && Intrinsics.f(this.b, t4iVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cpy cpyVar = this.b;
        return iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "ShareElevationGraph(premiumBadge=" + this.a + ", unlockButtonText=" + this.b + ")";
    }
}
