package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class kzd extends ek20 implements o4o, d5o {
    public static final SparseIntArray I;
    public jj00 A;
    public kgt B;
    public x3s C;
    public final q4o D;
    public final q4o E;
    public final yo4 F;
    public final n030 G;
    public long H;
    public final RecyclerView s;
    public final RecyclerView t;
    public final TextView u;
    public final TextInputEditText v;
    public final ComposeView w;
    public final TextView x;
    public final ProgressBar y;
    public final FrameLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.reviewContentScrollView, 5);
        sparseIntArray.put(R.id.reviewRatingBar, 6);
        sparseIntArray.put(R.id.activityScrollView, 7);
        sparseIntArray.put(R.id.conditionsScrollView, 8);
        sparseIntArray.put(R.id.saveButtonContainer, 9);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kzd(View view) {
        super(null, view, 3);
        Object[] objArrL = ek20.l(view, 10, null, I);
        RecyclerView recyclerView = (RecyclerView) objArrL[7];
        RecyclerView recyclerView2 = (RecyclerView) objArrL[8];
        TextView textView = (TextView) objArrL[2];
        TextInputEditText textInputEditText = (TextInputEditText) objArrL[1];
        ComposeView composeView = (ComposeView) objArrL[6];
        TextView textView2 = (TextView) objArrL[3];
        ProgressBar progressBar = (ProgressBar) objArrL[4];
        FrameLayout frameLayout = (FrameLayout) objArrL[9];
        this.s = recyclerView;
        this.t = recyclerView2;
        this.u = textView;
        this.v = textInputEditText;
        this.w = composeView;
        this.x = textView2;
        this.y = progressBar;
        this.z = frameLayout;
        this.G = new n030(this);
        this.H = -1L;
        ((ConstraintLayout) objArrL[0]).setTag(null);
        textView.setTag(null);
        textInputEditText.setTag(null);
        textView2.setTag(null);
        progressBar.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.D = new q4o(this, 2, (byte) 0);
        this.E = new q4o(this, 3, (byte) 0);
        this.F = new yo4(this, 1);
        j();
    }

    @Override // defpackage.o4o
    public final void a(int i) {
        jj00 jj00Var;
        if (i == 2) {
            jj00 jj00Var2 = this.A;
            if (jj00Var2 != null) {
                jj00Var2.x.g(jj00Var2.n.a(Long.valueOf(jj00Var2.g)));
                return;
            }
            return;
        }
        if (i == 3 && (jj00Var = this.A) != null) {
            fet fetVar = jj00Var.v;
            aot aotVar = jj00Var.c;
            kpt kptVarB6 = aotVar.B6();
            kpt kptVar = kpt.NOT_SET;
            if (kptVarB6 == kptVar) {
                jj00Var.t.k(ej00.a);
                return;
            }
            if (aotVar.B6() == kptVar || fetVar == null) {
                return;
            }
            jht jhtVar = jj00Var.k;
            Float f = (Float) aotVar.e.d();
            int iFloatValue = f != null ? (int) f.floatValue() : 0;
            ggz ggzVarB6 = jj00Var.e.B6();
            ArrayList arrayListB6 = jj00Var.f.B6();
            String str = (String) jj00Var.d.g.d();
            if (str == null) {
                str = "";
            }
            y9a y9aVar = y9a.b;
            jhtVar.getClass();
            jht.a(fetVar, iFloatValue, ggzVarB6, arrayListB6, str, y9aVar, y9aVar, 0, y9aVar);
            jj00Var.h.c(fetVar.getRating(), fetVar.getComment(), Long.valueOf(fetVar.getTrailId()), qr0.TrailDetails, Integer.valueOf(fetVar.getDifficulty()));
            ne5 ne5VarG = new zd5(new fin(jj00Var.i.c0(fetVar), new ozz(new cj00(jj00Var, (byte) 0), (byte) 4)), new zd5(ddw.f(fetVar), new ozz(new zd00(fetVar, jj00Var, (byte) 3), (byte) 5), (byte) 2), (byte) 0).k(jj00Var.l).g(jj00Var.m);
            qbz qbzVar = new qbz(new cj00(jj00Var, (byte) 3), (byte) 8);
            h5e h5eVar = cn1.f;
            g5e g5eVar = cn1.e;
            cj9 cj9VarI0 = cn1.i0(new re5(new re5(ne5VarG, qbzVar, h5eVar, g5eVar, g5eVar, g5eVar), h5eVar, h5eVar, g5eVar, new fm2(jj00Var, (byte) 14), g5eVar), new cj00(jj00Var, (byte) 4), new h0x(jj00Var, (byte) 20));
            al5 al5Var = jj00Var.w;
            al5Var.getClass();
            al5Var.a(cj9VarI0);
        }
    }

    @Override // defpackage.d5o
    public final void b(boolean z) {
        kgt kgtVar = this.B;
        if (kgtVar == null || !z) {
            return;
        }
        kgtVar.c.b(kgtVar.d);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0029  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        int iQ;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        kgt kgtVar = this.B;
        x3s x3sVar = this.C;
        jj00 jj00Var = this.A;
        long j2 = 529 & j;
        boolean zR = false;
        if (j2 == 0) {
            str = null;
        } else {
            mgl mglVar = kgtVar != null ? kgtVar.g : null;
            t(0, mglVar);
            if (mglVar != null) {
                str = (String) mglVar.d();
            } else {
                str = null;
            }
        }
        long j3 = 578 & j;
        if (j3 != 0) {
            no6 no6Var = x3sVar != null ? x3sVar.n : null;
            t(1, no6Var);
            iQ = ek20.q(no6Var != null ? (Integer) no6Var.d() : null);
        } else {
            iQ = 0;
        }
        long j4 = 772 & j;
        if (j4 != 0) {
            mgl mglVar2 = jj00Var != null ? jj00Var.q : null;
            t(2, mglVar2);
            zR = ek20.r(mglVar2 != null ? (Boolean) mglVar2.d() : null);
        }
        if ((j & 512) != 0) {
            this.u.setOnClickListener(this.D);
            TextInputEditText textInputEditText = this.v;
            yo4 yo4Var = this.F;
            textInputEditText.getClass();
            yo4Var.getClass();
            textInputEditText.setOnFocusChangeListener(yo4Var);
            x9j.b0(this.v, this.G);
            this.x.setOnClickListener(this.E);
        }
        if (j3 != 0) {
            this.u.setVisibility(iQ);
        }
        if (j2 != 0) {
            x9j.a0(this.v, str);
        }
        if (j4 != 0) {
            z7j.V(this.y, zR);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.H != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.H = 512L;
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
                this.H |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.H |= 2;
            }
            return true;
        }
        if (i != 2) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.H |= 4;
        }
        return true;
    }

    public final void u(x3s x3sVar) {
        this.C = x3sVar;
        synchronized (this) {
            this.H |= 64;
        }
        m(31);
        p();
    }

    public final void v(kgt kgtVar) {
        this.B = kgtVar;
        synchronized (this) {
            this.H |= 16;
        }
        m(38);
        p();
    }

    public final void w(jj00 jj00Var) {
        this.A = jj00Var;
        synchronized (this) {
            this.H |= 256;
        }
        m(53);
        p();
    }
}
