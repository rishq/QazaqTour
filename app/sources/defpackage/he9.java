package defpackage;

import android.os.AsyncTask;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class he9 extends AsyncTask {
    public final ge9 a;
    public final WeakReference b;
    public final int c;
    public Exception d = null;

    public he9(a72 a72Var, ge9 ge9Var, int i) {
        this.a = ge9Var;
        this.b = new WeakReference(a72Var);
        this.c = i;
    }

    @Override // android.os.AsyncTask
    public final Object doInBackground(Object[] objArr) {
        try {
            return oo3.v(this.a, true);
        } catch (Exception e) {
            this.d = e;
            return null;
        }
    }

    @Override // android.os.AsyncTask
    public final void onPostExecute(Object obj) {
        ke9 ke9Var = (ke9) obj;
        Exception exc = this.d;
        if (exc != null) {
            i1f.q(exc);
            return;
        }
        a72 a72Var = (a72) this.b.get();
        if (ke9Var == null || a72Var == null) {
            return;
        }
        un8 un8Var = a72Var.a;
        if (this.c == a72Var.b) {
            ((v7f) un8Var.c).i(a72Var.c);
            ke9Var.b(un8Var);
        }
    }
}
