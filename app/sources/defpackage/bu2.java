package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bu2 {
    public static final bu2 c;
    public final boolean a;
    public final wvv b;

    static {
        wvv wvvVar = wvv.UNDEFINED_SEVERITY_NUMBER;
        c = new bu2(true, wvvVar);
        new bu2(false, wvvVar);
    }

    public bu2(boolean z, wvv wvvVar) {
        this.a = z;
        if (wvvVar != null) {
            this.b = wvvVar;
        } else {
            k530.j("Null minimumSeverity");
            throw null;
        }
    }

    public static phm a() {
        return new phm((exu) null);
    }

    public final wvv b() {
        return this.b;
    }

    public final boolean c() {
        return this.a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof bu2)) {
            return false;
        }
        bu2 bu2Var = (bu2) obj;
        return this.a == bu2Var.a && this.b.equals(bu2Var.b);
    }

    public final int hashCode() {
        return ((this.b.hashCode() ^ (((this.a ? 1231 : 1237) ^ 1000003) * 1000003)) * 1000003) ^ 1237;
    }

    public final String toString() {
        return "LoggerConfig{enabled=" + this.a + ", minimumSeverity=" + this.b + ", traceBased=false}";
    }
}
