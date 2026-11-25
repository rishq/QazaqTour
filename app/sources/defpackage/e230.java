package defpackage;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.e;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class e230 extends mpw {
    public nbo c;
    public nbo d;
    public int e;

    public static View g(e eVar, nbo nboVar) {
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
            nbo nboVar = this.d;
            if (nboVar == null || nboVar.a != eVar) {
                nboVar = new nbo(eVar, (byte) 0);
                this.d = nboVar;
            }
            iArr[0] = ((nboVar.c(view) / 2) + nboVar.e(view)) - ((nboVar.k() / 2) + nboVar.j());
        } else {
            iArr[0] = 0;
        }
        if (!eVar.p()) {
            iArr[1] = 0;
            return iArr;
        }
        nbo nboVar2 = this.c;
        if (nboVar2 == null || nboVar2.a != eVar) {
            nboVar2 = new nbo(eVar, (byte) 1);
            this.c = nboVar2;
        }
        iArr[1] = ((nboVar2.c(view) / 2) + nboVar2.e(view)) - ((nboVar2.k() / 2) + nboVar2.j());
        return iArr;
    }

    @Override // defpackage.mpw
    public final View d(e eVar) {
        if (eVar.p()) {
            nbo nboVar = this.c;
            if (nboVar == null || nboVar.a != eVar) {
                nboVar = new nbo(eVar, (byte) 1);
                this.c = nboVar;
            }
            return g(eVar, nboVar);
        }
        if (!eVar.o()) {
            return null;
        }
        nbo nboVar2 = this.d;
        if (nboVar2 == null || nboVar2.a != eVar) {
            nboVar2 = new nbo(eVar, (byte) 0);
            this.d = nboVar2;
        }
        return g(eVar, nboVar2);
    }

    @Override // defpackage.mpw
    public final int e(e eVar, int i, int i2) {
        int i3;
        if (eVar.o()) {
            int i4 = this.e;
            i3 = i < 0 ? i4 - 1 : i4 + 1;
        } else {
            i3 = -1;
        }
        if (eVar.p()) {
            int i5 = this.e;
            i3 = i2 < 0 ? i5 - 1 : i5 + 1;
        }
        RecyclerView recyclerView = eVar.c;
        c adapter = recyclerView != null ? recyclerView.getAdapter() : null;
        int iMin = Math.min((adapter != null ? adapter.getItemCount() : 0) - 1, Math.max(i3, 0));
        this.e = iMin;
        return iMin;
    }
}
