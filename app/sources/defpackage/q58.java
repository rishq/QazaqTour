package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class q58 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ s58 c;
    public final /* synthetic */ s0k d;

    public /* synthetic */ q58(s58 s58Var, s0k s0kVar, byte b) {
        this.b = b;
        this.c = s58Var;
        this.d = s0kVar;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        s0k s0kVar = this.d;
        s58 s58Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                return Long.valueOf(s58Var.b.G(ofuVar, s0kVar));
            case 1:
                ofuVar.getClass();
                bvt bvtVar = s58Var.a;
                long jLongValue = ((Number) khg.x0(bvtVar, false, true, new q58(s58Var, s0kVar, (byte) 0))).longValue();
                if (jLongValue == -1) {
                    jLongValue = ((Number) khg.x0(bvtVar, false, true, new q58(s58Var, s0kVar, (byte) 3))).intValue() != 0 ? s0kVar.a : -1L;
                }
                return Long.valueOf(jLongValue);
            case 2:
                ofuVar.getClass();
                return Integer.valueOf(s58Var.c.F(ofuVar, s0kVar));
            default:
                ofuVar.getClass();
                return Integer.valueOf(s58Var.d.F(ofuVar, s0kVar));
        }
    }
}
