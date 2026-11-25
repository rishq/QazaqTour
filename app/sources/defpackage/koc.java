package defpackage;

import android.view.View;
import android.widget.TextView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class koc extends ek20 {
    public static final /* synthetic */ int x = 0;
    public final TextView s;
    public final TextView t;
    public CharSequence u;
    public CharSequence v;
    public long w;

    public koc(y68 y68Var, View view, TextView textView, TextView textView2) {
        super(y68Var, view, 0);
        this.s = textView;
        this.t = textView2;
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.w;
            this.w = 0L;
        }
        CharSequence charSequence = this.u;
        CharSequence charSequence2 = this.v;
        long j2 = 5 & j;
        if ((j & 6) != 0) {
            x9j.a0(this.s, charSequence2);
        }
        if (j2 != 0) {
            x9j.a0(this.t, charSequence);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.w != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.w = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    public final void u(CharSequence charSequence) {
        this.v = charSequence;
        synchronized (this) {
            this.w |= 2;
        }
        m(44);
        p();
    }

    public final void v(String str) {
        this.u = str;
        synchronized (this) {
            this.w |= 1;
        }
        m(49);
        p();
    }
}
