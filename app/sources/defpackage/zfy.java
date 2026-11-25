package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zfy {
    public final cpy a;
    public final cpy b;

    public zfy(cpy cpyVar, uoy uoyVar) {
        this.a = cpyVar;
        this.b = uoyVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zfy)) {
            return false;
        }
        zfy zfyVar = (zfy) obj;
        return this.a.equals(zfyVar.a) && Intrinsics.f(this.b, zfyVar.b);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        cpy cpyVar = this.b;
        return iHashCode + (cpyVar == null ? 0 : cpyVar.hashCode());
    }

    public final String toString() {
        return "TemperatureHeading(main=" + this.a + ", sub=" + this.b + ")";
    }
}
