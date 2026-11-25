package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class v2v {
    public final n3l a;
    public final n3l b;

    public v2v(n3l n3lVar, n3l n3lVar2) {
        this.a = n3lVar;
        this.b = n3lVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v2v)) {
            return false;
        }
        v2v v2vVar = (v2v) obj;
        return Intrinsics.f(this.a, v2vVar.a) && Intrinsics.f(this.b, v2vVar.b);
    }

    public final int hashCode() {
        n3l n3lVar = this.a;
        int iHashCode = (n3lVar == null ? 0 : Double.hashCode(n3lVar.a)) * 31;
        n3l n3lVar2 = this.b;
        return iHashCode + (n3lVar2 != null ? Double.hashCode(n3lVar2.a) : 0);
    }

    public final String toString() {
        return "MetersRange(min=" + this.a + ", max=" + this.b + ")";
    }
}
