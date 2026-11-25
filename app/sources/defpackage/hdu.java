package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class hdu {
    public static final idu a = new idu(al6.b, jy9.l);

    public static final idu a(i42 i42Var, ja3 ja3Var, rk5 rk5Var, int i) {
        if (Intrinsics.f(i42Var, al6.b) && Intrinsics.f(ja3Var, jy9.l)) {
            wce wceVar = (wce) rk5Var;
            wceVar.F0(-1073830487);
            wceVar.C();
            return a;
        }
        wce wceVar2 = (wce) rk5Var;
        wceVar2.F0(-1073779616);
        boolean z = ((((i & 14) ^ 6) > 4 && wceVar2.h(i42Var)) || (i & 6) == 4) | ((((i & SyslogConstants.LOG_ALERT) ^ 48) > 32 && wceVar2.h(ja3Var)) || (i & 48) == 32);
        Object objO0 = wceVar2.o0();
        if (z || objO0 == qk5.a) {
            objO0 = new idu(i42Var, ja3Var);
            wceVar2.R0(objO0);
        }
        idu iduVar = (idu) objO0;
        wceVar2.C();
        return iduVar;
    }
}
