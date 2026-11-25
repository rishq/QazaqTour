package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kji extends ek20 {
    public static final /* synthetic */ int w = 0;
    public final ConstraintLayout s;
    public yan t;
    public final View u;
    public long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kji(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 2, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.s = constraintLayout;
        this.v = -1L;
        View view2 = (View) objArrL[1];
        this.u = view2;
        view2.setTag(null);
        this.s.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        synchronized (this) {
            j = this.v;
            this.v = 0L;
        }
        yan yanVar = this.t;
        long j2 = j & 3;
        float f = (j2 == 0 || yanVar == null) ? 0.0f : yanVar.c;
        if (j2 != 0) {
            iym.Q(this.u, f);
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
