package defpackage;

import java.time.YearMonth;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ag implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    public /* synthetic */ ag(ah ahVar, boolean z, Function1 function1, ef efVar, ef efVar2, ef efVar3, boolean z2, int i) {
        this.g = ahVar;
        this.c = z;
        this.d = function1;
        this.h = efVar;
        this.i = efVar2;
        this.j = efVar3;
        this.e = z2;
        this.f = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.d;
        Object obj7 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                zvz.b((ah) obj7, this.c, (Function1) obj6, (ef) obj5, (ef) obj4, (ef) obj3, this.e, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                u84.a(this.c, (Function0) obj7, (o7l) obj5, (List) obj4, (Function1) obj6, this.e, (Function1) obj3, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                boolean z = this.c;
                boolean z2 = this.e;
                int i2 = this.f;
                psg.c((vf1) obj7, (o7l) obj5, (ioy) obj4, z, z2 ? 1 : 0, i2, (Function1) obj6, (d81) obj3, (rk5) obj, iI2);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                zti.k((List) obj7, this.c, (bgg) obj5, this.e, (Function1) obj6, (Function1) obj4, (Function1) obj3, (rk5) obj, iI3);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(i | 1);
                h1q.j((YearMonth) obj7, (i1q) obj6, this.c, this.e, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, iI4);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI5 = p45.i0(i | 1);
                q2j.s((tfg) obj7, (Function1) obj6, (pjt) obj5, this.c, (o7l) obj4, this.e, (ket) obj3, (rk5) obj, iI5);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ag(vf1 vf1Var, o7l o7lVar, ioy ioyVar, boolean z, int i, int i2, Function1 function1, d81 d81Var, int i3) {
        this.g = vf1Var;
        this.h = o7lVar;
        this.i = ioyVar;
        this.c = z;
        this.e = i;
        this.f = i2;
        this.d = function1;
        this.j = d81Var;
    }

    public /* synthetic */ ag(tfg tfgVar, Function1 function1, pjt pjtVar, boolean z, o7l o7lVar, boolean z2, ket ketVar, int i) {
        this.g = tfgVar;
        this.d = function1;
        this.h = pjtVar;
        this.c = z;
        this.i = o7lVar;
        this.e = z2;
        this.j = ketVar;
        this.f = i;
    }

    public /* synthetic */ ag(YearMonth yearMonth, i1q i1qVar, boolean z, boolean z2, Function0 function0, Function0 function1, o7l o7lVar, int i) {
        this.g = yearMonth;
        this.d = i1qVar;
        this.c = z;
        this.e = z2;
        this.h = function0;
        this.i = function1;
        this.j = o7lVar;
        this.f = i;
    }

    public /* synthetic */ ag(List list, boolean z, bgg bggVar, boolean z2, Function1 function1, Function1 function2, Function1 function3, int i) {
        this.g = list;
        this.c = z;
        this.h = bggVar;
        this.e = z2;
        this.d = function1;
        this.i = function2;
        this.j = function3;
        this.f = i;
    }

    public /* synthetic */ ag(boolean z, Function0 function0, o7l o7lVar, List list, Function1 function1, boolean z2, Function1 function2, int i) {
        this.c = z;
        this.g = function0;
        this.h = o7lVar;
        this.i = list;
        this.d = function1;
        this.e = z2;
        this.j = function2;
        this.f = i;
    }
}
