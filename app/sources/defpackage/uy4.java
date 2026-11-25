package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uy4 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uy4(ith ithVar, o7l o7lVar, Function0 function0, Function0 function1, Function0 function2, int i, int i2) {
        this.b = (byte) 1;
        this.f = ithVar;
        this.c = o7lVar;
        this.d = function0;
        this.g = function1;
        this.h = function2;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.h;
        Object obj4 = this.c;
        Object obj5 = this.d;
        Object obj6 = this.g;
        Object obj7 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                zvz.f((String) obj7, (yy4) obj6, (Function0) obj5, (o7l) obj4, (cpy) obj3, (rk5) obj, p45.i0(65), this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                hj30.y((ith) obj7, (o7l) obj4, (Function0) obj5, (Function0) obj6, (Function0) obj3, (rk5) obj, p45.i0(1), this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                mcj.a((tfg) obj7, (Function1) obj6, (e1i) obj5, (cso) obj4, (Function1) obj3, (rk5) obj, p45.i0(3073), this.e);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uy4(byte b, int i, int i2, Object obj, Object obj2, Object obj3, Object obj4, Object obj5) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.d = obj3;
        this.c = obj4;
        this.h = obj5;
        this.e = i2;
    }
}
