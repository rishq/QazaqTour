package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class lz20 {
    public final apy a;
    public final x8g b;
    public final zfy c;
    public final bgy d;
    public final xxq e;
    public final vrx f;

    public lz20(apy apyVar, x8g x8gVar, zfy zfyVar, bgy bgyVar, xxq xxqVar, vrx vrxVar) {
        this.a = apyVar;
        this.b = x8gVar;
        this.c = zfyVar;
        this.d = bgyVar;
        this.e = xxqVar;
        this.f = vrxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lz20)) {
            return false;
        }
        lz20 lz20Var = (lz20) obj;
        return this.a.equals(lz20Var.a) && this.b.equals(lz20Var.b) && this.c.equals(lz20Var.c) && Intrinsics.f(this.d, lz20Var.d) && Intrinsics.f(this.e, lz20Var.e) && Intrinsics.f(this.f, lz20Var.f);
    }

    public final int hashCode() {
        int iHashCode = (this.c.hashCode() + ((this.b.hashCode() + (this.a.a.hashCode() * 31)) * 31)) * 31;
        bgy bgyVar = this.d;
        int iHashCode2 = (iHashCode + (bgyVar == null ? 0 : bgyVar.hashCode())) * 31;
        xxq xxqVar = this.e;
        int iHashCode3 = (iHashCode2 + (xxqVar == null ? 0 : xxqVar.a.a.hashCode())) * 31;
        vrx vrxVar = this.f;
        return iHashCode3 + (vrxVar != null ? vrxVar.hashCode() : 0);
    }

    public final String toString() {
        return "WeatherSummarySectionViewState(conditionTitle=" + this.a + ", conditionIconSource=" + this.b + ", temperatureHeading=" + this.c + ", temperatureSubtext=" + this.d + ", precipitationInfo=" + this.e + ", sunriseSunsetInfo=" + this.f + ")";
    }
}
