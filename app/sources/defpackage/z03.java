package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class z03 implements rwv {
    public final /* synthetic */ byte a;
    public final /* synthetic */ float b;

    public /* synthetic */ z03(float f, byte b) {
        this.a = b;
        this.b = f;
    }

    @Override // defpackage.rwv
    public final p45 a(long j, huh huhVar, j39 j39Var) {
        byte b = this.a;
        float f = this.b;
        huhVar.getClass();
        j39Var.getClass();
        switch (b) {
            case 0:
                int i = (int) (j & 4294967295L);
                long jFloatToRawIntBits = (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits((1.0f - f) * Float.intBitsToFloat(i))) & 4294967295L);
                float fIntBitsToFloat = Float.intBitsToFloat((int) (j >> 32));
                return new jeo(cn1.d(jFloatToRawIntBits, (((long) Float.floatToRawIntBits(Float.intBitsToFloat(i))) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)));
            default:
                return new jeo(cn1.e((((long) Float.floatToRawIntBits(0.0f)) & 4294967295L) | (Float.floatToRawIntBits(-f) << 32), bhw.a(j, 2, 0.0f, 0.0f)));
        }
    }

    public final String toString() {
        switch (this.a) {
            case 0:
                return u.i("revealShape(percentVisible = ", this.b, ")");
            default:
                return u.i("revealShape(markerBleedPx = ", this.b, ")");
        }
    }
}
