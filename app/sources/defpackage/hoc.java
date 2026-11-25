package defpackage;

import android.view.View;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hoc extends ek20 {
    public static final /* synthetic */ int u = 0;
    public final View s;
    public long t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hoc(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 1, null, null);
        this.t = -1L;
        View view2 = (View) objArrL[0];
        this.s = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        synchronized (this) {
            this.t = 0L;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.t != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.t = 1L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
