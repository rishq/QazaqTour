package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class tbe implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ tbe(az1 az1Var, os1 os1Var, Function1 function1, Function1 function2, int i, int i2) {
        this.b = (byte) 2;
        this.f = az1Var;
        this.g = os1Var;
        this.h = function1;
        this.d = function2;
        this.c = i;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.d;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                c5q.f((g800) obj6, this.c, (fbi) obj5, (Boolean) obj4, (Function0) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).intValue();
                int iI1 = p45.i0(i | 1);
                hj30.p((h0p) obj6, this.c, (c5s) obj5, (String) obj4, (Function0) obj3, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                cvt.k((az1) obj6, (os1) obj5, (Function1) obj4, (Function1) obj3, this.c, (rk5) obj, iI2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                x9j.u((o9z) obj6, this.c, (Function1) obj5, (cso) obj4, (o7l) obj3, (rk5) obj, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ tbe(byte b, int i, int i2, Object obj, Object obj2, Object obj3, Object obj4) {
        this.b = b;
        this.f = obj;
        this.c = i;
        this.g = obj2;
        this.h = obj3;
        this.d = obj4;
        this.e = i2;
    }
}
