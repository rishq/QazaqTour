package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kra {
    public final long a;
    public final String b;
    public final int c;
    public final long d;

    public kra(int i, long j, long j2, String str) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = i;
        this.d = j2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kra)) {
            return false;
        }
        kra kraVar = (kra) obj;
        return this.a == kraVar.a && Intrinsics.f(this.b, kraVar.b) && this.c == kraVar.c && this.d == kraVar.d;
    }

    public final int hashCode() {
        return Long.hashCode(this.d) + d6e.a(this.c, fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "EntityTrailPermit(trailId=", ", permitJson=", this.b);
        sbS.append(", jsonVersion=");
        sbS.append(this.c);
        sbS.append(", remindersUserId=");
        return d6e.r(sbS, ")", this.d);
    }
}
