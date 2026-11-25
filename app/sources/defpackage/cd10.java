package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class cd10 extends ed10 {
    @Override // defpackage.ed10
    public final boolean a(long j, Object obj) {
        if (hd10.g) {
            return hd10.e(j, obj);
        }
        return ((byte) ((hd10.f(obj, (-4) & j) >>> ((int) ((j & 3) << 3))) & 255)) != 0;
    }

    @Override // defpackage.ed10
    public final double c(long j, Object obj) {
        return Double.longBitsToDouble(this.b.getLong(obj, j));
    }

    @Override // defpackage.ed10
    public final float d(long j, Object obj) {
        return Float.intBitsToFloat(this.b.getInt(obj, j));
    }

    @Override // defpackage.ed10
    public final void e(Object obj, long j, boolean z) {
        if (hd10.g) {
            hd10.k(j, obj, z ? (byte) 1 : (byte) 0);
        } else {
            hd10.l(j, obj, z ? (byte) 1 : (byte) 0);
        }
    }

    @Override // defpackage.ed10
    public final void f(Object obj, long j, byte b) {
        if (hd10.g) {
            hd10.k(j, obj, b);
        } else {
            hd10.l(j, obj, b);
        }
    }

    @Override // defpackage.ed10
    public final void g(Object obj, long j, double d) {
        this.b.putLong(obj, j, Double.doubleToLongBits(d));
    }

    @Override // defpackage.ed10
    public final void h(Object obj, long j, float f) {
        this.b.putInt(obj, j, Float.floatToIntBits(f));
    }

    @Override // defpackage.ed10
    public final boolean j() {
        return false;
    }
}
