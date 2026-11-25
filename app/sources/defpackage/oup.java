package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class oup {
    public final ybx a;
    public final apy b;
    public final boolean c;
    public final boolean d;

    public oup(ybx ybxVar, apy apyVar, boolean z, boolean z2) {
        ybxVar.getClass();
        this.a = ybxVar;
        this.b = apyVar;
        this.c = z;
        this.d = z2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof oup)) {
            return false;
        }
        oup oupVar = (oup) obj;
        return this.a == oupVar.a && this.b.equals(oupVar.b) && this.c == oupVar.c && this.d == oupVar.d;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.d) + jg3.b(cy3.b(this.a.hashCode() * 31, 31, this.b.a), 31, this.c);
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("PerMonthViewState(streakTense=");
        sb.append(this.a);
        sb.append(", subLabel=");
        sb.append(this.b);
        sb.append(", isFilled=");
        return rr4.m(", isCurrentMonth=", ")", sb, this.c, this.d);
    }
}
