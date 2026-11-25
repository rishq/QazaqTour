package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class tpt implements upt {
    public final long a;
    public final String b;
    public final String c;

    public tpt(long j, String str, String str2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof tpt)) {
            return false;
        }
        tpt tptVar = (tpt) obj;
        return this.a == tptVar.a && Intrinsics.f(this.b, tptVar.b) && this.c.equals(tptVar.c);
    }

    @Override // defpackage.upt
    public final String getName() {
        return this.b;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.q(rr4.s(this.a, "Trail(remoteId=", ", name=", this.b), ", imageUrl=", this.c, ")");
    }
}
