package defpackage;

import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.traffic.AbstractTrafficShapingHandler;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class kqm {
    public static final List a = iz4.j(5000L, Long.valueOf(AbstractTrafficShapingHandler.DEFAULT_MAX_TIME), 30000L, 60000L);

    public static final void a(Function1 function1, crm crmVar, rk5 rk5Var, int i) {
        int i2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1345362411);
        if ((i & 6) == 0) {
            i2 = (wceVar.j(function1) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        int i3 = i2 | (wceVar.h(crmVar) ? 32 : 16);
        if (wceVar.t0(i3 & 1, (i3 & 19) != 18)) {
            chg.y.C(new apy("Navigator Toolbox"), null, 0.0f, 0.0f, null, null, false, null, szr.K(-831350536, wceVar, new sbe(function1, crmVar, (byte) 25)), wceVar, 905969664, 254);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ia4(function1, crmVar, i, HttpConstants.CR);
        }
    }
}
