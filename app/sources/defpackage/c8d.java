package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c8d implements l7d, www, cad {
    public final String a;
    public final kl0 b;

    public c8d(String str, kl0 kl0Var) {
        str.getClass();
        kl0Var.getClass();
        this.a = str;
        this.b = kl0Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c8d)) {
            return false;
        }
        c8d c8dVar = (c8d) obj;
        return Intrinsics.f(this.a, c8dVar.a) && this.b == c8dVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UpdateLayerType(layerUid=" + this.a + ", mapLocation=" + this.b + ")";
    }
}
