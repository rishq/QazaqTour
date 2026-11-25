package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class u0g implements rwv {
    public static final u0g b = new u0g(0);
    public static final u0g c = new u0g(1);
    public final /* synthetic */ byte a;

    public /* synthetic */ u0g(byte b2) {
        this.a = b2;
    }

    @Override // defpackage.rwv
    public final p45 a(long j, huh huhVar, j39 j39Var) {
        switch (this.a) {
            case 0:
                float fN = j39Var.N(30.0f);
                return new jeo(new zis(0.0f, -fN, Float.intBitsToFloat((int) (j >> 32)), Float.intBitsToFloat((int) (j & 4294967295L)) + fN));
            case 1:
                float fN2 = j39Var.N(30.0f);
                return new jeo(new zis(-fN2, 0.0f, Float.intBitsToFloat((int) (j >> 32)) + fN2, Float.intBitsToFloat((int) (j & 4294967295L))));
            default:
                huhVar.getClass();
                j39Var.getClass();
                v71 v71VarA = z71.a();
                v71.b(v71VarA, new zis(0.0f, 0.0f, Float.intBitsToFloat((int) (j >> 32)) * 0.5f, Float.intBitsToFloat((int) (j & 4294967295L))));
                return new ieo(v71VarA);
        }
    }
}
