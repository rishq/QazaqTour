package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class pbd {
    public final float a;
    public final float b;

    public pbd(float f, j39 j39Var) {
        this.a = f;
        float fB = j39Var.b();
        float f2 = qbd.a;
        this.b = fB * 386.0878f * 160.0f * 0.84f;
    }

    public final obd a(float f) {
        float[] fArr = z51.a;
        float f2 = this.a;
        float f3 = this.b;
        double dA = z51.a(f, f2 * f3);
        double d = qbd.a;
        double d2 = d - 1.0d;
        return new obd(f, (float) (Math.exp((d / d2) * dA) * ((double) (f2 * f3))), (long) (Math.exp(dA / d2) * 1000.0d));
    }
}
