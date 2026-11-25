package defpackage;

import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class aa10 implements m7v {
    public static final aa10 a = new aa10();
    public static final c3z b = c3z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_coll_desert;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("UI Sandbox", "Open SizedImage Demo", "Open Guide Page", "Open Guides Landing", "Open Outdoor Lens", "Trigger Upgrade Required", "Open Video Sandbox", "Open ComposeDialog Samples", "Clear dismissed list highlights", "Open Trip Assistant", "Reset Trip Assistant beta disclaimer");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(Function0 function0, Function0 function1, Function1 function2, rk5 rk5Var, int i) {
        function0.getClass();
        function1.getClass();
        function2.getClass();
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-6177374);
        int i2 = i | (wceVar.j(function1) ? 32 : 16) | (wceVar.j(function2) ? 256 : 128);
        if (wceVar.t0(i2 & 1, (i2 & 145) != 144)) {
            dol dolVarP = ghj.P(new vwl[0], wceVar);
            boolean zJ = ((i2 & SyslogConstants.LOG_ALERT) == 32) | wceVar.j(dolVarP) | ((i2 & 896) == 256);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new y5z(dolVarP, function1, function2, (byte) 10);
                wceVar.R0(objO0);
            }
            Function1 function3 = (Function1) objO0;
            w910 w910Var = w910.INSTANCE;
            boolean zH = wceVar.h(function3);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = new chy(function3, (byte) 12);
                wceVar.R0(objO1);
            }
            p45.h(dolVarP, w910Var, null, null, null, null, null, null, null, (Function1) objO1, wceVar, 48, 2044);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new cmz(this, function0, function1, function2, i, (byte) 4);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "Ui Sandbox";
    }
}
