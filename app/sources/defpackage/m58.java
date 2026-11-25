package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class m58 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o58 c;
    public final /* synthetic */ c1k d;

    public /* synthetic */ m58(o58 o58Var, c1k c1kVar, byte b) {
        this.b = b;
        this.c = o58Var;
        this.d = c1kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        long jLongValue;
        byte b = this.b;
        c1k c1kVar = this.d;
        o58 o58Var = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                return Integer.valueOf(o58Var.c.F(ofuVar, c1kVar));
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                return Long.valueOf(o58Var.b.G(ofuVar2, c1kVar));
            default:
                bvt bvtVar = o58Var.a;
                ((ofu) obj).getClass();
                byte b2 = 0;
                long j = -1;
                try {
                    jLongValue = ((Number) khg.x0(bvtVar, false, true, new m58(o58Var, c1kVar, (byte) 1))).longValue();
                    break;
                } catch (Exception e) {
                    y.a("DaoMapLayerDownloadMetadata", "Exception: " + e);
                    jLongValue = -1L;
                }
                if (jLongValue != -1) {
                    j = jLongValue;
                } else if (((Number) khg.x0(bvtVar, false, true, new m58(o58Var, c1kVar, b2))).intValue() != 0) {
                    j = c1kVar.a;
                }
                return Long.valueOf(j);
        }
    }
}
