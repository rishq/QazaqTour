package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class mfp implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ short e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mfp(vn9 vn9Var, boolean z, boolean z2, Function0 function0, Function0 function1, o7l o7lVar, int i, int i2) {
        this.g = vn9Var;
        this.c = z;
        this.d = z2;
        this.h = function0;
        this.i = function1;
        this.j = o7lVar;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.e;
        Object obj3 = this.j;
        Object obj4 = this.i;
        Object obj5 = this.h;
        Object obj6 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                gfj.m((vn9) obj6, this.c, this.d, (Function0) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, iI0, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(s | 1);
                bti.l((List) obj6, (List) obj5, (joq) obj4, this.c, this.d, (lqq) obj3, (rk5) obj, iI1, this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mfp(List list, List list2, joq joqVar, boolean z, boolean z2, lqq lqqVar, int i, int i2) {
        this.g = list;
        this.h = list2;
        this.i = joqVar;
        this.c = z;
        this.d = z2;
        this.j = lqqVar;
        this.e = i;
        this.f = i2;
    }
}
