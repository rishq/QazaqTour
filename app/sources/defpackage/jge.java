package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class jge {
    public final ggc a;
    public final boolean b;
    public final wsx c;
    public final boolean d;

    public jge(ggc ggcVar, boolean z, wsx wsxVar, int i) {
        ggcVar = (i & 1) != 0 ? null : ggcVar;
        z = (i & 2) != 0 ? false : z;
        wsxVar = (i & 4) != 0 ? wsx.All : wsxVar;
        boolean z2 = (i & 8) == 0;
        wsxVar.getClass();
        this.a = ggcVar;
        this.b = z;
        this.c = wsxVar;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof jge)) {
            return false;
        }
        jge jgeVar = (jge) obj;
        return this.a == jgeVar.a && this.b == jgeVar.b && this.c == jgeVar.c && this.d == jgeVar.d;
    }

    public final int hashCode() {
        ggc ggcVar = this.a;
        return Boolean.hashCode(this.d) + ((this.c.hashCode() + jg3.b((ggcVar == null ? 0 : ggcVar.hashCode()) * 31, 31, this.b)) * 31);
    }

    public final String toString() {
        return "Gating(featureFlag=" + this.a + ", requireAuthentication=" + this.b + ", supportedRegions=" + this.c + ", requiresTrailDetails=" + this.d + ")";
    }
}
