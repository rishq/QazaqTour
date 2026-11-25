package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class z94 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ String c;
    public final /* synthetic */ int d;

    public /* synthetic */ z94(int i, String str, int i2, byte b) {
        this.b = b;
        this.d = i;
        this.c = str;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        String str = this.c;
        rk5 rk5Var = (rk5) obj;
        Integer num = (Integer) obj2;
        switch (b) {
            case 0:
                num.getClass();
                aa4.b(str, rk5Var, p45.i0(i | 1));
                break;
            case 1:
                num.getClass();
                o2o.n(str, rk5Var, p45.i0(i | 1));
                break;
            case 2:
                num.getClass();
                zfj.u(str, rk5Var, p45.i0(i | 1));
                break;
            case 3:
                num.getClass();
                lwi.d(i, str, rk5Var, p45.i0(1));
                break;
            case 4:
                num.getClass();
                x9j.e(i, str, rk5Var, p45.i0(1));
                break;
            default:
                num.intValue();
                mbj.T(str, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ z94(String str, int i, byte b) {
        this.b = b;
        this.c = str;
        this.d = i;
    }
}
