package defpackage;

import android.os.Build;
import android.view.View;
import android.view.WindowInsets;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kj20 implements View.OnApplyWindowInsetsListener {
    public i530 a = null;
    public final /* synthetic */ View b;
    public final /* synthetic */ x3o c;

    public kj20(View view, x3o x3oVar) {
        this.b = view;
        this.c = x3oVar;
    }

    @Override // android.view.View.OnApplyWindowInsetsListener
    public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        i530 i530VarH = i530.h(windowInsets, view);
        int i = Build.VERSION.SDK_INT;
        x3o x3oVar = this.c;
        if (i < 30) {
            lj20.a(windowInsets, this.b);
            if (i530VarH.equals(this.a)) {
                return x3oVar.K(i530VarH, view).g();
            }
        }
        this.a = i530VarH;
        i530 i530VarK = x3oVar.K(i530VarH, view);
        if (i >= 30) {
            return i530VarK.g();
        }
        WeakHashMap weakHashMap = tj20.a;
        view.requestApplyInsets();
        return i530VarK.g();
    }
}
