package defpackage;

import android.os.Build;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class w1p {
    public final rc2 a = new rc2(new ixn((byte) 29));

    public Object a(x1p x1pVar) {
        x1pVar.getClass();
        return v35.a;
    }

    public final void b() {
        rc2 rc2Var = this.a;
        boolean z = false;
        if (!rc2Var.b) {
            synchronized (((iyu) rc2Var.d)) {
                if (!rc2Var.b) {
                    z = true;
                    rc2Var.b = true;
                    List listM0 = CollectionsKt.M0((ArrayList) rc2Var.e);
                    ((ArrayList) rc2Var.e).clear();
                    ixn ixnVar = (ixn) rc2Var.c;
                    Iterator it = listM0.iterator();
                    while (it.hasNext()) {
                        ixnVar.invoke(it.next());
                    }
                }
            }
        }
        if (z && Build.ID != null && Log.isLoggable("Paging", 3)) {
            Log.d("Paging", "Invalidated PagingSource " + this, null);
        }
    }

    public abstract Object c(r1p r1pVar, yk6 yk6Var);

    public final void d(Function0 function0) {
        boolean z;
        rc2 rc2Var = this.a;
        if (rc2Var.b) {
            ((ixn) rc2Var.c).invoke(function0);
            return;
        }
        synchronized (((iyu) rc2Var.d)) {
            if (rc2Var.b) {
                z = true;
            } else {
                ((ArrayList) rc2Var.e).add(function0);
                z = false;
            }
        }
        if (z) {
            ((ixn) rc2Var.c).invoke(function0);
        }
    }
}
