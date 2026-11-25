package defpackage;

import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mvw {
    public final String a;
    public final long b;
    public final long c;
    public final v7a d;
    public final d5a e;
    public final boolean f;
    public final boolean g;
    public final Map h;
    public final List i;
    public final hta j;

    public mvw(String str, long j, long j2, v7a v7aVar, d5a d5aVar, boolean z, boolean z2, Map map, List list, hta htaVar) {
        str.getClass();
        d5aVar.getClass();
        map.getClass();
        list.getClass();
        this.a = str;
        this.b = j;
        this.c = j2;
        this.d = v7aVar;
        this.e = d5aVar;
        this.f = z;
        this.g = z2;
        this.h = map;
        this.i = list;
        this.j = htaVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mvw)) {
            return false;
        }
        mvw mvwVar = (mvw) obj;
        return Intrinsics.f(this.a, mvwVar.a) && this.b == mvwVar.b && this.c == mvwVar.c && Intrinsics.f(this.d, mvwVar.d) && Intrinsics.f(this.e, mvwVar.e) && this.f == mvwVar.f && this.g == mvwVar.g && Intrinsics.f(this.h, mvwVar.h) && Intrinsics.f(this.i, mvwVar.i) && Intrinsics.f(this.j, mvwVar.j);
    }

    public final int hashCode() {
        int iB = u.b(u.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        v7a v7aVar = this.d;
        int iB2 = fbu.b(yjx.a(jg3.b(jg3.b((this.e.hashCode() + ((iB + (v7aVar == null ? 0 : v7aVar.hashCode())) * 31)) * 31, 31, this.f), 31, this.g), 31, this.h), 31, this.i);
        hta htaVar = this.j;
        return iB2 + (htaVar != null ? htaVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "BufferedRecordCompletedSpan(name=", this.a, ", startTimeMs=");
        u.B(this.c, ", endTimeMs=", ", parent=", sbT);
        sbT.append(this.d);
        sbT.append(", type=");
        sbT.append(this.e);
        sbT.append(", internal=");
        cy3.r(", private=", ", attributes=", sbT, this.f, this.g);
        sbT.append(this.h);
        sbT.append(", events=");
        sbT.append(this.i);
        sbT.append(", errorCode=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }
}
