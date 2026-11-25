package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class wlq implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ float c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ b4e j;

    public /* synthetic */ wlq(float f, Long l, x8g x8gVar, apy apyVar, cpy cpyVar, String str, Function0 function0, int i) {
        this.c = f;
        this.e = l;
        this.f = x8gVar;
        this.g = apyVar;
        this.h = cpyVar;
        this.i = str;
        this.j = function0;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        b4e b4eVar = this.j;
        Object obj3 = this.i;
        Object obj4 = this.h;
        Object obj5 = this.g;
        Object obj6 = this.f;
        Object obj7 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                thj.l(this.c, (Long) obj7, (x8g) obj6, (apy) obj5, (cpy) obj4, (String) obj3, (Function0) b4eVar, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                ((a0t) obj7).y(this.c, (o7l) obj6, (ufx) obj5, (ufx) obj4, (m8g) obj3, (Function1) b4eVar, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wlq(a0t a0tVar, float f, o7l o7lVar, ufx ufxVar, ufx ufxVar2, m8g m8gVar, Function1 function1, int i) {
        this.e = a0tVar;
        this.c = f;
        this.f = o7lVar;
        this.g = ufxVar;
        this.h = ufxVar2;
        this.i = m8gVar;
        this.j = function1;
        this.d = i;
    }
}
