package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonAccentMedium;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ken extends jen {
    public static final SparseIntArray E;
    public final DenaliButtonFlatMedium A;
    public o55 B;
    public o55 C;
    public long D;
    public final ConstraintLayout z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.message, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public ken(View view) {
        Object[] objArrL = ek20.l(view, 6, null, E);
        super(null, view, (ImageView) objArrL[1], (ComposeView) objArrL[5], (DenaliButtonAccentMedium) objArrL[3], (TextView) objArrL[2]);
        this.D = -1L;
        this.s.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.z = constraintLayout;
        constraintLayout.setTag(null);
        DenaliButtonFlatMedium denaliButtonFlatMedium = (DenaliButtonFlatMedium) objArrL[4];
        this.A = denaliButtonFlatMedium;
        denaliButtonFlatMedium.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        String str2;
        String str3;
        float f;
        int iC;
        float f2;
        int i;
        int iC2;
        float f3;
        o55 o55Var;
        int i2;
        x73 x73Var;
        x73 x73Var2;
        synchronized (this) {
            j = this.D;
            this.D = 0L;
        }
        pen penVar = this.w;
        nen nenVar = this.x;
        long j2 = 5 & j;
        o55 o55Var2 = null;
        if (j2 == 0 || penVar == null) {
            str = null;
            str2 = null;
            str3 = null;
            f = 0.0f;
            iC = 0;
            f2 = 0.0f;
            i = 0;
            iC2 = 0;
        } else {
            i = penVar.a;
            str2 = penVar.b;
            iC2 = doy.c(!StringsKt.T(penVar.e));
            str3 = penVar.d;
            f = penVar.g;
            iC = doy.c(!StringsKt.T(str3));
            f2 = penVar.f;
            str = penVar.e;
        }
        long j3 = j & 6;
        if (j3 != 0) {
            if (nenVar != null) {
                x73Var = nenVar.a;
                x73Var2 = nenVar.b;
            } else {
                x73Var = null;
                x73Var2 = null;
            }
            f3 = 0.0f;
            if (x73Var != null) {
                o55Var = this.B;
                if (o55Var == null) {
                    o55Var = new o55((byte) 8);
                    this.B = o55Var;
                }
                o55Var.c = x73Var;
            } else {
                o55Var = null;
            }
            if (x73Var2 != null) {
                o55 o55Var3 = this.C;
                if (o55Var3 == null) {
                    o55Var3 = new o55((byte) 7);
                    this.C = o55Var3;
                }
                o55Var2 = o55Var3;
                o55Var2.c = x73Var2;
            }
        } else {
            f3 = 0.0f;
            o55Var = null;
        }
        if (j2 != 0) {
            this.s.setImageResource(i);
            ImageView imageView = this.s;
            imageView.getClass();
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.getClass();
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.topMargin = (int) f2;
            imageView.setLayoutParams(marginLayoutParams);
            ConstraintLayout constraintLayout = this.z;
            int i3 = (int) (0.5f + f);
            if (i3 != 0) {
                i2 = i3;
            } else if (f == f3) {
                i2 = 0;
            } else {
                i2 = f > f3 ? 1 : -1;
            }
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), i2);
            x9j.a0(this.A, str);
            this.A.setVisibility(iC2);
            x9j.a0(this.u, str3);
            this.u.setVisibility(iC);
            x9j.a0(this.v, str2);
        }
        if (j3 != 0) {
            this.A.setOnClickListener(o55Var2);
            this.u.setOnClickListener(o55Var);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.D != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.D = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
