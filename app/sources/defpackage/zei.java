package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class zei implements bfi {
    public final long a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final String f;

    public zei(long j, String str, String str2, String str3, String str4, String str5) {
        this.a = j;
        this.b = str;
        this.c = str2;
        this.d = str3;
        this.e = str4;
        this.f = str5;
    }

    @Override // defpackage.bfi
    public final String a() {
        return this.c;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zei)) {
            return false;
        }
        zei zeiVar = (zei) obj;
        return this.a == zeiVar.a && this.b.equals(zeiVar.b) && this.c.equals(zeiVar.c) && this.d.equals(zeiVar.d) && this.e.equals(zeiVar.e) && this.f.equals(zeiVar.f);
    }

    @Override // defpackage.bfi
    public final String getName() {
        return this.b;
    }

    public final int hashCode() {
        return this.f.hashCode() + fbu.a(fbu.a(fbu.a(fbu.a(Long.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e);
    }

    public final String toString() {
        StringBuilder sbS = rr4.s(this.a, "ExploreCollection(listId=", ", name=", this.b);
        rr4.B(sbS, ", photoUrl=", this.c, ", slug=", this.d);
        rr4.B(sbS, ", typeLabel=", this.e, ", locationLabel=", this.f);
        sbS.append(")");
        return sbS.toString();
    }
}
