package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class wrh implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ float d;
    public final /* synthetic */ Object e;
    public final /* synthetic */ Object f;

    public /* synthetic */ wrh(tfg tfgVar, yfx yfxVar, o7l o7lVar, float f, int i) {
        this.b = (byte) 3;
        this.c = tfgVar;
        this.e = yfxVar;
        this.f = o7lVar;
        this.d = f;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Object obj3 = this.f;
        Object obj4 = this.e;
        Object obj5 = this.c;
        switch (b) {
            case 0:
                Function0 function0 = (Function0) obj5;
                fp9 fp9Var = (fp9) obj4;
                uhl uhlVar = (uhl) obj3;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    q0k q0kVar = (q0k) uhlVar.getValue();
                    l7l l7lVar = l7l.b;
                    tb20.o(q0kVar, function0, phw.i(l7lVar, this.d, 0.0f, 2).d(fp9Var != null ? ut3.J0(l7lVar, 0.0f, 0.0f, 0.0f, fp9Var.b, 7) : o41.O(l7lVar)), wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                ghj.a((s1w) obj4, (Function0) obj5, (Function0) obj3, this.d, (rk5) obj, p45.i0(385));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                ((Float) obj2).getClass();
                ln1.f0((to6) obj5, null, null, new jnl(fFloatValue, this.d, (gbv) obj4, (nuu) obj3, null), 3);
                break;
            default:
                ((Integer) obj2).getClass();
                swi.j((tfg) obj5, (yfx) obj4, (o7l) obj3, this.d, (rk5) obj, p45.i0(385));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ wrh(byte b, float f, Object obj, Object obj2, Object obj3) {
        this.b = b;
        this.c = obj;
        this.d = f;
        this.e = obj2;
        this.f = obj3;
    }

    public /* synthetic */ wrh(s1w s1wVar, Function0 function0, Function0 function1, float f, int i) {
        this.b = (byte) 1;
        this.e = s1wVar;
        this.c = function0;
        this.f = function1;
        this.d = f;
    }
}
