package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@lmv
public final class kzi extends qzi {
    public static final jzi Companion = new jzi();
    public final long d;
    public final boolean e;
    public final long f;
    public final long g;
    public final String h;
    public final String i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ kzi(int i, boolean z, long j, boolean z2, long j2, long j3, String str, String str2) {
        super(z, 0);
        if (31 != (i & 31)) {
            waj.j0(i, 31, izi.a.getDescriptor());
            throw null;
        }
        this.d = j;
        this.e = z2;
        this.f = j2;
        this.g = j3;
        if ((i & 32) == 0) {
            this.h = "";
        } else {
            this.h = str;
        }
        if ((i & 64) == 0) {
            this.i = "";
        } else {
            this.i = str2;
        }
    }

    public final String b() {
        return this.h;
    }

    public final long c() {
        return this.f;
    }

    public final long d() {
        return this.g;
    }

    public final String e() {
        return this.i;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kzi)) {
            return false;
        }
        kzi kziVar = (kzi) obj;
        return this.d == kziVar.d && this.e == kziVar.e && this.f == kziVar.f && this.g == kziVar.g && Intrinsics.f(this.h, kziVar.h) && Intrinsics.f(this.i, kziVar.i);
    }

    public final long f() {
        return this.d;
    }

    public final int hashCode() {
        return this.i.hashCode() + fbu.a(u.b(u.b(jg3.b(Long.hashCode(this.d) * 31, 31, this.e), 31, this.f), 31, this.g), 31, this.h);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("List(userRemoteId=", this.d, ", isCurrentSelfUser=", this.e);
        u.B(this.f, ", localId=", ", remoteId=", sbV);
        jg3.j(this.g, ", invite=", this.h, sbV);
        return u.q(sbV, ", slug=", this.i, ")");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzi(long j, boolean z, long j2, long j3, String str, String str2) {
        super(z);
        str.getClass();
        str2.getClass();
        this.d = j;
        this.e = z;
        this.f = j2;
        this.g = j3;
        this.h = str;
        this.i = str2;
    }

    public /* synthetic */ kzi(long j, boolean z, long j2, long j3, int i) {
        this(j, z, j2, j3, "", "");
    }
}
