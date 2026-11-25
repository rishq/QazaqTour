package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class gk3 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ int e;
    public final /* synthetic */ byte f;
    public final /* synthetic */ Object g;
    public final /* synthetic */ Object h;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk3(Object obj, o7l o7lVar, boolean z, gh5 gh5Var, int i, int i2) {
        this.b = (byte) 10;
        this.g = obj;
        this.c = o7lVar;
        this.d = z;
        this.h = gh5Var;
        this.e = i;
        this.f = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.g;
        int i = this.e;
        Object obj4 = this.h;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(i | 1);
                boolean z = this.d;
                e250.c((o7l) obj5, (zy) obj3, z, (gh5) obj4, (rk5) obj, iI0, this.f);
                break;
            case 1:
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                dl5.l((wm9) obj3, (Function0) obj4, (o7l) obj5, this.d, (rk5) obj, iI1, this.f);
                break;
            case 2:
                Function0 function0 = (Function0) obj3;
                ((Integer) obj2).getClass();
                int iI2 = p45.i0(i | 1);
                byte b2 = this.f;
                hbb.h(iI2, b2, (rk5) obj, (o7l) obj5, (cpy) obj4, function0, this.d);
                break;
            case 3:
                ((Integer) obj2).getClass();
                int iI3 = p45.i0(i | 1);
                shj.f((nm2) obj3, (Function0) obj4, (o7l) obj5, this.d, (rk5) obj, iI3, this.f);
                break;
            case 4:
                ((Integer) obj2).getClass();
                int iI4 = p45.i0(i | 1);
                boolean z2 = this.d;
                thj.d((tfg) obj5, (Function1) obj3, z2, (fc3) obj4, (rk5) obj, iI4, this.f);
                break;
            case 5:
                ((Integer) obj2).getClass();
                s9j.d((Function0) obj3, (Function0) obj4, this.d, (o7l) obj5, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            case 6:
                ((Integer) obj2).getClass();
                a3j.c((mvp) obj3, (yjo) obj4, this.d, (o7l) obj5, (rk5) obj, p45.i0(i | 1), this.f);
                break;
            case 7:
                ((Integer) obj2).getClass();
                int iI5 = p45.i0(i | 1);
                ((evg) obj3).j(this.d, (Function1) obj4, (o7l) obj5, (rk5) obj, iI5, this.f);
                break;
            case 8:
                ((Integer) obj2).getClass();
                int iI6 = p45.i0(i | 1);
                boolean z3 = this.d;
                waj.x((Function0) obj5, (vd9) obj3, z3, (gh5) obj4, (rk5) obj, iI6, this.f);
                break;
            case 9:
                ((Integer) obj2).getClass();
                int iI7 = p45.i0(i | 1);
                syi.p((apy) obj3, this.d, (Function1) obj4, (o7l) obj5, (rk5) obj, iI7, this.f);
                break;
            default:
                ((Integer) obj2).getClass();
                int iI8 = p45.i0(i | 1);
                Object obj6 = this.g;
                boolean z4 = this.d;
                syi.j(obj6, (o7l) obj5, z4, (gh5) obj4, (rk5) obj, iI8, this.f);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk3(int i, int i2, o7l o7lVar, cpy cpyVar, Function0 function0, boolean z) {
        this.b = (byte) 2;
        this.d = z;
        this.g = function0;
        this.c = o7lVar;
        this.h = cpyVar;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk3(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2, boolean z) {
        this.b = b;
        this.g = obj;
        this.h = obj2;
        this.d = z;
        this.c = o7lVar;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk3(Object obj, Object obj2, boolean z, Object obj3, int i, int i2, byte b) {
        this.b = b;
        this.c = obj;
        this.g = obj2;
        this.d = z;
        this.h = obj3;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk3(Object obj, Function0 function0, o7l o7lVar, boolean z, int i, int i2, byte b) {
        this.b = b;
        this.g = obj;
        this.h = function0;
        this.c = o7lVar;
        this.d = z;
        this.e = i;
        this.f = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ gk3(Object obj, boolean z, Function1 function1, o7l o7lVar, int i, int i2, byte b) {
        this.b = b;
        this.g = obj;
        this.d = z;
        this.h = function1;
        this.c = o7lVar;
        this.e = i;
        this.f = i2;
    }
}
