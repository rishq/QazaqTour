package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class s4k {
    public final String a;
    public final r4k b;

    public s4k(String str, r4k r4kVar) {
        r4kVar.getClass();
        this.a = str;
        this.b = r4kVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof s4k)) {
            return false;
        }
        s4k s4kVar = (s4k) obj;
        return Intrinsics.f(this.a, s4kVar.a) && this.b == s4kVar.b;
    }

    public final int hashCode() {
        String str = this.a;
        return this.b.hashCode() + ((str == null ? 0 : str.hashCode()) * 31);
    }

    public final String toString() {
        return "MapLoadingErrorState(sourceId=" + this.a + ", type=" + this.b + ")";
    }
}
