package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class oou implements qou {
    public final long a;
    public final String b;
    public final String c;

    public oou(long j, String str, String str2) {
        str.getClass();
        this.a = j;
        this.b = str;
        this.c = str2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oou)) {
            return false;
        }
        oou oouVar = (oou) obj;
        return v30.b(this.a, oouVar.a) && Intrinsics.f(this.b, oouVar.b) && this.c.equals(oouVar.c);
    }

    @Override // defpackage.qou
    public final uou getId() {
        return new uou(tou.Trail, this.a);
    }

    @Override // defpackage.qou
    public final String getName() {
        return this.b;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Long.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.p(rr4.w("Trail(canonicalId=", v30.d(this.a), ", name=", this.b, ", location="), this.c, ")");
    }
}
