package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class uws {
    public final long a;
    public final long b;
    public final cpy c;
    public final Float d;
    public final String e;
    public final cpy f;
    public final tws g;
    public final tfg h;
    public final boolean i;
    public final sws j;
    public final long k;

    public uws(long j, long j2, cpy cpyVar, Float f, String str, cpy cpyVar2, tws twsVar, tfg tfgVar, boolean z, sws swsVar) {
        str.getClass();
        this.a = j;
        this.b = j2;
        this.c = cpyVar;
        this.d = f;
        this.e = str;
        this.f = cpyVar2;
        this.g = twsVar;
        this.h = tfgVar;
        this.i = z;
        this.j = swsVar;
        this.k = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof uws) {
            uws uwsVar = (uws) obj;
            if (this.a == uwsVar.a && this.b == uwsVar.b && this.c.equals(uwsVar.c) && Intrinsics.f(this.d, uwsVar.d) && Intrinsics.f(this.e, uwsVar.e) && Intrinsics.f(this.f, uwsVar.f) && Intrinsics.f(this.g, uwsVar.g) && this.h.equals(uwsVar.h) && this.i == uwsVar.i && Intrinsics.f(this.j, uwsVar.j)) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iB = rr4.b(this.c, u.b(Long.hashCode(this.a) * 31, 31, this.b), 31);
        Float f = this.d;
        int iA = fbu.a((iB + (f == null ? 0 : f.hashCode())) * 31, 31, this.e);
        cpy cpyVar = this.f;
        int iHashCode = (iA + (cpyVar == null ? 0 : cpyVar.hashCode())) * 31;
        tws twsVar = this.g;
        int iB2 = jg3.b(fbu.b((iHashCode + (twsVar == null ? 0 : twsVar.hashCode())) * 961, 31, this.h.b), 31, this.i);
        sws swsVar = this.j;
        return iB2 + (swsVar != null ? swsVar.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sbT = u.t(this.b, "Review(id=", bot.b(this.a), ", userId=");
        sbT.append(", userDisplayName=");
        sbT.append(this.c);
        sbT.append(", rating=");
        sbT.append(this.d);
        sbT.append(", createdAt=");
        sbT.append(this.e);
        sbT.append(", comment=");
        sbT.append(this.f);
        sbT.append(", trailData=");
        sbT.append(this.g);
        sbT.append(", imageUrl=null, chips=");
        sbT.append(this.h);
        sbT.append(", belongsToCurrentUser=");
        sbT.append(this.i);
        sbT.append(", followStatus=");
        sbT.append(this.j);
        sbT.append(")");
        return sbT.toString();
    }
}
