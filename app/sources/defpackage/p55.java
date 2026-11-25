package defpackage;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.airbnb.lottie.LottieAnimationView;
import com.alltrails.denali.view.DenaliButtonDefaultSmall;
import com.alltrails.denali.view.DenaliButtonPrimarySmall;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class p55 extends ek20 {
    public static final /* synthetic */ int L = 0;
    public String A;
    public String B;
    public String C;
    public zqi D;
    public zqi E;
    public Boolean F;
    public xu5 G;
    public di3 H;
    public o55 I;
    public di3 J;
    public long K;
    public final ConstraintLayout s;
    public final ImageView t;
    public final LottieAnimationView u;
    public final TextView v;
    public final DenaliButtonPrimarySmall w;
    public final DenaliButtonDefaultSmall x;
    public final TextView y;
    public final ImageView z;

    public p55(y68 y68Var, View view, ConstraintLayout constraintLayout, ImageView imageView, LottieAnimationView lottieAnimationView, TextView textView, DenaliButtonPrimarySmall denaliButtonPrimarySmall, DenaliButtonDefaultSmall denaliButtonDefaultSmall, TextView textView2, ImageView imageView2) {
        super(y68Var, view, 0);
        this.s = constraintLayout;
        this.t = imageView;
        this.u = lottieAnimationView;
        this.v = textView;
        this.w = denaliButtonPrimarySmall;
        this.x = denaliButtonDefaultSmall;
        this.y = textView2;
        this.z = imageView2;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x004e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:21:0x0050  */
    /* JADX WARN: Code duplicated, block: B:22:0x0063  */
    /* JADX WARN: Code duplicated, block: B:25:0x0071  */
    /* JADX WARN: Code duplicated, block: B:27:0x0075  */
    /* JADX WARN: Code duplicated, block: B:28:0x0080  */
    /* JADX WARN: Code duplicated, block: B:31:0x008f  */
    /* JADX WARN: Code duplicated, block: B:32:0x009a  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:44:0x00da  */
    /* JADX WARN: Code duplicated, block: B:46:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:50:0x0117  */
    /* JADX WARN: Code duplicated, block: B:52:0x011e  */
    /* JADX WARN: Code duplicated, block: B:55:0x012b  */
    /* JADX WARN: Code duplicated, block: B:57:0x0132  */
    /* JADX WARN: Code duplicated, block: B:64:? A[RETURN, SYNTHETIC] */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        boolean zR;
        di3 di3Var;
        int i;
        long j2;
        boolean z;
        int i2;
        int i3;
        boolean z2;
        int i4;
        o55 o55Var;
        String str;
        long j3;
        di3 di3Var2;
        long j4;
        long j5;
        boolean z3;
        int i5;
        x73 x73Var;
        int i6;
        synchronized (this) {
            j = this.K;
            this.K = 0L;
        }
        Boolean bool = this.F;
        String str2 = this.C;
        xu5 xu5Var = this.G;
        zqi zqiVar = this.E;
        String str3 = this.B;
        String str4 = this.A;
        zqi zqiVar2 = this.D;
        int i7 = ((385 & j) > 0L ? 1 : ((385 & j) == 0L ? 0 : -1));
        if (i7 != 0) {
            zR = ek20.r(bool);
            if (zqiVar2 != null) {
                di3Var = this.H;
                if (di3Var == null) {
                    di3Var = new di3((byte) 5);
                    this.H = di3Var;
                }
                di3Var.c = zqiVar2;
            }
            i = ((258 & j) > r4 ? 1 : ((258 & j) == r4 ? 0 : -1));
            j2 = j & 260;
            if (j2 != r4) {
                if (xu5Var != null) {
                    i6 = xu5Var.e;
                    z2 = xu5Var.c;
                    i2 = xu5Var.g;
                    String str5 = xu5Var.k;
                    i5 = xu5Var.h;
                    str = str5;
                    z3 = xu5Var.b;
                    x73Var = xu5Var.d;
                } else {
                    z3 = false;
                    i5 = 0;
                    x73Var = null;
                    i6 = 0;
                    z2 = false;
                    i2 = 0;
                    str = null;
                }
                z = z3;
                if (x73Var != null) {
                    o55Var = this.I;
                    if (o55Var == null) {
                        o55Var = new o55((byte) 0);
                        this.I = o55Var;
                    }
                    o55Var.c = x73Var;
                } else {
                    i5 = i5;
                    o55Var = null;
                }
                i4 = i6;
                i3 = i5;
            } else {
                j = j;
                z = false;
                i2 = 0;
                i3 = 0;
                z2 = false;
                i4 = 0;
                i = i;
                o55Var = null;
                str = null;
            }
            j3 = j & 264;
            if (j3 != r4 || zqiVar == null) {
                i7 = i7;
                di3Var2 = null;
            } else {
                di3Var2 = this.J;
                if (di3Var2 == null) {
                    di3Var2 = new di3((byte) 4);
                    this.J = di3Var2;
                }
                di3Var2.c = zqiVar;
            }
            j4 = j & 272;
            j5 = j & 288;
            if (j3 != r4) {
                this.s.setOnClickListener(di3Var2);
            }
            if (j5 != r4) {
                ImageView imageView = this.t;
                imageView.getClass();
                oy2.y(imageView, str4, lv3.b);
            }
            if (j2 != r4) {
                al6.Y(this.u, i4);
                z7j.V(this.u, z);
                x9j.a0(this.w, str);
                this.w.setVisibility(i2);
                f6j.Z(this.w, o55Var, z2);
                x9j.a0(this.x, str);
                this.x.setVisibility(i3);
                f6j.Z(this.x, o55Var, z2);
            }
            if (j4 != r4) {
                x9j.a0(this.v, str3);
            }
            if (i != 0) {
                x9j.a0(this.y, str2);
            }
            if ((j & 257) != r4) {
                this.z.setFocusable(zR);
            }
            if (i7 != 0) {
                f6j.Z(this.z, di3Var, zR);
            }
        }
        zR = false;
        di3Var = null;
        i = ((258 & j) > r4 ? 1 : ((258 & j) == r4 ? 0 : -1));
        j2 = j & 260;
        if (j2 != r4) {
            if (xu5Var != null) {
                i6 = xu5Var.e;
                z2 = xu5Var.c;
                i2 = xu5Var.g;
                String str6 = xu5Var.k;
                i5 = xu5Var.h;
                str = str6;
                z3 = xu5Var.b;
                x73Var = xu5Var.d;
            } else {
                z3 = false;
                i5 = 0;
                x73Var = null;
                i6 = 0;
                z2 = false;
                i2 = 0;
                str = null;
            }
            z = z3;
            if (x73Var != null) {
                o55Var = this.I;
                if (o55Var == null) {
                    o55Var = new o55((byte) 0);
                    this.I = o55Var;
                }
                o55Var.c = x73Var;
            } else {
                i5 = i5;
                o55Var = null;
            }
            i4 = i6;
            i3 = i5;
        } else {
            j = j;
            z = false;
            i2 = 0;
            i3 = 0;
            z2 = false;
            i4 = 0;
            i = i;
            o55Var = null;
            str = null;
        }
        j3 = j & 264;
        if (j3 != r4) {
            i7 = i7;
            di3Var2 = null;
        } else {
            i7 = i7;
            di3Var2 = null;
        }
        j4 = j & 272;
        j5 = j & 288;
        if (j3 != r4) {
            this.s.setOnClickListener(di3Var2);
        }
        if (j5 != r4) {
            ImageView imageView2 = this.t;
            imageView2.getClass();
            oy2.y(imageView2, str4, lv3.b);
        }
        if (j2 != r4) {
            al6.Y(this.u, i4);
            z7j.V(this.u, z);
            x9j.a0(this.w, str);
            this.w.setVisibility(i2);
            f6j.Z(this.w, o55Var, z2);
            x9j.a0(this.x, str);
            this.x.setVisibility(i3);
            f6j.Z(this.x, o55Var, z2);
        }
        if (j4 != r4) {
            x9j.a0(this.v, str3);
        }
        if (i != 0) {
            x9j.a0(this.y, str2);
        }
        if ((j & 257) != r4) {
            this.z.setFocusable(zR);
        }
        if (i7 != 0) {
            f6j.Z(this.z, di3Var, zR);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.K != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.K = 256L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        return false;
    }
}
