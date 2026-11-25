package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sko implements tko {
    public final String a;
    public final zio b;

    public sko(String str, zio zioVar) {
        this.a = str;
        this.b = zioVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sko)) {
            return false;
        }
        sko skoVar = (sko) obj;
        return this.a.equals(skoVar.a) && this.b.equals(skoVar.b);
    }

    public final int hashCode() {
        return this.b.hashCode() + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "SetParameters(id=" + iho.a(this.a) + ", parameters=" + this.b + ")";
    }
}
