package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class v7g implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ Function0 c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ boolean e;
    public final /* synthetic */ int f;
    public final /* synthetic */ int g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ Object n;
    public final /* synthetic */ Object o;
    public final /* synthetic */ Object p;

    public /* synthetic */ v7g(vlf vlfVar, boolean z, x8g x8gVar, String str, String str2, ufx ufxVar, ufx ufxVar2, a8g a8gVar, e9g e9gVar, z7g z7gVar, o7l o7lVar, Function0 function0, int i, int i2) {
        this.h = vlfVar;
        this.e = z;
        this.i = x8gVar;
        this.j = str;
        this.k = str2;
        this.l = ufxVar;
        this.m = ufxVar2;
        this.n = a8gVar;
        this.o = e9gVar;
        this.p = z7gVar;
        this.d = o7lVar;
        this.c = function0;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.g;
        int i2 = this.f;
        Object obj3 = this.p;
        Object obj4 = this.o;
        Object obj5 = this.n;
        Object obj6 = this.m;
        Object obj7 = this.l;
        Object obj8 = this.k;
        Object obj9 = this.j;
        Object obj10 = this.i;
        Object obj11 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i2 | 1);
                int iI1 = p45.i0(i);
                ((vlf) obj11).o(this.e, (x8g) obj10, (String) obj9, (String) obj8, (ufx) obj7, (ufx) obj6, (a8g) obj5, (e9g) obj4, (z7g) obj3, this.d, this.c, (rk5) obj, iI0, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i2 | 1);
                int iI3 = p45.i0(i);
                ((evg) obj11).y((cpy) obj10, this.c, this.d, (cpy) obj9, (cpy) obj8, this.e, (y3e) obj7, (y3e) obj6, (y3e) obj5, (y3e) obj4, (gh5) obj3, (rk5) obj, iI2, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ v7g(evg evgVar, cpy cpyVar, Function0 function0, o7l o7lVar, cpy cpyVar2, cpy cpyVar3, boolean z, y3e y3eVar, y3e y3eVar2, y3e y3eVar3, y3e y3eVar4, gh5 gh5Var, int i, int i2) {
        this.h = evgVar;
        this.i = cpyVar;
        this.c = function0;
        this.d = o7lVar;
        this.j = cpyVar2;
        this.k = cpyVar3;
        this.e = z;
        this.l = y3eVar;
        this.m = y3eVar2;
        this.n = y3eVar3;
        this.o = y3eVar4;
        this.p = gh5Var;
        this.f = i;
        this.g = i2;
    }
}
