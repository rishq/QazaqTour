package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class o7w {
    public final float a;
    public final float b;
    public zis c;
    public long d;
    public float e;
    public long f;
    public zis g;
    public zis h;

    public o7w(float f, float f2) {
        this.a = f;
        if (f2 < 0.0f) {
            k530.l("The shimmer's rotation must be a positive number");
            throw null;
        }
        this.b = (((-Math.abs((f2 % 180.0f) - 90.0f)) + 90.0f) / 180.0f) * 3.1415927f;
        this.d = 0L;
        this.f = 9205357640488583168L;
        zis zisVar = zis.e;
        this.g = zisVar;
        this.h = zisVar;
    }

    public final void a() {
        if (this.h.g()) {
            return;
        }
        zis zisVar = this.c;
        if (zisVar == null) {
            zisVar = this.h;
        }
        this.g = zisVar;
        this.f = z1o.i(this.h.e() ^ (-9223372034707292160L), this.g.c());
        long jD = this.g.d();
        if (bhw.b(this.d, jD)) {
            return;
        }
        this.d = jD;
        float fE = bhw.e(jD) / 2.0f;
        float fSqrt = (float) Math.sqrt(((float) Math.pow(fE, 2.0d)) + ((float) Math.pow(bhw.c(this.d) / 2.0f, 2.0d)));
        this.e = (((float) Math.cos(((float) Math.acos(fE / fSqrt)) - this.b)) * fSqrt * 2.0f) + this.a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!o7w.class.equals(obj != null ? obj.getClass() : null)) {
            return false;
        }
        obj.getClass();
        o7w o7wVar = (o7w) obj;
        return this.a == o7wVar.a && this.b == o7wVar.b;
    }

    public final int hashCode() {
        return Float.hashCode(this.b) + (Float.hashCode(this.a) * 31);
    }
}
