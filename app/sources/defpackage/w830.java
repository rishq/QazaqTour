package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w830 extends ga30 {
    public final Set b;

    public w830(Set set) {
        this.b = set;
    }

    @Override // defpackage.ga30
    public final qpi a(Context context, String str, WorkerParameters workerParameters) {
        Object next;
        context.getClass();
        str.getClass();
        workerParameters.getClass();
        System.out.println((Object) ("creating worker for " + str + " with " + workerParameters));
        Iterator it = this.b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!Intrinsics.f(workerParameters.b.d("WORKER_CLASS_KEY"), ((q73) next).a()));
        q73 q73Var = (q73) next;
        if (q73Var != null) {
            return q73Var.b(context, workerParameters);
        }
        return null;
    }
}
