package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class nyd extends myd {
    public static final SparseIntArray C;
    public di3 A;
    public long B;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        C = sparseIntArray;
        sparseIntArray.put(R.id.header, 6);
        sparseIntArray.put(R.id.space1, 7);
        sparseIntArray.put(R.id.textTreesPlanted, 8);
        sparseIntArray.put(R.id.space2, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public nyd(View view) {
        Object[] objArrL = ek20.l(view, 10, null, C);
        LottieAnimationView lottieAnimationView = (LottieAnimationView) objArrL[1];
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[4];
        Object obj = objArrL[6];
        yxd yxdVarA = obj != null ? yxd.a((View) obj) : null;
        ImageView imageView = (ImageView) objArrL[2];
        TextView textView = (TextView) objArrL[5];
        super(null, view, lottieAnimationView, denaliButtonPrimaryMedium, yxdVarA, imageView, textView, (TextView) objArrL[3]);
        this.B = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.v.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:100:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:19:0x0045  */
    /* JADX WARN: Code duplicated, block: B:78:0x0113  */
    /* JADX WARN: Code duplicated, block: B:81:0x011e  */
    /* JADX WARN: Code duplicated, block: B:84:0x0129  */
    /* JADX WARN: Code duplicated, block: B:87:0x0134  */
    /* JADX WARN: Code duplicated, block: B:90:0x013f  */
    /* JADX WARN: Code duplicated, block: B:93:0x014a  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        int i;
        int i2;
        di3 di3Var;
        int iQ;
        int iQ2;
        String str;
        int iQ3;
        int iQ4;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        sb60 sb60Var = this.y;
        long j3 = 104;
        if ((127 & j) != 0) {
            if ((j & 96) == 0) {
                j2 = 112;
                di3Var = null;
            } else {
                zqi zqiVar = sb60Var != null ? (zqi) sb60Var.h : null;
                if (zqiVar != null) {
                    di3Var = this.A;
                    if (di3Var == null) {
                        j2 = 112;
                        di3Var = new di3((byte) 21);
                        this.A = di3Var;
                    } else {
                        j2 = 112;
                    }
                    di3Var.c = zqiVar;
                } else {
                    j2 = 112;
                    di3Var = null;
                }
            }
            if ((j & 97) != 0) {
                g1s g1sVar = sb60Var != null ? (g1s) sb60Var.d : null;
                bb20.N0(this, 0, g1sVar);
                iQ = ek20.q(g1sVar != null ? (Integer) g1sVar.b.getValue() : null);
            } else {
                iQ = 0;
            }
            if ((j & 98) != 0) {
                g1s g1sVar2 = sb60Var != null ? (g1s) sb60Var.g : null;
                bb20.N0(this, 1, g1sVar2);
                iQ2 = ek20.q(g1sVar2 != null ? (Integer) g1sVar2.b.getValue() : null);
            } else {
                iQ2 = 0;
            }
            if ((j & 100) != 0) {
                g1s g1sVar3 = sb60Var != null ? (g1s) sb60Var.e : null;
                bb20.N0(this, 2, g1sVar3);
                iQ3 = ek20.q(g1sVar3 != null ? (Integer) g1sVar3.b.getValue() : null);
            } else {
                iQ3 = 0;
            }
            if ((j & 104) != 0) {
                g1s g1sVar4 = sb60Var != null ? (g1s) sb60Var.f : null;
                bb20.N0(this, 3, g1sVar4);
                iQ4 = ek20.q(g1sVar4 != null ? (Integer) g1sVar4.b.getValue() : null);
            } else {
                iQ4 = 0;
            }
            if ((j & j2) != 0) {
                g1s g1sVar5 = sb60Var != null ? (g1s) sb60Var.c : null;
                bb20.N0(this, 4, g1sVar5);
                if (g1sVar5 != null) {
                    int i3 = iQ4;
                    str = (String) g1sVar5.b.getValue();
                    i = iQ3;
                    i2 = i3;
                }
                if ((j & j3) != 0) {
                    this.s.setVisibility(i2);
                }
                if ((j & 97) != 0) {
                    this.t.setText(iQ);
                }
                if ((j & 96) != 0) {
                    this.t.setOnClickListener(di3Var);
                }
                if ((j & 100) != 0) {
                    this.v.setVisibility(i);
                }
                if ((j & 98) != 0) {
                    this.w.setVisibility(iQ2);
                }
                if ((j & j2) != 0) {
                    x9j.a0(this.x, str);
                }
            }
            i = iQ3;
            i2 = iQ4;
        } else {
            j3 = 104;
            j2 = 112;
            i = 0;
            i2 = 0;
            di3Var = null;
            iQ = 0;
            iQ2 = 0;
        }
        str = null;
        if ((j & j3) != 0) {
            this.s.setVisibility(i2);
        }
        if ((j & 97) != 0) {
            this.t.setText(iQ);
        }
        if ((j & 96) != 0) {
            this.t.setOnClickListener(di3Var);
        }
        if ((j & 100) != 0) {
            this.v.setVisibility(i);
        }
        if ((j & 98) != 0) {
            this.w.setVisibility(iQ2);
        }
        if ((j & j2) != 0) {
            x9j.a0(this.x, str);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.B != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.B = 64L;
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
                this.B |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 4;
            }
            return true;
        }
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.B |= 8;
            }
            return true;
        }
        if (i != 4) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.B |= 16;
        }
        return true;
    }
}
