package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class inq implements qnq {
    public final long a;
    public final lqq b;
    public final mmq c;
    public final boolean d;

    public inq(long j, lqq lqqVar, mmq mmqVar, boolean z) {
        lqqVar.getClass();
        this.a = j;
        this.b = lqqVar;
        this.c = mmqVar;
        this.d = z;
    }

    public static inq a(inq inqVar, boolean z) {
        long j = inqVar.a;
        lqq lqqVar = inqVar.b;
        mmq mmqVar = inqVar.c;
        inqVar.getClass();
        lqqVar.getClass();
        return new inq(j, lqqVar, mmqVar, z);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof inq)) {
            return false;
        }
        inq inqVar = (inq) obj;
        return ulq.b(this.a, inqVar.a) && this.b == inqVar.b && Intrinsics.f(this.c, inqVar.c) && this.d == inqVar.d;
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (Long.hashCode(this.a) * 31)) * 31;
        mmq mmqVar = this.c;
        return Boolean.hashCode(this.d) + ((iHashCode + (mmqVar == null ? 0 : mmqVar.hashCode())) * 31);
    }

    public final String toString() {
        return "Description(poiId=" + ulq.c(this.a) + ", poiType=" + this.b + ", description=" + this.c + ", showCompleteDescription=" + this.d + ")";
    }
}
