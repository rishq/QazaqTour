package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i62 implements dcd {
    public float b = Math.max(1.0E-7f, Math.abs(0.1f));
    public float c = Math.max(1.0E-4f, 1.0f) * (-4.2f);

    @Override // defpackage.dcd
    public float f(float f, float f2, long j) {
        float f3 = this.c;
        return ((f2 / f3) * ((float) Math.exp((f3 * (j / 1000000)) / 1000.0f))) + (f - (f2 / f3));
    }

    @Override // defpackage.dcd
    public float o() {
        return this.b;
    }

    @Override // defpackage.dcd
    public long p(float f) {
        return ((long) ((((float) Math.log(this.b / Math.abs(f))) * 1000.0f) / this.c)) * 1000000;
    }

    @Override // defpackage.dcd
    public float s(float f, float f2) {
        float fAbs = Math.abs(f2);
        float f3 = this.b;
        if (fAbs <= f3) {
            return f;
        }
        double dLog = Math.log(Math.abs(f3 / f2));
        float f4 = this.c;
        return ((f2 / f4) * ((float) Math.exp((((double) f4) * ((dLog / ((double) f4)) * 1000.0d)) / 1000.0d))) + (f - (f2 / f4));
    }

    @Override // defpackage.dcd
    public float t(long j, float f) {
        return f * ((float) Math.exp(((j / 1000000) / 1000.0f) * this.c));
    }
}
