package defpackage;

import android.content.Context;
import androidx.work.WorkerParameters;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class ga30 {
    public static final String a = tgj.f("WorkerFactory");

    public qpi a(Context context, String str, WorkerParameters workerParameters) {
        return null;
    }

    public final qpi b(Context context, String str, WorkerParameters workerParameters) {
        Class clsAsSubclass;
        String str2 = a;
        qpi qpiVarA = a(context, str, workerParameters);
        if (qpiVarA == null) {
            try {
                clsAsSubclass = Class.forName(str).asSubclass(qpi.class);
            } catch (Throwable th) {
                tgj.d().c(str2, "Invalid class: " + str, th);
                clsAsSubclass = null;
            }
            if (clsAsSubclass != null) {
                try {
                    qpiVarA = (qpi) clsAsSubclass.getDeclaredConstructor(Context.class, WorkerParameters.class).newInstance(context, workerParameters);
                } catch (Throwable th2) {
                    tgj.d().c(str2, "Could not instantiate " + str, th2);
                }
            }
        }
        if (qpiVarA == null || !qpiVarA.isUsed()) {
            return qpiVarA;
        }
        k530.f(u.k("WorkerFactory (", getClass().getName(), ") returned an instance of a ListenableWorker (", str, ") which has already been invoked. createWorker() must always return a new instance of a ListenableWorker."));
        return null;
    }
}
