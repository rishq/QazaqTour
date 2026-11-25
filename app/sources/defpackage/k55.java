package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class k55 extends ek20 {
    public static final /* synthetic */ int v = 0;
    public final TextView s;
    public String t;
    public long u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k55(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 2, null, null);
        TextView textView = (TextView) objArrL[1];
        this.s = textView;
        this.u = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.s.setTag(null);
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
        String str = this.t;
        if ((j & 3) != 0) {
            x9j.a0(this.s, str);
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
