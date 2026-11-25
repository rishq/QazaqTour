package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class t1w implements u1w {
    public final di a;
    public final tfg b;
    public final float c;
    public final vyv d;

    public t1w(di diVar, tfg tfgVar, float f, vyv vyvVar) {
        this.a = diVar;
        this.b = tfgVar;
        this.c = f;
        this.d = vyvVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1w)) {
            return false;
        }
        t1w t1wVar = (t1w) obj;
        return this.a.equals(t1wVar.a) && this.b.equals(t1wVar.b) && Float.compare(this.c, t1wVar.c) == 0 && this.d.equals(t1wVar.d);
    }

    public final int hashCode() {
        return this.d.hashCode() + h18.b(fbu.b(this.a.a.hashCode() * 31, 31, this.b.b), this.c, 31);
    }

    public final String toString() {
        return "GenerateAsset(flyover=" + this.a + ", stats=" + this.b + ", aspectRatio=" + this.c + ", shareDestination=" + this.d + ")";
    }
}
