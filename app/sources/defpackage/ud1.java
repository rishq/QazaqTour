package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class ud1 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    public /* synthetic */ ud1(vvb vvbVar, d4y d4yVar, dhb dhbVar, boolean z, wxs wxsVar, acb acbVar, Function1 function1, boolean z2, o7l o7lVar, int i) {
        this.f = vvbVar;
        this.g = d4yVar;
        this.h = dhbVar;
        this.d = z;
        this.i = wxsVar;
        this.j = acbVar;
        this.k = function1;
        this.e = z2;
        this.c = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.k;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.g;
        Object obj8 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                sao.b((vvb) obj8, (d4y) obj7, (dhb) obj6, this.d, (wxs) obj5, (acb) obj4, (Function1) obj3, this.e, this.c, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((s2l) obj8).n((Function0) obj7, (cpy) obj6, this.c, (cpy) obj5, (fu9) obj4, this.d, (hu9) obj3, this.e, (rk5) obj, p45.i0(196663));
                break;
            case 2:
                pz6 pz6Var = (pz6) obj8;
                vn9 vn9Var = (vn9) obj7;
                Function0 function0 = (Function0) obj6;
                Function0 function1 = (Function0) obj5;
                Function0 function2 = (Function0) obj4;
                Function0 function3 = (Function0) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    fti.c(pz6Var, vn9Var, this.e, this.d, this.c, function0, function1, function2, function3, wceVar, 8);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                lwi.C((xqo) obj8, this.d, (hlz) obj7, (p900) obj6, (coz) obj5, (aoz) obj4, this.e, (doz) obj3, this.c, (rk5) obj, p45.i0(12607489));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ud1(s2l s2lVar, Function0 function0, cpy cpyVar, o7l o7lVar, cpy cpyVar2, fu9 fu9Var, boolean z, hu9 hu9Var, boolean z2, int i) {
        this.f = s2lVar;
        this.g = function0;
        this.h = cpyVar;
        this.c = o7lVar;
        this.i = cpyVar2;
        this.j = fu9Var;
        this.d = z;
        this.k = hu9Var;
        this.e = z2;
    }

    public /* synthetic */ ud1(xqo xqoVar, boolean z, hlz hlzVar, p900 p900Var, coz cozVar, aoz aozVar, boolean z2, doz dozVar, o7l o7lVar, int i) {
        this.f = xqoVar;
        this.d = z;
        this.g = hlzVar;
        this.h = p900Var;
        this.i = cozVar;
        this.j = aozVar;
        this.e = z2;
        this.k = dozVar;
        this.c = o7lVar;
    }

    public /* synthetic */ ud1(boolean z, o7l o7lVar, pz6 pz6Var, vn9 vn9Var, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3) {
        this.d = z;
        this.c = o7lVar;
        this.f = pz6Var;
        this.g = vn9Var;
        this.e = z2;
        this.h = function0;
        this.i = function1;
        this.j = function2;
        this.k = function3;
    }
}
