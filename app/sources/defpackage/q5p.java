package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class q5p implements m7v {
    public static final q5p a = new q5p();
    public static final u2z b = u2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_national_park;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Park and Area Toolbox", "Park Downloads", "Area Downloads", "Start Other Park Download (Yosemite)", "Yosemite National Park", "Pre-cache Photos (Yosemite)", "Yosemite National Par", "Cancel Other Park Download (Yosemite)", "DELETE Park Download (Yosemite)", "Open Park (Yosemite)", "Open Non-Downloadable Park (Bluffs Regional Park)", "Start observer for trail in Yosemite", "Print Trails In Yosemite", "Print park summaries for a yosemite trail", "Download area (Provincetown, MA)", "Delete area download");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(k6p k6pVar, Function1 function1, rk5 rk5Var, int i) {
        k6p k6pVar2;
        function1.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1566473766);
        int i2 = (wceVar.j(k6pVar) ? 4 : 2) | i | (wceVar.j(function1) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            boolean z = (i2 & 14) == 4 || wceVar.j(k6pVar);
            Object objO0 = wceVar.o0();
            if (z || objO0 == qk5.a) {
                k6pVar2 = k6pVar;
                sxn sxnVar = new sxn(1, k6pVar2, k6p.class, "onAction", "onAction(Lcom/alltrails/debug/drawer/toolboxes/parkandarea/ParkAndAreaToolboxViewModel$Action;)V", 0, (byte) 12);
                wceVar.R0(sxnVar);
                objO0 = sxnVar;
            } else {
                k6pVar2 = k6pVar;
            }
            r2j.b((Function1) ((dfh) objO0), function1, wceVar, i2 & SyslogConstants.LOG_ALERT);
        } else {
            k6pVar2 = k6pVar;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new p0o((Object) this, (Object) k6pVar2, (Object) function1, i, (byte) 12);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Park & Area & Route Toolbox";
    }
}
