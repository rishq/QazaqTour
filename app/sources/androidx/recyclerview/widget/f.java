package androidx.recyclerview.widget;

import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import defpackage.aks;
import defpackage.bks;
import defpackage.d6e;
import defpackage.ea20;
import defpackage.eo8;
import defpackage.fbu;
import defpackage.fks;
import defpackage.i1f;
import defpackage.jks;
import defpackage.k530;
import defpackage.kks;
import defpackage.l7;
import defpackage.m7;
import defpackage.o41;
import defpackage.rbc;
import defpackage.sce;
import defpackage.tj20;
import defpackage.uk4;
import defpackage.vjs;
import defpackage.vk4;
import defpackage.wg3;
import defpackage.xm;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class f {
    public final ArrayList a;
    public ArrayList b;
    public final ArrayList c;
    public final List d;
    public int e;
    public int f;
    public bks g;
    public final /* synthetic */ RecyclerView h;

    public f(RecyclerView recyclerView) {
        this.h = recyclerView;
        ArrayList arrayList = new ArrayList();
        this.a = arrayList;
        this.b = null;
        this.c = new ArrayList();
        this.d = Collections.unmodifiableList(arrayList);
        this.e = 2;
        this.f = 2;
    }

    public final void a(h hVar, boolean z) {
        RecyclerView.l(hVar);
        View view = hVar.itemView;
        RecyclerView recyclerView = this.h;
        kks kksVar = recyclerView.M1;
        if (kksVar != null) {
            m7 m7VarJ = kksVar.j();
            tj20.o(view, m7VarJ instanceof jks ? (m7) ((jks) m7VarJ).f.remove(view) : null);
        }
        if (z) {
            ArrayList arrayList = recyclerView.p;
            if (arrayList.size() > 0) {
                arrayList.get(0).getClass();
                rbc.f();
                return;
            }
            c cVar = recyclerView.n;
            if (cVar != null) {
                cVar.onViewRecycled(hVar);
            }
            if (recyclerView.F1 != null) {
                recyclerView.h.w(hVar);
            }
            if (RecyclerView.Z1) {
                Log.d("RecyclerView", "dispatchViewRecycled: " + hVar);
            }
        }
        hVar.mBindingAdapter = null;
        hVar.mOwnerRecyclerView = null;
        bks bksVarC = c();
        bksVarC.getClass();
        int itemViewType = hVar.getItemViewType();
        ArrayList arrayList2 = bksVarC.a(itemViewType).a;
        ((aks) bksVarC.a.get(itemViewType)).getClass();
        if (5 <= arrayList2.size()) {
            o41.g(hVar.itemView);
        } else if (RecyclerView.Y1 && arrayList2.contains(hVar)) {
            k530.l("this scrap item already exists");
        } else {
            hVar.resetInternal();
            arrayList2.add(hVar);
        }
    }

    public final int b(int i) {
        RecyclerView recyclerView = this.h;
        fks fksVar = recyclerView.F1;
        if (i >= 0 && i < fksVar.b()) {
            return !fksVar.g ? i : recyclerView.f.f(i, 0);
        }
        StringBuilder sbO = fbu.o(i, "invalid position ", ". State item count is ");
        sbO.append(fksVar.b());
        sbO.append(recyclerView.C());
        throw new IndexOutOfBoundsException(sbO.toString());
    }

    public final bks c() {
        if (this.g == null) {
            this.g = new bks();
            d();
        }
        return this.g;
    }

    public final void d() {
        RecyclerView recyclerView;
        c cVar;
        bks bksVar = this.g;
        if (bksVar == null || (cVar = (recyclerView = this.h).n) == null || !recyclerView.t) {
            return;
        }
        bksVar.c.add(cVar);
    }

    public final void e(c cVar, boolean z) {
        bks bksVar = this.g;
        if (bksVar != null) {
            SparseArray sparseArray = bksVar.a;
            Set set = bksVar.c;
            set.remove(cVar);
            if (set.size() != 0 || z) {
                return;
            }
            for (int i = 0; i < sparseArray.size(); i++) {
                ArrayList arrayList = ((aks) sparseArray.get(sparseArray.keyAt(i))).a;
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    o41.g(((h) arrayList.get(i2)).itemView);
                }
            }
        }
    }

    public final void f() {
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            g(size);
        }
        arrayList.clear();
        if (RecyclerView.e2) {
            sce sceVar = this.h.E1;
            int[] iArr = (int[]) sceVar.e;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            sceVar.d = 0;
        }
    }

    public final void g(int i) {
        if (RecyclerView.Z1) {
            Log.d("RecyclerView", "Recycling cached view at index " + i);
        }
        ArrayList arrayList = this.c;
        h hVar = (h) arrayList.get(i);
        if (RecyclerView.Z1) {
            Log.d("RecyclerView", "CachedViewHolder to be recycled: " + hVar);
        }
        a(hVar, true);
        arrayList.remove(i);
    }

    public final void h(View view) {
        h hVarN = RecyclerView.N(view);
        boolean zIsTmpDetached = hVarN.isTmpDetached();
        RecyclerView recyclerView = this.h;
        if (zIsTmpDetached) {
            recyclerView.removeDetachedView(view, false);
        }
        if (hVarN.isScrap()) {
            hVarN.unScrap();
        } else if (hVarN.wasReturnedFromScrap()) {
            hVarN.clearReturnedFromScrapFlag();
        }
        i(hVarN);
        if (recyclerView.N == null || hVarN.isRecyclable()) {
            return;
        }
        recyclerView.N.d(hVarN);
    }

    /* JADX WARN: Code duplicated, block: B:54:0x00b3  */
    /* JADX WARN: Code duplicated, block: B:56:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:58:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00d3 A[LOOP:2: B:57:0x00c6->B:61:0x00d3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d6 A[EDGE_INSN: B:87:0x00d6->B:62:0x00d6 BREAK  A[LOOP:1: B:53:0x00b1->B:60:0x00d0], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d6 A[EDGE_INSN: B:88:0x00d6->B:62:0x00d6 BREAK  A[LOOP:1: B:53:0x00b1->B:60:0x00d0, LOOP_LABEL: LOOP:1: B:53:0x00b1->B:60:0x00d0], SYNTHETIC] */
    public final void i(h hVar) {
        boolean z;
        int i;
        int i2;
        int i3;
        int i4;
        RecyclerView recyclerView = this.h;
        sce sceVar = recyclerView.E1;
        boolean z2 = false;
        boolean z3 = true;
        if (hVar.isScrap() || hVar.itemView.getParent() != null) {
            StringBuilder sb = new StringBuilder("Scrapped or attached views may not be recycled. isScrap:");
            sb.append(hVar.isScrap());
            sb.append(" isAttached:");
            sb.append(hVar.itemView.getParent() != null);
            sb.append(recyclerView.C());
            throw new IllegalArgumentException(sb.toString());
        }
        if (hVar.isTmpDetached()) {
            StringBuilder sb2 = new StringBuilder("Tmp detached view should be removed from RecyclerView before it can be recycled: ");
            sb2.append(hVar);
            wg3.q(sb2, recyclerView.C());
            return;
        }
        if (hVar.shouldIgnore()) {
            k530.l("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle.".concat(recyclerView.C()));
            return;
        }
        boolean zDoesTransientStatePreventRecycling = hVar.doesTransientStatePreventRecycling();
        c cVar = recyclerView.n;
        boolean z4 = cVar != null && zDoesTransientStatePreventRecycling && cVar.onFailedToRecycleView(hVar);
        boolean z5 = RecyclerView.Y1;
        ArrayList arrayList = this.c;
        if (z5 && arrayList.contains(hVar)) {
            StringBuilder sb3 = new StringBuilder("cached view received recycle internal? ");
            sb3.append(hVar);
            wg3.q(sb3, recyclerView.C());
            return;
        }
        if (z4 || hVar.isRecyclable()) {
            if (this.f <= 0 || hVar.hasAnyOfTheFlags(526)) {
                z = false;
            } else {
                int size = arrayList.size();
                if (size >= this.f && size > 0) {
                    g(0);
                    size--;
                }
                if (RecyclerView.e2 && size > 0) {
                    int i5 = hVar.mPosition;
                    if (((int[]) sceVar.e) != null) {
                        int i6 = sceVar.d * 2;
                        int i7 = 0;
                        while (true) {
                            if (i7 >= i6) {
                                i = size - 1;
                                loop1: while (i >= 0) {
                                    i2 = ((h) arrayList.get(i)).mPosition;
                                    if (((int[]) sceVar.e) != null) {
                                        break;
                                    }
                                    i3 = sceVar.d * 2;
                                    i4 = 0;
                                    while (true) {
                                        if (i4 < i3) {
                                            break loop1;
                                        } else if (((int[]) sceVar.e)[i4] == i2) {
                                            break;
                                        } else {
                                            i4 += 2;
                                        }
                                    }
                                    i--;
                                }
                                size = i + 1;
                            } else if (((int[]) sceVar.e)[i7] != i5) {
                                i7 += 2;
                            }
                        }
                    } else {
                        i = size - 1;
                        loop1: while (i >= 0) {
                            i2 = ((h) arrayList.get(i)).mPosition;
                            if (((int[]) sceVar.e) != null) {
                                break;
                                break;
                            }
                            i3 = sceVar.d * 2;
                            i4 = 0;
                            while (true) {
                                if (i4 < i3) {
                                    break loop1;
                                    break loop1;
                                } else if (((int[]) sceVar.e)[i4] == i2) {
                                    break;
                                } else {
                                    i4 += 2;
                                }
                            }
                            i--;
                        }
                        size = i + 1;
                    }
                }
                arrayList.add(size, hVar);
                z = true;
            }
            if (z) {
                z3 = false;
            } else {
                a(hVar, true);
            }
            z2 = z;
        } else {
            if (RecyclerView.Z1) {
                Log.d("RecyclerView", "trying to recycle a non-recycleable holder. Hopefully, it will re-visit here. We are still removing it from animation lists".concat(recyclerView.C()));
            }
            z3 = false;
        }
        recyclerView.h.w(hVar);
        if (z2 || z3 || !zDoesTransientStatePreventRecycling) {
            return;
        }
        o41.g(hVar.itemView);
        hVar.mBindingAdapter = null;
        hVar.mOwnerRecyclerView = null;
    }

    public final void j(View view) {
        d dVar;
        h hVarN = RecyclerView.N(view);
        boolean zHasAnyOfTheFlags = hVarN.hasAnyOfTheFlags(12);
        RecyclerView recyclerView = this.h;
        if (!zHasAnyOfTheFlags && hVarN.isUpdated() && (dVar = recyclerView.N) != null) {
            eo8 eo8Var = (eo8) dVar;
            if (hVarN.getUnmodifiedPayloads().isEmpty() && eo8Var.g && !hVarN.isInvalid()) {
                if (this.b == null) {
                    this.b = new ArrayList();
                }
                hVarN.setScrapContainer(this, true);
                this.b.add(hVarN);
                return;
            }
        }
        if (hVarN.isInvalid() && !hVarN.isRemoved() && !recyclerView.n.hasStableIds()) {
            k530.l("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool.".concat(recyclerView.C()));
        } else {
            hVarN.setScrapContainer(this, false);
            this.a.add(hVarN);
        }
    }

    /* JADX WARN: Code duplicated, block: B:190:0x0363 A[EDGE_INSN: B:190:0x0363->B:191:0x0364 BREAK  A[LOOP:4: B:185:0x034b->B:189:0x0360]] */
    /* JADX WARN: Code duplicated, block: B:255:0x048d  */
    /* JADX WARN: Code duplicated, block: B:257:0x0493  */
    /* JADX WARN: Code duplicated, block: B:258:0x04a5  */
    /* JADX WARN: Code duplicated, block: B:261:0x04ad  */
    /* JADX WARN: Code duplicated, block: B:265:0x04c8  */
    /* JADX WARN: Code duplicated, block: B:290:0x051f  */
    /* JADX WARN: Code duplicated, block: B:293:0x0525  */
    /* JADX WARN: Code duplicated, block: B:297:0x0530  */
    /* JADX WARN: Code duplicated, block: B:298:0x053c  */
    /* JADX WARN: Code duplicated, block: B:300:0x0542  */
    /* JADX WARN: Code duplicated, block: B:301:0x054e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0558  */
    /* JADX WARN: Code duplicated, block: B:35:0x007f A[EDGE_INSN: B:35:0x007f->B:36:0x0080 BREAK  A[LOOP:0: B:14:0x0023->B:20:0x003d]] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v36 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v46 */
    /* JADX WARN: Type inference failed for: r7v17 */
    /* JADX WARN: Type inference failed for: r7v18, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r9v18, types: [androidx.recyclerview.widget.f] */
    public final h k(int i, long j) {
        int i2;
        h hVarCreateViewHolder;
        int i3;
        h hVar;
        long j2;
        boolean z;
        int i4;
        long nanoTime;
        long j3;
        AccessibilityManager accessibilityManager;
        int i5;
        int i6;
        ViewGroup.LayoutParams layoutParams;
        vjs vjsVar;
        ?? r7;
        RecyclerView recyclerViewH;
        h hVar2;
        h hVar3;
        View view;
        ?? r6;
        int size;
        int iF;
        RecyclerView recyclerView = this.h;
        fks fksVar = recyclerView.F1;
        if (i < 0 || i >= fksVar.b()) {
            StringBuilder sbS = d6e.s(i, i, "Invalid item position ", "(", "). Item count:");
            sbS.append(fksVar.b());
            sbS.append(recyclerView.C());
            throw new IndexOutOfBoundsException(sbS.toString());
        }
        int i7 = 32;
        if (fksVar.g) {
            ArrayList arrayList = this.b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                int i8 = 0;
                while (true) {
                    if (i8 >= size) {
                        if (recyclerView.n.hasStableIds() && (iF = recyclerView.f.f(i, 0)) > 0 && iF < recyclerView.n.getItemCount()) {
                            long itemId = recyclerView.n.getItemId(iF);
                            int i9 = 0;
                            while (true) {
                                if (i9 >= size) {
                                    hVarCreateViewHolder = null;
                                    break;
                                }
                                h hVar4 = (h) this.b.get(i9);
                                if (!hVar4.wasReturnedFromScrap() && hVar4.getItemId() == itemId) {
                                    hVar4.addFlags(32);
                                    hVarCreateViewHolder = hVar4;
                                    break;
                                }
                                i9++;
                            }
                        } else {
                            hVarCreateViewHolder = null;
                            break;
                        }
                    } else {
                        hVarCreateViewHolder = (h) this.b.get(i8);
                        if (!hVarCreateViewHolder.wasReturnedFromScrap() && hVarCreateViewHolder.getLayoutPosition() == i) {
                            hVarCreateViewHolder.addFlags(32);
                            break;
                        }
                        i8++;
                    }
                }
            } else {
                hVarCreateViewHolder = null;
                break;
            }
            i2 = hVarCreateViewHolder != null ? 1 : 0;
        } else {
            i2 = 0;
            hVarCreateViewHolder = null;
        }
        ArrayList arrayList2 = this.a;
        ArrayList arrayList3 = this.c;
        if (hVarCreateViewHolder == null) {
            int size2 = arrayList2.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size2) {
                    i3 = 1;
                    ArrayList arrayList4 = recyclerView.g.c;
                    int size3 = arrayList4.size();
                    int i11 = 0;
                    while (true) {
                        if (i11 >= size3) {
                            hVar = null;
                            view = null;
                            break;
                        }
                        view = (View) arrayList4.get(i11);
                        h hVarN = RecyclerView.N(view);
                        hVar = null;
                        if (hVarN.getLayoutPosition() == i && !hVarN.isInvalid() && !hVarN.isRemoved()) {
                            break;
                        }
                        i11++;
                    }
                    if (view == null) {
                        int size4 = arrayList3.size();
                        int i12 = 0;
                        while (true) {
                            if (i12 >= size4) {
                                hVarCreateViewHolder = hVar;
                                break;
                            }
                            hVarCreateViewHolder = (h) arrayList3.get(i12);
                            if (!hVarCreateViewHolder.isInvalid() && hVarCreateViewHolder.getLayoutPosition() == i && !hVarCreateViewHolder.isAttachedToTransitionOverlay()) {
                                arrayList3.remove(i12);
                                if (!RecyclerView.Z1) {
                                    break;
                                }
                                Log.d("RecyclerView", "getScrapOrHiddenOrCachedHolderForPosition(" + i + ") found match in cache: " + hVarCreateViewHolder);
                                break;
                            }
                            i12++;
                        }
                    } else {
                        h hVarN2 = RecyclerView.N(view);
                        vk4 vk4Var = recyclerView.g;
                        uk4 uk4Var = vk4Var.b;
                        int iIndexOfChild = vk4Var.a.a.indexOfChild(view);
                        if (iIndexOfChild < 0) {
                            i1f.i(view, "view is not a child, cannot hide ");
                            return hVar;
                        }
                        if (!uk4Var.d(iIndexOfChild)) {
                            rbc.h(view, "trying to unhide a view that was not hidden");
                            return hVar;
                        }
                        uk4Var.a(iIndexOfChild);
                        vk4Var.k(view);
                        vk4 vk4Var2 = recyclerView.g;
                        uk4 uk4Var2 = vk4Var2.b;
                        int iIndexOfChild2 = vk4Var2.a.a.indexOfChild(view);
                        int iB = (iIndexOfChild2 == -1 || uk4Var2.d(iIndexOfChild2)) ? -1 : iIndexOfChild2 - uk4Var2.b(iIndexOfChild2);
                        if (iB == -1) {
                            StringBuilder sb = new StringBuilder("layout index should not be -1 after unhiding a view:");
                            sb.append(hVarN2);
                            ea20.l(sb, recyclerView.C());
                            return hVar;
                        }
                        recyclerView.g.c(iB);
                        j(view);
                        hVarN2.addFlags(8224);
                        hVarCreateViewHolder = hVarN2;
                        break;
                    }
                } else {
                    h hVar5 = (h) arrayList2.get(i10);
                    if (!hVar5.wasReturnedFromScrap()) {
                        i3 = 1;
                        if (hVar5.getLayoutPosition() == i && !hVar5.isInvalid() && (fksVar.g || !hVar5.isRemoved())) {
                            hVar5.addFlags(32);
                            hVarCreateViewHolder = hVar5;
                            hVar = null;
                            break;
                        }
                    }
                    i10++;
                }
            }
            if (hVarCreateViewHolder != null) {
                if (!hVarCreateViewHolder.isRemoved()) {
                    int i13 = hVarCreateViewHolder.mPosition;
                    if (i13 < 0 || i13 >= recyclerView.n.getItemCount()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + hVarCreateViewHolder + recyclerView.C());
                    }
                    r6 = ((fksVar.g || recyclerView.n.getItemViewType(hVarCreateViewHolder.mPosition) == hVarCreateViewHolder.getItemViewType()) && (!recyclerView.n.hasStableIds() || hVarCreateViewHolder.getItemId() == recyclerView.n.getItemId(hVarCreateViewHolder.mPosition))) ? i3 : 0;
                } else {
                    if (RecyclerView.Y1 && !fksVar.g) {
                        k530.f("should not receive a removed view unless it is pre layout".concat(recyclerView.C()));
                        return hVar;
                    }
                    r6 = fksVar.g;
                }
                if (r6 == 0) {
                    hVarCreateViewHolder.addFlags(4);
                    if (hVarCreateViewHolder.isScrap()) {
                        recyclerView.removeDetachedView(hVarCreateViewHolder.itemView, false);
                        hVarCreateViewHolder.unScrap();
                    } else if (hVarCreateViewHolder.wasReturnedFromScrap()) {
                        hVarCreateViewHolder.clearReturnedFromScrapFlag();
                    }
                    i(hVarCreateViewHolder);
                    hVarCreateViewHolder = hVar;
                } else {
                    i2 = i3;
                }
            }
        } else {
            i3 = 1;
            hVar = null;
        }
        if (hVarCreateViewHolder == null) {
            int iF2 = recyclerView.f.f(i, 0);
            if (iF2 < 0 || iF2 >= recyclerView.n.getItemCount()) {
                StringBuilder sbS2 = d6e.s(i, iF2, "Inconsistency detected. Invalid item position ", "(offset:", ").state:");
                sbS2.append(fksVar.b());
                sbS2.append(recyclerView.C());
                throw new IndexOutOfBoundsException(sbS2.toString());
            }
            int itemViewType = recyclerView.n.getItemViewType(iF2);
            j2 = 4;
            if (recyclerView.n.hasStableIds()) {
                long itemId2 = recyclerView.n.getItemId(iF2);
                int size5 = arrayList2.size() - 1;
                while (true) {
                    if (size5 < 0) {
                        int size6 = arrayList3.size() - 1;
                        while (true) {
                            if (size6 >= 0) {
                                h hVar6 = (h) arrayList3.get(size6);
                                if (hVar6.getItemId() != itemId2 || hVar6.isAttachedToTransitionOverlay()) {
                                    size6--;
                                } else {
                                    if (itemViewType == hVar6.getItemViewType()) {
                                        arrayList3.remove(size6);
                                        hVar3 = hVar6;
                                        break;
                                    }
                                    g(size6);
                                }
                            }
                            hVar3 = null;
                            break;
                        }
                    }
                    hVar3 = (h) arrayList2.get(size5);
                    if (hVar3.getItemId() == itemId2 && !hVar3.wasReturnedFromScrap()) {
                        if (itemViewType == hVar3.getItemViewType()) {
                            hVar3.addFlags(i7);
                            if (!hVar3.isRemoved() || fksVar.g) {
                                break;
                                break;
                            }
                            hVar3.setFlags(2, 14);
                            break;
                        }
                        arrayList2.remove(size5);
                        recyclerView.removeDetachedView(hVar3.itemView, false);
                        h hVarN3 = RecyclerView.N(hVar3.itemView);
                        hVarN3.mScrapContainer = hVar;
                        hVarN3.mInChangeScrap = false;
                        hVarN3.clearReturnedFromScrapFlag();
                        i(hVarN3);
                    }
                    size5--;
                    i7 = 32;
                    hVar = null;
                }
                if (hVar3 != null) {
                    hVar3.mPosition = iF2;
                    hVarCreateViewHolder = hVar3;
                    i2 = i3;
                } else {
                    hVarCreateViewHolder = hVar3;
                }
            }
            if (hVarCreateViewHolder == null) {
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline(" + i + ") fetching from shared pool");
                }
                aks aksVar = (aks) c().a.get(itemViewType);
                if (aksVar == null) {
                    hVar2 = null;
                    break;
                }
                ArrayList arrayList5 = aksVar.a;
                if (!arrayList5.isEmpty()) {
                    int size7 = arrayList5.size() - 1;
                    while (true) {
                        if (size7 < 0) {
                            hVar2 = null;
                            break;
                        }
                        if (!((h) arrayList5.get(size7)).isAttachedToTransitionOverlay()) {
                            hVar2 = (h) arrayList5.remove(size7);
                            break;
                        }
                        size7--;
                    }
                } else {
                    hVar2 = null;
                    break;
                }
                if (hVar2 != null) {
                    hVar2.resetInternal();
                    boolean z2 = RecyclerView.Y1;
                }
                hVarCreateViewHolder = hVar2;
            }
            if (hVarCreateViewHolder == null) {
                long nanoTime2 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j4 = this.g.a(itemViewType).b;
                    if (j4 != 0 && j4 + nanoTime2 >= j) {
                        return null;
                    }
                }
                hVarCreateViewHolder = recyclerView.n.createViewHolder(recyclerView, itemViewType);
                if (RecyclerView.e2 && (recyclerViewH = RecyclerView.H(hVarCreateViewHolder.itemView)) != null) {
                    hVarCreateViewHolder.mNestedRecyclerView = new WeakReference<>(recyclerViewH);
                }
                long nanoTime3 = recyclerView.getNanoTime() - nanoTime2;
                aks aksVarA = this.g.a(itemViewType);
                long j5 = aksVarA.b;
                if (j5 != 0) {
                    nanoTime3 = (nanoTime3 / 4) + ((j5 / 4) * 3);
                }
                aksVarA.b = nanoTime3;
                if (RecyclerView.Z1) {
                    Log.d("RecyclerView", "tryGetViewHolderForPositionByDeadline created new ViewHolder");
                }
            }
        } else {
            j2 = 4;
        }
        if (i2 != 0 && !fksVar.g && hVarCreateViewHolder.hasAnyOfTheFlags(8192)) {
            hVarCreateViewHolder.setFlags(0, 8192);
            if (fksVar.j) {
                d.b(hVarCreateViewHolder);
                d dVar = recyclerView.N;
                hVarCreateViewHolder.getUnmodifiedPayloads();
                dVar.getClass();
                xm xmVar = new xm((byte) 4);
                xmVar.e(hVarCreateViewHolder);
                recyclerView.d0(hVarCreateViewHolder, xmVar);
            }
        }
        if (!fksVar.g || !hVarCreateViewHolder.isBound()) {
            if (!hVarCreateViewHolder.isBound() || hVarCreateViewHolder.needsUpdate() || hVarCreateViewHolder.isInvalid()) {
                if (RecyclerView.Y1 && hVarCreateViewHolder.isRemoved()) {
                    StringBuilder sb2 = new StringBuilder("Removed holder should be bound and it should come here only in pre-layout. Holder: ");
                    sb2.append(hVarCreateViewHolder);
                    ea20.l(sb2, recyclerView.C());
                    return null;
                }
                m7 m7Var = null;
                z = false;
                int iF3 = recyclerView.f.f(i, 0);
                hVarCreateViewHolder.mBindingAdapter = null;
                hVarCreateViewHolder.mOwnerRecyclerView = recyclerView;
                int itemViewType2 = hVarCreateViewHolder.getItemViewType();
                long nanoTime4 = recyclerView.getNanoTime();
                if (j != Long.MAX_VALUE) {
                    long j6 = this.g.a(itemViewType2).c;
                    if (j6 == 0 || j6 + nanoTime4 < j) {
                        if (hVarCreateViewHolder.isTmpDetached()) {
                            recyclerView.attachViewToParent(hVarCreateViewHolder.itemView, recyclerView.getChildCount(), hVarCreateViewHolder.itemView.getLayoutParams());
                            i4 = i3;
                        } else {
                            i4 = 0;
                        }
                        recyclerView.n.bindViewHolder(hVarCreateViewHolder, iF3);
                        if (i4 != 0) {
                            recyclerView.detachViewFromParent(hVarCreateViewHolder.itemView);
                        }
                        nanoTime = recyclerView.getNanoTime() - nanoTime4;
                        aks aksVarA2 = this.g.a(hVarCreateViewHolder.getItemViewType());
                        j3 = aksVarA2.c;
                        if (j3 != 0) {
                            nanoTime = (nanoTime / j2) + ((j3 / j2) * 3);
                        }
                        aksVarA2.c = nanoTime;
                        accessibilityManager = recyclerView.C;
                        if (accessibilityManager == null && accessibilityManager.isEnabled()) {
                            View view2 = hVarCreateViewHolder.itemView;
                            WeakHashMap weakHashMap = tj20.a;
                            if (view2.getImportantForAccessibility() == 0) {
                                i5 = i3;
                                view2.setImportantForAccessibility(i5);
                            } else {
                                i5 = i3;
                            }
                            kks kksVar = recyclerView.M1;
                            if (kksVar != null) {
                                m7 m7VarJ = kksVar.j();
                                if (m7VarJ instanceof jks) {
                                    jks jksVar = (jks) m7VarJ;
                                    View.AccessibilityDelegate accessibilityDelegateD = tj20.d(view2);
                                    if (accessibilityDelegateD != null) {
                                        m7Var = accessibilityDelegateD instanceof l7 ? ((l7) accessibilityDelegateD).a : new m7(accessibilityDelegateD);
                                    }
                                    if (m7Var != null && m7Var != jksVar) {
                                        jksVar.f.put(view2, m7Var);
                                    }
                                }
                                tj20.o(view2, m7VarJ);
                            }
                        } else {
                            i5 = i3;
                        }
                        if (fksVar.g) {
                            hVarCreateViewHolder.mPreLayoutPosition = i;
                        }
                        i6 = i5;
                    } else {
                        i6 = 0;
                        i5 = i3;
                    }
                } else {
                    if (hVarCreateViewHolder.isTmpDetached()) {
                        recyclerView.attachViewToParent(hVarCreateViewHolder.itemView, recyclerView.getChildCount(), hVarCreateViewHolder.itemView.getLayoutParams());
                        i4 = i3;
                    } else {
                        i4 = 0;
                    }
                    recyclerView.n.bindViewHolder(hVarCreateViewHolder, iF3);
                    if (i4 != 0) {
                        recyclerView.detachViewFromParent(hVarCreateViewHolder.itemView);
                    }
                    nanoTime = recyclerView.getNanoTime() - nanoTime4;
                    aks aksVarA3 = this.g.a(hVarCreateViewHolder.getItemViewType());
                    j3 = aksVarA3.c;
                    if (j3 != 0) {
                        nanoTime = (nanoTime / j2) + ((j3 / j2) * 3);
                    }
                    aksVarA3.c = nanoTime;
                    accessibilityManager = recyclerView.C;
                    if (accessibilityManager == null) {
                        i5 = i3;
                    } else {
                        i5 = i3;
                    }
                    if (fksVar.g) {
                        hVarCreateViewHolder.mPreLayoutPosition = i;
                    }
                    i6 = i5;
                }
            }
            layoutParams = hVarCreateViewHolder.itemView.getLayoutParams();
            if (layoutParams == null) {
                vjsVar = (vjs) recyclerView.generateDefaultLayoutParams();
                hVarCreateViewHolder.itemView.setLayoutParams(vjsVar);
            } else if (recyclerView.checkLayoutParams(layoutParams)) {
                vjsVar = (vjs) layoutParams;
            } else {
                vjsVar = (vjs) recyclerView.generateLayoutParams(layoutParams);
                hVarCreateViewHolder.itemView.setLayoutParams(vjsVar);
            }
            vjsVar.b = hVarCreateViewHolder;
            if (i2 != 0 || i6 == 0) {
                r7 = z;
            } else {
                r7 = i5;
            }
            vjsVar.e = r7;
            return hVarCreateViewHolder;
        }
        hVarCreateViewHolder.mPreLayoutPosition = i;
        i5 = i3;
        i6 = 0;
        z = false;
        layoutParams = hVarCreateViewHolder.itemView.getLayoutParams();
        if (layoutParams == null) {
            vjsVar = (vjs) recyclerView.generateDefaultLayoutParams();
            hVarCreateViewHolder.itemView.setLayoutParams(vjsVar);
        } else if (recyclerView.checkLayoutParams(layoutParams)) {
            vjsVar = (vjs) recyclerView.generateLayoutParams(layoutParams);
            hVarCreateViewHolder.itemView.setLayoutParams(vjsVar);
        } else {
            vjsVar = (vjs) layoutParams;
        }
        vjsVar.b = hVarCreateViewHolder;
        if (i2 != 0) {
            r7 = z;
        } else {
            r7 = z;
        }
        vjsVar.e = r7;
        return hVarCreateViewHolder;
    }

    public final void l(h hVar) {
        if (hVar.mInChangeScrap) {
            this.b.remove(hVar);
        } else {
            this.a.remove(hVar);
        }
        hVar.mScrapContainer = null;
        hVar.mInChangeScrap = false;
        hVar.clearReturnedFromScrapFlag();
    }

    public final void m() {
        e eVar = this.h.o;
        this.f = this.e + (eVar != null ? eVar.k : 0);
        ArrayList arrayList = this.c;
        for (int size = arrayList.size() - 1; size >= 0 && arrayList.size() > this.f; size--) {
            g(size);
        }
    }
}
