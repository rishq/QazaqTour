package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ik7 implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Function0 f;
    public final /* synthetic */ Function1 g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ b4e j;
    public final /* synthetic */ b4e k;
    public final /* synthetic */ b4e l;
    public final /* synthetic */ Object m;

    public /* synthetic */ ik7(mcv mcvVar, boolean z, boolean z2, Function1 function1, Function0 function0, Function0 function2, Function0 function3, Function0 function4, Function1 function5, Function0 function6, Function0 function7, int i) {
        this.h = mcvVar;
        this.c = z;
        this.d = z2;
        this.e = function1;
        this.f = function0;
        this.i = function2;
        this.j = function3;
        this.k = function4;
        this.g = function5;
        this.l = function6;
        this.m = function7;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.m;
        b4e b4eVar = this.l;
        b4e b4eVar2 = this.k;
        b4e b4eVar3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                nn1.r((w5x) obj5, (yho) obj4, this.c, this.d, this.e, this.g, (Function1) b4eVar3, this.f, (Function1) b4eVar2, (Function1) b4eVar, (o7l) obj3, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                mbj.G((mcv) obj5, this.c, this.d, this.e, this.f, (Function0) obj4, (Function0) b4eVar3, (Function0) b4eVar2, this.g, (Function0) b4eVar, (Function0) obj3, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ik7(w5x w5xVar, yho yhoVar, boolean z, boolean z2, Function1 function1, Function1 function2, Function1 function3, Function0 function0, Function1 function4, Function1 function5, o7l o7lVar, int i) {
        this.h = w5xVar;
        this.i = yhoVar;
        this.c = z;
        this.d = z2;
        this.e = function1;
        this.g = function2;
        this.j = function3;
        this.f = function0;
        this.k = function4;
        this.l = function5;
        this.m = o7lVar;
    }
}
