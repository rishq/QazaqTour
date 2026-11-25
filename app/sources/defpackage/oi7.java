package defpackage;

import android.view.View;
import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class oi7 implements y3e {
    public final /* synthetic */ byte b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ Function1 d;

    public /* synthetic */ oi7(byte b, Function1 function1, boolean z) {
        this.b = b;
        this.c = z;
        this.d = function1;
    }

    @Override // defpackage.y3e
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        byte b = this.b;
        Function1 function1 = this.d;
        boolean z = this.c;
        switch (b) {
            case 0:
                View view = (View) obj;
                rk5 rk5Var = (rk5) obj2;
                int iIntValue = ((Integer) obj3).intValue();
                if (z) {
                    wce wceVar = (wce) rk5Var;
                    wceVar.F0(739615960);
                    swi.e(function1, view, phw.d(l7l.b, 1.0f), wceVar, ((iIntValue << 3) & SyslogConstants.LOG_ALERT) | 384);
                    wceVar.w(false);
                } else {
                    wce wceVar2 = (wce) rk5Var;
                    wceVar2.F0(739870625);
                    wceVar2.w(false);
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj2;
                int iIntValue2 = ((Integer) obj3).intValue();
                ((od1) obj).getClass();
                wce wceVar3 = (wce) rk5Var2;
                if (wceVar3.t0(iIntValue2 & 1, (iIntValue2 & 17) != 16)) {
                    Boolean boolValueOf = Boolean.valueOf(z);
                    boolean zH = wceVar3.h(function1) | wceVar3.i(z);
                    Object objO0 = wceVar3.o0();
                    if (zH || objO0 == qk5.a) {
                        objO0 = new neb(function1, z, null, (byte) 0);
                        wceVar3.R0(objO0);
                    }
                    isg.k(wceVar3, boolValueOf, (Function2) objO0);
                    jq6.h(0, wceVar3, null, false);
                } else {
                    wceVar3.w0();
                }
                break;
        }
        return Unit.a;
    }
}
