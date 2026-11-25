package defpackage;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sk20 extends rk20 {
    public final FrameLayout y;
    public long z;

    /* JADX WARN: Illegal instructions before constructor call */
    public sk20(View view) {
        Object[] objArrL = ek20.l(view, 5, null, null);
        super(null, view, (LottieAnimationView) objArrL[1], (LottieAnimationView) objArrL[3], (LottieAnimationView) objArrL[2], (ImageView) objArrL[4]);
        this.z = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        FrameLayout frameLayout = (FrameLayout) objArrL[0];
        this.y = frameLayout;
        frameLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        int iQ;
        int iQ2;
        int iQ3;
        synchronized (this) {
            j = this.z;
            j2 = 0;
            this.z = 0L;
        }
        lyj lyjVar = this.w;
        int iQ4 = 0;
        if ((63 & j) != 0) {
            if ((j & 49) != 0) {
                mtk mtkVar = lyjVar != null ? lyjVar.g : null;
                t(0, mtkVar);
                iQ3 = ek20.q(mtkVar != null ? (Integer) mtkVar.d() : null);
            } else {
                iQ3 = 0;
            }
            if ((j & 50) != 0) {
                mtk mtkVar2 = lyjVar != null ? lyjVar.e : null;
                t(1, mtkVar2);
                iQ = ek20.q(mtkVar2 != null ? (Integer) mtkVar2.d() : null);
            } else {
                iQ = 0;
            }
            if ((j & 52) != j2) {
                mtk mtkVar3 = lyjVar != null ? lyjVar.f : null;
                j3 = 56;
                t(2, mtkVar3);
                iQ2 = ek20.q(mtkVar3 != null ? (Integer) mtkVar3.d() : null);
            } else {
                j3 = 56;
                iQ2 = 0;
            }
            if ((j & j3) != j2) {
                mtk mtkVar4 = lyjVar != null ? lyjVar.d : null;
                t(3, mtkVar4);
                iQ4 = ek20.q(mtkVar4 != null ? (Integer) mtkVar4.d() : null);
            }
        } else {
            j2 = 0;
            j3 = 56;
            iQ = 0;
            iQ2 = 0;
            iQ3 = 0;
        }
        if ((j & j3) != j2) {
            this.s.setVisibility(iQ4);
        }
        if ((j & 52) != j2) {
            this.t.setVisibility(iQ2);
        }
        if ((j & 50) != j2) {
            this.u.setVisibility(iQ);
        }
        if ((j & 49) != j2) {
            this.v.setVisibility(iQ3);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.z = 32L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 4;
            }
            return true;
        }
        if (i != 3) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 8;
        }
        return true;
    }
}
