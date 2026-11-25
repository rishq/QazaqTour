package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class dp2 {
    public final boolean a;
    public final boolean b;
    public final eez c;

    public dp2(boolean z, boolean z2, eez eezVar) {
        eezVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = eezVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dp2)) {
            return false;
        }
        dp2 dp2Var = (dp2) obj;
        return this.a == dp2Var.a && this.b == dp2Var.b && this.c == dp2Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("MonitoringInput(flagEnabled=", this.a, ", prefEnabled=", this.b, ", recorderStatus=");
        sbE.append(this.c);
        sbE.append(")");
        return sbE.toString();
    }
}
