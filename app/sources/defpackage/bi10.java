package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import com.google.android.datatransport.runtime.synchronization.SynchronizationException;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class bi10 implements Runnable {
    public final /* synthetic */ iu b;
    public final /* synthetic */ qv2 c;
    public final /* synthetic */ int d;
    public final /* synthetic */ Runnable e;

    public /* synthetic */ bi10(iu iuVar, qv2 qv2Var, int i, Runnable runnable) {
        this.b = iuVar;
        this.c = qv2Var;
        this.d = i;
        this.e = runnable;
    }

    @Override // java.lang.Runnable
    public final void run() {
        qv2 qv2Var = this.c;
        int i = this.d;
        Runnable runnable = this.e;
        iu iuVar = this.b;
        tfu tfuVar = (tfu) iuVar.f;
        try {
            tfu tfuVar2 = (tfu) iuVar.c;
            Objects.requireNonNull(tfuVar2);
            tfuVar.g(new ozz(tfuVar2, (byte) 22));
            NetworkInfo activeNetworkInfo = ((ConnectivityManager) ((Context) iuVar.a).getSystemService("connectivity")).getActiveNetworkInfo();
            if (activeNetworkInfo == null || !activeNetworkInfo.isConnected()) {
                tfuVar.g(new oa2(i, iuVar, qv2Var));
            } else {
                iuVar.e(qv2Var, i);
            }
        } catch (SynchronizationException unused) {
            ((rt60) iuVar.d).D(qv2Var, i + 1, false);
        } finally {
            runnable.run();
        }
    }
}
