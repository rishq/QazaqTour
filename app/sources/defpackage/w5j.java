package defpackage;

import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w5j {
    public static final bx9 a = new bx9(new v5j((byte) 0), (byte) 0);

    public static yul a(rk5 rk5Var) {
        yul yulVar;
        wce wceVar = (wce) rk5Var;
        yul yulVar2 = (yul) wceVar.n(a);
        if (yulVar2 != null) {
            wceVar.F0(950834231);
            wceVar.w(false);
            return yulVar2;
        }
        wceVar.F0(950836184);
        View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
        view.getClass();
        while (true) {
            yulVar = null;
            if (view == null) {
                break;
            }
            Object tag = view.getTag(R.id.view_tree_navigation_event_dispatcher_owner);
            yul yulVar3 = tag instanceof yul ? (yul) tag : null;
            if (yulVar3 != null) {
                yulVar = yulVar3;
                break;
            }
            Object objC0 = gfj.c0(view);
            view = objC0 instanceof View ? (View) objC0 : null;
        }
        wceVar.w(false);
        return yulVar;
    }
}
