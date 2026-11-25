package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class gu20 {
    public final long a;
    public final apy b;
    public final apy c;
    public final x8g d;

    public gu20(long j, apy apyVar, apy apyVar2, x8g x8gVar) {
        x8gVar.getClass();
        this.a = j;
        this.b = apyVar;
        this.c = apyVar2;
        this.d = x8gVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gu20)) {
            return false;
        }
        gu20 gu20Var = (gu20) obj;
        return d50.b(this.a, gu20Var.a) && this.b.equals(gu20Var.b) && this.c.equals(gu20Var.c) && Intrinsics.f(this.d, gu20Var.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + cy3.b(cy3.b(Long.hashCode(this.a) * 31, 31, this.b.a), 31, this.c.a);
    }

    public final String toString() {
        return "WaypointSectionItemData(id=" + d50.c(this.a) + ", title=" + this.b + ", description=" + this.c + ", iconSource=" + this.d + ")";
    }
}
