package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class os3 extends ms3 {
    public float f;

    public os3(float f) {
        super(null);
        this.f = f;
    }

    @Override // defpackage.ms3
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof os3) {
            float fK = k();
            float fK2 = ((os3) obj).k();
            if ((Float.isNaN(fK) && Float.isNaN(fK2)) || fK == fK2) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.ms3
    public final int hashCode() {
        int iHashCode = super.hashCode() * 31;
        float f = this.f;
        return iHashCode + (f != 0.0f ? Float.floatToIntBits(f) : 0);
    }

    @Override // defpackage.ms3
    public final float k() {
        char[] cArr;
        if (Float.isNaN(this.f) && (cArr = this.b) != null && cArr.length >= 1) {
            this.f = Float.parseFloat(f());
        }
        return this.f;
    }

    @Override // defpackage.ms3
    public final int l() {
        char[] cArr;
        if (Float.isNaN(this.f) && (cArr = this.b) != null && cArr.length >= 1) {
            this.f = Integer.parseInt(f());
        }
        return (int) this.f;
    }
}
