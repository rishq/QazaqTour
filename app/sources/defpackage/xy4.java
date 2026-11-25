package defpackage;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class xy4 implements nvm {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ xy4(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // defpackage.nvm
    public final long A(int i, long j) {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                yy4 yy4Var = (yy4) obj;
                float fC = ixr.c(yy4Var.c + Float.intBitsToFloat((int) (j & 4294967295L)), -yy4Var.b, 0.0f);
                yy4Var.c = fC;
                yy4Var.d.m(null, Boolean.valueOf(fC == 0.0f && !yy4Var.a.c()));
                return 0L;
            default:
                pur purVar = (pur) obj;
                int i2 = (int) (j & 4294967295L);
                boolean z = Float.intBitsToFloat(i2) < 0.0f;
                boolean z2 = purVar.a() == 0.0f;
                if (z && z2 && !((Boolean) ((nqw) purVar.c).getValue()).booleanValue()) {
                    return 0L;
                }
                float fA = purVar.a();
                purVar.b.h(ixr.c(Float.intBitsToFloat(i2) + purVar.a(), purVar.a.g(), 0.0f));
                return (((long) Float.floatToRawIntBits(0.0f)) << 32) | (((long) Float.floatToRawIntBits(purVar.a() - fA)) & 4294967295L);
        }
    }
}
