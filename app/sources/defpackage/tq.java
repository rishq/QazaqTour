package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class tq implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ b4e c;
    public final /* synthetic */ o7l d;
    public final /* synthetic */ b4e e;
    public final /* synthetic */ Function2 f;
    public final /* synthetic */ Function0 g;
    public final /* synthetic */ boolean h;
    public final /* synthetic */ int i;
    public final /* synthetic */ short j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Object m;
    public final /* synthetic */ b4e n;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tq(hpf hpfVar, y3e y3eVar, o7l o7lVar, Function1 function1, Function2 function2, Function0 function0, Function0 function3, Function0 function4, boolean z, a4e a4eVar, int i, int i2) {
        this.k = hpfVar;
        this.c = y3eVar;
        this.d = o7lVar;
        this.e = function1;
        this.f = function2;
        this.g = function0;
        this.l = function3;
        this.m = function4;
        this.h = z;
        this.n = a4eVar;
        this.i = i;
        this.j = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.i;
        b4e b4eVar = this.n;
        b4e b4eVar2 = this.e;
        Object obj3 = this.m;
        b4e b4eVar3 = this.c;
        Object obj4 = this.l;
        Object obj5 = this.k;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                ((chg) obj5).d(this.h, (ks) obj4, this.g, this.d, this.f, (y3e) b4eVar3, (ufx) obj3, (Function1) b4eVar2, (Function1) b4eVar, (rk5) obj, iI0, this.j);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                doj.k((hpf) obj5, (y3e) b4eVar3, this.d, (Function1) b4eVar2, this.f, this.g, (Function0) obj4, (Function0) obj3, this.h, (a4e) b4eVar, (rk5) obj, iI1, this.j);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                cvt.l((guj) obj5, this.d, this.h, this.g, (Function0) obj4, (Function0) b4eVar3, (Function0) obj3, (Function0) b4eVar2, (Function0) b4eVar, this.f, (rk5) obj, iI2, this.j);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tq(chg chgVar, boolean z, ks ksVar, Function0 function0, o7l o7lVar, Function2 function2, y3e y3eVar, ufx ufxVar, Function1 function1, Function1 function3, int i, int i2) {
        this.k = chgVar;
        this.h = z;
        this.l = ksVar;
        this.g = function0;
        this.d = o7lVar;
        this.f = function2;
        this.c = y3eVar;
        this.m = ufxVar;
        this.e = function1;
        this.n = function3;
        this.i = i;
        this.j = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ tq(guj gujVar, o7l o7lVar, boolean z, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, Function2 function6, int i, int i2) {
        this.k = gujVar;
        this.d = o7lVar;
        this.h = z;
        this.g = function0;
        this.l = function1;
        this.c = function2;
        this.m = function3;
        this.e = function4;
        this.n = function5;
        this.f = function6;
        this.i = i;
        this.j = i2;
    }
}
