package defpackage;

import java.time.ZoneId;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ggy {
    public final long a;
    public final ZoneId b;
    public final fgy c;
    public final ArrayList d;
    public final ArrayList e;
    public final ArrayList f;

    public ggy(long j, ZoneId zoneId, fgy fgyVar, ArrayList arrayList, ArrayList arrayList2, ArrayList arrayList3) {
        zoneId.getClass();
        this.a = j;
        this.b = zoneId;
        this.c = fgyVar;
        this.d = arrayList;
        this.e = arrayList2;
        this.f = arrayList3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ggy)) {
            return false;
        }
        ggy ggyVar = (ggy) obj;
        return this.a == ggyVar.a && Intrinsics.f(this.b, ggyVar.b) && this.c.equals(ggyVar.c) && this.d.equals(ggyVar.d) && this.e.equals(ggyVar.e) && this.f.equals(ggyVar.f);
    }

    public final int hashCode() {
        return this.f.hashCode() + jwo.c(this.e, jwo.c(this.d, (this.c.hashCode() + ((this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31)) * 31, 31), 31);
    }

    public final String toString() {
        return "Terrain(trailId=" + this.a + ", secondsFromUtc=" + this.b + ", terrainCondition=" + this.c + ", relatedReviews=" + this.d + ", temperature=" + this.e + ", precipitation=" + this.f + ")";
    }
}
