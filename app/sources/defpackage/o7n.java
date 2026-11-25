package defpackage;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class o7n implements q7n {
    public final String a;
    public final boolean b;
    public final boolean c;
    public final f7n d;
    public final String e;
    public final String f;
    public final String g;
    public final String h;
    public final m7n i;
    public final List j;

    public o7n(String str, boolean z, boolean z2, f7n f7nVar, String str2, String str3, String str4, String str5, m7n m7nVar, List list) {
        this.a = str;
        this.b = z;
        this.c = z2;
        this.d = f7nVar;
        this.e = str2;
        this.f = str3;
        this.g = str4;
        this.h = str5;
        this.i = m7nVar;
        this.j = list;
    }

    @Override // defpackage.r7n
    public final String b() {
        return this.g;
    }

    @Override // defpackage.r7n
    public final String e() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o7n)) {
            return false;
        }
        o7n o7nVar = (o7n) obj;
        return this.a.equals(o7nVar.a) && this.b == o7nVar.b && this.c == o7nVar.c && Intrinsics.f(this.d, o7nVar.d) && this.e.equals(o7nVar.e) && this.f.equals(o7nVar.f) && this.g.equals(o7nVar.g) && this.h.equals(o7nVar.h) && Intrinsics.f(this.i, o7nVar.i) && this.j.equals(o7nVar.j);
    }

    @Override // defpackage.r7n
    public final String getTitle() {
        return this.e;
    }

    @Override // defpackage.r7n
    public final boolean h() {
        return this.b;
    }

    public final int hashCode() {
        int iB = jg3.b(jg3.b(this.a.hashCode() * 31, 31, this.b), 31, this.c);
        f7n f7nVar = this.d;
        int iA = fbu.a(fbu.a(fbu.a(fbu.a((iB + (f7nVar == null ? 0 : f7nVar.hashCode())) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
        m7n m7nVar = this.i;
        return this.j.hashCode() + ((iA + (m7nVar != null ? cq10.m393hashCodeimpl(m7nVar.a) : 0)) * 31);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "PinnedFollowRequests(id=", uzs.a(this.a), ", isRead=", ", isSeen=");
        sbR.append(this.c);
        sbR.append(", markAsReadLink=");
        sbR.append(this.d);
        sbR.append(", title=");
        rr4.B(sbR, this.e, ", subtitle=", this.f, ", timestamp=");
        rr4.B(sbR, this.g, ", timestampMessage=", this.h, ", viewConnectionsLink=");
        sbR.append(this.i);
        sbR.append(", userIds=");
        sbR.append(this.j);
        sbR.append(")");
        return sbR.toString();
    }
}
