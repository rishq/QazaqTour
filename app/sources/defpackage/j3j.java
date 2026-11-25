package defpackage;

import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j3j implements Function2 {
    public final /* synthetic */ byte b = 3;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    public /* synthetic */ j3j(ek3 ek3Var, long j, String str, Function0 function0, o7l o7lVar, int i) {
        this.g = ek3Var;
        this.c = j;
        this.d = str;
        this.h = function0;
        this.f = o7lVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.f;
        Object obj4 = this.h;
        Object obj5 = this.d;
        Object obj6 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                l3j.i((o7l) obj3, (g3j) obj6, (gh5) obj5, this.c, (k2j) obj4, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                x2j.m((rvp) obj3, (Function1) obj6, (Function0) obj4, this.c, (gh5) obj5, (rk5) obj, iI1);
                break;
            case 2:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                scj.f((h0p) obj6, (ArrayList) obj5, this.c, (Function1) obj4, (o7l) obj3, (rk5) obj, iI2);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                shz.j((ek3) obj6, this.c, (String) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, iI3);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ j3j(o7l o7lVar, g3j g3jVar, gh5 gh5Var, long j, k2j k2jVar, int i) {
        this.f = o7lVar;
        this.g = g3jVar;
        this.d = gh5Var;
        this.c = j;
        this.h = k2jVar;
        this.e = i;
    }

    public /* synthetic */ j3j(h0p h0pVar, ArrayList arrayList, long j, Function1 function1, o7l o7lVar, int i) {
        this.g = h0pVar;
        this.d = arrayList;
        this.c = j;
        this.h = function1;
        this.f = o7lVar;
        this.e = i;
    }

    public /* synthetic */ j3j(rvp rvpVar, Function1 function1, Function0 function0, long j, gh5 gh5Var, int i) {
        this.f = rvpVar;
        this.g = function1;
        this.h = function0;
        this.c = j;
        this.d = gh5Var;
        this.e = i;
    }
}
