package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.util.FileSize;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonDestructiveMedium;
import com.qazaqtour.denali.view.DenaliButtonPrimaryMedium;
import com.qazaqtour.privacylineitem.PrivacyLineItem;
import com.google.android.material.textfield.TextInputEditText;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class eyd extends ek20 {
    public static final SparseIntArray N;
    public final TextView A;
    public final RecyclerView B;
    public pfs C;
    public final ProgressBar D;
    public final DenaliButtonPrimaryMedium E;
    public final TextInputEditText F;
    public final TextInputEditText G;
    public di3 H;
    public di3 I;
    public di3 J;
    public final ox50 K;
    public final mpd L;
    public long M;
    public final TextView s;
    public final RecyclerView t;
    public final RecyclerView u;
    public final DenaliButtonDestructiveMedium v;
    public final FrameLayout w;
    public final View x;
    public final TextView y;
    public final PrivacyLineItem z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.recordingNameInput, 13);
        sparseIntArray.put(R.id.photoLabel, 14);
        sparseIntArray.put(R.id.notesLabel, 15);
        sparseIntArray.put(R.id.notesTextInput, 16);
        sparseIntArray.put(R.id.lowerDivider, 17);
        sparseIntArray.put(R.id.lowerButtonFrame, 18);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eyd(View view) {
        super(null, view, 9);
        Object[] objArrL = ek20.l(view, 19, null, N);
        TextView textView = (TextView) objArrL[4];
        RecyclerView recyclerView = (RecyclerView) objArrL[5];
        RecyclerView recyclerView2 = (RecyclerView) objArrL[7];
        DenaliButtonDestructiveMedium denaliButtonDestructiveMedium = (DenaliButtonDestructiveMedium) objArrL[11];
        FrameLayout frameLayout = (FrameLayout) objArrL[18];
        View view2 = (View) objArrL[17];
        TextView textView2 = (TextView) objArrL[6];
        PrivacyLineItem privacyLineItem = (PrivacyLineItem) objArrL[10];
        TextView textView3 = (TextView) objArrL[2];
        RecyclerView recyclerView3 = (RecyclerView) objArrL[8];
        this.s = textView;
        this.t = recyclerView;
        this.u = recyclerView2;
        this.v = denaliButtonDestructiveMedium;
        this.w = frameLayout;
        this.x = view2;
        this.y = textView2;
        this.z = privacyLineItem;
        this.A = textView3;
        this.B = recyclerView3;
        this.K = new ox50(this, (byte) 25);
        this.L = new mpd(this, (byte) 21);
        this.M = -1L;
        textView.setTag(null);
        recyclerView.setTag(null);
        recyclerView2.setTag(null);
        denaliButtonDestructiveMedium.setTag(null);
        ((ConstraintLayout) objArrL[0]).setTag(null);
        ProgressBar progressBar = (ProgressBar) objArrL[1];
        this.D = progressBar;
        progressBar.setTag(null);
        DenaliButtonPrimaryMedium denaliButtonPrimaryMedium = (DenaliButtonPrimaryMedium) objArrL[12];
        this.E = denaliButtonPrimaryMedium;
        denaliButtonPrimaryMedium.setTag(null);
        TextInputEditText textInputEditText = (TextInputEditText) objArrL[3];
        this.F = textInputEditText;
        textInputEditText.setTag(null);
        TextInputEditText textInputEditText2 = (TextInputEditText) objArrL[9];
        this.G = textInputEditText2;
        textInputEditText2.setTag(null);
        textView2.setTag(null);
        privacyLineItem.setTag(null);
        textView3.setTag(null);
        recyclerView3.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x013d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0145  */
    /* JADX WARN: Code duplicated, block: B:104:0x014c  */
    /* JADX WARN: Code duplicated, block: B:108:0x0155 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x0157  */
    /* JADX WARN: Code duplicated, block: B:111:0x015c  */
    /* JADX WARN: Code duplicated, block: B:114:0x0164  */
    /* JADX WARN: Code duplicated, block: B:115:0x016b  */
    /* JADX WARN: Code duplicated, block: B:117:0x0171  */
    /* JADX WARN: Code duplicated, block: B:120:0x017a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:121:0x017c  */
    /* JADX WARN: Code duplicated, block: B:122:0x017f  */
    /* JADX WARN: Code duplicated, block: B:125:0x0187  */
    /* JADX WARN: Code duplicated, block: B:126:0x0195  */
    /* JADX WARN: Code duplicated, block: B:68:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:70:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00fd A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:78:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:80:0x0104  */
    /* JADX WARN: Code duplicated, block: B:83:0x010c  */
    /* JADX WARN: Code duplicated, block: B:84:0x0113  */
    /* JADX WARN: Code duplicated, block: B:88:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x011e  */
    /* JADX WARN: Code duplicated, block: B:90:0x0121  */
    /* JADX WARN: Code duplicated, block: B:93:0x0128  */
    /* JADX WARN: Code duplicated, block: B:94:0x012f  */
    /* JADX WARN: Code duplicated, block: B:97:0x0136 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:98:0x0138  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        long j6;
        di3 di3Var;
        String str;
        int i;
        di3 di3Var2;
        int iQ;
        int iQ2;
        ofs ofsVar;
        di3 di3Var3;
        String str2;
        String str3;
        String str4;
        Integer num;
        String str5;
        di3 di3Var4;
        di3 di3Var5;
        int iQ3;
        mtk mtkVar;
        mtk mtkVar2;
        Integer num2;
        mtk mtkVar3;
        mtk mtkVar4;
        mtk mtkVar5;
        mtk mtkVar6;
        zqi zqiVar;
        zqi zqiVar2;
        zqi zqiVar3;
        synchronized (this) {
            j = this.M;
            this.M = 0L;
        }
        pfs pfsVar = this.C;
        if ((2047 & j) != 0) {
            if ((j & 1537) != 0) {
                mtk mtkVar7 = pfsVar != null ? pfsVar.k : null;
                t(0, mtkVar7);
                iQ = ek20.q(mtkVar7 != null ? (Integer) mtkVar7.d() : null);
            } else {
                iQ = 0;
            }
            if ((j & 1536) != 0) {
                if (pfsVar != null) {
                    zqiVar = pfsVar.g;
                    zqiVar2 = pfsVar.f;
                    j3 = 1792;
                    zqiVar3 = pfsVar.e;
                    ofsVar = pfsVar.q;
                } else {
                    j3 = 1792;
                    zqiVar = null;
                    zqiVar2 = null;
                    zqiVar3 = null;
                    ofsVar = null;
                }
                j4 = 1664;
                if (zqiVar != null) {
                    di3Var3 = this.J;
                    if (di3Var3 == null) {
                        di3Var3 = new di3((byte) 16);
                        this.J = di3Var3;
                    }
                    di3Var3.c = zqiVar;
                } else {
                    di3Var3 = null;
                }
                if (zqiVar2 != null) {
                    di3Var4 = this.H;
                    if (di3Var4 == null) {
                        di3Var4 = new di3((byte) 17);
                        this.H = di3Var4;
                    }
                    di3Var4.c = zqiVar2;
                } else {
                    di3Var4 = null;
                }
                if (zqiVar3 != null) {
                    di3Var5 = this.I;
                    if (di3Var5 == null) {
                        di3Var5 = new di3((byte) 15);
                        this.I = di3Var5;
                    }
                    di3Var5.c = zqiVar3;
                } else {
                    di3Var5 = null;
                }
            } else {
                j3 = 1792;
                j4 = 1664;
                di3Var4 = null;
                di3Var5 = null;
                ofsVar = null;
                di3Var3 = null;
            }
            if ((j & 1538) != 0) {
                mtk mtkVar8 = pfsVar != null ? pfsVar.n : null;
                t(1, mtkVar8);
                iQ2 = ek20.q(mtkVar8 != null ? (Integer) mtkVar8.d() : null);
            } else {
                iQ2 = 0;
            }
            if ((j & 1540) != 0) {
                mtk mtkVar9 = pfsVar != null ? pfsVar.h : null;
                j5 = 1600;
                t(2, mtkVar9);
                str2 = mtkVar9 != null ? (String) mtkVar9.d() : null;
                if ((j & 1544) == 0) {
                    str3 = null;
                } else {
                    if (pfsVar != null) {
                        mtkVar6 = pfsVar.o;
                    } else {
                        mtkVar6 = null;
                    }
                    t(3, mtkVar6);
                    if (mtkVar6 != null) {
                        str3 = (String) mtkVar6.d();
                    } else {
                        str3 = null;
                    }
                }
                if ((j & 1552) != 0) {
                    if (pfsVar != null) {
                        mtkVar5 = pfsVar.p;
                    } else {
                        mtkVar5 = null;
                    }
                    j6 = 1568;
                    t(4, mtkVar5);
                    str4 = mtkVar5 != null ? (String) mtkVar5.d() : null;
                    if ((j & j6) == 0) {
                        num = null;
                    } else {
                        if (pfsVar != null) {
                            mtkVar4 = pfsVar.j;
                        } else {
                            mtkVar4 = null;
                        }
                        t(5, mtkVar4);
                        if (mtkVar4 != null) {
                            num = (Integer) mtkVar4.d();
                        } else {
                            num = null;
                        }
                    }
                    if ((j & j5) != 0) {
                        if (pfsVar != null) {
                            mtkVar3 = pfsVar.l;
                        } else {
                            mtkVar3 = null;
                        }
                        j2 = 1552;
                        t(6, mtkVar3);
                        str5 = mtkVar3 != null ? (String) mtkVar3.d() : null;
                        if ((j & j4) != 0) {
                            if (pfsVar != null) {
                                mtkVar2 = pfsVar.m;
                            } else {
                                mtkVar2 = null;
                            }
                            t(7, mtkVar2);
                            if (mtkVar2 != null) {
                                num2 = (Integer) mtkVar2.d();
                            } else {
                                num2 = null;
                            }
                            iQ3 = ek20.q(num2);
                        } else {
                            iQ3 = 0;
                        }
                        if ((j & j3) == 0) {
                            di3Var = di3Var5;
                            di3Var2 = di3Var4;
                            i = iQ3;
                            str = null;
                        } else {
                            if (pfsVar != null) {
                                mtkVar = pfsVar.i;
                            } else {
                                mtkVar = null;
                            }
                            t(8, mtkVar);
                            if (mtkVar != null) {
                                int i2 = iQ3;
                                str = (String) mtkVar.d();
                                di3Var = di3Var5;
                                di3Var2 = di3Var4;
                                i = i2;
                            } else {
                                di3Var = di3Var5;
                                di3Var2 = di3Var4;
                                i = iQ3;
                                str = null;
                            }
                        }
                    } else {
                        j2 = 1552;
                    }
                    if ((j & j4) != 0) {
                        if (pfsVar != null) {
                            mtkVar2 = pfsVar.m;
                        } else {
                            mtkVar2 = null;
                        }
                        t(7, mtkVar2);
                        if (mtkVar2 != null) {
                            num2 = (Integer) mtkVar2.d();
                        } else {
                            num2 = null;
                        }
                        iQ3 = ek20.q(num2);
                    } else {
                        iQ3 = 0;
                    }
                    if ((j & j3) == 0) {
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = iQ3;
                        str = null;
                    } else {
                        if (pfsVar != null) {
                            mtkVar = pfsVar.i;
                        } else {
                            mtkVar = null;
                        }
                        t(8, mtkVar);
                        if (mtkVar != null) {
                            int i3 = iQ3;
                            str = (String) mtkVar.d();
                            di3Var = di3Var5;
                            di3Var2 = di3Var4;
                            i = i3;
                        } else {
                            di3Var = di3Var5;
                            di3Var2 = di3Var4;
                            i = iQ3;
                            str = null;
                        }
                    }
                } else {
                    j6 = 1568;
                }
                if ((j & j6) == 0) {
                    num = null;
                } else {
                    if (pfsVar != null) {
                        mtkVar4 = pfsVar.j;
                    } else {
                        mtkVar4 = null;
                    }
                    t(5, mtkVar4);
                    if (mtkVar4 != null) {
                        num = (Integer) mtkVar4.d();
                    } else {
                        num = null;
                    }
                }
                if ((j & j5) != 0) {
                    if (pfsVar != null) {
                        mtkVar3 = pfsVar.l;
                    } else {
                        mtkVar3 = null;
                    }
                    j2 = 1552;
                    t(6, mtkVar3);
                    if (mtkVar3 != null) {
                    }
                    if ((j & j4) != 0) {
                        if (pfsVar != null) {
                            mtkVar2 = pfsVar.m;
                        } else {
                            mtkVar2 = null;
                        }
                        t(7, mtkVar2);
                        if (mtkVar2 != null) {
                            num2 = (Integer) mtkVar2.d();
                        } else {
                            num2 = null;
                        }
                        iQ3 = ek20.q(num2);
                    } else {
                        iQ3 = 0;
                    }
                    if ((j & j3) == 0) {
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = iQ3;
                        str = null;
                    } else {
                        if (pfsVar != null) {
                            mtkVar = pfsVar.i;
                        } else {
                            mtkVar = null;
                        }
                        t(8, mtkVar);
                        if (mtkVar != null) {
                            int i4 = iQ3;
                            str = (String) mtkVar.d();
                            di3Var = di3Var5;
                            di3Var2 = di3Var4;
                            i = i4;
                        } else {
                            di3Var = di3Var5;
                            di3Var2 = di3Var4;
                            i = iQ3;
                            str = null;
                        }
                    }
                } else {
                    j2 = 1552;
                }
                if ((j & j4) != 0) {
                    if (pfsVar != null) {
                        mtkVar2 = pfsVar.m;
                    } else {
                        mtkVar2 = null;
                    }
                    t(7, mtkVar2);
                    if (mtkVar2 != null) {
                        num2 = (Integer) mtkVar2.d();
                    } else {
                        num2 = null;
                    }
                    iQ3 = ek20.q(num2);
                } else {
                    iQ3 = 0;
                }
                if ((j & j3) == 0) {
                    di3Var = di3Var5;
                    di3Var2 = di3Var4;
                    i = iQ3;
                    str = null;
                } else {
                    if (pfsVar != null) {
                        mtkVar = pfsVar.i;
                    } else {
                        mtkVar = null;
                    }
                    t(8, mtkVar);
                    if (mtkVar != null) {
                        int i5 = iQ3;
                        str = (String) mtkVar.d();
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = i5;
                    } else {
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = iQ3;
                        str = null;
                    }
                }
            } else {
                j5 = 1600;
            }
            if ((j & 1544) == 0) {
                str3 = null;
            } else {
                if (pfsVar != null) {
                    mtkVar6 = pfsVar.o;
                } else {
                    mtkVar6 = null;
                }
                t(3, mtkVar6);
                if (mtkVar6 != null) {
                    str3 = (String) mtkVar6.d();
                } else {
                    str3 = null;
                }
            }
            if ((j & 1552) != 0) {
                if (pfsVar != null) {
                    mtkVar5 = pfsVar.p;
                } else {
                    mtkVar5 = null;
                }
                j6 = 1568;
                t(4, mtkVar5);
                if (mtkVar5 != null) {
                }
                if ((j & j6) == 0) {
                    num = null;
                } else {
                    if (pfsVar != null) {
                        mtkVar4 = pfsVar.j;
                    } else {
                        mtkVar4 = null;
                    }
                    t(5, mtkVar4);
                    if (mtkVar4 != null) {
                        num = (Integer) mtkVar4.d();
                    } else {
                        num = null;
                    }
                }
                if ((j & j5) != 0) {
                    if (pfsVar != null) {
                        mtkVar3 = pfsVar.l;
                    } else {
                        mtkVar3 = null;
                    }
                    j2 = 1552;
                    t(6, mtkVar3);
                    if (mtkVar3 != null) {
                    }
                    if ((j & j4) != 0) {
                        if (pfsVar != null) {
                            mtkVar2 = pfsVar.m;
                        } else {
                            mtkVar2 = null;
                        }
                        t(7, mtkVar2);
                        if (mtkVar2 != null) {
                            num2 = (Integer) mtkVar2.d();
                        } else {
                            num2 = null;
                        }
                        iQ3 = ek20.q(num2);
                    } else {
                        iQ3 = 0;
                    }
                    if ((j & j3) == 0) {
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = iQ3;
                        str = null;
                    } else {
                        if (pfsVar != null) {
                            mtkVar = pfsVar.i;
                        } else {
                            mtkVar = null;
                        }
                        t(8, mtkVar);
                        if (mtkVar != null) {
                            int i6 = iQ3;
                            str = (String) mtkVar.d();
                            di3Var = di3Var5;
                            di3Var2 = di3Var4;
                            i = i6;
                        } else {
                            di3Var = di3Var5;
                            di3Var2 = di3Var4;
                            i = iQ3;
                            str = null;
                        }
                    }
                } else {
                    j2 = 1552;
                }
                if ((j & j4) != 0) {
                    if (pfsVar != null) {
                        mtkVar2 = pfsVar.m;
                    } else {
                        mtkVar2 = null;
                    }
                    t(7, mtkVar2);
                    if (mtkVar2 != null) {
                        num2 = (Integer) mtkVar2.d();
                    } else {
                        num2 = null;
                    }
                    iQ3 = ek20.q(num2);
                } else {
                    iQ3 = 0;
                }
                if ((j & j3) == 0) {
                    di3Var = di3Var5;
                    di3Var2 = di3Var4;
                    i = iQ3;
                    str = null;
                } else {
                    if (pfsVar != null) {
                        mtkVar = pfsVar.i;
                    } else {
                        mtkVar = null;
                    }
                    t(8, mtkVar);
                    if (mtkVar != null) {
                        int i7 = iQ3;
                        str = (String) mtkVar.d();
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = i7;
                    } else {
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = iQ3;
                        str = null;
                    }
                }
            } else {
                j6 = 1568;
            }
            if ((j & j6) == 0) {
                num = null;
            } else {
                if (pfsVar != null) {
                    mtkVar4 = pfsVar.j;
                } else {
                    mtkVar4 = null;
                }
                t(5, mtkVar4);
                if (mtkVar4 != null) {
                    num = (Integer) mtkVar4.d();
                } else {
                    num = null;
                }
            }
            if ((j & j5) != 0) {
                if (pfsVar != null) {
                    mtkVar3 = pfsVar.l;
                } else {
                    mtkVar3 = null;
                }
                j2 = 1552;
                t(6, mtkVar3);
                if (mtkVar3 != null) {
                }
                if ((j & j4) != 0) {
                    if (pfsVar != null) {
                        mtkVar2 = pfsVar.m;
                    } else {
                        mtkVar2 = null;
                    }
                    t(7, mtkVar2);
                    if (mtkVar2 != null) {
                        num2 = (Integer) mtkVar2.d();
                    } else {
                        num2 = null;
                    }
                    iQ3 = ek20.q(num2);
                } else {
                    iQ3 = 0;
                }
                if ((j & j3) == 0) {
                    di3Var = di3Var5;
                    di3Var2 = di3Var4;
                    i = iQ3;
                    str = null;
                } else {
                    if (pfsVar != null) {
                        mtkVar = pfsVar.i;
                    } else {
                        mtkVar = null;
                    }
                    t(8, mtkVar);
                    if (mtkVar != null) {
                        int i8 = iQ3;
                        str = (String) mtkVar.d();
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = i8;
                    } else {
                        di3Var = di3Var5;
                        di3Var2 = di3Var4;
                        i = iQ3;
                        str = null;
                    }
                }
            } else {
                j2 = 1552;
            }
            if ((j & j4) != 0) {
                if (pfsVar != null) {
                    mtkVar2 = pfsVar.m;
                } else {
                    mtkVar2 = null;
                }
                t(7, mtkVar2);
                if (mtkVar2 != null) {
                    num2 = (Integer) mtkVar2.d();
                } else {
                    num2 = null;
                }
                iQ3 = ek20.q(num2);
            } else {
                iQ3 = 0;
            }
            if ((j & j3) == 0) {
                di3Var = di3Var5;
                di3Var2 = di3Var4;
                i = iQ3;
                str = null;
            } else {
                if (pfsVar != null) {
                    mtkVar = pfsVar.i;
                } else {
                    mtkVar = null;
                }
                t(8, mtkVar);
                if (mtkVar != null) {
                    int i9 = iQ3;
                    str = (String) mtkVar.d();
                    di3Var = di3Var5;
                    di3Var2 = di3Var4;
                    i = i9;
                } else {
                    di3Var = di3Var5;
                    di3Var2 = di3Var4;
                    i = iQ3;
                    str = null;
                }
            }
        } else {
            j = j;
            j2 = 1552;
            j3 = 1792;
            j4 = 1664;
            j5 = 1600;
            j6 = 1568;
            di3Var = null;
            str = null;
            i = 0;
            di3Var2 = null;
            iQ = 0;
            iQ2 = 0;
            ofsVar = null;
            di3Var3 = null;
            str2 = null;
            str3 = null;
            str4 = null;
            num = null;
            str5 = null;
        }
        if ((j & j4) != 0) {
            this.s.setVisibility(i);
            this.t.setVisibility(i);
        }
        if ((j & FileSize.KB_COEFFICIENT) != 0) {
            RecyclerView recyclerView = this.t;
            vbh.h(recyclerView, recyclerView.getResources().getDimension(R.dimen.space_16));
            RecyclerView recyclerView2 = this.u;
            vbh.h(recyclerView2, recyclerView2.getResources().getDimension(R.dimen.space_16));
            x9j.b0(this.F, this.K);
            x9j.b0(this.G, this.L);
            RecyclerView recyclerView3 = this.B;
            vbh.f(recyclerView3, recyclerView3.getResources().getDimension(R.dimen.add_photo_widget_ends_margin));
            RecyclerView recyclerView4 = this.B;
            vbh.g(recyclerView4, recyclerView4.getResources().getDimension(R.dimen.space_8));
            RecyclerView recyclerView5 = this.B;
            vbh.h(recyclerView5, recyclerView5.getResources().getDimension(R.dimen.add_photo_widget_ends_margin));
        }
        if ((j & 1538) != 0) {
            this.u.setVisibility(iQ2);
            this.y.setVisibility(iQ2);
        }
        if ((j & 1536) != 0) {
            this.v.setOnClickListener(di3Var2);
            this.E.setOnClickListener(di3Var);
            TextInputEditText textInputEditText = this.F;
            textInputEditText.getClass();
            ofsVar.getClass();
            textInputEditText.setOnFocusChangeListener(ofsVar);
            this.z.setOnClickListener(di3Var3);
        }
        if ((j & j2) != 0) {
            x9j.a0(this.v, str4);
        }
        if ((j & 1537) != 0) {
            this.D.setVisibility(iQ);
        }
        if ((j & 1540) != 0) {
            x9j.a0(this.F, str2);
        }
        if ((j & 1544) != 0) {
            this.G.setHint(str3);
        }
        if ((j & j3) != 0) {
            x9j.a0(this.G, str);
        }
        if ((j & j6) != 0) {
            PrivacyLineItem privacyLineItem = this.z;
            privacyLineItem.getClass();
            privacyLineItem.setValue(num != null ? privacyLineItem.getContext().getString(num.intValue()) : "");
        }
        if ((j & j5) != 0) {
            x9j.a0(this.A, str5);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.M != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.M = FileSize.KB_COEFFICIENT;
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
                    this.M |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 64;
                    break;
                }
                return true;
            case 7:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 128;
                    break;
                }
                return true;
            case 8:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 256;
                    break;
                }
                return true;
            default:
                return false;
        }
    }
}
