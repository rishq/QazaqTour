package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class iic implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ o7l e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;

    public /* synthetic */ iic(o7l o7lVar, String str, long j, String str2, Function0 function0, int i) {
        this.e = o7lVar;
        this.c = str;
        this.d = j;
        this.f = str2;
        this.g = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.f;
        b4e b4eVar = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(1);
                ta20.f(this.e, this.c, this.d, (String) obj3, (Function0) b4eVar, (rk5) obj, iI0);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(1);
                z0v.p((Integer) obj3, this.c, this.d, (Function1) b4eVar, this.e, (rk5) obj, iI1);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(1);
                q2j.m(this.c, this.d, (Function0) b4eVar, (Function0) obj3, this.e, (rk5) obj, iI2);
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ iic(Integer num, String str, long j, Function1 function1, o7l o7lVar, int i) {
        this.f = num;
        this.c = str;
        this.d = j;
        this.g = function1;
        this.e = o7lVar;
    }

    public /* synthetic */ iic(String str, long j, Function0 function0, Function0 function1, o7l o7lVar, int i) {
        this.c = str;
        this.d = j;
        this.g = function0;
        this.f = function1;
        this.e = o7lVar;
    }
}
