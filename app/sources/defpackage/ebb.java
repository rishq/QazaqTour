package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ebb implements Function2 {
    public final /* synthetic */ byte b = 2;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ ebb(tfg tfgVar, Integer num, boolean z, uab uabVar, o7l o7lVar, boolean z2, int i) {
        this.f = tfgVar;
        this.g = num;
        this.c = z;
        this.h = uabVar;
        this.e = o7lVar;
        this.d = z2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.e;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                hbb.a((tfg) obj6, (Integer) obj5, this.c, (uab) obj4, (o7l) obj3, this.d, (rk5) obj, p45.i0(4097));
                break;
            case 1:
                ((Integer) obj2).getClass();
                mwr.m(this.c, this.d, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(24577));
                break;
            default:
                or20 or20Var = (or20) obj6;
                Function0 function0 = (Function0) obj5;
                Function0 function1 = (Function0) obj4;
                Function0 function2 = (Function0) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    qri.A(or20Var, this.c, function0, function1, function2, this.d, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ebb(or20 or20Var, boolean z, Function0 function0, Function0 function1, Function0 function2, boolean z2) {
        this.f = or20Var;
        this.c = z;
        this.g = function0;
        this.h = function1;
        this.e = function2;
        this.d = z2;
    }

    public /* synthetic */ ebb(boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, o7l o7lVar, int i) {
        this.c = z;
        this.d = z2;
        this.f = function0;
        this.g = function1;
        this.h = function2;
        this.e = o7lVar;
    }
}
