package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class mkb implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ short d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mkb(h4k h4kVar, boolean z, Function1 function1, Function1 function2, o7l o7lVar, int i) {
        this.e = h4kVar;
        this.c = z;
        this.f = function1;
        this.g = function2;
        this.h = o7lVar;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        short s = this.d;
        Object obj3 = this.h;
        Object obj4 = this.g;
        Object obj5 = this.f;
        Object obj6 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(s | 1);
                zi3.c(this.c, (ekb) obj6, (tmw) obj5, (qjb) obj4, (z7b) obj3, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(s | 1);
                e9j.d((h4k) obj6, this.c, (Function1) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, iI1);
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(s | 1);
                bti.y(iI2, rk5Var, (o7l) obj3, (String) obj6, (String) obj5, (Function0) obj4, this.c);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(s | 1);
                ymz.b((vnz) obj6, (Function2) obj5, (Function1) obj4, (o7l) obj3, this.c, (rk5) obj, iI3);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mkb(vnz vnzVar, Function2 function2, Function1 function1, o7l o7lVar, boolean z, int i) {
        this.e = vnzVar;
        this.f = function2;
        this.g = function1;
        this.h = o7lVar;
        this.c = z;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mkb(String str, String str2, Function0 function0, boolean z, o7l o7lVar, int i) {
        this.e = str;
        this.f = str2;
        this.g = function0;
        this.c = z;
        this.h = o7lVar;
        this.d = i;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ mkb(boolean z, ekb ekbVar, tmw tmwVar, qjb qjbVar, z7b z7bVar, int i) {
        this.c = z;
        this.e = ekbVar;
        this.f = tmwVar;
        this.g = qjbVar;
        this.h = z7bVar;
        this.d = i;
    }
}
