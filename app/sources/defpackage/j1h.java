package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j1h implements k1h {
    public final g1h a;

    public j1h(g1h g1hVar) {
        g1hVar.getClass();
        this.a = g1hVar;
    }

    public final g1h a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof j1h) && Intrinsics.f(this.a, ((j1h) obj).a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "Success(ipLocation=" + this.a + ")";
    }
}
