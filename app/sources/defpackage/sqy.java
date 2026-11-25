package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class sqy {
    public final long a;
    public final Long b;
    public final Long c;
    public final List d;
    public final Integer e;

    public /* synthetic */ sqy(long j, Long l, Long l2, ArrayList arrayList, int i) {
        this(j, (i & 2) != 0 ? null : l, (i & 4) != 0 ? null : l2, (List) arrayList, (Integer) 0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sqy)) {
            return false;
        }
        sqy sqyVar = (sqy) obj;
        return this.a == sqyVar.a && Intrinsics.f(this.b, sqyVar.b) && Intrinsics.f(this.c, sqyVar.c) && Intrinsics.f(this.d, sqyVar.d) && Intrinsics.f(this.e, sqyVar.e);
    }

    public final int hashCode() {
        int iHashCode = Long.hashCode(this.a) * 31;
        Long l = this.b;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.c;
        int iHashCode3 = (iHashCode2 + (l2 == null ? 0 : l2.hashCode())) * 31;
        List list = this.d;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        Integer num = this.e;
        return iHashCode4 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbU = d6e.u("ThreadBlockageInterval(startTime=", this.a, ", lastKnownTime=", this.b);
        sbU.append(", endTime=");
        sbU.append(this.c);
        sbU.append(", samples=");
        sbU.append(this.d);
        sbU.append(", code=");
        sbU.append(this.e);
        sbU.append(")");
        return sbU.toString();
    }

    public sqy(long j, Long l, Long l2, List list, Integer num) {
        this.a = j;
        this.b = l;
        this.c = l2;
        this.d = list;
        this.e = num;
    }
}
