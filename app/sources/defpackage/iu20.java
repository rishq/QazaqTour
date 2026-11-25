package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class iu20 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ iu20(zx20 zx20Var, o7l o7lVar, gh5 gh5Var, int i) {
        this.b = (byte) 1;
        this.d = zx20Var;
        this.c = o7lVar;
        this.e = gh5Var;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.c;
        Object obj4 = this.e;
        Object obj5 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                mu20.d((ou20) obj5, (hu20) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                rzi.z((zx20) obj5, (o7l) obj3, (gh5) obj4, (rk5) obj, p45.i0(433));
                break;
            case 2:
                ((Integer) obj2).getClass();
                szi.A((ny20) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                t2j.a((bgy) obj5, (xxq) obj4, (vrx) obj3, (rk5) obj, p45.i0(1));
                break;
            case 4:
                ((Integer) obj2).getClass();
                hc30.a((kc30) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
            case 5:
                ((Integer) obj2).getClass();
                pgj.z((mxt) obj5, (Function0) obj4, (ge30) obj3, (rk5) obj, p45.i0(9));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                ((gjk) obj5).S0(iI0, rk5Var, (o7l) obj3, (Function0) obj4);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ iu20(Object obj, Object obj2, Object obj3, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = obj3;
    }
}
