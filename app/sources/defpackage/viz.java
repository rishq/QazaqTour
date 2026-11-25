package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class viz {
    public final String a;
    public final wiz b;

    public viz(String str, wiz wizVar) {
        wizVar.getClass();
        this.a = str;
        this.b = wizVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof viz)) {
            return false;
        }
        viz vizVar = (viz) obj;
        return this.a.equals(vizVar.a) && this.b == vizVar.b;
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "TrailBadge(displayName=" + this.a + ", type=" + this.b + ")";
    }
}
