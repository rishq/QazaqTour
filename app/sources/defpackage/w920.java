package defpackage;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.mapbox.bindgen.Expected;
import com.mapbox.common.AmbientCacheClearingCallback;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class w920 implements x3e, AmbientCacheClearingCallback, OnCompleteListener, q2y, kcg, x3o {
    public final /* synthetic */ Object b;

    public /* synthetic */ w920(Object obj) {
        this.b = obj;
    }

    @Override // defpackage.x3o
    public i530 K(i530 i530Var, View view) {
        gj30 gj30Var = (gj30) this.b;
        view.getClass();
        gj30Var.v = i530Var.a.i(519).d;
        if (!gj30Var.s) {
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            layoutParams.height = gj30Var.u + gj30Var.v;
            view.setLayoutParams(layoutParams);
        }
        return i530Var;
    }

    @Override // defpackage.q2y
    public Object a() {
        m930 m930Var = (m930) this.b;
        Iterator it = ((Iterable) ((tfu) m930Var.c).c(new qfu((byte) 0))).iterator();
        while (it.hasNext()) {
            ((rt60) m930Var.d).D((qv2) it.next(), 1, false);
        }
        return null;
    }

    @Override // defpackage.x3e
    public Object apply(Object obj) {
        z320 z320Var = (z320) this.b;
        obj.getClass();
        return (lgw) z320Var.invoke(obj);
    }

    @Override // defpackage.kcg
    public void i(lcg lcgVar) throws Exception {
        tf30 tf30Var = (tf30) this.b;
        tf30Var.getClass();
        try {
            icg icgVarE = lcgVar.e();
            if (icgVarE != null) {
                tf30Var.c.l(icgVarE);
            }
        } catch (IllegalStateException e) {
            chj.F("ZslControlImpl", "Failed to acquire latest image IllegalStateException = " + e.getMessage());
        }
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public void onComplete(Task task) {
        zvz.D((Intent) this.b);
    }

    @Override // com.mapbox.common.AmbientCacheClearingCallback
    public void run(Expected expected) {
        rb20 rb20Var = (rb20) this.b;
        expected.getClass();
        if (expected.isError()) {
            tfj.k(rb20Var.d.a(), "V11OfflineManagerBehavior", rr4.j(expected.getError(), "Failed to clear ambient tilestore cache: "), null, null, null, 28);
        } else {
            tfj.i(rb20Var.d.a(), "V11OfflineManagerBehavior", "Successfully cleared ambient tilestore cache", null, 12);
        }
    }
}
