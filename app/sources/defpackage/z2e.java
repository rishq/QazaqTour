package defpackage;

import android.os.Build;
import android.view.Window;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class z2e implements fj9 {
    public final /* synthetic */ Window a;
    public final /* synthetic */ n530 b;
    public final /* synthetic */ boolean c;

    public z2e(Window window, n530 n530Var, boolean z) {
        this.a = window;
        this.b = n530Var;
        this.c = z;
    }

    @Override // defpackage.fj9
    public final void dispose() {
        if (Build.VERSION.SDK_INT >= 29) {
            this.a.setNavigationBarContrastEnforced(true);
        }
        n530 n530Var = this.b;
        boolean z = this.c;
        n530Var.b(z);
        n530Var.a(z);
    }
}
