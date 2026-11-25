package defpackage;

import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class cai implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ int d;
    public final /* synthetic */ short e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ b4e m;
    public final /* synthetic */ Object n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cai(dol dolVar, Object obj, o7l o7lVar, zy zyVar, Map map, Function1 function1, Function1 function2, Function1 function3, Function1 function4, Function1 function5, int i, int i2) {
        this.f = dolVar;
        this.g = obj;
        this.c = o7lVar;
        this.h = zyVar;
        this.i = map;
        this.j = function1;
        this.k = function2;
        this.l = function3;
        this.m = function4;
        this.n = function5;
        this.d = i;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        Object obj3 = this.n;
        b4e b4eVar = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        Object obj7 = this.i;
        Object obj8 = this.h;
        Object obj9 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((e3o) obj9).C((tfg) this.g, (hai) obj6, this.c, (zb30) obj5, (udt) obj4, (tfg) obj8, (tfg) obj7, (y3e) b4eVar, (fbi) obj3, (rk5) obj, iI0, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                p45.h((dol) obj9, this.g, this.c, (zy) obj8, (Map) obj7, (Function1) obj6, (Function1) obj5, (Function1) obj4, (Function1) b4eVar, (Function1) obj3, (rk5) obj, iI1, this.e);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ cai(e3o e3oVar, tfg tfgVar, hai haiVar, o7l o7lVar, zb30 zb30Var, udt udtVar, tfg tfgVar2, tfg tfgVar3, y3e y3eVar, fbi fbiVar, int i, int i2) {
        this.f = e3oVar;
        this.g = tfgVar;
        this.j = haiVar;
        this.c = o7lVar;
        this.k = zb30Var;
        this.l = udtVar;
        this.h = tfgVar2;
        this.i = tfgVar3;
        this.m = y3eVar;
        this.n = fbiVar;
        this.d = i;
        this.e = i2;
    }
}
