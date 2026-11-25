package defpackage;

import com.qazaqtour.guides.ui.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class qbf implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ Function1 c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ b4e i;

    public /* synthetic */ qbf(long j, r9f r9fVar, v8f v8fVar, sbf sbfVar, Function1 function1, Function1 function2, Function1 function3, int i) {
        this.d = j;
        this.e = r9fVar;
        this.f = v8fVar;
        this.g = sbfVar;
        this.c = function1;
        this.h = function2;
        this.i = function3;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        b4e b4eVar = this.i;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(65);
                a.a(this.d, (r9f) obj6, (v8f) obj5, (sbf) obj4, this.c, (Function1) obj3, (Function1) b4eVar, (rk5) obj, iI0);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(12804167);
                lwi.n((o7l) obj6, (qt) obj5, this.c, (Function0) obj4, (Float) obj3, this.d, (gh5) b4eVar, (rk5) obj, iI1);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ qbf(o7l o7lVar, qt qtVar, Function1 function1, Function0 function0, Float f, long j, gh5 gh5Var, int i) {
        this.e = o7lVar;
        this.f = qtVar;
        this.c = function1;
        this.g = function0;
        this.h = f;
        this.d = j;
        this.i = gh5Var;
    }
}
