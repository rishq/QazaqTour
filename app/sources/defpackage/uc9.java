package defpackage;

import android.os.Bundle;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class uc9 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ b4e c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ int e;
    public final /* synthetic */ short f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uc9(ss4 ss4Var, cpy cpyVar, tb60 tb60Var, o7l o7lVar, cpy cpyVar2, Function2 function2, Function0 function0, de9 de9Var, vd9 vd9Var, int i, int i2) {
        this.g = ss4Var;
        this.h = cpyVar;
        this.j = tb60Var;
        this.d = o7lVar;
        this.i = cpyVar2;
        this.k = function2;
        this.c = function0;
        this.l = de9Var;
        this.m = vd9Var;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        Object obj7 = this.i;
        Object obj8 = this.h;
        b4e b4eVar = this.c;
        Object obj9 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((ss4) obj9).k((cpy) obj8, (tb60) obj6, this.d, (cpy) obj7, (Function2) obj5, (Function0) b4eVar, (de9) obj4, (vd9) obj3, (rk5) obj, iI0, this.f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                ((chg) obj9).i((Bundle) obj8, (i60) obj7, (Function1) obj6, (Function0) b4eVar, this.d, (g0k) obj5, (uad) obj4, (tki) obj3, (rk5) obj, iI1, this.f);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                p45.i((dol) obj9, (String) obj8, this.d, (zy) obj7, (Function1) obj6, (Function1) obj5, (Function1) b4eVar, (Function1) obj4, (Function1) obj3, (rk5) obj, iI2, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                gfj.w((vws) obj9, (Function0) b4eVar, this.d, (Function1) obj8, (Function1) obj7, (Function1) obj6, (Function0) obj5, (Function0) obj4, (Function1) obj3, (rk5) obj, iI3, this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uc9(chg chgVar, Bundle bundle, i60 i60Var, Function1 function1, Function0 function0, o7l o7lVar, g0k g0kVar, uad uadVar, tki tkiVar, int i, int i2) {
        this.g = chgVar;
        this.h = bundle;
        this.i = i60Var;
        this.j = function1;
        this.c = function0;
        this.d = o7lVar;
        this.k = g0kVar;
        this.l = uadVar;
        this.m = tkiVar;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uc9(dol dolVar, String str, o7l o7lVar, zy zyVar, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i, int i2) {
        this.g = dolVar;
        this.h = str;
        this.d = o7lVar;
        this.i = zyVar;
        this.j = function1;
        this.k = function2;
        this.c = function3;
        this.l = function4;
        this.m = function5;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ uc9(vws vwsVar, Function0 function0, o7l o7lVar, Function1 function1, Function1 function2, Function1 function3, Function0 function4, Function0 function5, Function1 function6, int i, int i2) {
        this.g = vwsVar;
        this.c = function0;
        this.d = o7lVar;
        this.h = function1;
        this.i = function2;
        this.j = function3;
        this.k = function4;
        this.l = function5;
        this.m = function6;
        this.e = i;
        this.f = i2;
    }
}
