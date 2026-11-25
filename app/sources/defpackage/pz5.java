package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class pz5 {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;

    public pz5(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9) {
        this.a = i;
        this.b = i2;
        this.c = i3;
        this.d = i4;
        this.e = i5;
        this.f = i6;
        this.g = i7;
        this.h = i8;
        this.i = i9;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof pz5)) {
            return false;
        }
        pz5 pz5Var = (pz5) obj;
        return this.a == pz5Var.a && this.b == pz5Var.b && this.c == pz5Var.c && this.d == pz5Var.d && this.e == pz5Var.e && this.f == pz5Var.f && this.g == pz5Var.g && this.h == pz5Var.h && this.i == pz5Var.i;
    }

    public final int hashCode() {
        return Integer.hashCode(this.i) + d6e.a(this.h, d6e.a(this.g, d6e.a(this.f, d6e.a(this.e, d6e.a(this.d, d6e.a(this.c, d6e.a(this.b, Integer.hashCode(this.a) * 31, 31), 31), 31), 31), 31), 31), 31);
    }

    public final String toString() {
        StringBuilder sbS = d6e.s(this.a, this.b, "ConnectedResources(uploadActivitiesTitleRes=", ", uploadActivitiesDescriptionRes=", ", sendRoutesTitleRes=");
        h18.o(this.c, this.d, ", sendRoutesDescriptionRes=", ", disconnectCtaRes=", sbS);
        h18.o(this.e, this.f, ", disconnectDialogTitleRes=", ", disconnectDialogDescriptionRes=", sbS);
        h18.o(this.g, this.h, ", autoSendToggleContentDescriptionRes=", ", autoSendInfoDialogDescriptionRes=", sbS);
        return d6e.q(sbS, ")", this.i);
    }
}
