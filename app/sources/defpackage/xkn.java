package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@lmv
public final class xkn {
    public static final wkn Companion = new wkn();
    public static final xvh[] c = {null, myh.a(f2i.PUBLICATION, new c3n(3))};
    public final long a;
    public final cln b;

    public /* synthetic */ xkn(int i, long j, cln clnVar) {
        if (2 != (i & 2)) {
            waj.j0(i, 2, vkn.a.getDescriptor());
            throw null;
        }
        if ((i & 1) == 0) {
            this.a = 1757703014L;
        } else {
            this.a = j;
        }
        this.b = clnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof xkn)) {
            return false;
        }
        xkn xknVar = (xkn) obj;
        return this.a == xknVar.a && this.b == xknVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (Long.hashCode(this.a) * 31);
    }

    public final String toString() {
        return "Metadata(createdAtSecs=" + this.a + ", status=" + this.b + ")";
    }
}
