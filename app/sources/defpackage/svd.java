package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.a;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class svd extends rvd implements p4o {
    public static final c9j F;
    public static final SparseIntArray G;
    public final q4o C;
    public final q4o D;
    public long E;

    static {
        c9j c9jVar = new c9j(11);
        F = c9jVar;
        c9jVar.w(2, new int[]{7}, new int[]{R.layout.null_state_centered}, new String[]{"null_state_centered"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.connectIcon, 8);
        sparseIntArray.put(R.id.content, 9);
        sparseIntArray.put(R.id.primaryButtonContainer, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public svd(View view) {
        Object[] objArrL = ek20.l(view, 11, F, G);
        ImageButton imageButton = (ImageButton) objArrL[1];
        gen genVar = (gen) objArrL[7];
        super(null, view, imageButton, genVar, (TextView) objArrL[5], (ConstraintLayout) objArrL[2], (TextView) objArrL[6], (FrameLayout) objArrL[10], (ConstraintLayout) objArrL[3], (TextView) objArrL[4]);
        this.E = -1L;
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
        this.z.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.C = new q4o(this, 1, (byte) 1);
        this.D = new q4o(this, 2, (byte) 1);
        j();
    }

    @Override // defpackage.p4o
    public final void a(int i) {
        fw5 fw5Var;
        if (i != 1) {
            if (i == 2 && (fw5Var = this.A) != null) {
                a aVar = fw5Var.a;
                aVar.getClass();
                d0e d0eVar = aVar.c;
                d0eVar.getClass();
                cl20 cl20Var = d0eVar.d;
                ((kw5) d0eVar.c).getClass();
                aVar.e.getClass();
                cl20Var.b(lw5.c);
                return;
            }
            return;
        }
        fw5 fw5Var2 = this.A;
        if (fw5Var2 != null) {
            a aVar2 = fw5Var2.a;
            aVar2.getClass();
            d0e d0eVar2 = aVar2.c;
            d0eVar2.getClass();
            cl20 cl20Var2 = d0eVar2.d;
            ((kw5) d0eVar2.c).getClass();
            y.a("ContactsPermissionPromptViewModel", "Close button clicked");
            aVar2.e.getClass();
            cl20Var2.b(lw5.b);
        }
    }

    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0084  */
    /* JADX WARN: Code duplicated, block: B:43:0x0087  */
    /* JADX WARN: Code duplicated, block: B:46:0x008e  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:49:0x009f  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a7 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:58:0x00bf  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        String str;
        int i;
        pen penVar;
        int iQ;
        String str2;
        String str3;
        int iQ2;
        g1s g1sVar;
        g1s g1sVar2;
        Integer num;
        synchronized (this) {
            j = this.E;
            this.E = 0L;
        }
        fw5 fw5Var = this.A;
        if ((239 & j) != 0) {
            if ((j & 193) != 0) {
                g1s g1sVar3 = fw5Var != null ? fw5Var.e : null;
                bb20.N0(this, 0, g1sVar3);
                iQ = ek20.q(g1sVar3 != null ? (Integer) g1sVar3.b.getValue() : null);
            } else {
                iQ = 0;
            }
            if ((j & 194) == 0) {
                str3 = null;
            } else {
                g1s g1sVar4 = fw5Var != null ? fw5Var.c : null;
                bb20.N0(this, 1, g1sVar4);
                if (g1sVar4 != null) {
                    str3 = (String) g1sVar4.b.getValue();
                } else {
                    str3 = null;
                }
            }
            if ((j & 196) != 0) {
                g1s g1sVar5 = fw5Var != null ? fw5Var.g : null;
                j2 = 224;
                bb20.N0(this, 2, g1sVar5);
                penVar = g1sVar5 != null ? (pen) g1sVar5.b.getValue() : null;
                if ((j & 200) != 0) {
                    if (fw5Var != null) {
                        g1sVar2 = fw5Var.f;
                    } else {
                        g1sVar2 = null;
                    }
                    bb20.N0(this, 3, g1sVar2);
                    if (g1sVar2 != null) {
                        num = (Integer) g1sVar2.b.getValue();
                    } else {
                        num = null;
                    }
                    iQ2 = ek20.q(num);
                } else {
                    iQ2 = 0;
                }
                if ((j & j2) == 0) {
                    str2 = str3;
                    i = iQ2;
                    str = null;
                } else {
                    if (fw5Var != null) {
                        g1sVar = fw5Var.d;
                    } else {
                        g1sVar = null;
                    }
                    bb20.N0(this, 5, g1sVar);
                    if (g1sVar != null) {
                        str = (String) g1sVar.b.getValue();
                        str2 = str3;
                        i = iQ2;
                    } else {
                        str2 = str3;
                        i = iQ2;
                        str = null;
                    }
                }
            } else {
                j2 = 224;
            }
            if ((j & 200) != 0) {
                if (fw5Var != null) {
                    g1sVar2 = fw5Var.f;
                } else {
                    g1sVar2 = null;
                }
                bb20.N0(this, 3, g1sVar2);
                if (g1sVar2 != null) {
                    num = (Integer) g1sVar2.b.getValue();
                } else {
                    num = null;
                }
                iQ2 = ek20.q(num);
            } else {
                iQ2 = 0;
            }
            if ((j & j2) == 0) {
                str2 = str3;
                i = iQ2;
                str = null;
            } else {
                if (fw5Var != null) {
                    g1sVar = fw5Var.d;
                } else {
                    g1sVar = null;
                }
                bb20.N0(this, 5, g1sVar);
                if (g1sVar != null) {
                    str = (String) g1sVar.b.getValue();
                    str2 = str3;
                    i = iQ2;
                } else {
                    str2 = str3;
                    i = iQ2;
                    str = null;
                }
            }
        } else {
            j2 = 224;
            str = null;
            i = 0;
            penVar = null;
            iQ = 0;
            str2 = null;
        }
        if ((j & 128) != 0) {
            this.s.setOnClickListener(this.C);
            this.w.setOnClickListener(this.D);
        }
        if ((j & 196) != 0) {
            this.t.v(penVar);
        }
        if ((j & j2) != 0) {
            x9j.a0(this.u, str);
        }
        if ((j & 200) != 0) {
            this.v.setVisibility(i);
        }
        if ((j & 193) != 0) {
            this.y.setVisibility(iQ);
        }
        if ((j & 194) != 0) {
            x9j.a0(this.z, str2);
        }
        this.t.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.E != 0) {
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
            this.E = 128L;
        }
        this.t.j();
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
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 4;
            }
            return true;
        }
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 8;
            }
            return true;
        }
        if (i == 4) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.E |= 16;
            }
            return true;
        }
        if (i != 5) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.E |= 32;
        }
        return true;
    }

    @Override // defpackage.ek20
    public final void s(l8i l8iVar) {
        super.s(l8iVar);
        this.t.s(l8iVar);
    }
}
