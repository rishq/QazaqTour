package defpackage;

import java.time.ZoneId;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class frf {
    public final yhz a;
    public final ZoneId b;

    public frf(yhz yhzVar, ZoneId zoneId) {
        zoneId.getClass();
        this.a = yhzVar;
        this.b = zoneId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof frf)) {
            return false;
        }
        frf frfVar = (frf) obj;
        return Intrinsics.f(this.a, frfVar.a) && Intrinsics.f(this.b, frfVar.b);
    }

    public final int hashCode() {
        yhz yhzVar = this.a;
        return this.b.hashCode() + ((yhzVar == null ? 0 : yhzVar.hashCode()) * 31);
    }

    public final String toString() {
        return "HikeTogetherCreateMap(trailCard=" + this.a + ", zoneId=" + this.b + ")";
    }
}
