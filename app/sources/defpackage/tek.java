package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import ch.qos.logback.core.util.FileSize;
import com.qazaqtour.qazaqtour.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class tek extends sek {
    public static final c9j D;
    public static final SparseIntArray E;
    public di3 B;
    public long C;

    static {
        c9j c9jVar = new c9j(8);
        D = c9jVar;
        c9jVar.w(0, new int[]{6}, new int[]{R.layout.waypoint_list_item_shimmer}, new String[]{"waypoint_list_item_shimmer"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        E = sparseIntArray;
        sparseIntArray.put(R.id.descriptionBarrier, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public tek(View view) {
        Object[] objArrL = ek20.l(view, 8, D, E);
        super(null, view, (bt20) objArrL[6], (ImageView) objArrL[4], (TextView) objArrL[3], (ConstraintLayout) objArrL[0], (TextView) objArrL[5], (TextView) objArrL[1], (TextView) objArrL[2]);
        this.C = -1L;
        bt20 bt20Var = this.s;
        if (bt20Var != null) {
            bt20Var.i = this;
        }
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        this.x.setTag(null);
        this.y.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x014a  */
    /* JADX WARN: Code duplicated, block: B:103:0x0153 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:104:0x0155  */
    /* JADX WARN: Code duplicated, block: B:105:0x0158  */
    /* JADX WARN: Code duplicated, block: B:108:0x0160  */
    /* JADX WARN: Code duplicated, block: B:109:0x0169  */
    /* JADX WARN: Code duplicated, block: B:112:0x0170 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:113:0x0172  */
    /* JADX WARN: Code duplicated, block: B:114:0x0175  */
    /* JADX WARN: Code duplicated, block: B:117:0x017d  */
    /* JADX WARN: Code duplicated, block: B:118:0x0186  */
    /* JADX WARN: Code duplicated, block: B:120:0x0192  */
    /* JADX WARN: Code duplicated, block: B:45:0x009e  */
    /* JADX WARN: Code duplicated, block: B:82:0x010f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:83:0x0111  */
    /* JADX WARN: Code duplicated, block: B:84:0x0114  */
    /* JADX WARN: Code duplicated, block: B:87:0x011b  */
    /* JADX WARN: Code duplicated, block: B:88:0x0124  */
    /* JADX WARN: Code duplicated, block: B:91:0x012b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x012d  */
    /* JADX WARN: Code duplicated, block: B:94:0x0132  */
    /* JADX WARN: Code duplicated, block: B:97:0x013b  */
    /* JADX WARN: Code duplicated, block: B:98:0x0144  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        long j4;
        int iQ;
        int i;
        boolean z;
        int iQ2;
        di3 di3Var;
        int iQ3;
        String str;
        String str2;
        String str3;
        int iQ4;
        String str4;
        boolean zR;
        String str5;
        int iQ5;
        g1s g1sVar;
        Integer num;
        g1s g1sVar2;
        g1s g1sVar3;
        Integer num2;
        g1s g1sVar4;
        g1s g1sVar5;
        zqi zqiVar;
        synchronized (this) {
            j = this.C;
            this.C = 0L;
        }
        us20 us20Var = this.z;
        long j5 = 6272;
        if ((8189 & j) != 0) {
            if ((j & 6145) != 0) {
                g1s g1sVar6 = us20Var != null ? us20Var.f : null;
                bb20.N0(this, 0, g1sVar6);
                iQ2 = ek20.q(g1sVar6 != null ? (Integer) g1sVar6.b.getValue() : null);
            } else {
                iQ2 = 0;
            }
            if ((j & 6148) != 0) {
                if (us20Var != null) {
                    g1sVar5 = us20Var.k;
                    zqiVar = us20Var.b;
                } else {
                    g1sVar5 = null;
                    zqiVar = null;
                }
                j2 = 7168;
                bb20.N0(this, 2, g1sVar5);
                Boolean bool = g1sVar5 != null ? (Boolean) g1sVar5.b.getValue() : null;
                if (zqiVar != null) {
                    di3Var = this.B;
                    if (di3Var == null) {
                        di3Var = new di3((byte) 22);
                        this.B = di3Var;
                    }
                    di3Var.c = zqiVar;
                } else {
                    di3Var = null;
                }
                zR = ek20.r(bool);
            } else {
                j2 = 7168;
                zR = false;
                di3Var = null;
            }
            if ((j & 6152) == 0) {
                str5 = null;
            } else {
                g1s g1sVar7 = us20Var != null ? us20Var.d : null;
                bb20.N0(this, 3, g1sVar7);
                if (g1sVar7 != null) {
                    str5 = (String) g1sVar7.b.getValue();
                } else {
                    str5 = null;
                }
            }
            if ((j & 6160) != 0) {
                g1s g1sVar8 = us20Var != null ? us20Var.j : null;
                j3 = 6656;
                bb20.N0(this, 4, g1sVar8);
                iQ3 = ek20.q(g1sVar8 != null ? (Integer) g1sVar8.b.getValue() : null);
            } else {
                j3 = 6656;
                iQ3 = 0;
            }
            if ((j & 6176) != 0) {
                g1s g1sVar9 = us20Var != null ? us20Var.i : null;
                bb20.N0(this, 5, g1sVar9);
                iQ5 = ek20.q(g1sVar9 != null ? (Integer) g1sVar9.b.getValue() : null);
            } else {
                iQ5 = 0;
            }
            if ((j & 6208) != 0) {
                g1s g1sVar10 = us20Var != null ? us20Var.e : null;
                j4 = 6400;
                bb20.N0(this, 6, g1sVar10);
                str2 = g1sVar10 != null ? (String) g1sVar10.b.getValue() : null;
                if ((j & 6272) == 0) {
                    str3 = null;
                } else {
                    if (us20Var != null) {
                        g1sVar4 = us20Var.g;
                    } else {
                        g1sVar4 = null;
                    }
                    bb20.N0(this, 7, g1sVar4);
                    if (g1sVar4 != null) {
                        str3 = (String) g1sVar4.b.getValue();
                    } else {
                        str3 = null;
                    }
                }
                if ((j & j4) != 0) {
                    if (us20Var != null) {
                        g1sVar3 = us20Var.h;
                    } else {
                        g1sVar3 = null;
                    }
                    bb20.N0(this, 8, g1sVar3);
                    if (g1sVar3 != null) {
                        num2 = (Integer) g1sVar3.b.getValue();
                    } else {
                        num2 = null;
                    }
                    iQ4 = ek20.q(num2);
                } else {
                    iQ4 = 0;
                }
                if ((j & j3) == 0) {
                    str4 = null;
                } else {
                    if (us20Var != null) {
                        g1sVar2 = us20Var.c;
                    } else {
                        g1sVar2 = null;
                    }
                    bb20.N0(this, 9, g1sVar2);
                    if (g1sVar2 != null) {
                        str4 = (String) g1sVar2.b.getValue();
                    } else {
                        str4 = null;
                    }
                }
                if ((j & j2) != 0) {
                    if (us20Var != null) {
                        g1sVar = us20Var.l;
                    } else {
                        g1sVar = null;
                    }
                    bb20.N0(this, 10, g1sVar);
                    if (g1sVar != null) {
                        num = (Integer) g1sVar.b.getValue();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                    String str6 = str5;
                    z = zR;
                    i = iQ5;
                    str = str6;
                } else {
                    String str7 = str5;
                    z = zR;
                    i = iQ5;
                    str = str7;
                    iQ = 0;
                }
            } else {
                j4 = 6400;
            }
            if ((j & 6272) == 0) {
                str3 = null;
            } else {
                if (us20Var != null) {
                    g1sVar4 = us20Var.g;
                } else {
                    g1sVar4 = null;
                }
                bb20.N0(this, 7, g1sVar4);
                if (g1sVar4 != null) {
                    str3 = (String) g1sVar4.b.getValue();
                } else {
                    str3 = null;
                }
            }
            if ((j & j4) != 0) {
                if (us20Var != null) {
                    g1sVar3 = us20Var.h;
                } else {
                    g1sVar3 = null;
                }
                bb20.N0(this, 8, g1sVar3);
                if (g1sVar3 != null) {
                    num2 = (Integer) g1sVar3.b.getValue();
                } else {
                    num2 = null;
                }
                iQ4 = ek20.q(num2);
            } else {
                iQ4 = 0;
            }
            if ((j & j3) == 0) {
                str4 = null;
            } else {
                if (us20Var != null) {
                    g1sVar2 = us20Var.c;
                } else {
                    g1sVar2 = null;
                }
                bb20.N0(this, 9, g1sVar2);
                if (g1sVar2 != null) {
                    str4 = (String) g1sVar2.b.getValue();
                } else {
                    str4 = null;
                }
            }
            if ((j & j2) != 0) {
                if (us20Var != null) {
                    g1sVar = us20Var.l;
                } else {
                    g1sVar = null;
                }
                bb20.N0(this, 10, g1sVar);
                if (g1sVar != null) {
                    num = (Integer) g1sVar.b.getValue();
                } else {
                    num = null;
                }
                iQ = ek20.q(num);
                String str8 = str5;
                z = zR;
                i = iQ5;
                str = str8;
            } else {
                String str9 = str5;
                z = zR;
                i = iQ5;
                str = str9;
                iQ = 0;
            }
        } else {
            j5 = 6272;
            j2 = 7168;
            j3 = 6656;
            j4 = 6400;
            iQ = 0;
            i = 0;
            z = false;
            iQ2 = 0;
            di3Var = null;
            iQ3 = 0;
            str = null;
            str2 = null;
            str3 = null;
            iQ4 = 0;
            str4 = null;
        }
        if ((j & 6176) != 0) {
            bt20 bt20Var = this.s;
            bt20Var.w = i;
            synchronized (bt20Var) {
                bt20Var.z |= 4;
            }
            bt20Var.m(42);
            bt20Var.p();
        }
        if ((j & 6208) != 0) {
            bt20 bt20Var2 = this.s;
            bt20Var2.x = str2;
            synchronized (bt20Var2) {
                bt20Var2.z |= 1;
            }
            bt20Var2.m(51);
            bt20Var2.p();
            x9j.a0(this.y, str2);
        }
        if ((j & j5) != 0) {
            bt20 bt20Var3 = this.s;
            bt20Var3.y = str3;
            synchronized (bt20Var3) {
                bt20Var3.z |= 2;
            }
            bt20Var3.m(13);
            bt20Var3.p();
            x9j.a0(this.u, str3);
        }
        if ((j & 6160) != 0) {
            this.t.setVisibility(iQ3);
        }
        if ((j & j2) != 0) {
            ImageView imageView = this.t;
            imageView.getClass();
            imageView.setImageResource(iQ);
        }
        if ((j & 6148) != 0) {
            f6j.Z(this.t, di3Var, z);
        }
        if ((j & j4) != 0) {
            this.u.setVisibility(iQ4);
        }
        if ((j & 6152) != 0) {
            x9j.a0(this.w, str);
        }
        if ((j & j3) != 0) {
            x9j.a0(this.x, str4);
        }
        if ((j & 6145) != 0) {
            this.y.setVisibility(iQ2);
        }
        this.s.e();
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                if (this.C != 0) {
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
            this.C = 4096L;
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
                    this.C |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 64;
                    break;
                }
                return true;
            case 7:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 128;
                    break;
                }
                return true;
            case 8:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 256;
                    break;
                }
                return true;
            case 9:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= 512;
                    break;
                }
                return true;
            case 10:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.C |= FileSize.KB_COEFFICIENT;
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
