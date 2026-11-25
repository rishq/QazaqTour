package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class v05 {
    public static final x05 a = new x05(al6.d, jy9.o);

    public static final x05 a(l42 l42Var, yy yyVar, rk5 rk5Var, int i) {
        if (l42Var.equals(al6.d) && Intrinsics.f(yyVar, jy9.o)) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(-1446604504);
            wceVar.C();
            return a;
        }
        wce wceVar2 = (wce) rk5Var;
        wceVar2.F0(-1446550657);
        boolean z = ((((i & 14) ^ 6) > 4 && wceVar2.h(l42Var)) || (i & 6) == 4) | ((((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar2.h(yyVar)) || (i & 48) == 32);
        Object objO0 = wceVar2.o0();
        if (z || objO0 == qk5.a) {
            objO0 = new x05(l42Var, yyVar);
            wceVar2.R0(objO0);
        }
        x05 x05Var = (x05) objO0;
        wceVar2.C();
        return x05Var;
    }
}
