package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ia00 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final x8g e;
    public final ufx f;
    public final ufx g;

    public ia00(int i, int i2, int i3, int i4, x8g x8gVar, ufx ufxVar, ufx ufxVar2) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = x8gVar;
        this.f = ufxVar;
        this.g = ufxVar2;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ia00)) {
            return false;
        }
        ia00 ia00Var = (ia00) obj;
        return this.a == ia00Var.a && this.b == ia00Var.b && this.c == ia00Var.c && this.d == ia00Var.d && this.e.equals(ia00Var.e) && this.f.equals(ia00Var.f) && this.g.equals(ia00Var.g);
    }

    public final int hashCode() {
        return this.g.hashCode() + h18.c(this.f, (this.e.hashCode() + d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31)) * 31, 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "TrailInfoDialogContent(titleRes=", ", bodyRes=", ", primaryCtaRes=");
        h18.o(this.c, this.d, ", iconContentDescriptionRes=", ", iconSource=", sbS);
        sbS.append(this.e);
        sbS.append(", iconTint=");
        sbS.append(this.f);
        sbS.append(", iconBackground=");
        sbS.append(this.g);
        sbS.append(")");
        return sbS.toString();
    }
}
