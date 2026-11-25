package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class ca10 {
    public final ggc a;
    public final boolean b;
    public final da10 c;

    public ca10(ggc ggcVar, boolean z, da10 da10Var) {
        ggcVar.getClass();
        da10Var.getClass();
        this.a = ggcVar;
        this.b = z;
        this.c = da10Var;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ca10)) {
            return false;
        }
        ca10 ca10Var = (ca10) obj;
        return this.a == ca10Var.a && this.b == ca10Var.b && this.c == ca10Var.c;
    }

    public final int hashCode() {
        return this.c.hashCode() + jg3.b(((((this.a.hashCode() * 31) + 1159493908) * 31) - 1226780997) * 31, 31, this.b);
    }

    public final String toString() {
        return "BatterySaverUiItem(featureFlag=" + this.a + ", description=Pauses third party telemetry during a navigator session. Telemetry resumes after the navigator session is completed., readableName=Disable third party analytics, enabled=" + this.b + ", severity=" + this.c + ")";
    }
}
