package defpackage;

import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class vb8 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ dc8 c;
    public final /* synthetic */ db8 d;

    public /* synthetic */ vb8(dc8 dc8Var, db8 db8Var, byte b) {
        this.b = b;
        this.c = dc8Var;
        this.d = db8Var;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        db8 db8Var = this.d;
        dc8 dc8Var = this.c;
        ofu ofuVar = (ofu) obj;
        switch (b) {
            case 0:
                ofuVar.getClass();
                dc8Var.getClass();
                String str = db8Var.b;
                str.getClass();
                bvt bvtVar = dc8Var.a;
                uk ukVar = new uk(str, (byte) 16);
                byte b2 = 1;
                db8 db8Var2 = (db8) khg.x0(bvtVar, true, false, ukVar);
                return Long.valueOf(db8Var2 != null ? db8Var2.a : ((Number) khg.x0(bvtVar, false, true, new vb8(dc8Var, db8Var, b2))).longValue());
            default:
                ofuVar.getClass();
                return Long.valueOf(dc8Var.A.G(ofuVar, db8Var));
        }
    }
}
