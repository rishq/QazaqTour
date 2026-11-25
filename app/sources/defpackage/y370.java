package defpackage;

import android.app.Activity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class y370 extends q7i {
    public final ArrayList c;

    public y370(g8i g8iVar) {
        super(g8iVar);
        this.c = new ArrayList();
        g8iVar.g("TaskOnStopCallback", this);
    }

    public static y370 j(Activity activity) {
        y370 y370Var;
        g8i g8iVarB = q7i.b(activity);
        synchronized (g8iVarB) {
            try {
                y370Var = (y370) g8iVarB.p(y370.class, "TaskOnStopCallback");
                if (y370Var == null) {
                    y370Var = new y370(g8iVarB);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return y370Var;
    }

    @Override // defpackage.q7i
    public final void i() {
        ArrayList arrayList = this.c;
        synchronized (arrayList) {
            try {
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e070 e070Var = (e070) ((WeakReference) it.next()).get();
                    if (e070Var != null) {
                        e070Var.g();
                    }
                }
                arrayList.clear();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void k(e070 e070Var) {
        ArrayList arrayList = this.c;
        synchronized (arrayList) {
            arrayList.add(new WeakReference(e070Var));
        }
    }
}
