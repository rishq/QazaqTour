package defpackage;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mbc extends zjs {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ mbc(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    @Override // defpackage.zjs
    public void a(RecyclerView recyclerView, int i) {
        switch (this.a) {
            case 1:
                j4y j4yVar = ((c55) this.b).e;
                boolean z = recyclerView.computeVerticalScrollOffset() == 0;
                boolean z2 = i != 0;
                ((nqw) j4yVar.b).setValue(Boolean.valueOf(z));
                ((nqw) j4yVar.c).setValue(Boolean.valueOf(z2));
                break;
        }
    }

    @Override // defpackage.zjs
    public final void b(RecyclerView recyclerView, int i, int i2) {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                nbc nbcVar = (nbc) obj;
                int iComputeHorizontalScrollOffset = recyclerView.computeHorizontalScrollOffset();
                int iComputeVerticalScrollOffset = recyclerView.computeVerticalScrollOffset();
                int i3 = nbcVar.a;
                int iComputeVerticalScrollRange = nbcVar.s.computeVerticalScrollRange();
                int i4 = nbcVar.r;
                nbcVar.t = iComputeVerticalScrollRange - i4 > 0 && i4 >= i3;
                int iComputeHorizontalScrollRange = nbcVar.s.computeHorizontalScrollRange();
                int i5 = nbcVar.q;
                boolean z = iComputeHorizontalScrollRange - i5 > 0 && i5 >= i3;
                nbcVar.u = z;
                boolean z2 = nbcVar.t;
                if (z2 || z) {
                    if (z2) {
                        float f = i4;
                        nbcVar.l = (int) ((((f / 2.0f) + iComputeVerticalScrollOffset) * f) / iComputeVerticalScrollRange);
                        nbcVar.k = Math.min(i4, (i4 * i4) / iComputeVerticalScrollRange);
                    }
                    if (nbcVar.u) {
                        float f2 = iComputeHorizontalScrollOffset;
                        float f3 = i5;
                        nbcVar.o = (int) ((((f3 / 2.0f) + f2) * f3) / iComputeHorizontalScrollRange);
                        nbcVar.n = Math.min(i5, (i5 * i5) / iComputeHorizontalScrollRange);
                    }
                    byte b2 = nbcVar.v;
                    if (b2 == 0 || b2 == 1) {
                        nbcVar.h(1);
                    }
                } else if (nbcVar.v != 0) {
                    nbcVar.h(0);
                }
                break;
            default:
                j4y j4yVar = ((c55) obj).e;
                boolean z3 = recyclerView.computeVerticalScrollOffset() == 0;
                boolean z4 = recyclerView.getScrollState() != 0;
                ((nqw) j4yVar.b).setValue(Boolean.valueOf(z3));
                ((nqw) j4yVar.c).setValue(Boolean.valueOf(z4));
                break;
        }
    }
}
