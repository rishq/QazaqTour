package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class c9n extends ek20 {
    public static final /* synthetic */ int v = 0;
    public tx9 s;
    public final TextView t;
    public long u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c9n(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 2, null, null);
        this.u = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        TextView textView = (TextView) objArrL[1];
        this.t = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.u;
            this.u = 0L;
        }
        tx9 tx9Var = this.s;
        long j2 = j & 3;
        String str = (j2 == 0 || tx9Var == null) ? null : tx9Var.c;
        if (j2 != 0) {
            x9j.a0(this.t, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.u != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.u = 2L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
