package defpackage;

import android.os.Handler;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class n3y {
    public static final ArrayList b = new ArrayList(50);
    public final Handler a;

    public n3y(Handler handler) {
        this.a = handler;
    }

    public static m3y d() {
        m3y m3yVar;
        ArrayList arrayList = b;
        synchronized (arrayList) {
            try {
                m3yVar = arrayList.isEmpty() ? new m3y() : (m3y) arrayList.remove(arrayList.size() - 1);
            } catch (Throwable th) {
                throw th;
            }
        }
        return m3yVar;
    }

    public final m3y a(int i) {
        m3y m3yVarD = d();
        m3yVarD.a = this.a.obtainMessage(i);
        return m3yVarD;
    }

    public final m3y b(int i, int i2, int i3) {
        m3y m3yVarD = d();
        m3yVarD.a = this.a.obtainMessage(i, i2, i3);
        return m3yVarD;
    }

    public final m3y c(int i, Object obj) {
        m3y m3yVarD = d();
        m3yVarD.a = this.a.obtainMessage(i, obj);
        return m3yVarD;
    }

    public final void e(Runnable runnable) {
        this.a.post(runnable);
    }

    public final void f() {
        this.a.removeCallbacksAndMessages(null);
    }

    public final void g(int i) {
        ln1.w(i != 0);
        this.a.removeMessages(i);
    }

    public final void h(int i) {
        this.a.sendEmptyMessage(i);
    }
}
