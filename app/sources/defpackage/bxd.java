package defpackage;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class bxd extends zwd {
    public static final c9j D;
    public static final SparseIntArray E;
    public axd A;
    public axd B;
    public long C;
    public axd z;

    static {
        c9j c9jVar = new c9j(8);
        D = c9jVar;
        c9jVar.w(0, new int[]{4}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.start_guideline, 5);
        sparseIntArray.put(R.id.end_guideline, 6);
        sparseIntArray.put(R.id.downloadButtonContainer, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public bxd(View view) {
        Object[] objArrL = ek20.l(view, 8, D, E);
        FrameLayout frameLayout = (FrameLayout) objArrL[7];
        TextView textView = (TextView) objArrL[1];
        TextView textView2 = (TextView) objArrL[2];
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[3];
        super(null, view, frameLayout, textView, textView2, denaliButtonPrimaryMedium, (a1z) objArrL[4]);
        this.C = -1L;
        this.t.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        a1z a1zVar = this.w;
        if (a1zVar != null) {
            a1zVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:48:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        char c;
        long j3;
        boolean zR;
        Drawable drawable;
        Drawable drawable2;
        axd axdVar;
        axd axdVar2;
        axd axdVar3;
        char c2;
        mtk mtkVar;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        sb60 sb60Var = this.x;
        Drawable drawable3 = null;
        if ((62 & j) != 0) {
            if ((j & 50) != 0) {
                mtk mtkVar2 = sb60Var != null ? (mtk) sb60Var.h : null;
                t(1, mtkVar2);
                zR = ek20.r(mtkVar2 != null ? (Boolean) mtkVar2.d() : null);
            } else {
                zR = false;
            }
            j2 = 0;
            if ((j & 48) == 0 || sb60Var == null) {
                j3 = 56;
                axdVar = null;
                axdVar2 = null;
                axdVar3 = null;
            } else {
                axdVar = this.z;
                if (axdVar == null) {
                    axdVar = new axd((byte) 2);
                    this.z = axdVar;
                }
                axdVar.c = sb60Var;
                j3 = 56;
                axdVar2 = this.A;
                if (axdVar2 == null) {
                    axdVar2 = new axd((byte) 0);
                    this.A = axdVar2;
                }
                axdVar2.c = sb60Var;
                axdVar3 = this.B;
                if (axdVar3 == null) {
                    axdVar3 = new axd((byte) 1);
                    this.B = axdVar3;
                }
                axdVar3.c = sb60Var;
            }
            if ((j & 52) != 0) {
                c = 1;
                mtk mtkVar3 = sb60Var != null ? (mtk) sb60Var.f : null;
                t(2, mtkVar3);
                if (mtkVar3 != null) {
                    drawable2 = (Drawable) mtkVar3.d();
                }
                if ((j & j3) != 0) {
                    if (sb60Var != null) {
                        mtkVar = (mtk) sb60Var.g;
                    } else {
                        mtkVar = null;
                    }
                    t(3, mtkVar);
                    if (mtkVar != null) {
                        drawable3 = (Drawable) mtkVar.d();
                    }
                }
                drawable = drawable3;
            } else {
                c = 1;
            }
            drawable2 = null;
            if ((j & j3) != 0) {
                if (sb60Var != null) {
                    mtkVar = (mtk) sb60Var.g;
                } else {
                    mtkVar = null;
                }
                t(3, mtkVar);
                if (mtkVar != null) {
                    drawable3 = (Drawable) mtkVar.d();
                }
            }
            drawable = drawable3;
        } else {
            j2 = 0;
            c = 1;
            j3 = 56;
            zR = false;
            drawable = null;
            drawable2 = null;
            axdVar = null;
            axdVar2 = null;
            axdVar3 = null;
        }
        if ((52 & j) != j2) {
            TextView textView = this.t;
            if (drawable2 != null) {
                drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            }
            Drawable[] compoundDrawablesRelative = textView.getCompoundDrawablesRelative();
            c2 = 3;
            textView.setCompoundDrawablesRelative(compoundDrawablesRelative[0], compoundDrawablesRelative[c], drawable2, compoundDrawablesRelative[3]);
        } else {
            c2 = 3;
        }
        if ((j & 48) != j2) {
            this.t.setOnClickListener(axdVar3);
            this.u.setOnClickListener(axdVar2);
            this.v.setOnClickListener(axdVar);
        }
        if ((j & j3) != j2) {
            TextView textView2 = this.u;
            if (drawable != null) {
                drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
            }
            Drawable[] compoundDrawablesRelative2 = textView2.getCompoundDrawablesRelative();
            textView2.setCompoundDrawablesRelative(compoundDrawablesRelative2[0], compoundDrawablesRelative2[c], drawable, compoundDrawablesRelative2[c2]);
        }
        if ((j & 50) != j2) {
            this.v.setEnabled(zR);
        }
        this.w.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.C != 0) {
                    return true;
                }
                return this.w.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.C = 32L;
        }
        this.w.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.C |= 4;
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
            this.C |= 8;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.w.s(l8iVar);
    }
}
