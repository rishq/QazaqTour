package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z9x extends ebl {
    public final aax a;
    public rzw b;
    public y9x c;

    public z9x() {
        aax aaxVar = new aax();
        aaxVar.k = false;
        this.a = aaxVar;
        this.c = aaxVar;
    }

    @Override // defpackage.ebl
    public final float a() {
        return this.c.a();
    }

    public final void b(float f, float f2, float f3, float f4, float f5, float f6) {
        aax aaxVar = this.a;
        this.c = aaxVar;
        aaxVar.l = f;
        boolean z = f > f2;
        aaxVar.k = z;
        if (z) {
            aaxVar.d(-f3, f - f2, f5, f6, f4);
        } else {
            aaxVar.d(f3, f2 - f, f5, f6, f4);
        }
    }

    @Override // android.animation.TimeInterpolator
    public final float getInterpolation(float f) {
        return this.c.getInterpolation(f);
    }
}
