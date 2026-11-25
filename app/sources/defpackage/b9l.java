package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class b9l implements j9l {
    public final int a;
    public final boolean b;

    public b9l(int i, boolean z) {
        this.a = i;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b9l)) {
            return false;
        }
        b9l b9lVar = (b9l) obj;
        return this.a == b9lVar.a && this.b == b9lVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (Integer.hashCode(this.a) * 961);
    }

    public final String toString() {
        return "GoToUrl(urlRes=" + this.a + ", userRemoteId=null, forceExternal=" + this.b + ")";
    }
}
