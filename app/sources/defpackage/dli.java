package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class dli {
    public static final dli c = new dli(mf5.a, false);
    public final nf5 a;
    public final boolean b;

    public dli(nf5 nf5Var, boolean z) {
        this.a = nf5Var;
        this.b = z;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof dli)) {
            return false;
        }
        dli dliVar = (dli) obj;
        return this.a.equals(dliVar.a) && this.b == dliVar.b;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "UserTrailStatus(completedStatus=" + this.a + ", isSaved=" + this.b + ")";
    }
}
