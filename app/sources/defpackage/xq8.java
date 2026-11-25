package defpackage;

import android.util.Log;
import androidx.fragment.app.f;
import androidx.fragment.app.f0;
import androidx.fragment.app.y;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class xq8 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ f0 c;
    public final /* synthetic */ f d;

    public /* synthetic */ xq8(f0 f0Var, f fVar, byte b) {
        this.b = b;
        this.c = f0Var;
        this.d = fVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.b;
        f fVar = this.d;
        f0 f0Var = this.c;
        switch (b) {
            case 0:
                if (y.P(2)) {
                    Log.v("FragmentManager", "Transition for operation " + f0Var + " has completed");
                }
                f0Var.c(fVar);
                break;
            default:
                if (y.P(2)) {
                    Log.v("FragmentManager", "Transition for operation " + f0Var + " has completed");
                }
                f0Var.c(fVar);
                break;
        }
    }
}
