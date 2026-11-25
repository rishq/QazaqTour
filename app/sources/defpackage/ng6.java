package defpackage;

import java.time.Instant;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ng6 extends rg6 {
    public final dji a;
    public final Instant b;
    public final Instant c;
    public final t60 d;

    public ng6(dji djiVar, Instant instant, Instant instant2, t60 t60Var) {
        this.a = djiVar;
        this.b = instant;
        this.c = instant2;
        this.d = t60Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ng6)) {
            return false;
        }
        ng6 ng6Var = (ng6) obj;
        return this.a.equals(ng6Var.a) && Intrinsics.f(this.b, ng6Var.b) && Intrinsics.f(this.c, ng6Var.c) && this.d.equals(ng6Var.d);
    }

    public final int hashCode() {
        int iHashCode = this.a.hashCode() * 31;
        Instant instant = this.b;
        int iHashCode2 = (iHashCode + (instant == null ? 0 : instant.hashCode())) * 31;
        Instant instant2 = this.c;
        return this.d.hashCode() + ((iHashCode2 + (instant2 != null ? instant2.hashCode() : 0)) * 31);
    }

    public final String toString() {
        return "ListItemTrailResult(listItemId=" + this.a + ", createdAt=" + this.b + ", updatedAt=" + this.c + ", trail=" + this.d + ")";
    }
}
