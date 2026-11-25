package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wkv implements alv {
    public final String a;
    public final hfn b;

    public wkv(hfn hfnVar, String str) {
        this.a = str;
        this.b = hfnVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof wkv)) {
            return false;
        }
        wkv wkvVar = (wkv) obj;
        return this.a.equals(wkvVar.a) && this.b.equals(wkvVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "InitiateGarminAuth(authUrl=" + this.a + ", requestToken=" + this.b + ")";
    }
}
