package defpackage;

import java.time.Instant;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sik {
    public final Instant a;
    public final List b;
    public final List c;
    public final l1o d;
    public final List e;
    public final List f;
    public final int g;
    public final List h;

    public sik(Instant instant, List list, List list2, l1o l1oVar, List list3, List list4, int i, List list5) {
        instant.getClass();
        list.getClass();
        list2.getClass();
        l1oVar.getClass();
        list3.getClass();
        list4.getClass();
        list5.getClass();
        this.a = instant;
        this.b = list;
        this.c = list2;
        this.d = l1oVar;
        this.e = list3;
        this.f = list4;
        this.g = i;
        this.h = list5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sik)) {
            return false;
        }
        sik sikVar = (sik) obj;
        return Intrinsics.f(this.a, sikVar.a) && Intrinsics.f(this.b, sikVar.b) && Intrinsics.f(this.c, sikVar.c) && Intrinsics.f(this.d, sikVar.d) && Intrinsics.f(this.e, sikVar.e) && Intrinsics.f(this.f, sikVar.f) && this.g == sikVar.g && Intrinsics.f(this.h, sikVar.h);
    }

    public final int hashCode() {
        return this.h.hashCode() + d6e.a(this.g, fbu.b(fbu.b((this.d.hashCode() + fbu.b(fbu.b(this.a.hashCode() * 31, 31, this.b), 31, this.c)) * 31, 31, this.e), 31, this.f), 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("MapboxOfflineSnapshot(capturedAt=");
        sb.append(this.a);
        sb.append(", regions=");
        sb.append(this.b);
        sb.append(", stylePacks=");
        sb.append(this.c);
        sb.append(", names=");
        sb.append(this.d);
        sb.append(", storage=");
        rr4.C(sb, this.e, ", failures=", this.f, ", successfulLoads=");
        sb.append(this.g);
        sb.append(", readErrors=");
        sb.append(this.h);
        sb.append(")");
        return sb.toString();
    }
}
