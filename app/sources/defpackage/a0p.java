package defpackage;

import android.graphics.PointF;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;
import ch.qos.logback.classic.Level;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class a0p extends mpw {
    public nbo c;
    public nbo d;

    public static int g(View view, nbo nboVar) {
        return ((nboVar.c(view) / 2) + nboVar.e(view)) - ((nboVar.k() / 2) + nboVar.j());
    }

    public static View h(e eVar, nbo nboVar) {
        int iG = eVar.G();
        View view = null;
        if (iG == 0) {
            return null;
        }
        int iK = (nboVar.k() / 2) + nboVar.j();
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < iG; i2++) {
            View viewF = eVar.F(i2);
            int iAbs = Math.abs(((nboVar.c(viewF) / 2) + nboVar.e(viewF)) - iK);
            if (iAbs < i) {
                view = viewF;
                i = iAbs;
            }
        }
        return view;
    }

    @Override // defpackage.mpw
    public final int[] b(e eVar, View view) {
        int[] iArr = new int[2];
        if (eVar.o()) {
            iArr[0] = g(view, i(eVar));
        } else {
            iArr[0] = 0;
        }
        if (eVar.p()) {
            iArr[1] = g(view, j(eVar));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // defpackage.mpw
    public final wci c(e eVar) {
        if (eVar instanceof eks) {
            return new zzo(this, this.a.getContext(), (byte) 0);
        }
        return null;
    }

    @Override // defpackage.mpw
    public View d(e eVar) {
        if (eVar.p()) {
            return h(eVar, j(eVar));
        }
        if (eVar.o()) {
            return h(eVar, i(eVar));
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.mpw
    public final int e(e eVar, int i, int i2) {
        PointF pointFA;
        RecyclerView recyclerView = eVar.c;
        c adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        boolean z = false;
        int itemCount = adapter != null ? adapter.getItemCount() : 0;
        if (itemCount != 0) {
            nbo nboVarJ = eVar.p() ? j(eVar) : eVar.o() ? i(eVar) : null;
            if (nboVarJ != null) {
                int iG = eVar.G();
                int i3 = Level.ALL_INT;
                int i4 = Integer.MAX_VALUE;
                View view = null;
                View view2 = null;
                for (int i5 = 0; i5 < iG; i5++) {
                    View viewF = eVar.F(i5);
                    if (viewF != null) {
                        int iG2 = g(viewF, nboVarJ);
                        if (iG2 <= 0 && iG2 > i3) {
                            view2 = viewF;
                            i3 = iG2;
                        }
                        if (iG2 >= 0 && iG2 < i4) {
                            view = viewF;
                            i4 = iG2;
                        }
                    }
                }
                boolean z2 = !eVar.o() ? i2 <= 0 : i <= 0;
                if (z2 && view != null) {
                    return e.O(view);
                }
                if (!z2 && view2 != null) {
                    return e.O(view2);
                }
                if (z2) {
                    view = view2;
                }
                if (view != null) {
                    int iO = e.O(view);
                    RecyclerView recyclerView2 = eVar.c;
                    c adapter2 = recyclerView2 != null ? recyclerView2.getAdapter() : null;
                    int itemCount2 = adapter2 != null ? adapter2.getItemCount() : 0;
                    if ((eVar instanceof eks) && (pointFA = ((eks) eVar).a(itemCount2 - 1)) != null && (pointFA.x < 0.0f || pointFA.y < 0.0f)) {
                        z = true;
                    }
                    int i6 = iO + (z == z2 ? -1 : 1);
                    if (i6 >= 0 && i6 < itemCount) {
                        return i6;
                    }
                }
            }
        }
        return -1;
    }

    public final nbo i(e eVar) {
        nbo nboVar = this.d;
        if (nboVar != null && nboVar.a == eVar) {
            return nboVar;
        }
        nbo nboVar2 = new nbo(eVar, (byte) 0);
        this.d = nboVar2;
        return nboVar2;
    }

    public final nbo j(e eVar) {
        nbo nboVar = this.c;
        if (nboVar != null && nboVar.a == eVar) {
            return nboVar;
        }
        nbo nboVar2 = new nbo(eVar, (byte) 1);
        this.c = nboVar2;
        return nboVar2;
    }
}
