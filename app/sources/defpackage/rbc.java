package defpackage;

import android.app.ApplicationExitInfo;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.installations.FirebaseInstallationsRegistrar;
import com.google.firebase.perf.FirebasePerfRegistrar;
import com.google.firebase.sessions.FirebaseSessionsRegistrar;
import java.io.FileNotFoundException;
import java.io.IOException;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class rbc implements wk6, sg5, jxa, pox, vo00, ga3 {
    public final /* synthetic */ byte b;

    public /* synthetic */ rbc(g1f g1fVar) {
        this.b = (byte) 29;
    }

    public static /* bridge */ /* synthetic */ ApplicationExitInfo c(Object obj) {
        return (ApplicationExitInfo) obj;
    }

    public static /* synthetic */ void f() {
        throw new ClassCastException();
    }

    public static /* synthetic */ void g(int i, String str) {
        throw new IllegalArgumentException(str + i);
    }

    public static /* synthetic */ void h(Object obj, String str) {
        throw new RuntimeException(str + obj);
    }

    public static /* synthetic */ void i(String str, Throwable th) {
        throw new RuntimeException(str, th);
    }

    public static /* synthetic */ void m(Object obj, String str) throws FileNotFoundException {
        throw new FileNotFoundException(str + obj);
    }

    @Override // defpackage.ga3
    public Object apply(Object obj, Object obj2) {
        Pair pair = (Pair) obj;
        pair.getClass();
        obj2.getClass();
        return new Pair(pair.c, obj2);
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        switch (this.b) {
            case 8:
                return FirebaseInstallationsRegistrar.lambda$getComponents$0(lxcVar);
            case 9:
            case 11:
            case 12:
            case 13:
            default:
                return FirebaseSessionsRegistrar.getComponents$lambda$5(lxcVar);
            case 10:
                return FirebasePerfRegistrar.providesFirebasePerformance(lxcVar);
            case 14:
                return FirebaseSessionsRegistrar.getComponents$lambda$0(lxcVar);
            case 15:
                return FirebaseSessionsRegistrar.getComponents$lambda$1(lxcVar);
            case 16:
                return FirebaseSessionsRegistrar.getComponents$lambda$2(lxcVar);
            case 17:
                return FirebaseSessionsRegistrar.getComponents$lambda$3(lxcVar);
            case 18:
                return FirebaseSessionsRegistrar.getComponents$lambda$4(lxcVar);
        }
    }

    @Override // defpackage.pox
    public Task k(Object obj) {
        switch (this.b) {
            case 11:
                break;
            default:
                break;
        }
        return Tasks.d(null);
    }

    @Override // defpackage.wk6
    public Object l(Task task) throws IOException {
        switch (this.b) {
            case 0:
                return -1;
            default:
                Bundle bundle = (Bundle) task.getResult(IOException.class);
                if (bundle == null) {
                    k530.n("SERVICE_NOT_AVAILABLE");
                    return null;
                }
                String string = bundle.getString("registration_id");
                if (string != null || (string = bundle.getString("unregistered")) != null) {
                    return string;
                }
                String string2 = bundle.getString("error");
                if ("RST".equals(string2)) {
                    k530.n("INSTANCE_ID_RESET");
                    return null;
                }
                if (string2 != null) {
                    k530.n(string2);
                    return null;
                }
                Log.w("FirebaseMessaging", "Unexpected response: " + bundle, new Throwable());
                k530.n("SERVICE_NOT_AVAILABLE");
                return null;
        }
    }

    public /* synthetic */ rbc(byte b) {
        this.b = b;
    }

    @Override // defpackage.vo00
    public Object apply(Object obj) {
        return ((sup) obj).i();
    }
}
