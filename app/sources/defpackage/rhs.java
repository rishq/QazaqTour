package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rhs extends ek20 implements d5o, o4o {
    public static final SparseIntArray z;
    public final TextInputEditText s;
    public final TextView t;
    public kgt u;
    public final yo4 v;
    public final q4o w;
    public final hpk x;
    public long y;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        z = sparseIntArray;
        sparseIntArray.put(R.id.reviewTitle, 3);
        sparseIntArray.put(R.id.reviewTextInput, 4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rhs(View view) {
        super(null, view, 2);
        Object[] objArrL = ek20.l(view, 5, null, z);
        TextInputEditText textInputEditText = (TextInputEditText) objArrL[1];
        TextView textView = (TextView) objArrL[2];
        this.s = textInputEditText;
        this.t = textView;
        this.x = new hpk(this, (byte) 9);
        this.y = -1L;
        textInputEditText.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.v = new yo4(this, 1);
        this.w = new q4o(this, 2, (byte) 0);
        j();
    }

    @Override // defpackage.o4o
    public final void a(int i) {
        kgt kgtVar = this.u;
        if (kgtVar != null) {
            kgtVar.k.g(kgtVar.f.a(kgtVar.d));
        }
    }

    @Override // defpackage.d5o
    public final void b(boolean z2) {
        kgt kgtVar = this.u;
        if (kgtVar == null || !z2) {
            return;
        }
        kgtVar.c.b(kgtVar.d);
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002f  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        synchronized (this) {
            j = this.y;
            this.y = 0L;
        }
        kgt kgtVar = this.u;
        int iQ = 0;
        String str2 = null;
        if ((15 & j) != 0) {
            if ((j & 13) == 0) {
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
            if ((j & 14) != 0) {
                mtk mtkVar = kgtVar != null ? kgtVar.j : null;
                t(1, mtkVar);
                iQ = ek20.q(mtkVar != null ? (Integer) mtkVar.d() : null);
            }
            str2 = str;
        }
        if ((8 & j) != 0) {
            TextInputEditText textInputEditText = this.s;
            yo4 yo4Var = this.v;
            textInputEditText.getClass();
            yo4Var.getClass();
            textInputEditText.setOnFocusChangeListener(yo4Var);
            x9j.b0(this.s, this.x);
            this.t.setOnClickListener(this.w);
        }
        if ((j & 13) != 0) {
            x9j.a0(this.s, str2);
        }
        if ((j & 14) != 0) {
            this.t.setVisibility(iQ);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.y != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.y = 8L;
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
                this.y |= 1;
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
            this.y |= 2;
        }
        return true;
    }
}
