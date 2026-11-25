package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ll7 {
    public final float a;
    public final float b;
    public final float c;
    public final int d;
    public final float e;
    public final f7w f;
    public final boolean g;
    public final boolean h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public ll7(float f, float f2, float f3, int i, float f4, f7w f7wVar) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        this.d = i;
        this.e = f4;
        this.f = f7wVar;
        boolean z = f > 0.0f;
        boolean z2 = f2 > 0.0f;
        this.g = f3 > 0.0f;
        this.h = !z2;
        this.i = z2;
        this.j = z2;
        this.k = z;
    }

    public static ll7 a(ll7 ll7Var, float f, float f2, float f3, int i, float f4, f7w f7wVar, int i2) {
        if ((i2 & 1) != 0) {
            f = ll7Var.a;
        }
        float f5 = f;
        if ((i2 & 2) != 0) {
            f2 = ll7Var.b;
        }
        float f6 = f2;
        if ((i2 & 4) != 0) {
            f3 = ll7Var.c;
        }
        float f7 = f3;
        if ((i2 & 8) != 0) {
            i = ll7Var.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            f4 = ll7Var.e;
        }
        float f8 = f4;
        if ((i2 & 32) != 0) {
            f7wVar = ll7Var.f;
        }
        ll7Var.getClass();
        return new ll7(f5, f6, f7, i3, f8, f7wVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ll7)) {
            return false;
        }
        ll7 ll7Var = (ll7) obj;
        return Float.compare(this.a, ll7Var.a) == 0 && Float.compare(this.b, ll7Var.b) == 0 && Float.compare(this.c, ll7Var.c) == 0 && this.d == ll7Var.d && Float.compare(this.e, ll7Var.e) == 0 && this.f == ll7Var.f;
    }

    public final int hashCode() {
        int iB = h18.b(d6e.a(this.d, h18.b(h18.b(Float.hashCode(this.a) * 31, this.b, 31), this.c, 31), 31), this.e, 31);
        f7w f7wVar = this.f;
        return iB + (f7wVar == null ? 0 : f7wVar.hashCode());
    }

    public final String toString() {
        StringBuilder sbU = rr4.u("CustomRouteEditorTransitionViewState(collapsedTransitionProgress=", this.a, ", midExpandedTransitionProgress=", this.b, ", expandedTransitionProgress=");
        sbU.append(this.c);
        sbU.append(", saveFabOffsetPx=");
        sbU.append(this.d);
        sbU.append(", routeTitleAlpha=");
        sbU.append(this.e);
        sbU.append(", requestedSheetState=");
        sbU.append(this.f);
        sbU.append(")");
        return sbU.toString();
    }
}
