package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class t6b implements m7v {
    public static final t6b a = new t6b();
    public static final l2z b = l2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_weather_36;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("Experiments", "Experiment", "Feature flags", "Flag", "Toggle", "Amplitude");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(b7b b7bVar, ix7 ix7Var, jx7 jx7Var, rk5 rk5Var, int i) {
        Object aiVar;
        dol dolVar;
        ix7Var.getClass();
        jx7Var.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(758388041);
        int i2 = i | (wceVar.j(b7bVar) ? 4 : 2) | (wceVar.h(ix7Var) ? 32 : 16) | (wceVar.h(jx7Var) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 147) != 146)) {
            dol dolVarP = ghj.P(new vwl[0], wceVar);
            s6b s6bVar = s6b.INSTANCE;
            boolean zJ = ((i2 & 14) == 4 || wceVar.j(b7bVar)) | wceVar.j(dolVarP) | ((i2 & SyslogConstants.LOG_ALERT) == 32) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                dolVar = dolVarP;
                aiVar = new ai((Object) b7bVar, (Object) dolVar, (Object) ix7Var, (Object) jx7Var, (byte) 15);
                wceVar.R0(aiVar);
            } else {
                aiVar = objO0;
                dolVar = dolVarP;
            }
            p45.h(dolVar, s6bVar, null, null, null, null, null, null, null, (Function1) aiVar, wceVar, 48, 2044);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new kk7((Object) this, (Object) b7bVar, (Object) ix7Var, (Object) jx7Var, i, (byte) 10);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Experiments Toolbox";
    }
}
