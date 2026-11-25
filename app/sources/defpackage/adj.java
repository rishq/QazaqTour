package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class adj {
    public final long a;
    public final s0k b;
    public final olw c;
    public final ol0 d;
    public final cx0 e;
    public final long f;
    public final boolean g;
    public final cx0 h;

    public adj(long j, s0k s0kVar, olw olwVar, ol0 ol0Var, cx0 cx0Var) {
        mnw mnwVar;
        s0kVar.getClass();
        this.a = j;
        this.b = s0kVar;
        this.c = olwVar;
        this.d = ol0Var;
        this.e = cx0Var;
        int i = s0kVar.k;
        this.f = i;
        this.g = i > 0;
        this.h = (olwVar == null || (mnwVar = olwVar.a) == null) ? null : mnwVar.getAnalyticsValue();
    }

    public final cx0 a() {
        return this.e;
    }

    public final long b() {
        return this.f;
    }

    public final s0k c() {
        return this.b;
    }

    public final ol0 d() {
        return this.d;
    }

    public final long e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof adj)) {
            return false;
        }
        adj adjVar = (adj) obj;
        return this.a == adjVar.a && Intrinsics.f(this.b, adjVar.b) && Intrinsics.f(this.c, adjVar.c) && this.d == adjVar.d && this.e == adjVar.e;
    }

    public final boolean f() {
        return this.g;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        olw olwVar = this.c;
        int iHashCode2 = (iHashCode + (olwVar == null ? 0 : olwVar.hashCode())) * 31;
        ol0 ol0Var = this.d;
        int iHashCode3 = (iHashCode2 + (ol0Var == null ? 0 : ol0Var.hashCode())) * 31;
        cx0 cx0Var = this.e;
        return iHashCode3 + (cx0Var != null ? cx0Var.hashCode() : 0);
    }

    public final String toString() {
        return "MapDownloadAttempt(startTimestampMs=" + this.a + ", mapLayerDownload=" + this.b + ", smartDownloadParams=" + this.c + ", mapType=" + this.d + ", analyticsTrigger=" + this.e + ")";
    }
}
