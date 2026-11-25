package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class v020 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ a120 c;
    public final /* synthetic */ r020 d;

    public /* synthetic */ v020(a120 a120Var, r020 r020Var, byte b) {
        this.b = b;
        this.c = a120Var;
        this.d = r020Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        r020 r020Var = this.d;
        a120 a120Var = this.c;
        switch (b) {
            case 0:
                ofu ofuVar = (ofu) obj;
                ofuVar.getClass();
                return Integer.valueOf(a120Var.d.F(ofuVar, r020Var));
            case 1:
                ofu ofuVar2 = (ofu) obj;
                ofuVar2.getClass();
                return Integer.valueOf(a120Var.c.F(ofuVar2, r020Var));
            case 2:
                bvt bvtVar = a120Var.a;
                ((ofu) obj).getClass();
                r020Var.getClass();
                byte b2 = 0;
                long id = -1;
                long jLongValue = r020Var.getId() == 0 ? ((Number) khg.x0(bvtVar, false, true, new v020(a120Var, r020Var, (byte) 3))).longValue() : -1L;
                if (jLongValue != -1) {
                    id = jLongValue;
                } else if (((Number) khg.x0(bvtVar, false, true, new v020(a120Var, r020Var, b2))).intValue() != 0) {
                    id = r020Var.getId();
                }
                return Long.valueOf(id);
            default:
                ofu ofuVar3 = (ofu) obj;
                ofuVar3.getClass();
                return Long.valueOf(a120Var.b.G(ofuVar3, r020Var));
        }
    }
}
