package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.qazaqtour.privacylineitem.PrivacyLineItem;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qt6 extends pt6 {
    public static final c9j L;
    public static final SparseIntArray M;
    public di3 F;
    public di3 G;
    public di3 H;
    public final mpd I;
    public final owm J;
    public long K;

    static {
        c9j c9jVar = new c9j(13);
        L = c9jVar;
        c9jVar.w(1, new int[]{10}, new int[]{R.layout.toolbar}, new String[]{"toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.createListFragmentSpacer, 11);
        sparseIntArray.put(R.id.saveButtonDivider, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qt6(View view) {
        Object[] objArrL = ek20.l(view, 13, L, M);
        super(null, view, (LinearLayout) objArrL[7], (TextInputEditText) objArrL[5], (TextInputLayout) objArrL[4], (View) objArrL[11], (TextInputEditText) objArrL[3], (TextInputLayout) objArrL[2], (PrivacyLineItem) objArrL[6], (DenaliButtonFlatMedium) objArrL[8], (DenaliButtonPrimaryMedium) objArrL[9], (View) objArrL[12], (a1z) objArrL[10]);
        this.I = new mpd(this, (byte) 10);
        this.J = new owm((Object) this, (byte) 14);
        this.K = -1L;
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        this.z.setTag(null);
        ((ScrollView) objArrL[0]).setTag(null);
        ((ConstraintLayout) objArrL[1]).setTag(null);
        this.A.setTag(null);
        a1z a1zVar = this.C;
        if (a1zVar != null) {
            a1zVar.i = this;
        }
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0048 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x004a  */
    /* JADX WARN: Code duplicated, block: B:23:0x004d  */
    /* JADX WARN: Code duplicated, block: B:26:0x0055  */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:30:0x0064 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x006f  */
    /* JADX WARN: Code duplicated, block: B:35:0x0079  */
    /* JADX WARN: Code duplicated, block: B:37:0x007d  */
    /* JADX WARN: Code duplicated, block: B:39:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008d  */
    /* JADX WARN: Code duplicated, block: B:43:0x0091  */
    /* JADX WARN: Code duplicated, block: B:45:0x009d  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:52:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00c2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:56:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:57:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:60:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:63:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:67:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:73:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:77:0x0106 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x0108  */
    /* JADX WARN: Code duplicated, block: B:79:0x010b  */
    /* JADX WARN: Code duplicated, block: B:82:0x0113  */
    /* JADX WARN: Code duplicated, block: B:83:0x011a  */
    /* JADX WARN: Code duplicated, block: B:85:0x0121  */
    /* JADX WARN: Code duplicated, block: B:88:0x0129 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x012b  */
    /* JADX WARN: Code duplicated, block: B:90:0x012e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0136  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        boolean z;
        boolean zR;
        int iQ;
        String str;
        String str2;
        di3 di3Var;
        di3 di3Var2;
        di3 di3Var3;
        String str3;
        mtk mtkVar;
        mtk mtkVar2;
        Integer num;
        mtk mtkVar3;
        mtk mtkVar4;
        Boolean bool;
        zqi zqiVar;
        zqi zqiVar2;
        zqi zqiVar3;
        mgl mglVar;
        synchronized (this) {
            j = this.K;
            this.K = 0L;
        }
        ws6 ws6Var = this.D;
        boolean zR2 = false;
        if ((510 & j) != 0) {
            if ((j & 386) != 0) {
                mgl mglVar2 = ws6Var != null ? ws6Var.i : null;
                j2 = 0;
                t(1, mglVar2);
                if (mglVar2 != null) {
                    str = (String) mglVar2.d();
                }
                if ((j & 388) == j2) {
                    str2 = null;
                } else {
                    if (ws6Var != null) {
                        mglVar = ws6Var.h;
                    } else {
                        mglVar = null;
                    }
                    t(2, mglVar);
                    if (mglVar != null) {
                        str2 = (String) mglVar.d();
                    } else {
                        str2 = null;
                    }
                }
                if ((j & 384) != j2) {
                    if (ws6Var != null) {
                        zqiVar = ws6Var.g;
                        j4 = 448;
                        zqiVar2 = ws6Var.e;
                        zqiVar3 = ws6Var.f;
                    } else {
                        j4 = 448;
                        zqiVar = null;
                        zqiVar2 = null;
                        zqiVar3 = null;
                    }
                    j5 = 416;
                    if (zqiVar != null) {
                        di3Var3 = this.G;
                        if (di3Var3 == null) {
                            di3Var3 = new di3((byte) 10);
                            this.G = di3Var3;
                        }
                        di3Var3.c = zqiVar;
                    } else {
                        di3Var3 = null;
                    }
                    if (zqiVar2 != null) {
                        di3Var = this.F;
                        if (di3Var == null) {
                            di3Var = new di3((byte) 12);
                            this.F = di3Var;
                        }
                        di3Var.c = zqiVar2;
                    } else {
                        di3Var = null;
                    }
                    if (zqiVar3 != null) {
                        di3Var2 = this.H;
                        if (di3Var2 == null) {
                            di3Var2 = new di3((byte) 11);
                            this.H = di3Var2;
                        }
                        di3Var2.c = zqiVar3;
                    } else {
                        di3Var2 = null;
                    }
                } else {
                    j4 = 448;
                    j5 = 416;
                    di3Var = null;
                    di3Var2 = null;
                    di3Var3 = null;
                }
                if ((j & 392) != j2) {
                    if (ws6Var != null) {
                        mtkVar4 = ws6Var.j;
                    } else {
                        mtkVar4 = null;
                    }
                    t(3, mtkVar4);
                    if (mtkVar4 != null) {
                        bool = (Boolean) mtkVar4.d();
                    } else {
                        bool = null;
                    }
                    zR = ek20.r(bool);
                } else {
                    zR = false;
                }
                if ((j & 400) != j2) {
                    if (ws6Var != null) {
                        mtkVar3 = ws6Var.k;
                    } else {
                        mtkVar3 = null;
                    }
                    j3 = 400;
                    t(4, mtkVar3);
                    if (mtkVar3 != null) {
                        str3 = (String) mtkVar3.d();
                    }
                    if ((j & j5) != j2) {
                        if (ws6Var != null) {
                            mtkVar2 = ws6Var.m;
                        } else {
                            mtkVar2 = null;
                        }
                        t(5, mtkVar2);
                        if (mtkVar2 != null) {
                            num = (Integer) mtkVar2.d();
                        } else {
                            num = null;
                        }
                        iQ = ek20.q(num);
                    } else {
                        iQ = 0;
                    }
                    if ((j & j4) != j2) {
                        if (ws6Var != null) {
                            mtkVar = ws6Var.l;
                        } else {
                            mtkVar = null;
                        }
                        t(6, mtkVar);
                        zR2 = ek20.r(mtkVar != null ? (Boolean) mtkVar.d() : null);
                    }
                    z = zR2;
                } else {
                    j3 = 400;
                }
                str3 = null;
                if ((j & j5) != j2) {
                    if (ws6Var != null) {
                        mtkVar2 = ws6Var.m;
                    } else {
                        mtkVar2 = null;
                    }
                    t(5, mtkVar2);
                    if (mtkVar2 != null) {
                        num = (Integer) mtkVar2.d();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                } else {
                    iQ = 0;
                }
                if ((j & j4) != j2) {
                    if (ws6Var != null) {
                        mtkVar = ws6Var.l;
                    } else {
                        mtkVar = null;
                    }
                    t(6, mtkVar);
                    zR2 = ek20.r(mtkVar != null ? (Boolean) mtkVar.d() : null);
                }
                z = zR2;
            } else {
                j2 = 0;
            }
            str = null;
            if ((j & 388) == j2) {
                str2 = null;
            } else {
                if (ws6Var != null) {
                    mglVar = ws6Var.h;
                } else {
                    mglVar = null;
                }
                t(2, mglVar);
                if (mglVar != null) {
                    str2 = (String) mglVar.d();
                } else {
                    str2 = null;
                }
            }
            if ((j & 384) != j2) {
                if (ws6Var != null) {
                    zqiVar = ws6Var.g;
                    j4 = 448;
                    zqiVar2 = ws6Var.e;
                    zqiVar3 = ws6Var.f;
                } else {
                    j4 = 448;
                    zqiVar = null;
                    zqiVar2 = null;
                    zqiVar3 = null;
                }
                j5 = 416;
                if (zqiVar != null) {
                    di3Var3 = this.G;
                    if (di3Var3 == null) {
                        di3Var3 = new di3((byte) 10);
                        this.G = di3Var3;
                    }
                    di3Var3.c = zqiVar;
                } else {
                    di3Var3 = null;
                }
                if (zqiVar2 != null) {
                    di3Var = this.F;
                    if (di3Var == null) {
                        di3Var = new di3((byte) 12);
                        this.F = di3Var;
                    }
                    di3Var.c = zqiVar2;
                } else {
                    di3Var = null;
                }
                if (zqiVar3 != null) {
                    di3Var2 = this.H;
                    if (di3Var2 == null) {
                        di3Var2 = new di3((byte) 11);
                        this.H = di3Var2;
                    }
                    di3Var2.c = zqiVar3;
                } else {
                    di3Var2 = null;
                }
            } else {
                j4 = 448;
                j5 = 416;
                di3Var = null;
                di3Var2 = null;
                di3Var3 = null;
            }
            if ((j & 392) != j2) {
                if (ws6Var != null) {
                    mtkVar4 = ws6Var.j;
                } else {
                    mtkVar4 = null;
                }
                t(3, mtkVar4);
                if (mtkVar4 != null) {
                    bool = (Boolean) mtkVar4.d();
                } else {
                    bool = null;
                }
                zR = ek20.r(bool);
            } else {
                zR = false;
            }
            if ((j & 400) != j2) {
                if (ws6Var != null) {
                    mtkVar3 = ws6Var.k;
                } else {
                    mtkVar3 = null;
                }
                j3 = 400;
                t(4, mtkVar3);
                if (mtkVar3 != null) {
                    str3 = (String) mtkVar3.d();
                }
                if ((j & j5) != j2) {
                    if (ws6Var != null) {
                        mtkVar2 = ws6Var.m;
                    } else {
                        mtkVar2 = null;
                    }
                    t(5, mtkVar2);
                    if (mtkVar2 != null) {
                        num = (Integer) mtkVar2.d();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                } else {
                    iQ = 0;
                }
                if ((j & j4) != j2) {
                    if (ws6Var != null) {
                        mtkVar = ws6Var.l;
                    } else {
                        mtkVar = null;
                    }
                    t(6, mtkVar);
                    zR2 = ek20.r(mtkVar != null ? (Boolean) mtkVar.d() : null);
                }
                z = zR2;
            } else {
                j3 = 400;
            }
            str3 = null;
            if ((j & j5) != j2) {
                if (ws6Var != null) {
                    mtkVar2 = ws6Var.m;
                } else {
                    mtkVar2 = null;
                }
                t(5, mtkVar2);
                if (mtkVar2 != null) {
                    num = (Integer) mtkVar2.d();
                } else {
                    num = null;
                }
                iQ = ek20.q(num);
            } else {
                iQ = 0;
            }
            if ((j & j4) != j2) {
                if (ws6Var != null) {
                    mtkVar = ws6Var.l;
                } else {
                    mtkVar = null;
                }
                t(6, mtkVar);
                zR2 = ek20.r(mtkVar != null ? (Boolean) mtkVar.d() : null);
            }
            z = zR2;
        } else {
            j2 = 0;
            j3 = 400;
            j4 = 448;
            j5 = 416;
            z = false;
            zR = false;
            iQ = 0;
            str = null;
            str2 = null;
            di3Var = null;
            di3Var2 = null;
            di3Var3 = null;
            str3 = null;
        }
        if ((j & j4) != j2) {
            z7j.V(this.s, z);
        }
        if ((j & 386) != j2) {
            x9j.a0(this.t, str);
        }
        if ((j & 256) != j2) {
            x9j.b0(this.t, this.I);
            x9j.b0(this.w, this.J);
        }
        if ((j & 392) != j2) {
            this.u.setEnabled(zR);
            this.x.setEnabled(zR);
        }
        if ((j & 388) != j2) {
            x9j.a0(this.w, str2);
        }
        if ((j & 384) != j2) {
            this.y.setOnClickListener(di3Var);
            this.z.setOnClickListener(di3Var3);
            this.A.setOnClickListener(di3Var2);
        }
        if ((j & j3) != j2) {
            PrivacyLineItem privacyLineItem = this.y;
            privacyLineItem.getClass();
            privacyLineItem.setValue(str3);
        }
        if ((j & j5) != j2) {
            this.z.setText(iQ);
        }
        this.C.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.K != 0) {
                    return true;
                }
                return this.C.h();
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
        this.C.j();
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        switch (i) {
            case 0:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.C.s(l8iVar);
    }
}
