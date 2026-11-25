package defpackage;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dzx {
    public final i1y a;
    public final czx b;
    public final Long c;
    public final String d;
    public final List e;

    public dzx(i1y i1yVar, czx czxVar, Long l, String str, List list) {
        i1yVar.getClass();
        czxVar.getClass();
        list.getClass();
        this.a = i1yVar;
        this.b = czxVar;
        this.c = l;
        this.d = str;
        this.e = list;
    }

    public static dzx a(dzx dzxVar, czx czxVar, Long l, String str, ArrayList arrayList, int i) {
        czx czxVar2 = czxVar;
        i1y i1yVar = dzxVar.a;
        if ((i & 2) != 0) {
            czxVar2 = dzxVar.b;
        }
        if ((i & 4) != 0) {
            l = dzxVar.c;
        }
        if ((i & 8) != 0) {
            str = dzxVar.d;
        }
        List list = arrayList;
        if ((i & 16) != 0) {
            list = dzxVar.e;
        }
        List list2 = list;
        i1yVar.getClass();
        czxVar2.getClass();
        list2.getClass();
        String str2 = str;
        return new dzx(i1yVar, czxVar2, l, str2, list2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dzx)) {
            return false;
        }
        dzx dzxVar = (dzx) obj;
        return this.a == dzxVar.a && this.b == dzxVar.b && Intrinsics.f(this.c, dzxVar.c) && Intrinsics.f(this.d, dzxVar.d) && Intrinsics.f(this.e, dzxVar.e);
    }

    public final int hashCode() {
        int iHashCode = (this.b.hashCode() + (this.a.hashCode() * 31)) * 31;
        Long l = this.c;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        String str = this.d;
        return this.e.hashCode() + ((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("TaskResult(name=");
        sb.append(this.a);
        sb.append(", status=");
        sb.append(this.b);
        sb.append(", durationMillis=");
        h18.s(sb, this.c, ", errorMessage=", this.d, ", serverErrorCodes=");
        return u.l(")", sb, this.e);
    }
}
