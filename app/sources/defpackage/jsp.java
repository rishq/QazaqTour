package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jsp {
    public final d4b a;
    public final boolean b;

    public jsp(d4b d4bVar, boolean z) {
        this.a = d4bVar;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jsp)) {
            return false;
        }
        jsp jspVar = (jsp) obj;
        return Intrinsics.f(this.a, jspVar.a) && this.b == jspVar.b;
    }

    public final int hashCode() {
        d4b d4bVar = this.a;
        return Boolean.hashCode(this.b) + ((d4bVar == null ? 0 : d4bVar.hashCode()) * 31);
    }

    public final String toString() {
        return "CachedExperiment(details=" + this.a + ", isLoading=" + this.b + ")";
    }
}
