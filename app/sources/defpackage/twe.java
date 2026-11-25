package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class twe {
    public final String a;

    public /* synthetic */ twe(String str) {
        this.a = str;
    }

    public static final /* synthetic */ twe a(String str) {
        return new twe(str);
    }

    public final boolean equals(Object obj) {
        if (obj instanceof twe) {
            return this.a.equals(((twe) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return d6e.B("StyleUri(value=", this.a, ")");
    }
}
