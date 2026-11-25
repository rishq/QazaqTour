package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mfr implements ofr {
    public final lfr a;
    public final rfr b;
    public final int c;
    public final int d;

    public mfr(lfr lfrVar, rfr rfrVar, int i, int i2) {
        this.a = lfrVar;
        this.b = rfrVar;
        this.c = i;
        this.d = i2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof mfr)) {
            return false;
        }
        mfr mfrVar = (mfr) obj;
        return this.a.equals(mfrVar.a) && this.b.equals(mfrVar.b) && this.c == mfrVar.c && this.d == mfrVar.d;
    }

    public final int hashCode() {
        return Integer.hashCode(this.d) + d6e.a(this.c, (this.b.hashCode() + (this.a.hashCode() * 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("Paging(content=");
        sb.append(this.a);
        sb.append(", style=");
        sb.append(this.b);
        sb.append(", pageCount=");
        return rr4.g(this.c, this.d, ", selectedPage=", ")", sb);
    }
}
