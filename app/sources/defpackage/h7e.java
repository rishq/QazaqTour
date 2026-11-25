package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class h7e extends s7e {
    public final int a;
    public final String b;
    public final v7e c;

    public h7e(int i, String str, v7e v7eVar) {
        v7eVar.getClass();
        this.a = i;
        this.b = str;
        this.c = v7eVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h7e)) {
            return false;
        }
        h7e h7eVar = (h7e) obj;
        return this.a == h7eVar.a && this.b.equals(h7eVar.b) && this.c == h7eVar.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + fbu.a(Integer.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbM = yjx.m(this.a, "DistinctPhotosViewed(count=", ", section=", t9e.a(this.b), ", viewType=");
        sbM.append(this.c);
        sbM.append(")");
        return sbM.toString();
    }
}
