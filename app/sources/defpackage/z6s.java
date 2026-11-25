package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class z6s {
    public final String a;
    public final boolean b;
    public final Long c;

    public z6s(Long l, String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = l;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z6s)) {
            return false;
        }
        z6s z6sVar = (z6s) obj;
        return this.a.equals(z6sVar.a) && this.b == z6sVar.b && Intrinsics.f(this.c, z6sVar.c);
    }

    public final int hashCode() {
        int iB = jg3.b(this.a.hashCode() * 31, 31, this.b);
        Long l = this.c;
        return iB + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        return h18.m(sh5.r(this.b, "RecorderAnalyticsContext(trailId=", this.a, ", routeLoaded=", ", mapId="), this.c, ")");
    }
}
