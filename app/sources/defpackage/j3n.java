package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j3n {
    public final String a;
    public final g3n b;
    public final Object c;
    public final d2n d;
    public final b3n e;

    public j3n(String str, g3n g3nVar, Object obj, d2n d2nVar, b3n b3nVar) {
        str.getClass();
        g3nVar.getClass();
        this.a = str;
        this.b = g3nVar;
        this.c = obj;
        this.d = d2nVar;
        this.e = b3nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j3n)) {
            return false;
        }
        j3n j3nVar = (j3n) obj;
        return Intrinsics.f(this.a, j3nVar.a) && this.b == j3nVar.b && Intrinsics.f(this.c, j3nVar.c) && Intrinsics.f(this.d, j3nVar.d) && Intrinsics.f(this.e, j3nVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Object obj = this.c;
        int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
        d2n d2nVar = this.d;
        int iHashCode3 = (iHashCode2 + (d2nVar == null ? 0 : d2nVar.hashCode())) * 31;
        b3n b3nVar = this.e;
        return iHashCode3 + (b3nVar != null ? b3nVar.hashCode() : 0);
    }

    public final String toString() {
        return "NigelTaskStatus(taskId=" + this.a + ", state=" + this.b + ", result=" + this.c + ", failure=" + this.d + ", progress=" + this.e + ")";
    }
}
