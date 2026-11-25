package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bi5 extends unh implements a4e {
    public static final bi5 h = new bi5(4);

    /* JADX WARN: Code duplicated, block: B:23:0x004f  */
    @Override // defpackage.a4e
    public final Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
        int i;
        Function0 function0 = (Function0) obj;
        int iIntValue = ((Number) obj2).intValue();
        rk5 rk5Var = (rk5) obj3;
        int iIntValue2 = ((Number) obj4).intValue();
        function0.getClass();
        if ((iIntValue2 & 14) == 0) {
            i = (((wce) rk5Var).h(function0) ? 4 : 2) | iIntValue2;
        } else {
            i = iIntValue2;
        }
        if ((iIntValue2 & SyslogConstants.LOG_ALERT) == 0) {
            i |= ((wce) rk5Var).f(iIntValue) ? 32 : 16;
        }
        if ((i & 731) == 146) {
            wce wceVar = (wce) rk5Var;
            if (wceVar.W()) {
                wceVar.w0();
            } else {
                al6.T(function0, null, szr.p(739178000, rk5Var, new ai5(iIntValue, i)), rk5Var, (i & 14) | 805306368, 510);
            }
        } else {
            al6.T(function0, null, szr.p(739178000, rk5Var, new ai5(iIntValue, i)), rk5Var, (i & 14) | 805306368, 510);
        }
        return Unit.a;
    }
}
