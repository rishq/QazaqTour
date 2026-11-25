package defpackage;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import androidx.core.widget.NestedScrollView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.denali.view.DenaliButtonFlatMedium;
import com.qazaqtour.progresstrackerwidget.ProgressTrackerCompose;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class hyd extends ek20 implements o4o {
    public static final SparseIntArray A;
    public final TextView s;
    public final FrameLayout t;
    public final ProgressTrackerCompose u;
    public shu v;
    public final DenaliButtonFlatMedium w;
    public final q4o x;
    public final q4o y;
    public long z;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        A = sparseIntArray;
        sparseIntArray.put(R.id.drag_handle, 4);
        sparseIntArray.put(R.id.saveFlowContentFrame, 5);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hyd(View view) {
        super(null, view, 5);
        Object[] objArrL = ek20.l(view, 6, null, A);
        NestedScrollView nestedScrollView = (NestedScrollView) objArrL[0];
        TextView textView = (TextView) objArrL[2];
        FrameLayout frameLayout = (FrameLayout) objArrL[5];
        ProgressTrackerCompose progressTrackerCompose = (ProgressTrackerCompose) objArrL[1];
        this.s = textView;
        this.t = frameLayout;
        this.u = progressTrackerCompose;
        this.z = -1L;
        DenaliButtonFlatMedium denaliButtonFlatMedium = (DenaliButtonFlatMedium) objArrL[3];
        this.w = denaliButtonFlatMedium;
        denaliButtonFlatMedium.setTag(null);
        nestedScrollView.setTag(null);
        textView.setTag(null);
        progressTrackerCompose.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.x = new q4o(this, 2, (byte) 0);
        this.y = new q4o(this, 1, (byte) 0);
        j();
    }

    @Override // defpackage.o4o
    public final void a(int i) {
        shu shuVar;
        if (i != 1) {
            if (i == 2 && (shuVar = this.v) != null) {
                uq50.O(new ced(new w8b(new w8b(shuVar.o, (byte) 3), (byte) 1), new mhu(shuVar, null, (byte) 1), (byte) 2), a930.G(shuVar));
                Integer num = (Integer) shuVar.f.d();
                int iIntValue = num != null ? num.intValue() : 0;
                shuVar.m.k(new ohu(iIntValue, (jjt) shuVar.e.get(iIntValue)));
                return;
            }
            return;
        }
        shu shuVar2 = this.v;
        if (shuVar2 != null) {
            List list = shuVar2.e;
            mgl mglVar = shuVar2.m;
            mgl mglVar2 = shuVar2.f;
            Integer num2 = (Integer) mglVar2.d();
            if (num2 != null) {
                int iIntValue2 = num2.intValue();
                if (iIntValue2 == list.size() - 1) {
                    mglVar.k(new ohu(iIntValue2, (jjt) list.get(iIntValue2)));
                    return;
                }
                Integer num3 = (Integer) mglVar2.d();
                if (num3 != null) {
                    int iIntValue3 = num3.intValue();
                    shuVar2.c.b(new nit(false, fit.a((jjt) list.get(iIntValue3)), iIntValue3, shuVar2.d));
                    if ((list.get(iIntValue3) instanceof ejt) || (list.get(iIntValue3) instanceof cjt)) {
                        mglVar.k(nhu.a);
                    }
                    mglVar2.k(Integer.valueOf(iIntValue3 + 1));
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0036  */
    @Override // defpackage.ek20
    public final void d() {
        long j;
        long j2;
        boolean zR;
        boolean z;
        int i;
        List<? extends air> list;
        int iQ;
        int iQ2;
        boolean zR2;
        synchronized (this) {
            j = this.z;
            this.z = 0L;
        }
        shu shuVar = this.v;
        if ((127 & j) != 0) {
            if ((j & 97) == 0) {
                list = null;
            } else {
                mgl mglVar = shuVar != null ? shuVar.i : null;
                t(0, mglVar);
                if (mglVar != null) {
                    list = (List) mglVar.d();
                } else {
                    list = null;
                }
            }
            if ((j & 98) != 0) {
                mgl mglVar2 = shuVar != null ? shuVar.g : null;
                t(1, mglVar2);
                iQ2 = ek20.q(mglVar2 != null ? (Integer) mglVar2.d() : null);
            } else {
                iQ2 = 0;
            }
            if ((j & 100) != 0) {
                mtk mtkVar = shuVar != null ? shuVar.p : null;
                j2 = 112;
                t(2, mtkVar);
                zR2 = ek20.r(mtkVar != null ? (Boolean) mtkVar.d() : null);
            } else {
                j2 = 112;
                zR2 = false;
            }
            if ((j & 104) != 0) {
                mtk mtkVar2 = shuVar != null ? shuVar.l : null;
                t(3, mtkVar2);
                iQ = ek20.q(mtkVar2 != null ? (Integer) mtkVar2.d() : null);
            } else {
                iQ = 0;
            }
            if ((j & j2) != 0) {
                mgl mglVar3 = shuVar != null ? shuVar.k : null;
                t(4, mglVar3);
                zR = ek20.r(mglVar3 != null ? (Boolean) mglVar3.d() : null);
                boolean z2 = zR2;
                i = iQ2;
                z = z2;
            } else {
                boolean z3 = zR2;
                i = iQ2;
                z = z3;
                zR = false;
            }
        } else {
            j2 = 112;
            zR = false;
            z = false;
            i = 0;
            list = null;
            iQ = 0;
        }
        if ((j & 64) != 0) {
            this.w.setOnClickListener(this.x);
            this.s.setOnClickListener(this.y);
        }
        if ((j & 100) != 0) {
            z7j.V(this.w, z);
        }
        if ((j & j2) != 0) {
            this.s.setEnabled(zR);
        }
        if ((j & 104) != 0) {
            this.s.setText(iQ);
        }
        if ((j & 97) != 0) {
            ProgressTrackerCompose progressTrackerCompose = this.u;
            progressTrackerCompose.getClass();
            list.getClass();
            progressTrackerCompose.setProgressTrackerItems(list);
        }
        if ((j & 98) != 0) {
            ProgressTrackerCompose progressTrackerCompose2 = this.u;
            progressTrackerCompose2.getClass();
            progressTrackerCompose2.setSelectedIndex(i);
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
        if (i == 3) {
            if (i2 != 0) {
                return false;
            }
            synchronized (this) {
                this.z |= 8;
            }
            return true;
        }
        if (i != 4) {
            return false;
        }
        if (i2 != 0) {
            return false;
        }
        synchronized (this) {
            this.z |= 16;
        }
        return true;
    }
}
