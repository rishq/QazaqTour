package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mkm {
    public final String a;
    public final wbv b;
    public final nkm c;

    public mkm(String str, wbv wbvVar, nkm nkmVar) {
        wbvVar.getClass();
        this.a = str;
        this.b = wbvVar;
        this.c = nkmVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mkm)) {
            return false;
        }
        mkm mkmVar = (mkm) obj;
        return Intrinsics.f(this.a, mkmVar.a) && this.b == mkmVar.b && this.c.equals(mkmVar.c);
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = str == null ? 0 : str.hashCode();
        return this.c.hashCode() + ((this.b.hashCode() + (iHashCode * 31)) * 31);
    }

    public final String toString() {
        return "Segment(name=" + this.a + ", color=" + this.b + ", stats=" + this.c + ")";
    }
}
