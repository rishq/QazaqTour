package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import java.util.HashSet;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class wl8 implements e66 {
    public final Context b;
    public final l7t c;

    public wl8(Context context, l7t l7tVar) {
        this.b = context.getApplicationContext();
        this.c = l7tVar;
    }

    @Override // defpackage.i8i
    public final void onStart() {
        wgw wgwVarP = wgw.p(this.b);
        l7t l7tVar = this.c;
        synchronized (wgwVarP) {
            ((HashSet) wgwVarP.e).add(l7tVar);
            wgwVarP.r();
        }
    }

    @Override // defpackage.i8i
    public final void onStop() {
        wgw wgwVarP = wgw.p(this.b);
        l7t l7tVar = this.c;
        synchronized (wgwVarP) {
            ((HashSet) wgwVarP.e).remove(l7tVar);
            if (wgwVarP.c && ((HashSet) wgwVarP.e).isEmpty()) {
                rc2 rc2Var = (rc2) wgwVarP.d;
                ((ConnectivityManager) ((yna) rc2Var.d).get()).unregisterNetworkCallback((vgw) rc2Var.e);
                wgwVarP.c = false;
            }
        }
    }

    @Override // defpackage.i8i
    public final void onDestroy() {
    }
}
