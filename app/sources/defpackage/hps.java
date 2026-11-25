package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hps {
    public final ogk a;
    public final String b;
    public final String c;
    public final k1o d;

    public hps(ogk ogkVar, String str, String str2, k1o k1oVar) {
        this.a = ogkVar;
        this.b = str;
        this.c = str2;
        this.d = k1oVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof hps)) {
            return false;
        }
        hps hpsVar = (hps) obj;
        return Intrinsics.f(this.a, hpsVar.a) && Intrinsics.f(this.b, hpsVar.b) && Intrinsics.f(this.c, hpsVar.c) && Intrinsics.f(this.d, hpsVar.d);
    }

    public final int hashCode() {
        ogk ogkVar = this.a;
        int iHashCode = (ogkVar == null ? 0 : ogkVar.hashCode()) * 31;
        String str = this.b;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.c;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        k1o k1oVar = this.d;
        return iHashCode3 + (k1oVar != null ? k1oVar.hashCode() : 0);
    }

    public final String toString() {
        return "RegionIdentity(key=" + this.a + ", areaName=" + this.b + ", parkSlug=" + this.c + ", mapNames=" + this.d + ")";
    }
}
