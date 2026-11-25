package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class m8b {
    public final boolean a;
    public final q4s b;
    public final ft00 c;

    public m8b(boolean z, q4s q4sVar, ft00 ft00Var) {
        this.a = z;
        this.b = q4sVar;
        this.c = ft00Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m8b)) {
            return false;
        }
        m8b m8bVar = (m8b) obj;
        return this.a == m8bVar.a && Intrinsics.f(this.b, m8bVar.b) && Intrinsics.f(this.c, m8bVar.c);
    }

    public final int hashCode() {
        int iHashCode = Boolean.hashCode(this.a) * 31;
        q4s q4sVar = this.b;
        int iHashCode2 = (iHashCode + (q4sVar == null ? 0 : q4sVar.hashCode())) * 31;
        ft00 ft00Var = this.c;
        return iHashCode2 + (ft00Var != null ? ft00Var.hashCode() : 0);
    }

    public final String toString() {
        return "ExploreBannerSlotInputs(isRetentionBannerPresent=" + this.a + ", recentTrails=" + this.b + ", tripAssistantContext=" + this.c + ")";
    }
}
