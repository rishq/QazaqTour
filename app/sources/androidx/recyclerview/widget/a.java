package androidx.recyclerview.widget;

import android.os.Trace;
import defpackage.bde;
import defpackage.f6o;
import defpackage.fks;
import defpackage.k530;
import defpackage.sce;
import defpackage.w9z;
import java.util.ArrayList;
import java.util.Collections;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class a implements Runnable {
    public static final ThreadLocal f = new ThreadLocal();
    public static final f6o g = new f6o((byte) 4);
    public ArrayList b;
    public long c;
    public long d;
    public ArrayList e;

    public static h c(RecyclerView recyclerView, int i, long j) {
        int iH = recyclerView.g.h();
        for (int i2 = 0; i2 < iH; i2++) {
            h hVarN = RecyclerView.N(recyclerView.g.g(i2));
            if (hVarN.mPosition == i && !hVarN.isInvalid()) {
                return null;
            }
        }
        f fVar = recyclerView.d;
        try {
            recyclerView.X();
            h hVarK = fVar.k(i, j);
            if (hVarK != null) {
                if (!hVarK.isBound() || hVarK.isInvalid()) {
                    fVar.a(hVarK, false);
                } else {
                    fVar.h(hVarK.itemView);
                }
            }
            return hVarK;
        } finally {
            recyclerView.Y(false);
        }
    }

    public final void a(RecyclerView recyclerView, int i, int i2) {
        if (recyclerView.t) {
            if (RecyclerView.Y1 && !this.b.contains(recyclerView)) {
                k530.f("attempting to post unregistered view!");
                return;
            } else if (this.c == 0) {
                this.c = recyclerView.getNanoTime();
                recyclerView.post(this);
            }
        }
        sce sceVar = recyclerView.E1;
        sceVar.b = i;
        sceVar.c = i2;
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00ca  */
    public final void b(long j) {
        bde bdeVar;
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        bde bdeVar2;
        ArrayList arrayList = this.e;
        ArrayList arrayList2 = this.b;
        int size = arrayList2.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            RecyclerView recyclerView3 = (RecyclerView) arrayList2.get(i2);
            int windowVisibility = recyclerView3.getWindowVisibility();
            sce sceVar = recyclerView3.E1;
            if (windowVisibility == 0) {
                sceVar.c(recyclerView3, false);
                i += sceVar.d;
            }
        }
        arrayList.ensureCapacity(i);
        int i3 = 0;
        for (int i4 = 0; i4 < size; i4++) {
            RecyclerView recyclerView4 = (RecyclerView) arrayList2.get(i4);
            if (recyclerView4.getWindowVisibility() == 0) {
                sce sceVar2 = recyclerView4.E1;
                int iAbs = Math.abs(sceVar2.c) + Math.abs(sceVar2.b);
                for (int i5 = 0; i5 < sceVar2.d * 2; i5 += 2) {
                    if (i3 >= arrayList.size()) {
                        bdeVar2 = new bde();
                        arrayList.add(bdeVar2);
                    } else {
                        bdeVar2 = (bde) arrayList.get(i3);
                    }
                    int[] iArr = (int[]) sceVar2.e;
                    int i6 = iArr[i5 + 1];
                    bdeVar2.a = i6 <= iAbs;
                    bdeVar2.b = iAbs;
                    bdeVar2.c = i6;
                    bdeVar2.d = recyclerView4;
                    bdeVar2.e = iArr[i5];
                    i3++;
                }
            }
        }
        Collections.sort(arrayList, g);
        for (int i7 = 0; i7 < arrayList.size() && (recyclerView = (bdeVar = (bde) arrayList.get(i7)).d) != null; i7++) {
            h hVarC = c(recyclerView, bdeVar.e, bdeVar.a ? Long.MAX_VALUE : j);
            if (hVarC != null && hVarC.mNestedRecyclerView != null && hVarC.isBound() && !hVarC.isInvalid() && (recyclerView2 = hVarC.mNestedRecyclerView.get()) != null) {
                if (recyclerView2.E && recyclerView2.g.h() != 0) {
                    f fVar = recyclerView2.d;
                    d dVar = recyclerView2.N;
                    if (dVar != null) {
                        dVar.e();
                    }
                    e eVar = recyclerView2.o;
                    if (eVar != null) {
                        eVar.s0(fVar);
                        recyclerView2.o.t0(fVar);
                    }
                    fVar.a.clear();
                    fVar.f();
                }
                sce sceVar3 = recyclerView2.E1;
                sceVar3.c(recyclerView2, true);
                if (sceVar3.d != 0) {
                    try {
                        int i8 = w9z.a;
                        Trace.beginSection("RV Nested Prefetch");
                        fks fksVar = recyclerView2.F1;
                        c cVar = recyclerView2.n;
                        fksVar.d = (byte) 1;
                        fksVar.e = cVar.getItemCount();
                        fksVar.g = false;
                        fksVar.h = false;
                        fksVar.i = false;
                        for (int i9 = 0; i9 < sceVar3.d * 2; i9 += 2) {
                            c(recyclerView2, ((int[]) sceVar3.e)[i9], j);
                        }
                        Trace.endSection();
                    } catch (Throwable th) {
                        int i10 = w9z.a;
                        Trace.endSection();
                        throw th;
                    }
                }
            }
            bdeVar.a();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = this.b;
        try {
            int i = w9z.a;
            Trace.beginSection("RV Prefetch");
            if (!arrayList.isEmpty()) {
                int size = arrayList.size();
                long jMax = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    RecyclerView recyclerView = (RecyclerView) arrayList.get(i2);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    b(TimeUnit.MILLISECONDS.toNanos(jMax) + this.d);
                }
            }
            this.c = 0L;
        } finally {
            this.c = 0L;
            int i3 = w9z.a;
            Trace.endSection();
        }
    }
}
