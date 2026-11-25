package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ga1 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ int d;
    public final /* synthetic */ byte e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object g;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ga1(int i, cpy cpyVar, cpy cpyVar2, o7l o7lVar, int i2) {
        this.b = (byte) 8;
        this.d = i;
        this.f = cpyVar;
        this.c = cpyVar2;
        this.g = o7lVar;
        this.e = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        Object obj3 = this.c;
        Object obj4 = this.g;
        Object obj5 = this.f;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                uwm.c((y3e) obj5, (o7l) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 1:
                ((Integer) obj2).getClass();
                keh.c((h44) obj5, (Boolean) obj4, (Function1) obj3, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 2:
                ((Integer) obj2).getClass();
                u8o.q((x8g) obj5, (m8g) obj3, (o7l) obj4, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 3:
                ((Integer) obj2).getClass();
                ml6.e((String) obj5, (String) obj3, (o7l) obj4, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 4:
                ((Integer) obj2).getClass();
                qej.h((iom) obj5, (Function1) obj3, (o7l) obj4, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 5:
                ((Integer) obj2).getClass();
                tor.d((tfg) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 6:
                ((Integer) obj2).getClass();
                tor.c((uor) obj5, (Function0) obj3, (o7l) obj4, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 7:
                o7l o7lVar = (o7l) obj4;
                rk5 rk5Var = (rk5) obj;
                ((Integer) obj2).getClass();
                ((vlf) obj5).P(p45.i0(i | 1), this.e, rk5Var, o7lVar, (Function0) obj3);
                break;
            case 8:
                cpy cpyVar = (cpy) obj3;
                rk5 rk5Var2 = (rk5) obj;
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(this.e | 1);
                int i2 = this.d;
                fti.y(i2, iI0, rk5Var2, (o7l) obj4, (cpy) obj5, cpyVar);
                break;
            case 9:
                ((Integer) obj2).getClass();
                f9j.o((xje) obj5, (fuq) obj4, (String) obj3, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 10:
                ((Integer) obj2).getClass();
                lwi.b((o7l) obj4, (Function0) obj5, (gh5) obj3, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            case 11:
                ((Integer) obj2).getClass();
                qri.C((ur20) obj5, (nr20) obj3, (o7l) obj4, (rk5) obj, p45.i0(i | 1), this.e);
                break;
            default:
                ((Integer) obj2).getClass();
                shj.L((de30) obj5, (o7l) obj4, (Function0) obj3, (rk5) obj, p45.i0(i | 1), this.e);
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ga1(byte b, int i, int i2, Object obj, Object obj2, Object obj3) {
        this.b = b;
        this.f = obj;
        this.g = obj2;
        this.c = obj3;
        this.d = i;
        this.e = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ga1(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2) {
        this.b = b;
        this.f = obj;
        this.c = obj2;
        this.g = o7lVar;
        this.d = i;
        this.e = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ga1(o7l o7lVar, Function0 function0, gh5 gh5Var, int i, int i2) {
        this.b = (byte) 10;
        this.g = o7lVar;
        this.f = function0;
        this.c = gh5Var;
        this.d = i;
        this.e = i2;
    }
}
