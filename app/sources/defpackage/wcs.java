package defpackage;

import android.view.View;
import android.widget.ImageView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailActivity;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wcs extends ek20 {
    public final ConstraintLayout s;
    public final ImageView t;
    public final ImageView u;
    public xcs v;
    public RecordingDetailActivity w;
    public vcs x;
    public vcs y;
    public long z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wcs(View view) {
        super(null, view, 4);
        Object[] objArrL = ek20.l(view, 3, null, null);
        ConstraintLayout constraintLayout = (ConstraintLayout) objArrL[0];
        ImageView imageView = (ImageView) objArrL[2];
        ImageView imageView2 = (ImageView) objArrL[1];
        this.s = constraintLayout;
        this.t = imageView;
        this.u = imageView2;
        this.z = -1L;
        constraintLayout.setTag(null);
        imageView.setTag(null);
        imageView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        j();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x0094 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:49:0x0099  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:57:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:58:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00be  */
    /* JADX WARN: Code duplicated, block: B:65:0x00c8  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        vcs vcsVar;
        vcs vcsVar2;
        long j2;
        boolean zR;
        float fFloatValue;
        float f;
        mgl mglVar;
        Float f2;
        mgl mglVar2;
        Integer num;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        RecordingDetailActivity recordingDetailActivity = this.w;
        xcs xcsVar = this.v;
        long j3 = 80 & j;
        byte b = 1;
        int iQ = 0;
        iQ = 0;
        if (j3 == 0 || recordingDetailActivity == null) {
            vcsVar = null;
            vcsVar2 = null;
        } else {
            vcsVar = this.x;
            if (vcsVar == null) {
                vcsVar = new vcs(b);
                this.x = vcsVar;
            }
            vcsVar.c = recordingDetailActivity;
            vcsVar2 = this.y;
            if (vcsVar2 == null) {
                vcsVar2 = new vcs(iQ == true ? (byte) 1 : (byte) 0);
                this.y = vcsVar2;
            }
            vcsVar2.c = recordingDetailActivity;
        }
        float fFloatValue2 = 0.0f;
        if ((111 & j) != 0) {
            if ((j & 97) != 0) {
                mgl mglVar3 = xcsVar != null ? xcsVar.f : null;
                t(0, mglVar3);
                zR = ek20.r(mglVar3 != null ? (Boolean) mglVar3.d() : null);
            } else {
                zR = false;
            }
            if ((j & 98) != 0) {
                j2 = 0;
                mgl mglVar4 = xcsVar != null ? xcsVar.d : null;
                t(1, mglVar4);
                Float f3 = mglVar4 != null ? (Float) mglVar4.d() : null;
                if (f3 != null) {
                    fFloatValue = f3.floatValue();
                }
                if ((j & 100) != j2) {
                    if (xcsVar != null) {
                        mglVar2 = xcsVar.c;
                    } else {
                        mglVar2 = null;
                    }
                    t(2, mglVar2);
                    if (mglVar2 != null) {
                        num = (Integer) mglVar2.d();
                    } else {
                        num = null;
                    }
                    iQ = ek20.q(num);
                }
                if ((j & 104) != j2) {
                    if (xcsVar != null) {
                        mglVar = xcsVar.e;
                    } else {
                        mglVar = null;
                    }
                    t(3, mglVar);
                    f2 = mglVar != null ? (Float) mglVar.d() : null;
                    if (f2 != null) {
                        fFloatValue2 = f2.floatValue();
                    }
                }
                f = fFloatValue2;
            } else {
                j2 = 0;
            }
            fFloatValue = 0.0f;
            if ((j & 100) != j2) {
                if (xcsVar != null) {
                    mglVar2 = xcsVar.c;
                } else {
                    mglVar2 = null;
                }
                t(2, mglVar2);
                if (mglVar2 != null) {
                    num = (Integer) mglVar2.d();
                } else {
                    num = null;
                }
                iQ = ek20.q(num);
            }
            if ((j & 104) != j2) {
                if (xcsVar != null) {
                    mglVar = xcsVar.e;
                } else {
                    mglVar = null;
                }
                t(3, mglVar);
                if (mglVar != null) {
                }
                if (f2 != null) {
                    fFloatValue2 = f2.floatValue();
                }
            }
            f = fFloatValue2;
        } else {
            j2 = 0;
            zR = false;
            fFloatValue = 0.0f;
            f = 0.0f;
        }
        if ((100 & j) != j2) {
            ConstraintLayout constraintLayout = this.s;
            constraintLayout.getClass();
            constraintLayout.setBackgroundColor(iQ);
        }
        if ((j & 98) != j2 && ek20.n >= 21) {
            this.s.setElevation(fFloatValue);
        }
        if ((j & 104) != j2 && ek20.n >= 21) {
            this.t.setElevation(f);
            this.u.setElevation(f);
        }
        if (j3 != 0) {
            this.t.setOnClickListener(vcsVar2);
            this.u.setOnClickListener(vcsVar);
        }
        if ((j & 97) != j2) {
            ImageView imageView = this.t;
            imageView.getClass();
            imageView.setSelected(zR);
        }
    }

    @Override // defpackage.ek20
    public final boolean h() {
        synchronized (this) {
            try {
                return this.z != 0;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.ek20
    public final void j() {
        synchronized (this) {
            this.z = 64L;
        }
        p();
    }

    @Override // defpackage.ek20
    public final boolean n(int i, int i2, Object obj) {
        if (i == 0) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 1;
            }
            return true;
        }
        if (i == 1) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 2;
            }
            return true;
        }
        if (i == 2) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 4;
            }
            return true;
        }
        if (i != 3) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 8;
        }
        return true;
    }

    public final void u(RecordingDetailActivity recordingDetailActivity) {
        this.w = recordingDetailActivity;
        synchronized (this) {
            this.z |= 16;
        }
        m(17);
        p();
    }
}
