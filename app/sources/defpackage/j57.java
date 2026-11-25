package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class j57 implements a4e {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ tfg c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ j57(tfg tfgVar, Function1 function1) {
        this.c = tfgVar;
        this.d = function1;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        tfg tfgVar = this.c;
        byte b2 = 0;
        switch (b) {
            case 0:
                int iIntValue = ((Integer) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                if ((iIntValue2 & 48) == 0) {
                    iIntValue2 |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue2 & 1, (iIntValue2 & 145) != 144)) {
                    boolean z = (iIntValue2 & SyslogConstants.LOG_ALERT) == 32;
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (z || objO0 == pk5Var) {
                        objO0 = (m57) tfgVar.b.get(iIntValue);
                        wceVar.R0(objO0);
                    }
                    m57 m57Var = (m57) objO0;
                    zfx.b.getClass();
                    o7l o7lVarG0 = ut3.G0(l7lVar, y29.G, 8.0f);
                    apy apyVarF = dpy.f(m57Var.d);
                    x8g x8gVar = m57Var.c;
                    boolean z2 = m57Var.e;
                    Function1 function1 = this.d;
                    boolean zH = wceVar.h(function1) | wceVar.h(m57Var);
                    Object objO1 = wceVar.o0();
                    if (zH || objO1 == pk5Var) {
                        objO1 = new bp5((byte) 11, (Object) m57Var, function1);
                        wceVar.R0(objO1);
                    }
                    wq60.a(apyVarF, x8gVar, z2, (Function0) objO1, o7lVarG0, wceVar, 0);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                List list = tfgVar.b;
                int iIntValue3 = ((Integer) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Integer) obj4).intValue();
                ((exh) obj).getClass();
                if ((iIntValue4 & 48) == 0) {
                    iIntValue4 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue4 & 1, (iIntValue4 & 145) != 144)) {
                    e250.a((fj) list.get(iIntValue3), this.d, yg8.Q(l7lVar, iIntValue3 < list.size() - 1, new w720(b2), wceVar2, 6), null, null, wceVar2, 0, 24);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ j57(Function1 function1, tfg tfgVar) {
        this.d = function1;
        this.c = tfgVar;
    }
}
