package defpackage;

import android.content.Context;
import android.util.SparseIntArray;
import android.view.View;
import com.qazaqtour.qazaqtour.R;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class vyd extends uyd {
    public static final SparseIntArray D;
    public long C;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        D = sparseIntArray;
        sparseIntArray.put(R.id.appBarLayout, 3);
        sparseIntArray.put(R.id.toolbar, 4);
        sparseIntArray.put(R.id.singlePostRecycler, 5);
        sparseIntArray.put(R.id.errorSnackbar, 6);
        sparseIntArray.put(R.id.postCommentDivider, 7);
        sparseIntArray.put(R.id.postCommentEditText, 8);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005e  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        Integer num;
        boolean zR;
        boolean zR2;
        boolean zR3;
        String string;
        Integer num2;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        ftg ftgVar = this.z;
        bis bisVar = this.A;
        if ((95 & j) != 0) {
            if ((j & 81) != 0) {
                g1s g1sVar = ftgVar != null ? (g1s) ftgVar.e : null;
                bb20.N0(this, 0, g1sVar);
                zR3 = ek20.r(g1sVar != null ? (Boolean) g1sVar.b.getValue() : null);
            } else {
                zR3 = false;
            }
            if ((j & 82) == 0) {
                num2 = null;
            } else {
                g1s g1sVar2 = ftgVar != null ? (g1s) ftgVar.f : null;
                bb20.N0(this, 1, g1sVar2);
                if (g1sVar2 != null) {
                    num2 = (Integer) g1sVar2.b.getValue();
                } else {
                    num2 = null;
                }
            }
            if ((j & 84) != 0) {
                g1s g1sVar3 = ftgVar != null ? (g1s) ftgVar.h : null;
                j2 = 88;
                bb20.N0(this, 2, g1sVar3);
                zR2 = ek20.r(g1sVar3 != null ? (Boolean) g1sVar3.b.getValue() : null);
            } else {
                j2 = 88;
                zR2 = false;
            }
            if ((j & j2) != 0) {
                g1s g1sVar4 = ftgVar != null ? (g1s) ftgVar.d : null;
                bb20.N0(this, 3, g1sVar4);
                Integer num3 = num2;
                zR = ek20.r(g1sVar4 != null ? (Boolean) g1sVar4.b.getValue() : null);
                num = num3;
            } else {
                num = num2;
                zR = false;
            }
        } else {
            j2 = 88;
            num = null;
            zR = false;
            zR2 = false;
            zR3 = false;
        }
        long j3 = 96 & j;
        if ((j & j2) != 0) {
            z7j.V(this.v, zR);
        }
        if ((j & 84) != 0) {
            TextInputLayout textInputLayout = this.v;
            textInputLayout.getClass();
            View viewFindViewById = textInputLayout.findViewById(R.id.text_input_end_icon);
            if (viewFindViewById != null) {
                viewFindViewById.setClickable(zR2);
            }
        }
        if ((j & 81) != 0) {
            this.v.setCounterEnabled(zR3);
            this.v.setErrorEnabled(zR3);
        }
        if ((j & 82) != 0) {
            TextInputLayout textInputLayout2 = this.v;
            textInputLayout2.getClass();
            if (num != null) {
                Context context = textInputLayout2.getContext();
                context.getClass();
                string = context.getString(num.intValue());
            } else {
                string = null;
            }
            textInputLayout2.setError(string);
        }
        if (j3 != 0) {
            this.x.setOnRefreshListener(bisVar);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.C != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.C = 64L;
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
}
