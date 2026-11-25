package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class j1p implements k1p {
    public final String a;
    public final String b;
    public final s8q c;

    public j1p(String str, String str2, s8q s8qVar) {
        this.a = str;
        this.b = str2;
        this.c = s8qVar;
    }

    @Override // defpackage.k1p
    public final String a() {
        return this.b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j1p)) {
            return false;
        }
        j1p j1pVar = (j1p) obj;
        return this.a.equals(j1pVar.a) && this.b.equals(j1pVar.b) && this.c.equals(j1pVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbW = rr4.w("Trail(photoCursor=", this.a, ", groupName=", this.b, ", photo=");
        sbW.append(this.c);
        sbW.append(")");
        return sbW.toString();
    }
}
