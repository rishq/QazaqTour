package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class y3f {
    public final Map a;
    public final List b;

    public y3f(Map map, List list) {
        map.getClass();
        list.getClass();
        this.a = map;
        this.b = list;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y3f)) {
            return false;
        }
        y3f y3fVar = (y3f) obj;
        return Intrinsics.f(this.a, y3fVar.a) && Intrinsics.f(this.b, y3fVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "GraphPointToPhotoIndex(unsorted=" + this.a + ", failedPhotoIndices=" + this.b + ")";
    }
}
