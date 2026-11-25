package androidx.recyclerview.widget;

import android.util.Log;
import android.view.View;
import defpackage.cq;
import defpackage.vjs;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class b {
    public final /* synthetic */ RecyclerView a;

    public b(RecyclerView recyclerView) {
        this.a = recyclerView;
    }

    public final void a(cq cqVar) {
        byte b = cqVar.a;
        RecyclerView recyclerView = this.a;
        if (b == 1) {
            recyclerView.o.f0(cqVar.b, cqVar.d);
            return;
        }
        if (b == 2) {
            recyclerView.o.i0(cqVar.b, cqVar.d);
        } else if (b == 4) {
            recyclerView.o.k0(recyclerView, cqVar.b, cqVar.d);
        } else {
            if (b != 8) {
                return;
            }
            recyclerView.o.h0(cqVar.b, cqVar.d);
        }
    }

    public final h b(int i) {
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.g.h();
        h hVar = null;
        for (int i2 = 0; i2 < iH; i2++) {
            h hVarN = RecyclerView.N(recyclerView.g.g(i2));
            if (hVarN != null && !hVarN.isRemoved() && hVarN.mPosition == i) {
                if (!recyclerView.g.c.contains(hVarN.itemView)) {
                    hVar = hVarN;
                    break;
                }
                hVar = hVarN;
            }
        }
        if (hVar != null) {
            if (!recyclerView.g.c.contains(hVar.itemView)) {
                return hVar;
            }
            if (RecyclerView.Z1) {
                Log.d("RecyclerView", "assuming view holder cannot be find because it is hidden");
            }
        }
        return null;
    }

    public final void c(int i, int i2, Object obj) {
        int i3;
        int i4;
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.g.h();
        int i5 = i2 + i;
        for (int i6 = 0; i6 < iH; i6++) {
            View viewG = recyclerView.g.g(i6);
            h hVarN = RecyclerView.N(viewG);
            if (hVarN != null && !hVarN.shouldIgnore() && (i4 = hVarN.mPosition) >= i && i4 < i5) {
                hVarN.addFlags(2);
                hVarN.addChangePayload(obj);
                ((vjs) viewG.getLayoutParams()).d = true;
            }
        }
        f fVar = recyclerView.d;
        ArrayList arrayList = fVar.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            h hVar = (h) arrayList.get(size);
            if (hVar != null && (i3 = hVar.mPosition) >= i && i3 < i5) {
                hVar.addFlags(2);
                fVar.g(size);
            }
        }
        recyclerView.J1 = true;
    }

    public final void d(int i, int i2) {
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.g.h();
        for (int i3 = 0; i3 < iH; i3++) {
            h hVarN = RecyclerView.N(recyclerView.g.g(i3));
            if (hVarN != null && !hVarN.shouldIgnore() && hVarN.mPosition >= i) {
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert attached child " + i3 + " holder " + hVarN + " now at position " + (hVarN.mPosition + i2));
                }
                hVarN.offsetPosition(i2, false);
                recyclerView.F1.f = true;
            }
        }
        ArrayList arrayList = recyclerView.d.c;
        int size = arrayList.size();
        for (int i4 = 0; i4 < size; i4++) {
            h hVar = (h) arrayList.get(i4);
            if (hVar != null && hVar.mPosition >= i) {
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "offsetPositionRecordsForInsert cached " + i4 + " holder " + hVar + " now at position " + (hVar.mPosition + i2));
                }
                hVar.offsetPosition(i2, false);
            }
        }
        recyclerView.requestLayout();
        recyclerView.I1 = true;
    }

    public final void e(int i, int i2) {
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        RecyclerView recyclerView = this.a;
        int iH = recyclerView.g.h();
        int i10 = -1;
        if (i < i2) {
            i4 = i;
            i3 = i2;
            i5 = -1;
        } else {
            i3 = i;
            i4 = i2;
            i5 = 1;
        }
        for (int i11 = 0; i11 < iH; i11++) {
            h hVarN = RecyclerView.N(recyclerView.g.g(i11));
            if (hVarN != null && (i9 = hVarN.mPosition) >= i4 && i9 <= i3) {
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove attached child " + i11 + " holder " + hVarN);
                }
                if (hVarN.mPosition == i) {
                    hVarN.offsetPosition(i2 - i, false);
                } else {
                    hVarN.offsetPosition(i5, false);
                }
                recyclerView.F1.f = true;
            }
        }
        ArrayList arrayList = recyclerView.d.c;
        if (i < i2) {
            i7 = i;
            i6 = i2;
        } else {
            i6 = i;
            i7 = i2;
            i10 = 1;
        }
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            h hVar = (h) arrayList.get(i12);
            if (hVar != null && (i8 = hVar.mPosition) >= i7 && i8 <= i6) {
                if (i8 == i) {
                    hVar.offsetPosition(i2 - i, false);
                } else {
                    hVar.offsetPosition(i10, false);
                }
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "offsetPositionRecordsForMove cached child " + i12 + " holder " + hVar);
                }
            }
        }
        recyclerView.requestLayout();
        recyclerView.I1 = true;
    }
}
