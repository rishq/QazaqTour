package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class h9d extends i9d {
    public final x8k a;
    public final k9d b;

    public h9d(x8k x8kVar, k9d k9dVar) {
        k9dVar.getClass();
        this.a = x8kVar;
        this.b = k9dVar;
    }

    public final x8k a() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h9d)) {
            return false;
        }
        h9d h9dVar = (h9d) obj;
        return this.a.equals(h9dVar.a) && Intrinsics.f(this.b, h9dVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "Selected(mapPin=" + this.a + ", source=" + this.b + ")";
    }
}
