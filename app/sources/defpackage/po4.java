package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class po4 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ro4 c;

    public /* synthetic */ po4(ro4 ro4Var, byte b) {
        this.b = b;
        this.c = ro4Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        ro4 ro4Var = this.c;
        byte b2 = 1;
        switch (b) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                boolean zBooleanValue = bool.booleanValue();
                rin rinVar = rin.b;
                if (zBooleanValue) {
                    return rinVar;
                }
                v1k v1kVar = ro4Var.c;
                qty qtyVar = (qty) v1kVar.s;
                qtyVar.getClass();
                return qgn.k(new tew(new tew(new bfw(new rew(new gty(qtyVar, (byte) 0), (byte) 1).l(v1kVar.C), new e42(new m1k(v1kVar, (byte) 1), (byte) 18), (byte) 0), new qo4(new po4(ro4Var, b2), (byte) 0), (byte) 3), new qo4(new po4(ro4Var, (byte) 2), (byte) 1), (byte) 1).m(), rinVar);
            case 1:
                ro4Var.d.b(new ke2(((Integer) obj).intValue() > 0, true));
                return Unit.a;
            default:
                ro4Var.d.b(new ke2(true, false));
                return Unit.a;
        }
    }
}
