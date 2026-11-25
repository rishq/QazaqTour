package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o7f {
    public final List a;
    public final v6f b;
    public final h7f c;

    public o7f(List list, v6f v6fVar, h7f h7fVar) {
        list.getClass();
        this.a = list;
        this.b = v6fVar;
        this.c = h7fVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7f)) {
            return false;
        }
        o7f o7fVar = (o7f) obj;
        return Intrinsics.f(this.a, o7fVar.a) && Intrinsics.f(this.b, o7fVar.b) && Intrinsics.f(this.c, o7fVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        v6f v6fVar = this.b;
        int iHashCode2 = (iHashCode + (v6fVar == null ? 0 : v6fVar.hashCode())) * 31;
        h7f h7fVar = this.c;
        return iHashCode2 + (h7fVar != null ? h7fVar.hashCode() : 0);
    }

    public final String toString() {
        return "GroundReportsState(pins=" + this.a + ", selectedPin=" + this.b + ", selectedReport=" + this.c + ")";
    }
}
