package defpackage;

import android.view.View;
import androidx.compose.ui.platform.ComposeView;
import com.alltrails.alltrails.R;
import com.facebook.shimmer.ShimmerFrameLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ndp extends ek20 {
    public final /* synthetic */ byte s;
    public long t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ndp(View view, byte b) {
        super(null, view, 0);
        this.s = b;
        switch (b) {
            case 1:
                ComposeView composeView = (ComposeView) ek20.l(view, 1, null, null)[0];
                super(null, view, 0);
                this.t = -1L;
                composeView.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
            case 2:
                Object[] objArrL = ek20.l(view, 1, null, null);
                super(null, view, 0);
                this.t = -1L;
                ((ShimmerFrameLayout) objArrL[0]).setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
            default:
                ComposeView composeView2 = (ComposeView) ek20.l(view, 1, null, null)[0];
                this.t = -1L;
                composeView2.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        switch (this.s) {
            case 0:
                synchronized (this) {
                    this.t = 0L;
                    break;
                }
                return;
            case 1:
                synchronized (this) {
                    this.t = 0L;
                    break;
                }
                return;
            default:
                synchronized (this) {
                    this.t = 0L;
                    break;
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
            case 1:
                synchronized (this) {
                    try {
                        return this.t != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.t != 0;
                    } catch (Throwable th3) {
                        throw th3;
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
            case 1:
                synchronized (this) {
                    this.t = 1L;
                    break;
                }
                p();
                return;
            default:
                synchronized (this) {
                    this.t = 1L;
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
