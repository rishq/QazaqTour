package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ajl {
    public final uvp a;
    public final zil b;
    public final yil c;

    public ajl(uvp uvpVar, zil zilVar, yil yilVar) {
        uvpVar.getClass();
        this.a = uvpVar;
        this.b = zilVar;
        this.c = yilVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ajl)) {
            return false;
        }
        ajl ajlVar = (ajl) obj;
        return this.a == ajlVar.a && Intrinsics.f(this.b, ajlVar.b) && Intrinsics.f(this.c, ajlVar.c);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        zil zilVar = this.b;
        int iHashCode2 = (iHashCode + (zilVar == null ? 0 : zilVar.hashCode())) * 31;
        yil yilVar = this.c;
        return iHashCode2 + (yilVar != null ? yilVar.hashCode() : 0);
    }

    public final String toString() {
        return "MviPermission(permission=" + this.a + ", warmUpDialog=" + this.b + ", errorDialog=" + this.c + ")";
    }
}
