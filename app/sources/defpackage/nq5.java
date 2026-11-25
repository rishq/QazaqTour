package defpackage;

import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigClientException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.concurrent.ScheduledExecutorService;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class nq5 implements Runnable {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ long d;
    public final /* synthetic */ Object e;

    public /* synthetic */ nq5(byte b, int i, long j, Object obj) {
        this.b = b;
        this.e = obj;
        this.c = i;
        this.d = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.b) {
            case 0:
                final ov9 ov9Var = (ov9) this.e;
                int i = this.c;
                final long j = this.d;
                synchronized (ov9Var) {
                    final int i2 = i - 1;
                    final Task taskE = ((dr5) ov9Var.d).e(cr5.REALTIME, 3 - i2);
                    final Task taskB = ((rq5) ov9Var.f).b();
                    Tasks.f(taskE, taskB).continueWithTask((ScheduledExecutorService) ov9Var.h, new wk6() { // from class: mq5
                        @Override // defpackage.wk6
                        public final Object l(Task task) throws JSONException {
                            Boolean boolValueOf;
                            ov9 ov9Var2 = ov9Var;
                            Task task2 = taskE;
                            Task task3 = taskB;
                            long j2 = j;
                            int i3 = i2;
                            if (!task2.isSuccessful()) {
                                return Tasks.c(new FirebaseRemoteConfigClientException("Failed to auto-fetch config update.", (Throwable) task2.getException()));
                            }
                            if (!task3.isSuccessful()) {
                                return Tasks.c(new FirebaseRemoteConfigClientException("Failed to get activated config for auto-fetch", (Throwable) task3.getException()));
                            }
                            br5 br5Var = (br5) task2.getResult();
                            uq5 uq5VarA = (uq5) task3.getResult();
                            uq5 uq5Var = br5Var.b;
                            if (uq5Var != null) {
                                boolValueOf = Boolean.valueOf(uq5Var.f >= j2);
                            } else {
                                boolValueOf = Boolean.valueOf(br5Var.a == 1);
                            }
                            if (!boolValueOf.booleanValue()) {
                                Log.d("FirebaseRemoteConfig", "Fetched template version is the same as SDK's current version. Retrying fetch.");
                                ov9Var2.a(i3, j2);
                                return Tasks.d(null);
                            }
                            if (br5Var.b == null) {
                                Log.d("FirebaseRemoteConfig", "The fetch succeeded, but the backend had no updates.");
                                return Tasks.d(null);
                            }
                            if (uq5VarA == null) {
                                uq5VarA = uq5.c().a();
                            }
                            uq5 uq5Var2 = br5Var.b;
                            JSONObject jSONObject = uq5VarA.e;
                            JSONObject jSONObject2 = uq5Var2.a;
                            JSONObject jSONObject3 = uq5Var2.b;
                            JSONObject jSONObject4 = uq5Var2.e;
                            JSONObject jSONObject5 = uq5.a(new JSONObject(jSONObject2.toString())).b;
                            HashMap mapB = uq5VarA.b();
                            HashMap mapB2 = uq5Var2.b();
                            HashSet hashSet = new HashSet();
                            JSONObject jSONObject6 = uq5VarA.b;
                            Iterator<String> itKeys = jSONObject6.keys();
                            while (itKeys.hasNext()) {
                                String next = itKeys.next();
                                if (!jSONObject3.has(next)) {
                                    hashSet.add(next);
                                } else if (!jSONObject6.get(next).equals(jSONObject3.get(next))) {
                                    hashSet.add(next);
                                } else if ((jSONObject.has(next) && !jSONObject4.has(next)) || (!jSONObject.has(next) && jSONObject4.has(next))) {
                                    hashSet.add(next);
                                } else if (jSONObject.has(next) && jSONObject4.has(next) && !jSONObject.getJSONObject(next).toString().equals(jSONObject4.getJSONObject(next).toString())) {
                                    hashSet.add(next);
                                } else if (mapB.containsKey(next) != mapB2.containsKey(next)) {
                                    hashSet.add(next);
                                } else if (mapB.containsKey(next) && mapB2.containsKey(next) && !((Map) mapB.get(next)).equals(mapB2.get(next))) {
                                    hashSet.add(next);
                                } else {
                                    jSONObject5.remove(next);
                                }
                            }
                            Iterator<String> itKeys2 = jSONObject5.keys();
                            while (itKeys2.hasNext()) {
                                hashSet.add(itKeys2.next());
                            }
                            if (hashSet.isEmpty()) {
                                Log.d("FirebaseRemoteConfig", "Config was fetched, but no params changed.");
                                return Tasks.d(null);
                            }
                            synchronized (ov9Var2) {
                                Iterator it = ((LinkedHashSet) ov9Var2.b).iterator();
                                while (it.hasNext()) {
                                    ((rs5) it.next()).getClass();
                                }
                            }
                            return Tasks.d(null);
                        }
                    });
                }
                return;
            default:
                ir30 ir30Var = (ir30) this.e;
                int i3 = this.c;
                long j2 = this.d;
                int i4 = vi50.a;
                ow60 ow60Var = ir30Var.b.b.s;
                gu60 gu60VarJ = ow60Var.j((z270) ow60Var.d.g);
                ow60Var.i(gu60VarJ, 1018, new ad2(gu60VarJ, i3, j2));
                return;
        }
    }
}
