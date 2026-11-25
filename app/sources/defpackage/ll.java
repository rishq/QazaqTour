package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class ll implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ ll(int i, int i2, o7l o7lVar, Function1 function1) {
        this.b = (byte) 2;
        this.c = i;
        this.f = function1;
        this.e = o7lVar;
        this.d = i2;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.d;
        Object obj3 = this.f;
        int i2 = this.c;
        Object obj4 = this.e;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                ol.b((tfg) obj4, i2, (Function1) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 1:
                ((Integer) obj2).intValue();
                chj.f((blq) obj4, i2, (o7l) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 2:
                rk5 rk5Var = (rk5) obj;
                ((Integer) obj2).intValue();
                int iI0 = p45.i0(i | 1);
                chj.a(i2, iI0, rk5Var, (o7l) obj4, (Function1) obj3);
                break;
            case 3:
                rk5 rk5Var2 = (rk5) obj;
                ((Integer) obj2).getClass();
                int iI1 = p45.i0(i | 1);
                j0x.d(i2, iI1, rk5Var2, (o7l) obj3, (List) obj4);
                break;
            default:
                ((Integer) obj2).getClass();
                ((e0t) obj4).w(i2, (Function0) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ll(byte b, int i, int i2, Object obj, Object obj2) {
        this.b = b;
        this.e = obj;
        this.c = i;
        this.f = obj2;
        this.d = i2;
    }

    public /* synthetic */ ll(List list, o7l o7lVar, int i, int i2) {
        this.b = (byte) 3;
        this.e = list;
        this.f = o7lVar;
        this.c = i;
        this.d = i2;
    }
}
