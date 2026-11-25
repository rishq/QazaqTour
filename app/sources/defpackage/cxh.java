package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class cxh {
    public final String a;

    public cxh(String str) {
        this.a = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof cxh) {
            return this.a.equals(((cxh) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return u.p(new StringBuilder("StringHeaderFactory{value='"), this.a, "'}");
    }
}
