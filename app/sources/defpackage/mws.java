package defpackage;

import android.content.res.Configuration;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import ch.qos.logback.core.net.SyslogConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mws implements a4e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ List c;
    public final /* synthetic */ Function1 d;
    public final /* synthetic */ Function1 e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ b4e g;
    public final /* synthetic */ Object h;

    public /* synthetic */ mws(List list, Object obj, Function1 function1, Function1 function2, b4e b4eVar, Object obj2, byte b) {
        this.b = b;
        this.c = list;
        this.f = obj;
        this.d = function1;
        this.e = function2;
        this.g = b4eVar;
        this.h = obj2;
    }

    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        int i2;
        o7l o7lVarH0;
        byte b = this.b;
        Object obj5 = this.h;
        b4e b4eVar = this.g;
        Object obj6 = this.f;
        l7l l7lVar = l7l.b;
        List list = this.c;
        switch (b) {
            case 0:
                exh exhVar = (exh) obj;
                int iIntValue = ((Number) obj2).intValue();
                rk5 rk5Var = (rk5) obj3;
                int iIntValue2 = ((Number) obj4).intValue();
                if ((iIntValue2 & 6) == 0) {
                    i = iIntValue2 | (((wce) rk5Var).h(exhVar) ? 4 : 2);
                } else {
                    i = iIntValue2;
                }
                if ((iIntValue2 & 48) == 0) {
                    i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
                }
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(i & 1, (i & 147) != 146)) {
                    uws uwsVar = (uws) list.get(iIntValue);
                    wceVar.F0(-923253962);
                    gfj.v((vws) obj6, iIntValue, uwsVar, this.d, this.e, (Function1) b4eVar, (Function1) obj5, exh.a(exhVar, l7lVar, null, 7), wceVar, i & SyslogConstants.LOG_ALERT, 0);
                    wceVar.w(false);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                exh exhVar2 = (exh) obj;
                int iIntValue3 = ((Number) obj2).intValue();
                rk5 rk5Var2 = (rk5) obj3;
                int iIntValue4 = ((Number) obj4).intValue();
                if ((iIntValue4 & 6) == 0) {
                    i2 = iIntValue4 | (((wce) rk5Var2).h(exhVar2) ? 4 : 2);
                } else {
                    i2 = iIntValue4;
                }
                if ((iIntValue4 & 48) == 0) {
                    i2 |= ((wce) rk5Var2).f(iIntValue3) ? 32 : 16;
                }
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(i2 & 1, (i2 & 147) != 146)) {
                    wb00 wb00Var = (wb00) list.get(iIntValue3);
                    wceVar2.F0(-360426886);
                    int size = ((List) obj6).size();
                    float f = ((Configuration) wceVar2.n(AndroidCompositionLocals_androidKt.a)).screenWidthDp;
                    int i3 = size - 1;
                    if (size > 1) {
                        float f2 = iIntValue3 == 0 ? 8.0f : 0.0f;
                        float f3 = iIntValue3 == i3 ? 8.0f : 0.0f;
                        o7lVarH0 = ut3.J0(phw.r(l7lVar, (f - 32.0f) + f2 + f3), 8.0f + f2, 0.0f, 8.0f + f3, 0.0f, 10);
                    } else {
                        o7lVarH0 = ut3.H0(phw.r(l7lVar, f), 16.0f, 0.0f, 2);
                    }
                    o7l o7lVar = o7lVarH0;
                    wb00 wb00Var2 = wb00.m;
                    gfj.P(wb00Var, this.d, this.e, (Function0) b4eVar, (osy) obj5, o7lVar, wceVar2, 8);
                    wceVar2.w(false);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }
}
