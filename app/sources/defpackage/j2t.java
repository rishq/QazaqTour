package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@lmv
public final class j2t {
    public static final h2t Companion = new h2t();
    public static final xvh[] c;
    public final i2t a;
    public final f2t b;

    static {
        f2i f2iVar = f2i.PUBLICATION;
        c = new xvh[]{myh.a(f2iVar, new lws((byte) 6)), myh.a(f2iVar, new lws((byte) 7))};
    }

    public /* synthetic */ j2t(int i, i2t i2tVar, f2t f2tVar) {
        if (3 != (i & 3)) {
            waj.j0(i, 3, g2t.a.getDescriptor());
            throw null;
        }
        this.a = i2tVar;
        this.b = f2tVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j2t)) {
            return false;
        }
        j2t j2tVar = (j2t) obj;
        return this.a == j2tVar.a && this.b == j2tVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "RenewalOffer(type=" + this.a + ", contextArea=" + this.b + ")";
    }

    public j2t(i2t i2tVar, f2t f2tVar) {
        i2tVar.getClass();
        f2tVar.getClass();
        this.a = i2tVar;
        this.b = f2tVar;
    }
}
