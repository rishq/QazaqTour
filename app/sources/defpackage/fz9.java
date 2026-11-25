package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ProgressBar;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import ch.qos.logback.core.util.FileSize;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.user.editprofile.EditProfileFragment;
import com.qazaqtour.tagcloud.TagCloud;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class fz9 extends ez9 {
    public static final SparseIntArray O;
    public final TextInputLayout B;
    public final TagCloud C;
    public final TextInputLayout D;
    public final TextInputLayout E;
    public final TextInputLayout F;
    public final TextInputEditText G;
    public zb H;
    public final z340 I;
    public final xi50 J;
    public final kx50 K;
    public final ox50 L;
    public final mpd M;
    public long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public fz9(View view) {
        Object[] objArrL = ek20.l(view, 13, null, O);
        super(null, view, (TextInputEditText) objArrL[6], (TextInputEditText) objArrL[2], (TextInputEditText) objArrL[4], (TextInputEditText) objArrL[8], (ProgressBar) objArrL[11], (Toolbar) objArrL[12]);
        this.I = new z340(this, (byte) 20);
        this.J = new xi50(this, (byte) 17);
        this.K = new kx50(this, (byte) 17);
        this.L = new ox50(this, (byte) 20);
        this.M = new mpd(this, (byte) 16);
        this.N = -1L;
        ((CoordinatorLayout) objArrL[0]).setTag(null);
        TextInputLayout textInputLayout = (TextInputLayout) objArrL[1];
        this.B = textInputLayout;
        textInputLayout.setTag(null);
        TagCloud tagCloud = (TagCloud) objArrL[10];
        this.C = tagCloud;
        tagCloud.setTag(null);
        TextInputLayout textInputLayout2 = (TextInputLayout) objArrL[3];
        this.D = textInputLayout2;
        textInputLayout2.setTag(null);
        TextInputLayout textInputLayout3 = (TextInputLayout) objArrL[5];
        this.E = textInputLayout3;
        textInputLayout3.setTag(null);
        TextInputLayout textInputLayout4 = (TextInputLayout) objArrL[7];
        this.F = textInputLayout4;
        textInputLayout4.setTag(null);
        TextInputEditText textInputEditText = (TextInputEditText) objArrL[9];
        this.G = textInputEditText;
        textInputEditText.setTag(null);
        this.s.setTag(null);
        this.t.setTag(null);
        this.u.setTag(null);
        this.v.setTag(null);
        this.w.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0140  */
    /* JADX WARN: Code duplicated, block: B:101:0x0145  */
    /* JADX WARN: Code duplicated, block: B:104:0x014d  */
    /* JADX WARN: Code duplicated, block: B:105:0x0154  */
    /* JADX WARN: Code duplicated, block: B:108:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:109:0x015d  */
    /* JADX WARN: Code duplicated, block: B:110:0x0166  */
    /* JADX WARN: Code duplicated, block: B:113:0x016e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0175  */
    /* JADX WARN: Code duplicated, block: B:116:0x017b  */
    /* JADX WARN: Code duplicated, block: B:16:0x0043  */
    /* JADX WARN: Code duplicated, block: B:25:0x005f  */
    /* JADX WARN: Code duplicated, block: B:39:0x0087 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x0089  */
    /* JADX WARN: Code duplicated, block: B:41:0x008e  */
    /* JADX WARN: Code duplicated, block: B:44:0x0095  */
    /* JADX WARN: Code duplicated, block: B:45:0x009c  */
    /* JADX WARN: Code duplicated, block: B:48:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:55:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c4 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:60:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:61:0x00cb  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d1  */
    /* JADX WARN: Code duplicated, block: B:65:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:68:0x00df A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:69:0x00e1  */
    /* JADX WARN: Code duplicated, block: B:71:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:74:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:75:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:79:0x0100 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:80:0x0102  */
    /* JADX WARN: Code duplicated, block: B:81:0x0107  */
    /* JADX WARN: Code duplicated, block: B:84:0x010e  */
    /* JADX WARN: Code duplicated, block: B:85:0x0115  */
    /* JADX WARN: Code duplicated, block: B:88:0x011c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:89:0x011e  */
    /* JADX WARN: Code duplicated, block: B:91:0x0125  */
    /* JADX WARN: Code duplicated, block: B:94:0x012e  */
    /* JADX WARN: Code duplicated, block: B:95:0x0135  */
    /* JADX WARN: Code duplicated, block: B:99:0x013e A[DONT_INVERT] */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        long j3;
        long j4;
        long j5;
        int iQ;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        List<h6y> list;
        String str6;
        String str7;
        String str8;
        String str9;
        zb zbVar;
        mtk mtkVarH0;
        Integer num;
        mtk mtkVar;
        mgl mglVar;
        mgl mglVar2;
        mtk mtkVar2;
        mgl mglVar3;
        mgl mglVar4;
        mtk mtkVar3;
        synchronized (this) {
            j = this.N;
            this.N = 0L;
        }
        i60 i60Var = this.y;
        EditProfileFragment editProfileFragment = this.z;
        if ((12287 & j) != 0) {
            if ((j & 10241) == 0) {
                str3 = null;
            } else {
                mtk mtkVar4 = i60Var != null ? (mtk) i60Var.c : null;
                t(0, mtkVar4);
                if (mtkVar4 != null) {
                    str3 = (String) mtkVar4.d();
                } else {
                    str3 = null;
                }
            }
            if ((j & 10242) == 0) {
                str = null;
            } else {
                mgl mglVar5 = i60Var != null ? (mgl) i60Var.b : null;
                t(1, mglVar5);
                if (mglVar5 != null) {
                    str = (String) mglVar5.d();
                } else {
                    str = null;
                }
            }
            if ((j & 10244) != 0) {
                mtk mtkVar5 = i60Var != null ? (mtk) i60Var.k : null;
                j3 = 11264;
                t(2, mtkVar5);
                str2 = mtkVar5 != null ? (String) mtkVar5.d() : null;
                if ((j & 10248) == 0) {
                    str5 = null;
                } else {
                    if (i60Var != null) {
                        mtkVar3 = (mtk) i60Var.j;
                    } else {
                        mtkVar3 = null;
                    }
                    t(3, mtkVar3);
                    if (mtkVar3 != null) {
                        str5 = (String) mtkVar3.d();
                    } else {
                        str5 = null;
                    }
                }
                if ((j & 10256) != 0) {
                    if (i60Var != null) {
                        mglVar4 = (mgl) i60Var.g;
                    } else {
                        mglVar4 = null;
                    }
                    j4 = 10752;
                    t(4, mglVar4);
                    list = mglVar4 != null ? (List) mglVar4.d() : null;
                    if ((j & 10272) == 0) {
                        str6 = null;
                    } else {
                        if (i60Var != null) {
                            mglVar3 = (mgl) i60Var.d;
                        } else {
                            mglVar3 = null;
                        }
                        t(5, mglVar3);
                        if (mglVar3 != null) {
                            str6 = (String) mglVar3.d();
                        } else {
                            str6 = null;
                        }
                    }
                    if ((j & 10304) != 0) {
                        if (i60Var != null) {
                            mtkVar2 = (mtk) i60Var.h;
                        } else {
                            mtkVar2 = null;
                        }
                        j5 = 10496;
                        t(6, mtkVar2);
                        str7 = mtkVar2 != null ? (String) mtkVar2.d() : null;
                        if ((j & 10368) == 0) {
                            str8 = null;
                        } else {
                            if (i60Var != null) {
                                mglVar2 = (mgl) i60Var.e;
                            } else {
                                mglVar2 = null;
                            }
                            t(7, mglVar2);
                            if (mglVar2 != null) {
                                str8 = (String) mglVar2.d();
                            } else {
                                str8 = null;
                            }
                        }
                        if ((j & j5) != 0) {
                            if (i60Var != null) {
                                mglVar = (mgl) i60Var.f;
                            } else {
                                mglVar = null;
                            }
                            j2 = 10368;
                            t(8, mglVar);
                            str9 = mglVar != null ? (String) mglVar.d() : null;
                            if ((j & j4) == 0) {
                                str4 = null;
                            } else {
                                if (i60Var != null) {
                                    mtkVar = (mtk) i60Var.i;
                                } else {
                                    mtkVar = null;
                                }
                                t(9, mtkVar);
                                if (mtkVar != null) {
                                    str4 = (String) mtkVar.d();
                                } else {
                                    str4 = null;
                                }
                            }
                            if ((j & j3) != 0) {
                                if (i60Var != null) {
                                    mtkVarH0 = ln1.H0((mtk) i60Var.l);
                                } else {
                                    mtkVarH0 = null;
                                }
                                t(10, mtkVarH0);
                                if (mtkVarH0 != null) {
                                    num = (Integer) mtkVarH0.d();
                                } else {
                                    num = null;
                                }
                                iQ = ek20.q(num);
                            } else {
                                iQ = 0;
                            }
                        } else {
                            j2 = 10368;
                        }
                        if ((j & j4) == 0) {
                            str4 = null;
                        } else {
                            if (i60Var != null) {
                                mtkVar = (mtk) i60Var.i;
                            } else {
                                mtkVar = null;
                            }
                            t(9, mtkVar);
                            if (mtkVar != null) {
                                str4 = (String) mtkVar.d();
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j & j3) != 0) {
                            if (i60Var != null) {
                                mtkVarH0 = ln1.H0((mtk) i60Var.l);
                            } else {
                                mtkVarH0 = null;
                            }
                            t(10, mtkVarH0);
                            if (mtkVarH0 != null) {
                                num = (Integer) mtkVarH0.d();
                            } else {
                                num = null;
                            }
                            iQ = ek20.q(num);
                        } else {
                            iQ = 0;
                        }
                    } else {
                        j5 = 10496;
                    }
                    if ((j & 10368) == 0) {
                        str8 = null;
                    } else {
                        if (i60Var != null) {
                            mglVar2 = (mgl) i60Var.e;
                        } else {
                            mglVar2 = null;
                        }
                        t(7, mglVar2);
                        if (mglVar2 != null) {
                            str8 = (String) mglVar2.d();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j & j5) != 0) {
                        if (i60Var != null) {
                            mglVar = (mgl) i60Var.f;
                        } else {
                            mglVar = null;
                        }
                        j2 = 10368;
                        t(8, mglVar);
                        if (mglVar != null) {
                        }
                        if ((j & j4) == 0) {
                            str4 = null;
                        } else {
                            if (i60Var != null) {
                                mtkVar = (mtk) i60Var.i;
                            } else {
                                mtkVar = null;
                            }
                            t(9, mtkVar);
                            if (mtkVar != null) {
                                str4 = (String) mtkVar.d();
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j & j3) != 0) {
                            if (i60Var != null) {
                                mtkVarH0 = ln1.H0((mtk) i60Var.l);
                            } else {
                                mtkVarH0 = null;
                            }
                            t(10, mtkVarH0);
                            if (mtkVarH0 != null) {
                                num = (Integer) mtkVarH0.d();
                            } else {
                                num = null;
                            }
                            iQ = ek20.q(num);
                        } else {
                            iQ = 0;
                        }
                    } else {
                        j2 = 10368;
                    }
                    if ((j & j4) == 0) {
                        str4 = null;
                    } else {
                        if (i60Var != null) {
                            mtkVar = (mtk) i60Var.i;
                        } else {
                            mtkVar = null;
                        }
                        t(9, mtkVar);
                        if (mtkVar != null) {
                            str4 = (String) mtkVar.d();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j & j3) != 0) {
                        if (i60Var != null) {
                            mtkVarH0 = ln1.H0((mtk) i60Var.l);
                        } else {
                            mtkVarH0 = null;
                        }
                        t(10, mtkVarH0);
                        if (mtkVarH0 != null) {
                            num = (Integer) mtkVarH0.d();
                        } else {
                            num = null;
                        }
                        iQ = ek20.q(num);
                    } else {
                        iQ = 0;
                    }
                } else {
                    j4 = 10752;
                }
                if ((j & 10272) == 0) {
                    str6 = null;
                } else {
                    if (i60Var != null) {
                        mglVar3 = (mgl) i60Var.d;
                    } else {
                        mglVar3 = null;
                    }
                    t(5, mglVar3);
                    if (mglVar3 != null) {
                        str6 = (String) mglVar3.d();
                    } else {
                        str6 = null;
                    }
                }
                if ((j & 10304) != 0) {
                    if (i60Var != null) {
                        mtkVar2 = (mtk) i60Var.h;
                    } else {
                        mtkVar2 = null;
                    }
                    j5 = 10496;
                    t(6, mtkVar2);
                    if (mtkVar2 != null) {
                    }
                    if ((j & 10368) == 0) {
                        str8 = null;
                    } else {
                        if (i60Var != null) {
                            mglVar2 = (mgl) i60Var.e;
                        } else {
                            mglVar2 = null;
                        }
                        t(7, mglVar2);
                        if (mglVar2 != null) {
                            str8 = (String) mglVar2.d();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j & j5) != 0) {
                        if (i60Var != null) {
                            mglVar = (mgl) i60Var.f;
                        } else {
                            mglVar = null;
                        }
                        j2 = 10368;
                        t(8, mglVar);
                        if (mglVar != null) {
                        }
                        if ((j & j4) == 0) {
                            str4 = null;
                        } else {
                            if (i60Var != null) {
                                mtkVar = (mtk) i60Var.i;
                            } else {
                                mtkVar = null;
                            }
                            t(9, mtkVar);
                            if (mtkVar != null) {
                                str4 = (String) mtkVar.d();
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j & j3) != 0) {
                            if (i60Var != null) {
                                mtkVarH0 = ln1.H0((mtk) i60Var.l);
                            } else {
                                mtkVarH0 = null;
                            }
                            t(10, mtkVarH0);
                            if (mtkVarH0 != null) {
                                num = (Integer) mtkVarH0.d();
                            } else {
                                num = null;
                            }
                            iQ = ek20.q(num);
                        } else {
                            iQ = 0;
                        }
                    } else {
                        j2 = 10368;
                    }
                    if ((j & j4) == 0) {
                        str4 = null;
                    } else {
                        if (i60Var != null) {
                            mtkVar = (mtk) i60Var.i;
                        } else {
                            mtkVar = null;
                        }
                        t(9, mtkVar);
                        if (mtkVar != null) {
                            str4 = (String) mtkVar.d();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j & j3) != 0) {
                        if (i60Var != null) {
                            mtkVarH0 = ln1.H0((mtk) i60Var.l);
                        } else {
                            mtkVarH0 = null;
                        }
                        t(10, mtkVarH0);
                        if (mtkVarH0 != null) {
                            num = (Integer) mtkVarH0.d();
                        } else {
                            num = null;
                        }
                        iQ = ek20.q(num);
                    } else {
                        iQ = 0;
                    }
                } else {
                    j5 = 10496;
                }
                if ((j & 10368) == 0) {
                    str8 = null;
                } else {
                    if (i60Var != null) {
                        mglVar2 = (mgl) i60Var.e;
                    } else {
                        mglVar2 = null;
                    }
                    t(7, mglVar2);
                    if (mglVar2 != null) {
                        str8 = (String) mglVar2.d();
                    } else {
                        str8 = null;
                    }
                }
                if ((j & j5) != 0) {
                    if (i60Var != null) {
                        mglVar = (mgl) i60Var.f;
                    } else {
                        mglVar = null;
                    }
                    j2 = 10368;
                    t(8, mglVar);
                    if (mglVar != null) {
                    }
                    if ((j & j4) == 0) {
                        str4 = null;
                    } else {
                        if (i60Var != null) {
                            mtkVar = (mtk) i60Var.i;
                        } else {
                            mtkVar = null;
                        }
                        t(9, mtkVar);
                        if (mtkVar != null) {
                            str4 = (String) mtkVar.d();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j & j3) != 0) {
                        if (i60Var != null) {
                            mtkVarH0 = ln1.H0((mtk) i60Var.l);
                        } else {
                            mtkVarH0 = null;
                        }
                        t(10, mtkVarH0);
                        if (mtkVarH0 != null) {
                            num = (Integer) mtkVarH0.d();
                        } else {
                            num = null;
                        }
                        iQ = ek20.q(num);
                    } else {
                        iQ = 0;
                    }
                } else {
                    j2 = 10368;
                }
                if ((j & j4) == 0) {
                    str4 = null;
                } else {
                    if (i60Var != null) {
                        mtkVar = (mtk) i60Var.i;
                    } else {
                        mtkVar = null;
                    }
                    t(9, mtkVar);
                    if (mtkVar != null) {
                        str4 = (String) mtkVar.d();
                    } else {
                        str4 = null;
                    }
                }
                if ((j & j3) != 0) {
                    if (i60Var != null) {
                        mtkVarH0 = ln1.H0((mtk) i60Var.l);
                    } else {
                        mtkVarH0 = null;
                    }
                    t(10, mtkVarH0);
                    if (mtkVarH0 != null) {
                        num = (Integer) mtkVarH0.d();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                } else {
                    iQ = 0;
                }
            } else {
                j3 = 11264;
            }
            if ((j & 10248) == 0) {
                str5 = null;
            } else {
                if (i60Var != null) {
                    mtkVar3 = (mtk) i60Var.j;
                } else {
                    mtkVar3 = null;
                }
                t(3, mtkVar3);
                if (mtkVar3 != null) {
                    str5 = (String) mtkVar3.d();
                } else {
                    str5 = null;
                }
            }
            if ((j & 10256) != 0) {
                if (i60Var != null) {
                    mglVar4 = (mgl) i60Var.g;
                } else {
                    mglVar4 = null;
                }
                j4 = 10752;
                t(4, mglVar4);
                if (mglVar4 != null) {
                }
                if ((j & 10272) == 0) {
                    str6 = null;
                } else {
                    if (i60Var != null) {
                        mglVar3 = (mgl) i60Var.d;
                    } else {
                        mglVar3 = null;
                    }
                    t(5, mglVar3);
                    if (mglVar3 != null) {
                        str6 = (String) mglVar3.d();
                    } else {
                        str6 = null;
                    }
                }
                if ((j & 10304) != 0) {
                    if (i60Var != null) {
                        mtkVar2 = (mtk) i60Var.h;
                    } else {
                        mtkVar2 = null;
                    }
                    j5 = 10496;
                    t(6, mtkVar2);
                    if (mtkVar2 != null) {
                    }
                    if ((j & 10368) == 0) {
                        str8 = null;
                    } else {
                        if (i60Var != null) {
                            mglVar2 = (mgl) i60Var.e;
                        } else {
                            mglVar2 = null;
                        }
                        t(7, mglVar2);
                        if (mglVar2 != null) {
                            str8 = (String) mglVar2.d();
                        } else {
                            str8 = null;
                        }
                    }
                    if ((j & j5) != 0) {
                        if (i60Var != null) {
                            mglVar = (mgl) i60Var.f;
                        } else {
                            mglVar = null;
                        }
                        j2 = 10368;
                        t(8, mglVar);
                        if (mglVar != null) {
                        }
                        if ((j & j4) == 0) {
                            str4 = null;
                        } else {
                            if (i60Var != null) {
                                mtkVar = (mtk) i60Var.i;
                            } else {
                                mtkVar = null;
                            }
                            t(9, mtkVar);
                            if (mtkVar != null) {
                                str4 = (String) mtkVar.d();
                            } else {
                                str4 = null;
                            }
                        }
                        if ((j & j3) != 0) {
                            if (i60Var != null) {
                                mtkVarH0 = ln1.H0((mtk) i60Var.l);
                            } else {
                                mtkVarH0 = null;
                            }
                            t(10, mtkVarH0);
                            if (mtkVarH0 != null) {
                                num = (Integer) mtkVarH0.d();
                            } else {
                                num = null;
                            }
                            iQ = ek20.q(num);
                        } else {
                            iQ = 0;
                        }
                    } else {
                        j2 = 10368;
                    }
                    if ((j & j4) == 0) {
                        str4 = null;
                    } else {
                        if (i60Var != null) {
                            mtkVar = (mtk) i60Var.i;
                        } else {
                            mtkVar = null;
                        }
                        t(9, mtkVar);
                        if (mtkVar != null) {
                            str4 = (String) mtkVar.d();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j & j3) != 0) {
                        if (i60Var != null) {
                            mtkVarH0 = ln1.H0((mtk) i60Var.l);
                        } else {
                            mtkVarH0 = null;
                        }
                        t(10, mtkVarH0);
                        if (mtkVarH0 != null) {
                            num = (Integer) mtkVarH0.d();
                        } else {
                            num = null;
                        }
                        iQ = ek20.q(num);
                    } else {
                        iQ = 0;
                    }
                } else {
                    j5 = 10496;
                }
                if ((j & 10368) == 0) {
                    str8 = null;
                } else {
                    if (i60Var != null) {
                        mglVar2 = (mgl) i60Var.e;
                    } else {
                        mglVar2 = null;
                    }
                    t(7, mglVar2);
                    if (mglVar2 != null) {
                        str8 = (String) mglVar2.d();
                    } else {
                        str8 = null;
                    }
                }
                if ((j & j5) != 0) {
                    if (i60Var != null) {
                        mglVar = (mgl) i60Var.f;
                    } else {
                        mglVar = null;
                    }
                    j2 = 10368;
                    t(8, mglVar);
                    if (mglVar != null) {
                    }
                    if ((j & j4) == 0) {
                        str4 = null;
                    } else {
                        if (i60Var != null) {
                            mtkVar = (mtk) i60Var.i;
                        } else {
                            mtkVar = null;
                        }
                        t(9, mtkVar);
                        if (mtkVar != null) {
                            str4 = (String) mtkVar.d();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j & j3) != 0) {
                        if (i60Var != null) {
                            mtkVarH0 = ln1.H0((mtk) i60Var.l);
                        } else {
                            mtkVarH0 = null;
                        }
                        t(10, mtkVarH0);
                        if (mtkVarH0 != null) {
                            num = (Integer) mtkVarH0.d();
                        } else {
                            num = null;
                        }
                        iQ = ek20.q(num);
                    } else {
                        iQ = 0;
                    }
                } else {
                    j2 = 10368;
                }
                if ((j & j4) == 0) {
                    str4 = null;
                } else {
                    if (i60Var != null) {
                        mtkVar = (mtk) i60Var.i;
                    } else {
                        mtkVar = null;
                    }
                    t(9, mtkVar);
                    if (mtkVar != null) {
                        str4 = (String) mtkVar.d();
                    } else {
                        str4 = null;
                    }
                }
                if ((j & j3) != 0) {
                    if (i60Var != null) {
                        mtkVarH0 = ln1.H0((mtk) i60Var.l);
                    } else {
                        mtkVarH0 = null;
                    }
                    t(10, mtkVarH0);
                    if (mtkVarH0 != null) {
                        num = (Integer) mtkVarH0.d();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                } else {
                    iQ = 0;
                }
            } else {
                j4 = 10752;
            }
            if ((j & 10272) == 0) {
                str6 = null;
            } else {
                if (i60Var != null) {
                    mglVar3 = (mgl) i60Var.d;
                } else {
                    mglVar3 = null;
                }
                t(5, mglVar3);
                if (mglVar3 != null) {
                    str6 = (String) mglVar3.d();
                } else {
                    str6 = null;
                }
            }
            if ((j & 10304) != 0) {
                if (i60Var != null) {
                    mtkVar2 = (mtk) i60Var.h;
                } else {
                    mtkVar2 = null;
                }
                j5 = 10496;
                t(6, mtkVar2);
                if (mtkVar2 != null) {
                }
                if ((j & 10368) == 0) {
                    str8 = null;
                } else {
                    if (i60Var != null) {
                        mglVar2 = (mgl) i60Var.e;
                    } else {
                        mglVar2 = null;
                    }
                    t(7, mglVar2);
                    if (mglVar2 != null) {
                        str8 = (String) mglVar2.d();
                    } else {
                        str8 = null;
                    }
                }
                if ((j & j5) != 0) {
                    if (i60Var != null) {
                        mglVar = (mgl) i60Var.f;
                    } else {
                        mglVar = null;
                    }
                    j2 = 10368;
                    t(8, mglVar);
                    if (mglVar != null) {
                    }
                    if ((j & j4) == 0) {
                        str4 = null;
                    } else {
                        if (i60Var != null) {
                            mtkVar = (mtk) i60Var.i;
                        } else {
                            mtkVar = null;
                        }
                        t(9, mtkVar);
                        if (mtkVar != null) {
                            str4 = (String) mtkVar.d();
                        } else {
                            str4 = null;
                        }
                    }
                    if ((j & j3) != 0) {
                        if (i60Var != null) {
                            mtkVarH0 = ln1.H0((mtk) i60Var.l);
                        } else {
                            mtkVarH0 = null;
                        }
                        t(10, mtkVarH0);
                        if (mtkVarH0 != null) {
                            num = (Integer) mtkVarH0.d();
                        } else {
                            num = null;
                        }
                        iQ = ek20.q(num);
                    } else {
                        iQ = 0;
                    }
                } else {
                    j2 = 10368;
                }
                if ((j & j4) == 0) {
                    str4 = null;
                } else {
                    if (i60Var != null) {
                        mtkVar = (mtk) i60Var.i;
                    } else {
                        mtkVar = null;
                    }
                    t(9, mtkVar);
                    if (mtkVar != null) {
                        str4 = (String) mtkVar.d();
                    } else {
                        str4 = null;
                    }
                }
                if ((j & j3) != 0) {
                    if (i60Var != null) {
                        mtkVarH0 = ln1.H0((mtk) i60Var.l);
                    } else {
                        mtkVarH0 = null;
                    }
                    t(10, mtkVarH0);
                    if (mtkVarH0 != null) {
                        num = (Integer) mtkVarH0.d();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                } else {
                    iQ = 0;
                }
            } else {
                j5 = 10496;
            }
            if ((j & 10368) == 0) {
                str8 = null;
            } else {
                if (i60Var != null) {
                    mglVar2 = (mgl) i60Var.e;
                } else {
                    mglVar2 = null;
                }
                t(7, mglVar2);
                if (mglVar2 != null) {
                    str8 = (String) mglVar2.d();
                } else {
                    str8 = null;
                }
            }
            if ((j & j5) != 0) {
                if (i60Var != null) {
                    mglVar = (mgl) i60Var.f;
                } else {
                    mglVar = null;
                }
                j2 = 10368;
                t(8, mglVar);
                if (mglVar != null) {
                }
                if ((j & j4) == 0) {
                    str4 = null;
                } else {
                    if (i60Var != null) {
                        mtkVar = (mtk) i60Var.i;
                    } else {
                        mtkVar = null;
                    }
                    t(9, mtkVar);
                    if (mtkVar != null) {
                        str4 = (String) mtkVar.d();
                    } else {
                        str4 = null;
                    }
                }
                if ((j & j3) != 0) {
                    if (i60Var != null) {
                        mtkVarH0 = ln1.H0((mtk) i60Var.l);
                    } else {
                        mtkVarH0 = null;
                    }
                    t(10, mtkVarH0);
                    if (mtkVarH0 != null) {
                        num = (Integer) mtkVarH0.d();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                } else {
                    iQ = 0;
                }
            } else {
                j2 = 10368;
            }
            if ((j & j4) == 0) {
                str4 = null;
            } else {
                if (i60Var != null) {
                    mtkVar = (mtk) i60Var.i;
                } else {
                    mtkVar = null;
                }
                t(9, mtkVar);
                if (mtkVar != null) {
                    str4 = (String) mtkVar.d();
                } else {
                    str4 = null;
                }
            }
            if ((j & j3) != 0) {
                if (i60Var != null) {
                    mtkVarH0 = ln1.H0((mtk) i60Var.l);
                } else {
                    mtkVarH0 = null;
                }
                t(10, mtkVarH0);
                if (mtkVarH0 != null) {
                    num = (Integer) mtkVarH0.d();
                } else {
                    num = null;
                }
                iQ = ek20.q(num);
            } else {
                iQ = 0;
            }
        } else {
            j2 = 10368;
            j3 = 11264;
            j4 = 10752;
            j5 = 10496;
            iQ = 0;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            list = null;
            str6 = null;
            str7 = null;
            str8 = null;
            str9 = null;
        }
        long j6 = j & 12288;
        if (j6 == 0 || editProfileFragment == null) {
            zbVar = null;
        } else {
            zbVar = this.H;
            if (zbVar == null) {
                zbVar = new zb((byte) 5);
                this.H = zbVar;
            }
            zbVar.c = editProfileFragment;
        }
        if ((j & 10248) != 0) {
            c8j.g0(this.B, str5);
        }
        if ((j & 10256) != 0) {
            TagCloud tagCloud = this.C;
            tagCloud.getClass();
            if (list != null) {
                tagCloud.setTags(list);
            }
        }
        if ((j & 8192) != 0) {
            TagCloud tagCloud2 = this.C;
            z340 z340Var = this.I;
            tagCloud2.getClass();
            z340Var.getClass();
            tagCloud2.setTagsChangedListener(new ykg(z340Var, (byte) 29));
            x9j.b0(this.s, this.J);
            x9j.b0(this.t, this.K);
            x9j.b0(this.u, this.L);
            x9j.b0(this.v, this.M);
        }
        if ((j & 10244) != 0) {
            c8j.g0(this.D, str2);
        }
        if ((j & j4) != 0) {
            c8j.g0(this.E, str4);
        }
        if ((j & 10241) != 0) {
            c8j.g0(this.F, str3);
        }
        if (j6 != 0) {
            this.G.setOnClickListener(zbVar);
        }
        if ((j & 10304) != 0) {
            x9j.a0(this.G, str7);
        }
        if ((j & j2) != 0) {
            x9j.a0(this.s, str8);
        }
        if ((j & 10242) != 0) {
            x9j.a0(this.t, str);
        }
        if ((j & 10272) != 0) {
            x9j.a0(this.u, str6);
        }
        if ((j & j5) != 0) {
            x9j.a0(this.v, str9);
        }
        if ((j & j3) != 0) {
            this.w.setVisibility(iQ);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.N != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.N = 8192L;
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
                    this.N |= 1;
                    break;
                }
                return true;
            case 1:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 2;
                    break;
                }
                return true;
            case 2:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                    break;
                }
                return true;
            case 3:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 8;
                    break;
                }
                return true;
            case 4:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 16;
                    break;
                }
                return true;
            case 5:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 32;
                    break;
                }
                return true;
            case 6:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 64;
                    break;
                }
                return true;
            case 7:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 128;
                    break;
                }
                return true;
            case 8:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 256;
                    break;
                }
                return true;
            case 9:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 512;
                    break;
                }
                return true;
            case 10:
                if (i2 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= FileSize.KB_COEFFICIENT;
                    break;
                }
                return true;
            default:
                return false;
        }
    }
}
