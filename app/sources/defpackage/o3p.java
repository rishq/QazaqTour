package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o3p {
    public final vie a;

    public o3p(vie vieVar) {
        this.a = vieVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof o3p) && Intrinsics.f(this.a, ((o3p) obj).a);
    }

    public final int hashCode() {
        vie vieVar = this.a;
        if (vieVar == null) {
            return 0;
        }
        return vieVar.hashCode();
    }

    public final String toString() {
        return hza.e(this.a, "Params(location=", ")");
    }
}
