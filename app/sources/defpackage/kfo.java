package defpackage;

import java.time.ZonedDateTime;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kfo {
    public final String a;
    public final Integer b;
    public final ZonedDateTime c;
    public final List d;
    public final jfo e;
    public final long f;

    public kfo(String str, Integer num, ZonedDateTime zonedDateTime, List list, jfo jfoVar, long j) {
        zonedDateTime.getClass();
        list.getClass();
        this.a = str;
        this.b = num;
        this.c = zonedDateTime;
        this.d = list;
        this.e = jfoVar;
        this.f = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kfo)) {
            return false;
        }
        kfo kfoVar = (kfo) obj;
        return Intrinsics.f(this.a, kfoVar.a) && Intrinsics.f(this.b, kfoVar.b) && Intrinsics.f(this.c, kfoVar.c) && Intrinsics.f(this.d, kfoVar.d) && this.e.equals(kfoVar.e) && this.f == kfoVar.f;
    }

    public final int hashCode() {
        String str = this.a;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.b;
        return Long.hashCode(this.f) + ((this.e.hashCode() + fbu.b((this.c.hashCode() + ((iHashCode + (num != null ? num.hashCode() : 0)) * 31)) * 31, 31, this.d)) * 31);
    }

    public final String toString() {
        return "Review(commentHtml=" + this.a + ", rating=" + this.b + ", date=" + this.c + ", chips=" + this.d + ", user=" + this.e + ", key=" + this.f + ")";
    }
}
