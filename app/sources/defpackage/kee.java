package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class kee {
    public final boolean a;
    public final boolean b;
    public final boolean c;

    public kee(boolean z, boolean z2, boolean z3) {
        this.a = z;
        this.b = z2;
        this.c = z3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof kee)) {
            return false;
        }
        kee keeVar = (kee) obj;
        return this.a == keeVar.a && this.b == keeVar.b && this.c == keeVar.c;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.c) + jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b);
    }

    public final String toString() {
        return u.m(")", phd.e("GateState(active=", this.a, ", canShowStartNav=", this.b, ", mtacFlagEnabled="), this.c);
    }
}
