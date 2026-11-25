package defpackage;

import java.util.HashSet;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b4y extends d4y {
    public final Map a;
    public final HashSet b;
    public final HashSet c;

    public b4y(Map map, HashSet hashSet, HashSet hashSet2) {
        map.getClass();
        this.a = map;
        this.b = hashSet;
        this.c = hashSet2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b4y)) {
            return false;
        }
        b4y b4yVar = (b4y) obj;
        return Intrinsics.f(this.a, b4yVar.a) && this.b.equals(b4yVar.b) && this.c.equals(b4yVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + ((this.b.hashCode() + (this.a.hashCode() * 31)) * 31);
    }

    public final String toString() {
        return "Available(anyListIds=" + this.a + ", completedIds=" + this.b + ", verifiedCompletedIds=" + this.c + ")";
    }
}
