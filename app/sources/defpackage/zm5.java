package defpackage;

import android.content.Context;
import android.util.Log;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.c;
import androidx.recyclerview.widget.h;
import com.qazaqtour.qazaqtour.R;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class zm5 extends c {
    public final /* synthetic */ byte b;
    public Object c;

    public zm5(c[] cVarArr) {
        this.b = (byte) 0;
        ym5 ym5Var = ym5.b;
        List<c> listAsList = Arrays.asList(cVarArr);
        ym5 ym5Var2 = ym5.b;
        m45 m45Var = new m45();
        m45Var.d = new ArrayList();
        m45Var.e = new IdentityHashMap();
        m45Var.f = new ArrayList();
        m45Var.g = new an5();
        m45Var.b = this;
        ym5Var2.getClass();
        q6x q6xVar = new q6x();
        q6xVar.a = new SparseArray();
        q6xVar.b = 0;
        m45Var.c = q6xVar;
        xm5 xm5Var = ym5Var2.a;
        m45Var.h = xm5Var;
        if (xm5Var == xm5.NO_STABLE_IDS) {
            m45Var.i = new swf((byte) 23);
        } else if (xm5Var == xm5.ISOLATED_STABLE_IDS) {
            s5d s5dVar = new s5d();
            s5dVar.b = 0L;
            m45Var.i = s5dVar;
        } else {
            if (xm5Var != xm5.SHARED_STABLE_IDS) {
                k530.l("unknown stable id mode");
                throw null;
            }
            m45Var.i = new ymg((byte) 25);
        }
        this.c = m45Var;
        for (c cVar : listAsList) {
            m45 m45Var2 = (m45) this.c;
            ArrayList arrayList = (ArrayList) m45Var2.f;
            int size = arrayList.size();
            if (size < 0 || size > arrayList.size()) {
                s4f.c(arrayList.size(), size, ". Given:", "Index must be between 0 and ");
                throw null;
            }
            if (((xm5) m45Var2.h) != xm5.NO_STABLE_IDS) {
                oo3.w("All sub adapters must have stable ids when stable id mode is ISOLATED_STABLE_IDS or SHARED_STABLE_IDS", cVar.hasStableIds());
            } else if (cVar.hasStableIds()) {
                Log.w("ConcatAdapter", "Stable ids in the adapter will be ignored as the ConcatAdapter is configured not to have stable ids");
            }
            int size2 = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size2) {
                    i = -1;
                    break;
                } else if (((cvm) arrayList.get(i)).c == cVar) {
                    break;
                } else {
                    i++;
                }
            }
            if ((i == -1 ? null : (cvm) arrayList.get(i)) == null) {
                cvm cvmVar = new cvm(cVar, m45Var2, (q6x) m45Var2.c, ((zzw) m45Var2.i).u());
                arrayList.add(size, cvmVar);
                Iterator it = ((ArrayList) m45Var2.d).iterator();
                while (it.hasNext()) {
                    RecyclerView recyclerView = (RecyclerView) ((WeakReference) it.next()).get();
                    if (recyclerView != null) {
                        cVar.onAttachedToRecyclerView(recyclerView);
                    }
                }
                if (cvmVar.e > 0) {
                    ((zm5) m45Var2.b).notifyItemRangeInserted(m45Var2.c(cvmVar), cvmVar.e);
                }
                m45Var2.b();
            }
        }
        super.setHasStableIds(((xm5) ((m45) this.c).h) != xm5.NO_STABLE_IDS);
    }

    public void a(njs njsVar) {
        super.setStateRestorationPolicy(njsVar);
    }

    @Override // androidx.recyclerview.widget.c
    public int findRelativeAdapterPositionIn(c cVar, h hVar, int i) {
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                cvm cvmVar = (cvm) ((IdentityHashMap) m45Var.e).get(hVar);
                if (cvmVar == null) {
                    return -1;
                }
                c cVar2 = cvmVar.c;
                int iC = i - m45Var.c(cvmVar);
                int itemCount = cVar2.getItemCount();
                if (iC >= 0 && iC < itemCount) {
                    return cVar2.findRelativeAdapterPositionIn(cVar, hVar, iC);
                }
                StringBuilder sbS = d6e.s(iC, itemCount, "Detected inconsistent adapter updates. The local position of the view holder maps to ", " which is out of bounds for the adapter with size ", ".Make sure to immediately call notify methods in your adapter when you change the backing dataviewHolder:");
                sbS.append(hVar);
                sbS.append("adapter:");
                sbS.append(cVar);
                throw new IllegalStateException(sbS.toString());
            default:
                return super.findRelativeAdapterPositionIn(cVar, hVar, i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemCount() {
        switch (this.b) {
            case 0:
                Iterator it = ((ArrayList) ((m45) this.c).f).iterator();
                int i = 0;
                while (it.hasNext()) {
                    i += ((cvm) it.next()).e;
                }
                return i;
            default:
                return ((List) this.c).size();
        }
    }

    @Override // androidx.recyclerview.widget.c
    public long getItemId(int i) {
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                an5 an5VarL = m45Var.l(i);
                cvm cvmVar = (cvm) an5VarL.c;
                long jI = cvmVar.b.i(cvmVar.c.getItemId(an5VarL.b));
                an5VarL.a = false;
                an5VarL.c = null;
                an5VarL.b = -1;
                m45Var.g = an5VarL;
                return jI;
            default:
                return super.getItemId(i);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final int getItemViewType(int i) {
        int iValueAt;
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                an5 an5VarL = m45Var.l(i);
                cvm cvmVar = (cvm) an5VarL.c;
                int i2 = an5VarL.b;
                euw euwVar = cvmVar.a;
                int itemViewType = cvmVar.c.getItemViewType(i2);
                SparseIntArray sparseIntArray = (SparseIntArray) euwVar.c;
                int iIndexOfKey = sparseIntArray.indexOfKey(itemViewType);
                if (iIndexOfKey > -1) {
                    iValueAt = sparseIntArray.valueAt(iIndexOfKey);
                } else {
                    q6x q6xVar = (q6x) euwVar.f;
                    cvm cvmVar2 = (cvm) euwVar.e;
                    int i3 = q6xVar.b;
                    q6xVar.b = i3 + 1;
                    q6xVar.a.put(i3, cvmVar2);
                    sparseIntArray.put(itemViewType, i3);
                    ((SparseIntArray) euwVar.d).put(i3, itemViewType);
                    iValueAt = i3;
                }
                an5VarL.a = false;
                an5VarL.c = null;
                an5VarL.b = -1;
                m45Var.g = an5VarL;
                return iValueAt;
            default:
                byw bywVar = (byw) ((List) this.c).get(i);
                if (bywVar != null) {
                    if (bywVar instanceof zxw) {
                        return 0;
                    }
                    if (bywVar instanceof ayw) {
                        return 1;
                    }
                }
                k530.a();
                return 0;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                ArrayList arrayList = (ArrayList) m45Var.d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (((WeakReference) it.next()).get() == recyclerView) {
                        break;
                    }
                }
                arrayList.add(new WeakReference(recyclerView));
                Iterator it2 = ((ArrayList) m45Var.f).iterator();
                while (it2.hasNext()) {
                    ((cvm) it2.next()).c.onAttachedToRecyclerView(recyclerView);
                }
                break;
            default:
                super.onAttachedToRecyclerView(recyclerView);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public final void onBindViewHolder(h hVar, int i) {
        String string = null;
        string = null;
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                an5 an5VarL = m45Var.l(i);
                ((IdentityHashMap) m45Var.e).put(hVar, (cvm) an5VarL.c);
                ((cvm) an5VarL.c).c.bindViewHolder(hVar, an5VarL.b);
                an5VarL.a = false;
                an5VarL.c = null;
                an5VarL.b = -1;
                m45Var.g = an5VarL;
                break;
            default:
                hVar.getClass();
                byw bywVar = (byw) ((List) this.c).get(i);
                if (bywVar != null) {
                    if (bywVar instanceof ayw) {
                        iyw iywVar = hVar instanceof iyw ? (iyw) hVar : null;
                        if (iywVar != null) {
                            ayw aywVar = (ayw) bywVar;
                            hi hiVar = iywVar.a;
                            ((TextView) hiVar.d).setText(aywVar.a);
                            ((TextView) hiVar.f).setText(aywVar.b);
                            ((TextView) hiVar.e).setText(aywVar.d);
                            ((ProgressBar) hiVar.c).setProgress(aywVar.c);
                        }
                    } else if (bywVar instanceof zxw) {
                        dyw dywVar = hVar instanceof dyw ? (dyw) hVar : null;
                        if (dywVar != null) {
                            zxw zxwVar = (zxw) bywVar;
                            Context context = dywVar.itemView.getContext();
                            i94 i94Var = (i94) dywVar.a.d;
                            TextView textView = (TextView) i94Var.c;
                            boolean z = zxwVar.b;
                            boolean z2 = zxwVar.a;
                            String string2 = context != null ? context.getString(z ? z2 ? R.string.speed_kilometers_per_hour_label_only : R.string.speed_miles_per_hour_label_only : R.string.split_pace_label) : null;
                            if (string2 == null) {
                                string2 = "";
                            }
                            textView.setText(string2);
                            TextView textView2 = (TextView) i94Var.d;
                            if (z2) {
                                if (context != null) {
                                    string = context.getString(R.string.map_splits_distance_kilometers);
                                }
                            } else if (context != null) {
                                string = context.getString(R.string.map_splits_distance_miles);
                            }
                            textView2.setText(string != null ? string : "");
                        }
                    }
                }
                k530.a();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0060 A[PHI: r12
  0x0060: PHI (r12v13 int) = (r12v12 int), (r12v14 int) binds: [B:9:0x002d, B:11:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // androidx.recyclerview.widget.c
    public final h onCreateViewHolder(ViewGroup viewGroup, int i) {
        int iValueAt = 0;
        cvm cvmVar = null;
        switch (this.b) {
            case 0:
                cvm cvmVar2 = (cvm) ((q6x) ((m45) this.c).c).a.get(i);
                if (cvmVar2 != null) {
                    cvmVar = cvmVar2;
                } else {
                    k530.l(fbu.f(i, "Cannot find the wrapper for global view type "));
                }
                euw euwVar = cvmVar.a;
                SparseIntArray sparseIntArray = (SparseIntArray) euwVar.d;
                int iIndexOfKey = sparseIntArray.indexOfKey(i);
                if (iIndexOfKey >= 0) {
                    iValueAt = sparseIntArray.valueAt(iIndexOfKey);
                } else {
                    ea20.l(fbu.o(i, "requested global type ", " does not belong to the adapter:"), ((cvm) euwVar.e).c);
                }
                return cvmVar.c.onCreateViewHolder(viewGroup, iValueAt);
            default:
                viewGroup.getClass();
                LayoutInflater layoutInflaterFrom = LayoutInflater.from(viewGroup.getContext());
                int i2 = R.id.splitElevationGain;
                if (i != 0) {
                    if (i != 1) {
                        k530.m("unknown view type");
                        return null;
                    }
                    View viewInflate = layoutInflaterFrom.inflate(R.layout.map_splits, viewGroup, false);
                    int i3 = R.id.splitBar;
                    ProgressBar progressBar = (ProgressBar) h7z.a(viewInflate, R.id.splitBar);
                    if (progressBar != null) {
                        i3 = R.id.splitCount;
                        TextView textView = (TextView) h7z.a(viewInflate, R.id.splitCount);
                        if (textView != null) {
                            TextView textView2 = (TextView) h7z.a(viewInflate, R.id.splitElevationGain);
                            if (textView2 != null) {
                                i2 = R.id.splitPace;
                                TextView textView3 = (TextView) h7z.a(viewInflate, R.id.splitPace);
                                if (textView3 != null) {
                                    return new iyw(new hi((LinearLayout) viewInflate, progressBar, textView, textView2, textView3, (byte) 1));
                                }
                            }
                        } else {
                            i2 = i3;
                        }
                    } else {
                        i2 = i3;
                    }
                    k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i2)));
                    return null;
                }
                View viewInflate2 = layoutInflaterFrom.inflate(R.layout.map_splits_bottom_sheet_header, viewGroup, false);
                int i4 = R.id.drag_handle;
                if (((ImageView) h7z.a(viewInflate2, R.id.drag_handle)) != null) {
                    i4 = R.id.splits;
                    View viewA = h7z.a(viewInflate2, R.id.splits);
                    if (viewA != null) {
                        TextView textView4 = (TextView) h7z.a(viewA, R.id.splitDistanceUnit);
                        if (textView4 == null) {
                            i2 = R.id.splitDistanceUnit;
                        } else if (((TextView) h7z.a(viewA, R.id.splitElevationGain)) != null) {
                            i2 = R.id.splitPaceOrSpeedLabel;
                            TextView textView5 = (TextView) h7z.a(viewA, R.id.splitPaceOrSpeedLabel);
                            if (textView5 != null) {
                                i94 i94Var = new i94((LinearLayout) viewA, textView4, textView5, (byte) 6);
                                i4 = R.id.splitsDivider;
                                View viewA2 = h7z.a(viewInflate2, R.id.splitsDivider);
                                if (viewA2 != null) {
                                    i4 = R.id.splitsLabel;
                                    if (((TextView) h7z.a(viewInflate2, R.id.splitsLabel)) != null) {
                                        return new dyw(new i94((ConstraintLayout) viewInflate2, i94Var, viewA2, (byte) 5));
                                    }
                                }
                            }
                        }
                        k530.j("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i2)));
                        return null;
                    }
                }
                k530.j("Missing required view with ID: ".concat(viewInflate2.getResources().getResourceName(i4)));
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0044 A[LOOP:1: B:16:0x003e->B:18:0x0044, LOOP_END] */
    @Override // androidx.recyclerview.widget.c
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        Iterator it;
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                ArrayList arrayList = (ArrayList) m45Var.d;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    WeakReference weakReference = (WeakReference) arrayList.get(size);
                    if (weakReference.get() == null) {
                        arrayList.remove(size);
                    } else if (weakReference.get() == recyclerView) {
                        arrayList.remove(size);
                        it = ((ArrayList) m45Var.f).iterator();
                        while (it.hasNext()) {
                            ((cvm) it.next()).c.onDetachedFromRecyclerView(recyclerView);
                        }
                        break;
                    }
                }
                it = ((ArrayList) m45Var.f).iterator();
                while (it.hasNext()) {
                    ((cvm) it.next()).c.onDetachedFromRecyclerView(recyclerView);
                }
                break;
            default:
                super.onDetachedFromRecyclerView(recyclerView);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public boolean onFailedToRecycleView(h hVar) {
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                IdentityHashMap identityHashMap = (IdentityHashMap) m45Var.e;
                cvm cvmVar = (cvm) identityHashMap.get(hVar);
                if (cvmVar == null) {
                    wg3.o("Cannot find wrapper for ", hVar, ", seems like it is not bound by this adapter: ", m45Var);
                    return false;
                }
                boolean zOnFailedToRecycleView = cvmVar.c.onFailedToRecycleView(hVar);
                identityHashMap.remove(hVar);
                return zOnFailedToRecycleView;
            default:
                return super.onFailedToRecycleView(hVar);
        }
    }

    @Override // androidx.recyclerview.widget.c
    public void onViewAttachedToWindow(h hVar) {
        switch (this.b) {
            case 0:
                ((m45) this.c).p(hVar).c.onViewAttachedToWindow(hVar);
                break;
            default:
                super.onViewAttachedToWindow(hVar);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public void onViewDetachedFromWindow(h hVar) {
        switch (this.b) {
            case 0:
                ((m45) this.c).p(hVar).c.onViewDetachedFromWindow(hVar);
                break;
            default:
                super.onViewDetachedFromWindow(hVar);
                break;
        }
    }

    @Override // androidx.recyclerview.widget.c
    public void onViewRecycled(h hVar) {
        switch (this.b) {
            case 0:
                m45 m45Var = (m45) this.c;
                IdentityHashMap identityHashMap = (IdentityHashMap) m45Var.e;
                cvm cvmVar = (cvm) identityHashMap.get(hVar);
                if (cvmVar == null) {
                    wg3.o("Cannot find wrapper for ", hVar, ", seems like it is not bound by this adapter: ", m45Var);
                } else {
                    cvmVar.c.onViewRecycled(hVar);
                    identityHashMap.remove(hVar);
                }
                break;
            default:
                super.onViewRecycled(hVar);
                break;
        }
    }

    public zm5() {
        this.b = (byte) 1;
        this.c = y9a.b;
    }
}
