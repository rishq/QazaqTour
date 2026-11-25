package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kru {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final i1r d;

    public kru(boolean z, boolean z2, boolean z3, i1r i1rVar) {
        i1rVar.getClass();
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = i1rVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kru)) {
            return false;
        }
        kru kruVar = (kru) obj;
        return this.a == kruVar.a && this.b == kruVar.b && this.c == kruVar.c && this.d == kruVar.d;
    }

    public final int hashCode() {
        return this.d.hashCode() + jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("EmptyStateAvailability(hasAccessToFeature=", this.a, ", isOnline=", this.b, ", canRequestReminder=");
        sbE.append(this.c);
        sbE.append(", premiumBadge=");
        sbE.append(this.d);
        sbE.append(")");
        return sbE.toString();
    }
}
