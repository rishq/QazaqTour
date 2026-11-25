package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class xq implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ byte d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xq(int i, o7l o7lVar, Function0 function0, Function1 function1) {
        this.b = (byte) 1;
        this.e = function1;
        this.c = o7lVar;
        this.f = function0;
        this.d = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        byte b2 = this.d;
        Object obj3 = this.c;
        Object obj4 = this.f;
        Object obj5 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).getClass();
                int iI0 = p45.i0(385);
                byte b3 = this.d;
                ((s2l) obj5).y(iI0, b3, (rk5) obj, (o7l) obj3, (ufx) obj4);
                break;
            case 1:
                rk5 rk5Var = (rk5) obj;
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(b2 | 1);
                jq6.d(iI1, rk5Var, (o7l) obj3, (Function0) obj4, (Function1) obj5);
                break;
            case 2:
                ((Integer) obj2).getClass();
                lj6.b((o7l) obj3, (ij6) obj5, (Function1) obj4, (rk5) obj, p45.i0(1), this.d);
                break;
            case 3:
                ((Integer) obj2).getClass();
                u8o.e((m17) obj5, (m8g) obj4, (o7l) obj3, (rk5) obj, p45.i0(49), this.d);
                break;
            case 4:
                ((Integer) obj2).getClass();
                c6a.a((t5a) obj5, (List) obj3, (gh5) obj4, (rk5) obj, p45.i0(385), this.d);
                break;
            case 5:
                ((Integer) obj2).getClass();
                u8o.n((efi) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                tsi.s((String) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(1), this.d);
                break;
            case 7:
                ((Integer) obj2).getClass();
                uhj.o((tby) obj5, (Function1) obj4, (o7l) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 8:
                ((Integer) obj2).getClass();
                wgj.z((vy) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            case 9:
                ((Integer) obj2).getClass();
                f6j.y((k330) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
            default:
                ((Integer) obj2).getClass();
                f6j.x((s330) obj5, (Function0) obj4, (o7l) obj3, (rk5) obj, p45.i0(b2 | 1));
                break;
        }
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xq(byte b, int i, int i2, Object obj, Object obj2, Object obj3) {
        this.b = b;
        this.e = obj;
        this.c = obj2;
        this.f = obj3;
        this.d = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xq(byte b, int i, int i2, o7l o7lVar, Object obj, Object obj2) {
        this.b = b;
        this.e = obj;
        this.f = obj2;
        this.c = o7lVar;
        this.d = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xq(o7l o7lVar, ij6 ij6Var, Function1 function1, int i, int i2) {
        this.b = (byte) 2;
        this.c = o7lVar;
        this.e = ij6Var;
        this.f = function1;
        this.d = i2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ xq(Object obj, b4e b4eVar, o7l o7lVar, int i, byte b) {
        this.b = b;
        this.e = obj;
        this.f = b4eVar;
        this.c = o7lVar;
        this.d = i;
    }
}
