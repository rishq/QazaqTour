package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lou implements qou {
    public final long a;
    public final long b;
    public final String c;
    public final String d;

    public lou(long j, long j2, String str, String str2) {
        str.getClass();
        str2.getClass();
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof lou)) {
            return false;
        }
        lou louVar = (lou) obj;
        return this.a == louVar.a && this.b == louVar.b && Intrinsics.f(this.c, louVar.c) && Intrinsics.f(this.d, louVar.d);
    }

    @Override // defpackage.qou
    public final uou getId() {
        return c8j.V(this.a, this.b);
    }

    @Override // defpackage.qou
    public final String getName() {
        return this.c;
    }

    public final int hashCode() {
        return this.d.hashCode() + fbu.a(u.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbP = fbu.p(this.a, "CustomRoute(localId=", ", remoteId=");
        jg3.j(this.b, ", name=", this.c, sbP);
        return u.q(sbP, ", location=", this.d, ")");
    }
}
