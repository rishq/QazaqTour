package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tex {
    public final y9g a;
    public final nfx b;

    public tex(y9g y9gVar, nfx nfxVar) {
        y9gVar.getClass();
        nfxVar.getClass();
        this.a = y9gVar;
        this.b = nfxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tex)) {
            return false;
        }
        tex texVar = (tex) obj;
        return this.a == texVar.a && Intrinsics.f(this.b, texVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "StyleIdentity(source=" + this.a + ", ref=" + this.b + ")";
    }
}
