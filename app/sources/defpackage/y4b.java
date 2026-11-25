package defpackage;

import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class y4b implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ o7l c;
    public final /* synthetic */ short d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y4b(nv20 nv20Var, Function1 function1, Function0 function0, o7l o7lVar, Function0 function2, int i, int i2) {
        this.b = (byte) 5;
        this.f = nv20Var;
        this.g = function1;
        this.i = function0;
        this.c = o7lVar;
        this.h = function2;
        this.d = i;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.d;
        Object obj3 = this.h;
        Object obj4 = this.i;
        Object obj5 = this.g;
        Object obj6 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                tb20.h((t5b) obj6, (Function1) obj5, (Function0) obj4, (Function1) obj3, this.c, (rk5) obj, iI0, this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(s | 1);
                pjf.l((k5x) obj6, (yiy) obj5, (yiy) obj3, (xfx) obj4, this.c, (rk5) obj, iI1, this.e);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(s | 1);
                s2j.m((v6p) obj6, (lse) obj5, (Function0) obj4, (Function0) obj3, this.c, (rk5) obj, iI2, this.e);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(s | 1);
                chj.m((c1q) obj6, (Function1) obj5, (Function0) obj4, (Function0) obj3, this.c, (rk5) obj, iI3, this.e);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(s | 1);
                zti.s((Set) obj6, (Function1) obj5, (Function1) obj3, (Function0) obj4, this.c, (rk5) obj, iI4, this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI5 = p45.i0(s | 1);
                lwi.G((nv20) obj6, (Function1) obj5, (Function0) obj4, this.c, (Function0) obj3, (rk5) obj, iI5, this.e);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y4b(Object obj, Object obj2, Object obj3, Object obj4, o7l o7lVar, int i, int i2, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.h = obj3;
        this.i = obj4;
        this.c = o7lVar;
        this.d = i;
        this.e = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ y4b(Object obj, Object obj2, Function0 function0, b4e b4eVar, o7l o7lVar, int i, int i2, byte b) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.i = function0;
        this.h = b4eVar;
        this.c = o7lVar;
        this.d = i;
        this.e = i2;
    }
}
