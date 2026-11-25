package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class uvd extends tvd implements p4o {
    public static final c9j I;
    public static final SparseIntArray J;
    public final q4o F;
    public final q4o G;
    public long H;

    static {
        c9j c9jVar = new c9j(21);
        I = c9jVar;
        c9jVar.w(2, new int[]{8}, new int[]{R.layout.null_state_centered}, new String[]{"null_state_centered"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.shimmerIcon, 9);
        sparseIntArray.put(R.id.shimmerLine1, 10);
        sparseIntArray.put(R.id.shimmerLine2, 11);
        sparseIntArray.put(R.id.shimmerLine3, 12);
        sparseIntArray.put(R.id.shimmerLine4, 13);
        sparseIntArray.put(R.id.shimmerFollowButton, 14);
        sparseIntArray.put(R.id.shimmerRecycler, 15);
        sparseIntArray.put(R.id.connectIcon, 16);
        sparseIntArray.put(R.id.content, 17);
        sparseIntArray.put(R.id.suggestionsRecycler, 18);
        sparseIntArray.put(R.id.spacerForPrimaryButton, 19);
        sparseIntArray.put(R.id.primaryButtonContainer, 20);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public uvd(View view) {
        Object[] objArrL = ek20.l(view, 21, I, J);
        ImageButton imageButton = (ImageButton) objArrL[1];
        gen genVar = (gen) objArrL[8];
        TextView textView = (TextView) objArrL[6];
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[2];
        TextView textView2 = (TextView) objArrL[7];
        FrameLayout frameLayout = (FrameLayout) objArrL[20];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) objArrL[3];
        super(null, view, imageButton, genVar, textView, constraintLayout, textView2, frameLayout, constraintLayout2, (View) objArrL[19], (ConstraintLayout) objArrL[4], (RecyclerView) objArrL[18], (TextView) objArrL[5]);
        this.H = -1L;
        this.s.setTag(null);
        gen genVar2 = this.t;
        if (genVar2 != null) {
            genVar2.i = this;
        }
        this.u.setTag(null);
        this.v.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        this.w.setTag(null);
        this.y.setTag(null);
        this.A.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new q4o(this, 1, (byte) 1);
        this.G = new q4o(this, 2, (byte) 1);
        j();
    }

    @Override // defpackage.p4o
    public final void a(int i) {
        dl dlVar;
        lw5 lw5Var = lw5.d;
        if (i != 1) {
            if (i == 2 && (dlVar = this.D) != null) {
                fy5 fy5Var = (fy5) dlVar.c;
                d0e d0eVar = fy5Var.c;
                cl20 cl20Var = d0eVar.d;
                ((vx5) d0eVar.c).getClass();
                fy5Var.f.getClass();
                cl20Var.b(lw5Var);
                return;
            }
            return;
        }
        dl dlVar2 = this.D;
        if (dlVar2 != null) {
            fy5 fy5Var2 = (fy5) dlVar2.c;
            d0e d0eVar2 = fy5Var2.c;
            cl20 cl20Var2 = d0eVar2.d;
            ((vx5) d0eVar2.c).getClass();
            fy5Var2.f.getClass();
            cl20Var2.b(lw5Var);
        }
    }

    /* JADX WARN: Code duplicated, block: B:43:0x0090 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:44:0x0092  */
    /* JADX WARN: Code duplicated, block: B:45:0x0097  */
    /* JADX WARN: Code duplicated, block: B:48:0x009e  */
    /* JADX WARN: Code duplicated, block: B:49:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:52:0x00ae A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:55:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:64:0x00da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:65:0x00dc  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:70:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:73:0x00f8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:74:0x00fa  */
    /* JADX WARN: Code duplicated, block: B:75:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:78:0x0106  */
    /* JADX WARN: Code duplicated, block: B:79:0x0115  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        int i;
        int i2;
        nen nenVar;
        int iQ;
        pen penVar;
        String str;
        String str2;
        int iQ2;
        String str3;
        int iQ3;
        nen nenVar2;
        g1s g1sVar;
        g1s g1sVar2;
        g1s g1sVar3;
        Integer num;
        g1s g1sVar4;
        synchronized (this) {
            j = this.H;
            this.H = 0L;
        }
        dl dlVar = this.D;
        if ((959 & j) != 0) {
            if ((j & 769) != 0) {
                g1s g1sVar5 = dlVar != null ? (g1s) dlVar.h : null;
                bb20.N0(this, 0, g1sVar5);
                iQ = ek20.q(g1sVar5 != null ? (Integer) g1sVar5.b.getValue() : null);
            } else {
                iQ = 0;
            }
            if ((j & 770) != 0) {
                g1s g1sVar6 = dlVar != null ? (g1s) dlVar.g : null;
                bb20.N0(this, 1, g1sVar6);
                iQ2 = ek20.q(g1sVar6 != null ? (Integer) g1sVar6.b.getValue() : null);
            } else {
                iQ2 = 0;
            }
            if ((j & 772) != 0) {
                g1s g1sVar7 = dlVar != null ? (g1s) dlVar.e : null;
                j2 = 896;
                bb20.N0(this, 2, g1sVar7);
                str3 = g1sVar7 != null ? (String) g1sVar7.b.getValue() : null;
                if ((j & 776) == 0) {
                    penVar = null;
                } else {
                    if (dlVar != null) {
                        g1sVar4 = (g1s) dlVar.j;
                    } else {
                        g1sVar4 = null;
                    }
                    bb20.N0(this, 3, g1sVar4);
                    if (g1sVar4 != null) {
                        penVar = (pen) g1sVar4.b.getValue();
                    } else {
                        penVar = null;
                    }
                }
                if ((j & 784) != 0) {
                    if (dlVar != null) {
                        g1sVar3 = (g1s) dlVar.i;
                    } else {
                        g1sVar3 = null;
                    }
                    j3 = 800;
                    bb20.N0(this, 4, g1sVar3);
                    if (g1sVar3 != null) {
                        num = (Integer) g1sVar3.b.getValue();
                    } else {
                        num = null;
                    }
                    iQ3 = ek20.q(num);
                } else {
                    j3 = 800;
                    iQ3 = 0;
                }
                if ((j & j3) == 0) {
                    nenVar2 = null;
                } else {
                    if (dlVar != null) {
                        g1sVar2 = (g1s) dlVar.k;
                    } else {
                        g1sVar2 = null;
                    }
                    bb20.N0(this, 5, g1sVar2);
                    if (g1sVar2 != null) {
                        nenVar2 = (nen) g1sVar2.b.getValue();
                    } else {
                        nenVar2 = null;
                    }
                }
                if ((j & j2) == 0) {
                    i = iQ2;
                    str2 = str3;
                    nenVar = nenVar2;
                    i2 = iQ3;
                    str = null;
                } else {
                    if (dlVar != null) {
                        g1sVar = (g1s) dlVar.f;
                    } else {
                        g1sVar = null;
                    }
                    bb20.N0(this, 7, g1sVar);
                    if (g1sVar != null) {
                        str2 = str3;
                        nenVar = nenVar2;
                        str = (String) g1sVar.b.getValue();
                        i = iQ2;
                        i2 = iQ3;
                    } else {
                        i = iQ2;
                        str2 = str3;
                        nenVar = nenVar2;
                        i2 = iQ3;
                        str = null;
                    }
                }
            } else {
                j2 = 896;
            }
            if ((j & 776) == 0) {
                penVar = null;
            } else {
                if (dlVar != null) {
                    g1sVar4 = (g1s) dlVar.j;
                } else {
                    g1sVar4 = null;
                }
                bb20.N0(this, 3, g1sVar4);
                if (g1sVar4 != null) {
                    penVar = (pen) g1sVar4.b.getValue();
                } else {
                    penVar = null;
                }
            }
            if ((j & 784) != 0) {
                if (dlVar != null) {
                    g1sVar3 = (g1s) dlVar.i;
                } else {
                    g1sVar3 = null;
                }
                j3 = 800;
                bb20.N0(this, 4, g1sVar3);
                if (g1sVar3 != null) {
                    num = (Integer) g1sVar3.b.getValue();
                } else {
                    num = null;
                }
                iQ3 = ek20.q(num);
            } else {
                j3 = 800;
                iQ3 = 0;
            }
            if ((j & j3) == 0) {
                nenVar2 = null;
            } else {
                if (dlVar != null) {
                    g1sVar2 = (g1s) dlVar.k;
                } else {
                    g1sVar2 = null;
                }
                bb20.N0(this, 5, g1sVar2);
                if (g1sVar2 != null) {
                    nenVar2 = (nen) g1sVar2.b.getValue();
                } else {
                    nenVar2 = null;
                }
            }
            if ((j & j2) == 0) {
                i = iQ2;
                str2 = str3;
                nenVar = nenVar2;
                i2 = iQ3;
                str = null;
            } else {
                if (dlVar != null) {
                    g1sVar = (g1s) dlVar.f;
                } else {
                    g1sVar = null;
                }
                bb20.N0(this, 7, g1sVar);
                if (g1sVar != null) {
                    str2 = str3;
                    nenVar = nenVar2;
                    str = (String) g1sVar.b.getValue();
                    i = iQ2;
                    i2 = iQ3;
                } else {
                    i = iQ2;
                    str2 = str3;
                    nenVar = nenVar2;
                    i2 = iQ3;
                    str = null;
                }
            }
        } else {
            j2 = 896;
            j3 = 800;
            i = 0;
            i2 = 0;
            nenVar = null;
            iQ = 0;
            penVar = null;
            str = null;
            str2 = null;
        }
        if ((j & 512) != 0) {
            this.s.setOnClickListener(this.F);
            this.w.setOnClickListener(this.G);
        }
        if ((j & j3) != 0) {
            this.t.u(nenVar);
        }
        if ((j & 776) != 0) {
            this.t.v(penVar);
        }
        if ((j & j2) != 0) {
            x9j.a0(this.u, str);
        }
        if ((j & 784) != 0) {
            this.v.setVisibility(i2);
        }
        if ((j & 769) != 0) {
            this.y.setVisibility(iQ);
        }
        if ((j & 770) != 0) {
            this.A.setVisibility(i);
        }
        if ((j & 772) != 0) {
            x9j.a0(this.C, str2);
        }
        this.t.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.H != 0) {
                    return true;
                }
                return this.t.h();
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
        this.t.j();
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
                    this.H |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 64;
                    break;
                }
                return true;
            case 7:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.H |= 128;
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
        this.t.s(l8iVar);
    }
}
