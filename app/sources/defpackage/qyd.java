package defpackage;

import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class qyd extends pyd implements o4o {
    public static final c9j C;
    public final q4o A;
    public long B;
    public final TextView z;

    static {
        c9j c9jVar = new c9j(6);
        C = c9jVar;
        c9jVar.w(1, new int[]{5}, new int[]{R.layout.null_state_centered}, new String[]{"null_state_centered"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public qyd(View view) {
        Object[] objArrL = ek20.l(view, 6, C, null);
        super(null, view, (gen) objArrL[5], (ConstraintLayout) objArrL[1], (SwipeRefreshLayout) objArrL[2], (TextView) objArrL[3], (ConstraintLayout) objArrL[0]);
        this.B = -1L;
        gen genVar = this.s;
        if (genVar != null) {
            genVar.i = this;
        }
        this.t.setTag(null);
        TextView textView = (TextView) objArrL[4];
        this.z = textView;
        textView.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.A = new q4o(this, 1, (byte) 0);
        j();
    }

    @Override // defpackage.o4o
    public final void a(int i) {
        dl dlVar = this.x;
        if (dlVar != null) {
            c1t c1tVar = (c1t) dlVar.c;
            c1tVar.getClass();
            d0e d0eVar = c1tVar.c;
            d0eVar.getClass();
            cl20 cl20Var = d0eVar.d;
            ((z0t) d0eVar.c).getClass();
            c1tVar.e.getClass();
            cl20Var.b(a1t.b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0097  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:59:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:60:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:63:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:66:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:69:0x00e8 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:70:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:72:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:76:0x0102  */
    /* JADX WARN: Code duplicated, block: B:78:0x0108  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        int iQ;
        int iQ2;
        int iQ3;
        bis bisVar;
        String str;
        pen penVar;
        boolean zR;
        boolean z;
        g1s g1sVar;
        Integer num;
        g1s g1sVar2;
        Boolean bool;
        synchronized (this) {
            j = this.B;
            this.B = 0L;
        }
        dl dlVar = this.x;
        if ((479 & j) != 0) {
            bisVar = ((j & 384) == 0 || dlVar == null) ? null : (bis) dlVar.k;
            if ((j & 385) != 0) {
                g1s g1sVar3 = dlVar != null ? (g1s) dlVar.f : null;
                bb20.N0(this, 0, g1sVar3);
                iQ3 = ek20.q(g1sVar3 != null ? (Integer) g1sVar3.b.getValue() : null);
            } else {
                iQ3 = 0;
            }
            if ((j & 386) != 0) {
                g1s g1sVar4 = dlVar != null ? (g1s) dlVar.e : null;
                j2 = 448;
                bb20.N0(this, 1, g1sVar4);
                iQ2 = ek20.q(g1sVar4 != null ? (Integer) g1sVar4.b.getValue() : null);
            } else {
                j2 = 448;
                iQ2 = 0;
            }
            if ((j & 388) == 0) {
                str = null;
            } else {
                g1s g1sVar5 = dlVar != null ? (g1s) dlVar.h : null;
                bb20.N0(this, 2, g1sVar5);
                if (g1sVar5 != null) {
                    str = (String) g1sVar5.b.getValue();
                } else {
                    str = null;
                }
            }
            if ((j & 392) != 0) {
                g1s g1sVar6 = dlVar != null ? (g1s) dlVar.j : null;
                j3 = 400;
                bb20.N0(this, 3, g1sVar6);
                penVar = g1sVar6 != null ? (pen) g1sVar6.b.getValue() : null;
                if ((j & j3) != 0) {
                    if (dlVar != null) {
                        g1sVar2 = (g1s) dlVar.i;
                    } else {
                        g1sVar2 = null;
                    }
                    bb20.N0(this, 4, g1sVar2);
                    if (g1sVar2 != null) {
                        bool = (Boolean) g1sVar2.b.getValue();
                    } else {
                        bool = null;
                    }
                    zR = ek20.r(bool);
                    z = !zR;
                } else {
                    zR = false;
                    z = false;
                }
                if ((j & j2) != 0) {
                    if (dlVar != null) {
                        g1sVar = (g1s) dlVar.g;
                    } else {
                        g1sVar = null;
                    }
                    bb20.N0(this, 6, g1sVar);
                    if (g1sVar != null) {
                        num = (Integer) g1sVar.b.getValue();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                } else {
                    iQ = 0;
                }
            } else {
                j3 = 400;
            }
            if ((j & j3) != 0) {
                if (dlVar != null) {
                    g1sVar2 = (g1s) dlVar.i;
                } else {
                    g1sVar2 = null;
                }
                bb20.N0(this, 4, g1sVar2);
                if (g1sVar2 != null) {
                    bool = (Boolean) g1sVar2.b.getValue();
                } else {
                    bool = null;
                }
                zR = ek20.r(bool);
                z = !zR;
            } else {
                zR = false;
                z = false;
            }
            if ((j & j2) != 0) {
                if (dlVar != null) {
                    g1sVar = (g1s) dlVar.g;
                } else {
                    g1sVar = null;
                }
                bb20.N0(this, 6, g1sVar);
                if (g1sVar != null) {
                    num = (Integer) g1sVar.b.getValue();
                } else {
                    num = null;
                }
                iQ = ek20.q(num);
            } else {
                iQ = 0;
            }
        } else {
            j2 = 448;
            j3 = 400;
            iQ = 0;
            iQ2 = 0;
            iQ3 = 0;
            bisVar = null;
            str = null;
            penVar = null;
            zR = false;
            z = false;
        }
        if ((j & 392) != 0) {
            this.s.v(penVar);
        }
        if ((j & 386) != 0) {
            this.t.setVisibility(iQ2);
        }
        if ((256 & j) != 0) {
            this.z.setOnClickListener(this.A);
        }
        if ((j & j2) != 0) {
            this.z.setVisibility(iQ);
        }
        if ((j & j3) != 0) {
            this.z.setEnabled(z);
            this.u.setRefreshing(zR);
        }
        if ((j & 385) != 0) {
            this.u.setVisibility(iQ3);
        }
        if ((j & 384) != 0) {
            this.u.setOnRefreshListener(bisVar);
        }
        if ((j & 388) != 0) {
            x9j.a0(this.v, str);
        }
        this.s.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.B != 0) {
                    return true;
                }
                return this.s.h();
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.B = 256L;
        }
        this.s.j();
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
                    this.B |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.B |= 64;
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
        this.s.s(l8iVar);
    }
}
