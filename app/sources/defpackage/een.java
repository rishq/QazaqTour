package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import com.alltrails.alltrails.R;
import com.alltrails.denali.view.DenaliButtonFlatMedium;
import com.alltrails.denali.view.DenaliButtonPrimaryMedium;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class een extends ek20 {
    public o55 A;
    public o55 B;
    public long C;
    public final ImageView s;
    public final TextView t;
    public final DenaliButtonPrimaryMedium u;
    public final TextView v;
    public pen w;
    public nen x;
    public final ConstraintLayout y;
    public final DenaliButtonFlatMedium z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public een(View view) {
        super(null, view, 0);
        Object[] objArrL = ek20.l(view, 6, null, null);
        ImageView imageView = (ImageView) objArrL[1];
        TextView textView = (TextView) objArrL[3];
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[4];
        TextView textView2 = (TextView) objArrL[2];
        this.s = imageView;
        this.t = textView;
        this.u = denaliButtonPrimaryMedium;
        this.v = textView2;
        this.C = -1L;
        this.s.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        this.y = constraintLayout;
        constraintLayout.setTag(null);
        DenaliButtonFlatMedium denaliButtonFlatMedium = (DenaliButtonFlatMedium) objArrL[5];
        this.z = denaliButtonFlatMedium;
        denaliButtonFlatMedium.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    public static een u(View view) {
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        return (een) ek20.c(null, view, R.layout.null_state);
    }

    @Override // defpackage.ek20
    public final void d() {
        long j;
        String str;
        String str2;
        String str3;
        String str4;
        float f;
        int i;
        int i2;
        int iC;
        o55 o55Var;
        int i3;
        x73 x73Var;
        x73 x73Var2;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        pen penVar = this.w;
        nen nenVar = this.x;
        long j2 = 5 & j;
        o55 o55Var2 = null;
        if (j2 == 0 || penVar == null) {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            f = 0.0f;
            i = 0;
            i2 = 0;
            iC = 0;
        } else {
            i2 = penVar.a;
            str3 = penVar.c;
            str4 = penVar.b;
            iC = doy.c(!StringsKt.T(penVar.e));
            str2 = penVar.d;
            f = penVar.g;
            int iC2 = doy.c(!StringsKt.T(str2));
            str = penVar.e;
            i = iC2;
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
            if (x73Var != null) {
                o55Var = this.A;
                if (o55Var == null) {
                    o55Var = new o55((byte) 6);
                    this.A = o55Var;
                }
                o55Var.c = x73Var;
            } else {
                o55Var = null;
            }
            if (x73Var2 != null) {
                o55 o55Var3 = this.B;
                if (o55Var3 == null) {
                    o55Var3 = new o55((byte) 5);
                    this.B = o55Var3;
                }
                o55Var2 = o55Var3;
                o55Var2.c = x73Var2;
            }
        } else {
            o55Var = null;
        }
        if (j2 != 0) {
            this.s.setImageResource(i2);
            ConstraintLayout constraintLayout = this.y;
            int i4 = (int) (0.5f + f);
            if (i4 != 0) {
                i3 = i4;
            } else if (f == 0.0f) {
                i3 = 0;
            } else {
                i3 = f > 0.0f ? 1 : -1;
            }
            constraintLayout.setPadding(constraintLayout.getPaddingLeft(), constraintLayout.getPaddingTop(), constraintLayout.getPaddingRight(), i3);
            x9j.a0(this.z, str);
            this.z.setVisibility(iC);
            x9j.a0(this.t, str3);
            x9j.a0(this.u, str2);
            this.u.setVisibility(i);
            x9j.a0(this.v, str4);
        }
        if (j3 != 0) {
            this.z.setOnClickListener(o55Var2);
            this.u.setOnClickListener(o55Var);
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
            this.C = 4L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }

    public final void v(nen nenVar) {
        this.x = nenVar;
        synchronized (this) {
            this.C |= 2;
        }
        m(16);
        p();
    }

    public final void w(pen penVar) {
        this.w = penVar;
        synchronized (this) {
            this.C |= 1;
        }
        m(21);
        p();
    }
}
