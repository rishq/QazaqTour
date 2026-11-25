package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.abt.AbtException;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigException;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class e4d implements pox, wk6 {
    public final /* synthetic */ g4d b;

    public /* synthetic */ e4d(g4d g4dVar) {
        this.b = g4dVar;
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        g4d g4dVar = this.b;
        Task taskB = g4dVar.c.b();
        Task taskB2 = g4dVar.d.b();
        return Tasks.f(taskB, taskB2).continueWithTask(g4dVar.b, new f4d(g4dVar, taskB, taskB2, (byte) 0));
    }

    @Override // defpackage.wk6
    public Object l(Task task) {
        g4d g4dVar = this.b;
        boolean z = false;
        if (task.isSuccessful()) {
            rq5 rq5Var = g4dVar.c;
            synchronized (rq5Var) {
                rq5Var.c = Tasks.d(null);
            }
            at5 at5Var = rq5Var.b;
            synchronized (at5Var) {
                at5Var.a.deleteFile(at5Var.b);
            }
            uq5 uq5Var = (uq5) task.getResult();
            if (uq5Var != null) {
                JSONArray jSONArray = uq5Var.d;
                v2d v2dVar = g4dVar.a;
                if (v2dVar != null) {
                    try {
                        v2dVar.c(g4d.e(jSONArray));
                    } catch (AbtException e) {
                        Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
                    } catch (JSONException e2) {
                        Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e2);
                    }
                }
                opv opvVar = g4dVar.j;
                try {
                    su2 su2VarJ = ((z930) opvVar.c).j(uq5Var);
                    Iterator it = ((Set) opvVar.e).iterator();
                    while (it.hasNext()) {
                        ((Executor) opvVar.d).execute(new tut((dq6) it.next(), su2VarJ, (byte) 0));
                    }
                } catch (FirebaseRemoteConfigException e3) {
                    Log.w("FirebaseRemoteConfig", "Exception publishing RolloutsState to subscribers. Continuing to listen for changes.", e3);
                }
            } else {
                Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
            }
            z = true;
        }
        return Boolean.valueOf(z);
    }
}
