package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class lcn extends ek20 {
    public final /* synthetic */ byte s;
    public long t;
    public final View u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lcn(View view, byte b) {
        super(null, view, 0);
        this.s = b;
        switch (b) {
            case 1:
                FrameLayout frameLayout = (FrameLayout) ek20.l(view, 1, null, null)[0];
                super(null, view, 0);
                this.u = frameLayout;
                this.t = -1L;
                frameLayout.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
            default:
                Object[] objArrL = ek20.l(view, 1, null, null);
                this.t = -1L;
                View view2 = (View) objArrL[0];
                this.u = view2;
                view2.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        switch (this.s) {
            case 0:
                synchronized (this) {
                    this.t = 0L;
                    break;
                }
                return;
            default:
                synchronized (this) {
                    j = this.t;
                    this.t = 0L;
                    break;
                }
                if ((j & 3) != 0) {
                    ((FrameLayout) this.u).setVisibility(0);
                    return;
                }
                return;
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        switch (this.s) {
            case 0:
                synchronized (this) {
                    try {
                        return this.t != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.t != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        switch (this.s) {
            case 0:
                synchronized (this) {
                    this.t = 1L;
                    break;
                }
                p();
                return;
            default:
                synchronized (this) {
                    this.t = 2L;
                    break;
                }
                p();
                return;
        }
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        switch (this.s) {
        }
        return false;
    }
}
