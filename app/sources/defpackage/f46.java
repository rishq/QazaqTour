package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class f46 extends g46 {
    public final String b;
    public final pz0 c;

    public f46(String str, pz0 pz0Var) {
        this.b = str;
        this.c = pz0Var;
    }

    @Override // defpackage.g46
    public final x16 a() {
        return x16.Reactions;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f46)) {
            return false;
        }
        f46 f46Var = (f46) obj;
        return this.b.equals(f46Var.b) && this.c.equals(f46Var.c);
    }

    public final int hashCode() {
        return this.c.hashCode() + (this.b.hashCode() * 31);
    }

    public final String toString() {
        return "ReactionsListConfig(reactionsUrl=" + this.b + ", feedAnalyticsPost=" + this.c + ")";
    }
}
