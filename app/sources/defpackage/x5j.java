package defpackage;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class x5j {
    public static final bx9 a = new bx9(new bk((byte) 28), (byte) 0);

    public static i4o a(rk5 rk5Var) {
        wce wceVar = (wce) rk5Var;
        i4o i4oVar = (i4o) wceVar.n(a);
        Object obj = null;
        if (i4oVar == null) {
            wceVar.F0(1208426157);
            View view = (View) wceVar.n(AndroidCompositionLocals_androidKt.f);
            view.getClass();
            while (true) {
                if (view == null) {
                    i4oVar = null;
                    break;
                }
                Object tag = view.getTag(R.id.view_tree_on_back_pressed_dispatcher_owner);
                i4o i4oVar2 = tag instanceof i4o ? (i4o) tag : null;
                if (i4oVar2 != null) {
                    i4oVar = i4oVar2;
                    break;
                }
                Object objC0 = gfj.c0(view);
                view = objC0 instanceof View ? (View) objC0 : null;
            }
        } else {
            wceVar.F0(1208423708);
        }
        wceVar.C();
        if (i4oVar != null) {
            wceVar.F0(1208423789);
            wceVar.C();
            return i4oVar;
        }
        wceVar.F0(1208428160);
        for (Context baseContext = (Context) wceVar.n(AndroidCompositionLocals_androidKt.b); baseContext instanceof ContextWrapper; baseContext = ((ContextWrapper) baseContext).getBaseContext()) {
            if (baseContext instanceof i4o) {
                obj = baseContext;
                break;
            }
        }
        i4o i4oVar3 = (i4o) obj;
        wceVar.C();
        return i4oVar3;
    }
}
