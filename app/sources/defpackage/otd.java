package defpackage;

import android.content.Context;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class otd implements m7v {
    public static final otd a = new otd();
    public static final n2z b = n2z.INSTANCE;

    @Override // defpackage.m7v
    public final int b() {
        return R.drawable.ic_denali_coll_top_picks;
    }

    @Override // defpackage.m7v
    public final List c() {
        return iz4.j("For You", "FYP", "Reset Dismissed Sections", "Dismissals");
    }

    @Override // defpackage.m7v
    public final g3z d() {
        return b;
    }

    public final void e(rtd rtdVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-773485983);
        int i2 = (wceVar.j(rtdVar) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            Context context = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b);
            Unit unit = Unit.a;
            int i3 = i2 & 14;
            boolean zJ = (i3 == 4 || wceVar.j(rtdVar)) | wceVar.j(context);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zJ || objO0 == pk5Var) {
                objO0 = new lfc((Object) rtdVar, (Object) context, (Continuation) null, (byte) 18);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
            std stdVar = (std) ut3.d0(rtdVar.f, wceVar, 0).getValue();
            if (i3 != 4 && !wceVar.j(rtdVar)) {
                z = false;
            }
            Object objO1 = wceVar.o0();
            if (z || objO1 == pk5Var) {
                objO1 = new adb(1, rtdVar, rtd.class, "onAction", "onAction(Lcom/qazaqtour/debug/drawer/toolboxes/foryou/ForYouToolboxViewModel$Action;)V", 0, (byte) 29);
                wceVar.R0(objO1);
            }
            nh60.e(stdVar, (Function1) ((dfh) objO1), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new ydc(this, rtdVar, i, (byte) 6);
        }
    }

    @Override // defpackage.m7v
    public final String getTitle() {
        return "For You Toolbox";
    }
}
