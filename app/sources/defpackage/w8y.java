package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class w8y implements x8y {
    public final long a;
    public final boolean b;
    public final String c;
    public final String d;
    public final String e;

    public w8y(long j, boolean z, String str, String str2, String str3) {
        this.a = j;
        this.b = z;
        this.c = str;
        this.d = str2;
        this.e = str3;
    }

    @Override // defpackage.x8y
    public final String a() {
        return this.d;
    }

    @Override // defpackage.x8y
    public final long b() {
        return this.a;
    }

    @Override // defpackage.x8y
    public final boolean c() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w8y)) {
            return false;
        }
        w8y w8yVar = (w8y) obj;
        return this.a == w8yVar.a && this.b == w8yVar.b && this.c.equals(w8yVar.c) && this.d.equals(w8yVar.d) && this.e.equals(w8yVar.e);
    }

    public final int hashCode() {
        return this.e.hashCode() + fbu.a(fbu.a(jg3.b(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d);
    }

    public final String toString() {
        StringBuilder sbV = rr4.v("Tagged(userId=", this.a, ", isPro=", this.b);
        rr4.B(sbV, ", firstName=", this.c, ", displayName=", this.d);
        return u.q(sbV, ", slug=", this.e, ")");
    }
}
