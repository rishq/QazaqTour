package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class gyd extends fyd implements p4o {
    public static final SparseIntArray F;
    public final q4o A;
    public final yo4 B;
    public zb C;
    public final owm D;
    public long E;
    public final DenaliButtonPrimaryMedium z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        F = sparseIntArray;
        sparseIntArray.put(R.id.drag_handle, 4);
        sparseIntArray.put(R.id.reviewEditTitle, 5);
        sparseIntArray.put(R.id.rating, 6);
        sparseIntArray.put(R.id.reviewCommentInput, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public gyd(View view) {
        Object[] objArrL = ek20.l(view, 8, null, F);
        TextInputEditText textInputEditText = (TextInputEditText) objArrL[1];
        ComposeView composeView = (ComposeView) objArrL[6];
        TextView textView = (TextView) objArrL[2];
        super(null, view, textInputEditText, composeView, textView);
        this.D = new owm(this, (byte) 23);
        this.E = -1L;
        this.s.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[3];
        this.z = denaliButtonPrimaryMedium;
        denaliButtonPrimaryMedium.setTag(null);
        this.u.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.A = new q4o(this, 2, (byte) 1);
        this.B = new yo4(this, (byte) 3);
        j();
    }

    @Override // defpackage.p4o
    public final void a(int i) {
        ihs ihsVar = this.v;
        if (ihsVar != null) {
            ihsVar.h.g(ihsVar.d.a(ihsVar.e));
        }
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        zb zbVar;
        int iQ;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        rht rhtVar = this.w;
        x3s x3sVar = this.x;
        ihs ihsVar = this.v;
        long j2 = 36 & j;
        String str = null;
        if (j2 == 0 || rhtVar == null) {
            zbVar = null;
        } else {
            zbVar = this.C;
            if (zbVar == null) {
                zbVar = new zb((byte) 7);
                this.C = zbVar;
            }
            zbVar.c = rhtVar;
        }
        long j3 = 42 & j;
        if (j3 != 0) {
            no6 no6Var = x3sVar != null ? x3sVar.n : null;
            t(1, no6Var);
            iQ = ek20.q(no6Var != null ? (Integer) no6Var.d() : null);
        } else {
            iQ = 0;
        }
        long j4 = 49 & j;
        if (j4 != 0) {
            mgl mglVar = ihsVar != null ? ihsVar.g : null;
            t(0, mglVar);
            if (mglVar != null) {
                str = (String) mglVar.d();
            }
        }
        if ((j & 32) != 0) {
            TextInputEditText textInputEditText = this.s;
            yo4 yo4Var = this.B;
            textInputEditText.getClass();
            yo4Var.getClass();
            textInputEditText.setOnFocusChangeListener(yo4Var);
            x9j.b0(this.s, this.D);
            this.u.setOnClickListener(this.A);
        }
        if (j4 != 0) {
            x9j.a0(this.s, str);
        }
        if (j2 != 0) {
            this.z.setOnClickListener(zbVar);
        }
        if (j3 != 0) {
            this.u.setVisibility(iQ);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.E != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.E = 32L;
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
                this.E |= 1;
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
            this.E |= 2;
        }
        return true;
    }

    @Override // defpackage.fyd
    public final void u(rht rhtVar) {
        this.w = rhtVar;
        synchronized (this) {
            this.E |= 4;
        }
        m(17);
        p();
    }

    @Override // defpackage.fyd
    public final void v(x3s x3sVar) {
        this.x = x3sVar;
        synchronized (this) {
            this.E |= 8;
        }
        m(31);
        p();
    }

    @Override // defpackage.fyd
    public final void w(ihs ihsVar) {
        this.v = ihsVar;
        synchronized (this) {
            this.E |= 16;
        }
        m(56);
        p();
    }
}
