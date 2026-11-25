package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class yjo {
    public final String a;
    public final apy b;
    public final long c;

    public yjo(String str, apy apyVar, long j) {
        this.a = str;
        this.b = apyVar;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yjo)) {
            return false;
        }
        yjo yjoVar = (yjo) obj;
        if (!this.a.equals(yjoVar.a) || !this.b.equals(yjoVar.b)) {
            return false;
        }
        long j = yjoVar.c;
        int i = xty.b;
        return wu9.d(this.c, j);
    }

    public final int hashCode() {
        int iB = cy3.b(this.a.hashCode() * 31, 31, this.b.a);
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.c) + iB;
    }

    public final String toString() {
        String strB = xty.b(this.c);
        StringBuilder sb = new StringBuilder("SnapPoint(id=");
        sb.append(this.a);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", time=");
        return u.p(sb, strB, ")");
    }
}
