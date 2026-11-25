package defpackage;

import android.os.Looper;
import android.text.TextUtils;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class mh40 implements s450 {
    public final c740 b;
    public final int c;
    public final String d;

    public mh40(c740 c740Var, int i, String str) {
        this.b = c740Var;
        this.c = i;
        this.d = str;
    }

    @Override // defpackage.s450
    public final void a(bg40 bg40Var) throws Throwable {
        if (bg40Var == null || this.c != 2 || TextUtils.isEmpty(this.d)) {
            return;
        }
        a6e a6eVar = new a6e(this, bg40Var, (byte) 19);
        rp50 rp50Var = m170.l;
        if (Looper.getMainLooper().getThread() != Thread.currentThread()) {
            a6eVar.run();
        } else {
            qp40.a.execute(a6eVar);
        }
    }

    @Override // defpackage.s450
    public final void b(String str) {
    }
}
