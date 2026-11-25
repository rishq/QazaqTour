package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gti {
    public final ati a;
    public final zsi b;

    public gti(ati atiVar, zsi zsiVar) {
        this.a = atiVar;
        this.b = zsiVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gti)) {
            return false;
        }
        gti gtiVar = (gti) obj;
        return Intrinsics.f(this.a, gtiVar.a) && Intrinsics.f(this.b, gtiVar.b);
    }

    public final int hashCode() {
        ati atiVar = this.a;
        int iHashCode = (atiVar == null ? 0 : atiVar.hashCode()) * 31;
        zsi zsiVar = this.b;
        return iHashCode + (zsiVar != null ? zsiVar.hashCode() : 0);
    }

    public final String toString() {
        return "LiveShareMessageSet(cheer=" + this.a + ", check=" + this.b + ")";
    }
}
