package defpackage;

import android.view.View;
import android.view.WindowInsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class mj20 {
    public static i530 a(View view) {
        WindowInsets rootWindowInsets = view.getRootWindowInsets();
        if (rootWindowInsets == null) {
            return null;
        }
        i530 i530VarH = i530.h(rootWindowInsets, null);
        f530 f530Var = i530VarH.a;
        f530Var.y(i530VarH);
        View rootView = view.getRootView();
        f530Var.d(rootView);
        f530Var.p(rootView);
        f530Var.q();
        return i530VarH;
    }
}
