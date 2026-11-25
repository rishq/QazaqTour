package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a97 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ int e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;
    public final /* synthetic */ Object i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a97(n4b n4bVar, Function1 function1, Function1 function2, Function0 function0, Function0 function3, Function1 function4, Function1 function5, int i, int i2) {
        this.b = (byte) 1;
        this.g = n4bVar;
        this.h = function1;
        this.i = function2;
        this.c = function0;
        this.d = function3;
        this.j = function4;
        this.k = function5;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        Object obj3 = this.c;
        Object obj4 = this.j;
        Object obj5 = this.i;
        Object obj6 = this.h;
        Object obj7 = this.k;
        Object obj8 = this.d;
        Object obj9 = this.g;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                z0v.f((s87) obj9, (Function0) obj3, (Function0) obj8, (Function0) obj6, (Function0) obj5, (Function0) obj4, (o7l) obj7, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                p510.f((n4b) obj9, (Function1) obj6, (Function1) obj5, (Function0) obj3, (Function0) obj8, (Function1) obj4, (Function1) obj7, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            case 2:
                ((Integer) obj2).getClass();
                ((ofj) obj9).a((x8g) obj3, (e9g) obj8, (String) obj6, (o7l) obj7, (o8g) obj5, (ufx) obj4, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            case 3:
                ((Integer) obj2).getClass();
                s9j.b((bs) obj9, (npm) obj3, (jom) obj8, (p1a) obj6, (t6m) obj5, (Function1) obj4, (y3e) obj7, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            case 4:
                ((Integer) obj2).getClass();
                ((s2l) obj9).i((xje) obj3, (String) obj8, (ygk) obj6, (fjk) obj5, (lyc) obj4, (Function1) obj7, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                p2j.B((bpy) obj9, (bpy) obj8, (o7l) obj7, (cpy) obj6, (yzz) obj5, (gh5) obj4, (Function0) obj3, (rk5) obj, p45.i0(i | 1), this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a97(ofj ofjVar, x8g x8gVar, e9g e9gVar, String str, o7l o7lVar, o8g o8gVar, ufx ufxVar, int i, int i2) {
        this.b = (byte) 2;
        this.g = ofjVar;
        this.c = x8gVar;
        this.d = e9gVar;
        this.h = str;
        this.k = o7lVar;
        this.i = o8gVar;
        this.j = ufxVar;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a97(bpy bpyVar, bpy bpyVar2, o7l o7lVar, cpy cpyVar, yzz yzzVar, gh5 gh5Var, Function0 function0, int i, int i2) {
        this.b = (byte) 5;
        this.g = bpyVar;
        this.d = bpyVar2;
        this.k = o7lVar;
        this.h = cpyVar;
        this.i = yzzVar;
        this.j = gh5Var;
        this.c = function0;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ a97(Object obj, Object obj2, Object obj3, Object obj4, Object obj5, Object obj6, Object obj7, int i, int i2, byte b) {
        this.b = b;
        this.g = obj;
        this.c = obj2;
        this.d = obj3;
        this.h = obj4;
        this.i = obj5;
        this.j = obj6;
        this.k = obj7;
        this.e = i;
        this.f = i2;
    }
}
