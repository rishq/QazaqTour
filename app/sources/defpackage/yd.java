package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class yd {
    public final String a;
    public final boolean b;
    public final nnx c;

    public yd(nnx nnxVar, String str, boolean z) {
        this.a = str;
        this.b = z;
        this.c = nnxVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof yd)) {
            return false;
        }
        yd ydVar = (yd) obj;
        return this.a.equals(ydVar.a) && this.b == ydVar.b && this.c.equals(ydVar.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(this.a.hashCode() * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbR = sh5.r(this.b, "ActiveStoreSubscription(productId=", q20.a(this.a), ", autoRenewing=", ", tier=");
        sbR.append(this.c);
        sbR.append(")");
        return sbR.toString();
    }
}
