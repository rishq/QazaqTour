package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class ok7 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ dl7 c;
    public final /* synthetic */ owy d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ ok7(dl7 dl7Var, owy owyVar, Function0 function0, int i) {
        this.c = dl7Var;
        this.d = owyVar;
        this.e = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        Function0 function0 = this.e;
        dl7 dl7Var = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    e3o e3oVar = e3o.u;
                    x8g x8gVar = dl7Var.b;
                    cpy cpyVar = dl7Var.d;
                    c39 c39Var = c39.LONG;
                    boolean z = dl7Var.e;
                    boolean zH = wceVar.h(dl7Var) | wceVar.h(function0);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new bp5((Object) dl7Var, (Object) function0, (byte) 21);
                        wceVar.R0(objO0);
                    }
                    e3oVar.f(cpyVar, (Function0) objO0, null, c39Var, x8gVar, null, null, null, this.d, null, null, z, wceVar, 134220800, 0, 1700);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                ((Integer) obj2).getClass();
                j62.r(dl7Var, this.d, function0, (rk5) obj, p45.i0(65));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ ok7(dl7 dl7Var, Function0 function0, owy owyVar) {
        this.c = dl7Var;
        this.e = function0;
        this.d = owyVar;
    }
}
