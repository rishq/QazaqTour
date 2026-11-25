package defpackage;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class e7r extends ek20 {
    public static final /* synthetic */ int w = 0;
    public final TextView s;
    public final TextView t;
    public f7r u;
    public long v;

    public e7r(y68 y68Var, View view, TextView textView, TextView textView2) {
        super(y68Var, view, 0);
        this.s = textView;
        this.t = textView2;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        String str2;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        f7r f7rVar = this.u;
        long j2 = j & 3;
        if (j2 == 0 || f7rVar == null) {
            str = null;
            str2 = null;
        } else {
            str = f7rVar.a;
            str2 = f7rVar.b;
        }
        if (j2 != 0) {
            x9j.a0(this.s, str2);
            x9j.a0(this.t, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.v != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.v = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
