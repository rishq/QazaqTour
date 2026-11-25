package defpackage;

import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xi7 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;

    public /* synthetic */ xi7(dol dolVar, bou bouVar, imi imiVar, osu osuVar, lse lseVar, Function0 function0, Function0 function1, usf usfVar, j4y j4yVar, o7l o7lVar, int i) {
        this.e = dolVar;
        this.f = bouVar;
        this.g = imiVar;
        this.h = osuVar;
        this.i = lseVar;
        this.c = function0;
        this.d = function1;
        this.j = usfVar;
        this.k = j4yVar;
        this.l = o7lVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.l;
        Object obj4 = this.k;
        Object obj5 = this.j;
        Object obj6 = this.i;
        Object obj7 = this.h;
        Object obj8 = this.g;
        Object obj9 = this.d;
        Object obj10 = this.c;
        Object obj11 = this.f;
        Object obj12 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                wv7.f((f2v) obj12, (s6v) obj11, (Function0) obj10, (Function0) obj9, (Function1) obj6, (Function1) obj5, (Function0) obj8, (Function2) obj4, (yi7) obj3, (Function0) obj7, (rk5) obj, p45.i0(1));
                break;
            case 1:
                ((Integer) obj2).getClass();
                l3j.r((dol) obj12, (bou) obj11, (imi) obj8, (osu) obj7, (lse) obj6, (Function0) obj10, (Function0) obj9, (usf) obj5, (j4y) obj4, (o7l) obj3, (rk5) obj, p45.i0(18354689));
                break;
            default:
                ((Integer) obj2).getClass();
                ghj.D((dv00) obj12, (Set) obj11, (Map) obj10, (Set) obj9, (vt00) obj8, (qt00) obj7, (Function1) obj6, (Function1) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ xi7(f2v f2vVar, s6v s6vVar, Function0 function0, Function0 function1, Function1 function2, Function1 function3, Function0 function4, Function2 function5, yi7 yi7Var, Function0 function6, int i) {
        this.e = f2vVar;
        this.f = s6vVar;
        this.c = function0;
        this.d = function1;
        this.i = function2;
        this.j = function3;
        this.g = function4;
        this.k = function5;
        this.l = yi7Var;
        this.h = function6;
    }

    public /* synthetic */ xi7(dv00 dv00Var, Set set, Map map, Set set2, vt00 vt00Var, qt00 qt00Var, Function1 function1, Function1 function2, Function1 function3, o7l o7lVar, int i) {
        this.e = dv00Var;
        this.f = set;
        this.c = map;
        this.d = set2;
        this.g = vt00Var;
        this.h = qt00Var;
        this.i = function1;
        this.j = function2;
        this.k = function3;
        this.l = o7lVar;
    }
}
