package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class xgu extends ek20 {
    public final /* synthetic */ byte s;
    public final View t;
    public final View u;
    public long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xgu(View view, byte b) {
        super(null, view, 0);
        this.s = b;
        switch (b) {
            case 1:
                Object[] objArrL = ek20.l(view, 2, null, null);
                TextView textView = (TextView) objArrL[1];
                super(null, view, 0);
                this.t = textView;
                this.v = -1L;
                FrameLayout frameLayout = (FrameLayout) objArrL[0];
                this.u = frameLayout;
                frameLayout.setTag(null);
                textView.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
            case 2:
                Object[] objArrL2 = ek20.l(view, 2, null, null);
                super(null, view, 0);
                this.v = -1L;
                ConstraintLayout constraintLayout = (ConstraintLayout) objArrL2[0];
                this.t = constraintLayout;
                constraintLayout.setTag(null);
                ImageView imageView = (ImageView) objArrL2[1];
                this.u = imageView;
                imageView.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
            default:
                Object[] objArrL3 = ek20.l(view, 2, null, null);
                TextView textView2 = (TextView) objArrL3[1];
                this.t = textView2;
                this.v = -1L;
                FrameLayout frameLayout2 = (FrameLayout) objArrL3[0];
                this.u = frameLayout2;
                frameLayout2.setTag(null);
                textView2.setTag(null);
                view.setTag(R.id.dataBinding, this);
                j();
                break;
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        switch (this.s) {
            case 0:
                synchronized (this) {
                    j = this.v;
                    this.v = 0L;
                    break;
                }
                if ((j & 3) != 0) {
                    x9j.a0((TextView) this.t, null);
                    return;
                }
                return;
            case 1:
                synchronized (this) {
                    j2 = this.v;
                    this.v = 0L;
                    break;
                }
                if ((j2 & 3) != 0) {
                    x9j.a0((TextView) this.t, null);
                    return;
                }
                return;
            default:
                synchronized (this) {
                    j3 = this.v;
                    this.v = 0L;
                    break;
                }
                if ((5 & j3) != 0) {
                    ((ConstraintLayout) this.t).setOnClickListener(null);
                }
                if ((j3 & 6) != 0) {
                    keh.v((ImageView) this.u, null);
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
                        return this.v != 0;
                    } catch (Throwable th) {
                        throw th;
                    }
                }
            case 1:
                synchronized (this) {
                    try {
                        return this.v != 0;
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
            default:
                synchronized (this) {
                    try {
                        return this.v != 0;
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
                    this.v = 2L;
                    break;
                }
                p();
                return;
            case 1:
                synchronized (this) {
                    this.v = 2L;
                    break;
                }
                p();
                return;
            default:
                synchronized (this) {
                    this.v = 4L;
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
