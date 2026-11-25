package defpackage;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class u8e extends t8e {
    public static final c9j y;
    public final owm w;
    public long x;

    static {
        c9j c9jVar = new c9j(3);
        y = c9jVar;
        c9jVar.w(0, new int[]{2}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public u8e(View view) {
        Object[] objArrL = ek20.l(view, 3, y, null);
        super(null, view, (ViewPager2) objArrL[1], (a1z) objArrL[2]);
        this.w = new owm((Object) this, (byte) 24);
        this.x = -1L;
        this.s.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        a1z a1zVar = this.t;
        if (a1zVar != null) {
            a1zVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        int iQ;
        synchronized (this) {
            j = this.x;
            this.x = 0L;
        }
        z8e z8eVar = this.u;
        long j2 = 14 & j;
        if (j2 != 0) {
            mgl mglVar = z8eVar != null ? z8eVar.e : null;
            t(1, mglVar);
            iQ = ek20.q(mglVar != null ? (Integer) mglVar.d() : null);
        } else {
            iQ = 0;
        }
        if (j2 != 0) {
            ViewPager2 viewPager2 = this.s;
            viewPager2.getClass();
            if (iQ != viewPager2.getCurrentItem()) {
                viewPager2.d(iQ, false);
            }
        }
        if ((j & 8) != 0) {
            ViewPager2 viewPager3 = this.s;
            owm owmVar = this.w;
            viewPager3.getClass();
            owmVar.getClass();
            viewPager3.b(new kl5(owmVar, (byte) 3));
        }
        this.t.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.x != 0) {
                    return true;
                }
                return this.t.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.x = 8L;
        }
        this.t.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.x |= 1;
            }
            return true;
        }
        if (i != 1) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.x |= 2;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.t.s(l8iVar);
    }
}
