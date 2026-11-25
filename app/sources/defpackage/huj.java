package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class huj {
    public final boolean a;
    public final boolean b;
    public final boolean c;
    public final boolean d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final float h;
    public final boolean i;
    public final boolean j;
    public final boolean k;

    public huj(boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, float f, boolean z8, boolean z9, boolean z10) {
        this.a = z;
        this.b = z2;
        this.c = z3;
        this.d = z4;
        this.e = z5;
        this.f = z6;
        this.g = z7;
        this.h = f;
        this.i = z8;
        this.j = z9;
        this.k = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof huj)) {
            return false;
        }
        huj hujVar = (huj) obj;
        return this.a == hujVar.a && this.b == hujVar.b && this.c == hujVar.c && this.d == hujVar.d && this.e == hujVar.e && this.f == hujVar.f && this.g == hujVar.g && Float.compare(this.h, hujVar.h) == 0 && this.i == hujVar.i && this.j == hujVar.j && this.k == hujVar.k;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.k) + jg3.b(jg3.b(h18.b(jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(jg3.b(Boolean.hashCode(this.a) * 31, 31, this.b), 31, this.c), 31, this.d), 31, this.e), 31, this.f), 31, this.g), this.h, 31), 31, this.i), 31, this.j);
    }

    public final String toString() {
        StringBuilder sbE = phd.e("MapControlsState(centerButtonVisibility=", this.a, ", compassButtonVisibility=", this.b, ", isAlternateControlLocationsEnabled=");
        cy3.r(", is3dModeShownAsOption=", ", isIn3dMode=", sbE, this.c, this.d);
        cy3.r(", isRecenterButtonEnabled=", ", isRecenterTextButtonEnabled=", sbE, this.e, this.f);
        sbE.append(this.g);
        sbE.append(", trackingButtonRotation=");
        sbE.append(this.h);
        sbE.append(", isMapLoading=");
        cy3.r(", showLayerAndConditionsPill=", ", zoomToRouteButtonVisibility=", sbE, this.i, this.j);
        return u.m(")", sbE, this.k);
    }
}
