package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class vnd {
    public final String a;
    public final cpy b;
    public final long c;

    public vnd(String str, cpy cpyVar, long j) {
        this.a = str;
        this.b = cpyVar;
        this.c = j;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vnd)) {
            return false;
        }
        vnd vndVar = (vnd) obj;
        if (!this.a.equals(vndVar.a) || !this.b.equals(vndVar.b)) {
            return false;
        }
        long j = vndVar.c;
        int i = xty.b;
        return wu9.d(this.c, j);
    }

    public final int hashCode() {
        int iB = rr4.b(this.b, this.a.hashCode() * 31, 31);
        int i = xty.b;
        vu9 vu9Var = wu9.c;
        return Long.hashCode(this.c) + iB;
    }

    public final String toString() {
        String strB = d6e.B("FoliageWeekId(value=", this.a, ")");
        String strB2 = xty.b(this.c);
        StringBuilder sb = new StringBuilder("FoliageWeek(id=");
        sb.append(strB);
        sb.append(", label=");
        sb.append(this.b);
        sb.append(", time=");
        return u.p(sb, strB2, ")");
    }
}
