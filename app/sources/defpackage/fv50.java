package defpackage;

import android.os.AsyncTask;
import java.util.ArrayDeque;
import java.util.concurrent.ThreadPoolExecutor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class fv50 extends AsyncTask {
    public gv50 a;
    public final ne20 b;

    public fv50(ne20 ne20Var) {
        this.b = ne20Var;
    }

    @Override // android.os.AsyncTask
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        gv50 gv50Var = this.a;
        if (gv50Var != null) {
            gv50Var.d = null;
            fv50 fv50Var = (fv50) ((ArrayDeque) gv50Var.c).poll();
            gv50Var.d = fv50Var;
            if (fv50Var != null) {
                fv50Var.executeOnExecutor((ThreadPoolExecutor) gv50Var.b, new Object[0]);
            }
        }
    }
}
