package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class rbk extends ek20 {
    public static final SparseIntArray B;
    public long A;
    public final TextView s;
    public final TextView t;
    public final TextView u;
    public final TextView v;
    public final TextView w;
    public final TextView x;
    public final TextView y;
    public qbk z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        B = sparseIntArray;
        sparseIntArray.put(R.id.lengthCaption, 8);
        sparseIntArray.put(R.id.elevationGainCaption, 9);
        sparseIntArray.put(R.id.movingTimeCaption, 10);
        sparseIntArray.put(R.id.caloriesCaption, 11);
        sparseIntArray.put(R.id.totalTimeCaption, 12);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rbk(View view) {
        super(null, view, 7);
        Object[] objArrL = ek20.l(view, 13, null, B);
        TextView textView = (TextView) objArrL[6];
        TextView textView2 = (TextView) objArrL[2];
        TextView textView3 = (TextView) objArrL[1];
        TextView textView4 = (TextView) objArrL[3];
        TextView textView5 = (TextView) objArrL[4];
        TextView textView6 = (TextView) objArrL[5];
        TextView textView7 = (TextView) objArrL[7];
        this.s = textView;
        this.t = textView2;
        this.u = textView3;
        this.v = textView4;
        this.w = textView5;
        this.x = textView6;
        this.y = textView7;
        this.A = -1L;
        textView.setTag(null);
        textView2.setTag(null);
        textView3.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        textView4.setTag(null);
        textView5.setTag(null);
        textView6.setTag(null);
        textView7.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:21:0x0046 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x0048  */
    /* JADX WARN: Code duplicated, block: B:23:0x004b  */
    /* JADX WARN: Code duplicated, block: B:26:0x0053  */
    /* JADX WARN: Code duplicated, block: B:27:0x005a  */
    /* JADX WARN: Code duplicated, block: B:30:0x0062 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:31:0x0064  */
    /* JADX WARN: Code duplicated, block: B:33:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x0072  */
    /* JADX WARN: Code duplicated, block: B:37:0x0079  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0085  */
    /* JADX WARN: Code duplicated, block: B:43:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x0090  */
    /* JADX WARN: Code duplicated, block: B:47:0x0097  */
    /* JADX WARN: Code duplicated, block: B:50:0x009f A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:56:0x00af  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c0 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:62:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:63:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:66:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:67:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:70:0x00dc A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:71:0x00de  */
    /* JADX WARN: Code duplicated, block: B:72:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:75:0x00e9  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        long j4;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        mgl mglVar;
        mgl mglVar2;
        mgl mglVar3;
        mgl mglVar4;
        mgl mglVar5;
        mgl mglVar6;
        synchronized (this) {
            j = this.A;
            this.A = 0L;
        }
        qbk qbkVar = this.z;
        String str8 = null;
        if ((511 & j) != 0) {
            if ((j & 385) != 0) {
                mgl mglVar7 = qbkVar != null ? qbkVar.h : null;
                j2 = 0;
                t(0, mglVar7);
                if (mglVar7 != null) {
                    str2 = (String) mglVar7.d();
                }
                if ((j & 386) == j2) {
                    str3 = null;
                } else {
                    if (qbkVar != null) {
                        mglVar6 = qbkVar.c;
                    } else {
                        mglVar6 = null;
                    }
                    t(1, mglVar6);
                    if (mglVar6 != null) {
                        str3 = (String) mglVar6.d();
                    } else {
                        str3 = null;
                    }
                }
                if ((j & 388) != j2) {
                    if (qbkVar != null) {
                        mglVar5 = qbkVar.e;
                    } else {
                        mglVar5 = null;
                    }
                    j3 = 448;
                    t(2, mglVar5);
                    if (mglVar5 != null) {
                        str4 = (String) mglVar5.d();
                    }
                    if ((j & 392) == j2) {
                        str5 = null;
                    } else {
                        if (qbkVar != null) {
                            mglVar4 = qbkVar.d;
                        } else {
                            mglVar4 = null;
                        }
                        t(3, mglVar4);
                        if (mglVar4 != null) {
                            str5 = (String) mglVar4.d();
                        } else {
                            str5 = null;
                        }
                    }
                    if ((j & 400) != j2) {
                        if (qbkVar != null) {
                            mglVar3 = qbkVar.f;
                        } else {
                            mglVar3 = null;
                        }
                        j4 = 416;
                        t(4, mglVar3);
                        if (mglVar3 != null) {
                            str6 = (String) mglVar3.d();
                        }
                        if ((j & j4) == j2) {
                            str7 = null;
                        } else {
                            if (qbkVar != null) {
                                mglVar2 = qbkVar.g;
                            } else {
                                mglVar2 = null;
                            }
                            t(5, mglVar2);
                            if (mglVar2 != null) {
                                str7 = (String) mglVar2.d();
                            } else {
                                str7 = null;
                            }
                        }
                        if ((j & j3) != j2) {
                            if (qbkVar != null) {
                                mglVar = qbkVar.i;
                            } else {
                                mglVar = null;
                            }
                            t(6, mglVar);
                            if (mglVar != null) {
                                str8 = (String) mglVar.d();
                            }
                        }
                        str = str8;
                    } else {
                        j4 = 416;
                    }
                    str6 = null;
                    if ((j & j4) == j2) {
                        str7 = null;
                    } else {
                        if (qbkVar != null) {
                            mglVar2 = qbkVar.g;
                        } else {
                            mglVar2 = null;
                        }
                        t(5, mglVar2);
                        if (mglVar2 != null) {
                            str7 = (String) mglVar2.d();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j & j3) != j2) {
                        if (qbkVar != null) {
                            mglVar = qbkVar.i;
                        } else {
                            mglVar = null;
                        }
                        t(6, mglVar);
                        if (mglVar != null) {
                            str8 = (String) mglVar.d();
                        }
                    }
                    str = str8;
                } else {
                    j3 = 448;
                }
                str4 = null;
                if ((j & 392) == j2) {
                    str5 = null;
                } else {
                    if (qbkVar != null) {
                        mglVar4 = qbkVar.d;
                    } else {
                        mglVar4 = null;
                    }
                    t(3, mglVar4);
                    if (mglVar4 != null) {
                        str5 = (String) mglVar4.d();
                    } else {
                        str5 = null;
                    }
                }
                if ((j & 400) != j2) {
                    if (qbkVar != null) {
                        mglVar3 = qbkVar.f;
                    } else {
                        mglVar3 = null;
                    }
                    j4 = 416;
                    t(4, mglVar3);
                    if (mglVar3 != null) {
                        str6 = (String) mglVar3.d();
                    }
                    if ((j & j4) == j2) {
                        str7 = null;
                    } else {
                        if (qbkVar != null) {
                            mglVar2 = qbkVar.g;
                        } else {
                            mglVar2 = null;
                        }
                        t(5, mglVar2);
                        if (mglVar2 != null) {
                            str7 = (String) mglVar2.d();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j & j3) != j2) {
                        if (qbkVar != null) {
                            mglVar = qbkVar.i;
                        } else {
                            mglVar = null;
                        }
                        t(6, mglVar);
                        if (mglVar != null) {
                            str8 = (String) mglVar.d();
                        }
                    }
                    str = str8;
                } else {
                    j4 = 416;
                }
                str6 = null;
                if ((j & j4) == j2) {
                    str7 = null;
                } else {
                    if (qbkVar != null) {
                        mglVar2 = qbkVar.g;
                    } else {
                        mglVar2 = null;
                    }
                    t(5, mglVar2);
                    if (mglVar2 != null) {
                        str7 = (String) mglVar2.d();
                    } else {
                        str7 = null;
                    }
                }
                if ((j & j3) != j2) {
                    if (qbkVar != null) {
                        mglVar = qbkVar.i;
                    } else {
                        mglVar = null;
                    }
                    t(6, mglVar);
                    if (mglVar != null) {
                        str8 = (String) mglVar.d();
                    }
                }
                str = str8;
            } else {
                j2 = 0;
            }
            str2 = null;
            if ((j & 386) == j2) {
                str3 = null;
            } else {
                if (qbkVar != null) {
                    mglVar6 = qbkVar.c;
                } else {
                    mglVar6 = null;
                }
                t(1, mglVar6);
                if (mglVar6 != null) {
                    str3 = (String) mglVar6.d();
                } else {
                    str3 = null;
                }
            }
            if ((j & 388) != j2) {
                if (qbkVar != null) {
                    mglVar5 = qbkVar.e;
                } else {
                    mglVar5 = null;
                }
                j3 = 448;
                t(2, mglVar5);
                if (mglVar5 != null) {
                    str4 = (String) mglVar5.d();
                }
                if ((j & 392) == j2) {
                    str5 = null;
                } else {
                    if (qbkVar != null) {
                        mglVar4 = qbkVar.d;
                    } else {
                        mglVar4 = null;
                    }
                    t(3, mglVar4);
                    if (mglVar4 != null) {
                        str5 = (String) mglVar4.d();
                    } else {
                        str5 = null;
                    }
                }
                if ((j & 400) != j2) {
                    if (qbkVar != null) {
                        mglVar3 = qbkVar.f;
                    } else {
                        mglVar3 = null;
                    }
                    j4 = 416;
                    t(4, mglVar3);
                    if (mglVar3 != null) {
                        str6 = (String) mglVar3.d();
                    }
                    if ((j & j4) == j2) {
                        str7 = null;
                    } else {
                        if (qbkVar != null) {
                            mglVar2 = qbkVar.g;
                        } else {
                            mglVar2 = null;
                        }
                        t(5, mglVar2);
                        if (mglVar2 != null) {
                            str7 = (String) mglVar2.d();
                        } else {
                            str7 = null;
                        }
                    }
                    if ((j & j3) != j2) {
                        if (qbkVar != null) {
                            mglVar = qbkVar.i;
                        } else {
                            mglVar = null;
                        }
                        t(6, mglVar);
                        if (mglVar != null) {
                            str8 = (String) mglVar.d();
                        }
                    }
                    str = str8;
                } else {
                    j4 = 416;
                }
                str6 = null;
                if ((j & j4) == j2) {
                    str7 = null;
                } else {
                    if (qbkVar != null) {
                        mglVar2 = qbkVar.g;
                    } else {
                        mglVar2 = null;
                    }
                    t(5, mglVar2);
                    if (mglVar2 != null) {
                        str7 = (String) mglVar2.d();
                    } else {
                        str7 = null;
                    }
                }
                if ((j & j3) != j2) {
                    if (qbkVar != null) {
                        mglVar = qbkVar.i;
                    } else {
                        mglVar = null;
                    }
                    t(6, mglVar);
                    if (mglVar != null) {
                        str8 = (String) mglVar.d();
                    }
                }
                str = str8;
            } else {
                j3 = 448;
            }
            str4 = null;
            if ((j & 392) == j2) {
                str5 = null;
            } else {
                if (qbkVar != null) {
                    mglVar4 = qbkVar.d;
                } else {
                    mglVar4 = null;
                }
                t(3, mglVar4);
                if (mglVar4 != null) {
                    str5 = (String) mglVar4.d();
                } else {
                    str5 = null;
                }
            }
            if ((j & 400) != j2) {
                if (qbkVar != null) {
                    mglVar3 = qbkVar.f;
                } else {
                    mglVar3 = null;
                }
                j4 = 416;
                t(4, mglVar3);
                if (mglVar3 != null) {
                    str6 = (String) mglVar3.d();
                }
                if ((j & j4) == j2) {
                    str7 = null;
                } else {
                    if (qbkVar != null) {
                        mglVar2 = qbkVar.g;
                    } else {
                        mglVar2 = null;
                    }
                    t(5, mglVar2);
                    if (mglVar2 != null) {
                        str7 = (String) mglVar2.d();
                    } else {
                        str7 = null;
                    }
                }
                if ((j & j3) != j2) {
                    if (qbkVar != null) {
                        mglVar = qbkVar.i;
                    } else {
                        mglVar = null;
                    }
                    t(6, mglVar);
                    if (mglVar != null) {
                        str8 = (String) mglVar.d();
                    }
                }
                str = str8;
            } else {
                j4 = 416;
            }
            str6 = null;
            if ((j & j4) == j2) {
                str7 = null;
            } else {
                if (qbkVar != null) {
                    mglVar2 = qbkVar.g;
                } else {
                    mglVar2 = null;
                }
                t(5, mglVar2);
                if (mglVar2 != null) {
                    str7 = (String) mglVar2.d();
                } else {
                    str7 = null;
                }
            }
            if ((j & j3) != j2) {
                if (qbkVar != null) {
                    mglVar = qbkVar.i;
                } else {
                    mglVar = null;
                }
                t(6, mglVar);
                if (mglVar != null) {
                    str8 = (String) mglVar.d();
                }
            }
            str = str8;
        } else {
            j2 = 0;
            j3 = 448;
            j4 = 416;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            str6 = null;
            str7 = null;
        }
        if ((j & j4) != j2) {
            x9j.a0(this.s, str7);
        }
        if ((j & 392) != j2) {
            x9j.a0(this.t, str5);
        }
        if ((j & 386) != j2) {
            x9j.a0(this.u, str3);
        }
        if ((j & 388) != j2) {
            x9j.a0(this.v, str4);
        }
        if ((j & j3) != j2) {
            x9j.a0(this.w, str);
        }
        if ((j & 400) != j2) {
            x9j.a0(this.x, str6);
        }
        if ((j & 385) != j2) {
            x9j.a0(this.y, str2);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.A != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.A = 256L;
        }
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
                    this.A |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.A |= 64;
                    break;
                }
                return true;
            default:
                return false;
        }
    }
}
