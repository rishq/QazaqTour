package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ch50 {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public ch50(Handler handler) {
        this.a = handler;
    }

    public static /* bridge */ /* synthetic */ void d(vf50 vf50Var) {
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                if (arrayList.size() < 50) {
                    arrayList.add(vf50Var);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static vf50 e() {
        vf50 vf50Var;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                vf50Var = arrayList.isEmpty() ? new vf50() : (vf50) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return vf50Var;
    }

    public final vf50 a(int i, Object obj) {
        vf50 vf50VarE = e();
        vf50VarE.a = this.a.obtainMessage(i, obj);
        return vf50VarE;
    }

    public final void b(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void c(int i) {
        this.a.sendEmptyMessage(i);
    }
}
