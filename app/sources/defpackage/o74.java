package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class o74 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ o74(int i, jzh jzhVar, Object obj) {
        this.b = (byte) 4;
        this.d = jzhVar;
        this.c = i;
        this.e = obj;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.c;
        Object obj3 = this.e;
        Object obj4 = this.d;
        switch (b) {
            case 0:
                ((Integer) obj2).intValue();
                o41.a(p45.i0(i | 1), (rk5) obj, (o7l) obj4, (Function1) obj3);
                break;
            case 1:
                ((Integer) obj2).getClass();
                ((gh5) obj4).b(obj3, (rk5) obj, p45.i0(i) | 1);
                break;
            case 2:
                ((Integer) obj2).intValue();
                isg.b((cor) obj4, (Function2) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                isg.c((cor[]) obj4, (gh5) obj3, (rk5) obj, p45.i0(i | 1));
                break;
            case 4:
                jzh jzhVar = (jzh) obj4;
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jzhVar.b(i, obj3, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            case 5:
                ((Integer) obj2).getClass();
                ((n0i) obj4).b(i, obj3, (rk5) obj, p45.i0(1));
                break;
            case 6:
                ((Integer) obj2).getClass();
                ((rzo) obj4).b(i, obj3, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                wmy.a((ioy) obj4, (Function2) obj3, (rk5) obj, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ o74(jzh jzhVar, int i, Object obj, int i2, byte b) {
        this.b = b;
        this.d = jzhVar;
        this.c = i;
        this.e = obj;
    }

    public /* synthetic */ o74(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }
}
