package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class jqf implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ int f;
    public final /* synthetic */ short g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jqf(gqf gqfVar, boolean z, cpy cpyVar, i1r i1rVar, Function1 function1, Function1 function2, Function1 function3, o7l o7lVar, boolean z2, int i, int i2) {
        this.h = gqfVar;
        this.c = z;
        this.i = cpyVar;
        this.j = i1rVar;
        this.e = function1;
        this.k = function2;
        this.l = function3;
        this.m = o7lVar;
        this.d = z2;
        this.f = i;
        this.g = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.f;
        Object obj3 = this.m;
        Object obj4 = this.l;
        Object obj5 = this.k;
        Object obj6 = this.j;
        Object obj7 = this.i;
        Object obj8 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                k4q.i((gqf) obj8, this.c, (cpy) obj7, (i1r) obj6, this.e, (Function1) obj5, (Function1) obj4, (o7l) obj3, this.d, (rk5) obj, iI0, this.g);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                ((s2l) obj8).s((xje) obj7, (String) obj6, (b5c) obj5, (s7g) obj4, this.c, this.d, (b5c) obj3, this.e, (rk5) obj, iI1, this.g);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ jqf(s2l s2lVar, xje xjeVar, String str, b5c b5cVar, s7g s7gVar, boolean z, boolean z2, b5c b5cVar2, Function1 function1, int i, int i2) {
        this.h = s2lVar;
        this.i = xjeVar;
        this.j = str;
        this.k = b5cVar;
        this.l = s7gVar;
        this.c = z;
        this.d = z2;
        this.m = b5cVar2;
        this.e = function1;
        this.f = i;
        this.g = i2;
    }
}
