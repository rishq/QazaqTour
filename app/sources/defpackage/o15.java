package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class o15 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ String d;

    public /* synthetic */ o15(tfg tfgVar, String str, int i) {
        this.c = tfgVar;
        this.d = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        String str = this.d;
        tfg tfgVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                kf60.c(p45.i0(1), rk5Var, tfgVar, str);
                break;
            default:
                zfj.v(p45.i0(1), rk5Var, tfgVar, str);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ o15(String str, tfg tfgVar, int i) {
        this.d = str;
        this.c = tfgVar;
    }
}
