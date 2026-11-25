package androidx.recyclerview.widget;

import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import defpackage.c0e;
import defpackage.k530;
import defpackage.mjs;
import defpackage.njs;
import defpackage.ojs;
import defpackage.pjs;
import defpackage.qfu;
import defpackage.tj20;
import defpackage.vjs;
import defpackage.w9z;
import java.util.List;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class c {
    private final ojs mObservable = new ojs();
    private boolean mHasStableIds = false;
    private njs mStateRestorationPolicy = njs.ALLOW;

    public final void bindViewHolder(h hVar, int i) {
        boolean z = hVar.mBindingAdapter == null;
        if (z) {
            hVar.mPosition = i;
            if (hasStableIds()) {
                hVar.mItemId = getItemId(i);
            }
            hVar.setFlags(1, 519);
            int i2 = w9z.a;
            Trace.beginSection("RV OnBindView");
        }
        hVar.mBindingAdapter = this;
        if (RecyclerView.Y1) {
            if (hVar.itemView.getParent() == null) {
                View view = hVar.itemView;
                WeakHashMap weakHashMap = tj20.a;
                if (view.isAttachedToWindow() != hVar.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + hVar.isTmpDetached() + ", attached to window: " + hVar.itemView.isAttachedToWindow() + ", holder: " + hVar);
                }
            }
            if (hVar.itemView.getParent() == null) {
                View view2 = hVar.itemView;
                WeakHashMap weakHashMap2 = tj20.a;
                if (view2.isAttachedToWindow()) {
                    qfu.h(hVar, "Attempting to bind attached holder with no parent (AKA temp detached): ");
                    return;
                }
            }
        }
        onBindViewHolder(hVar, i, hVar.getUnmodifiedPayloads());
        if (z) {
            hVar.clearPayload();
            ViewGroup.LayoutParams layoutParams = hVar.itemView.getLayoutParams();
            if (layoutParams instanceof vjs) {
                ((vjs) layoutParams).d = true;
            }
            int i3 = w9z.a;
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int i = mjs.a[this.mStateRestorationPolicy.ordinal()];
        if (i != 1) {
            return i != 2 || getItemCount() > 0;
        }
        return false;
    }

    public final h createViewHolder(ViewGroup viewGroup, int i) {
        try {
            int i2 = w9z.a;
            Trace.beginSection("RV CreateView");
            h hVarOnCreateViewHolder = onCreateViewHolder(viewGroup, i);
            if (hVarOnCreateViewHolder.itemView.getParent() != null) {
                throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
            }
            hVarOnCreateViewHolder.mItemViewType = i;
            Trace.endSection();
            return hVarOnCreateViewHolder;
        } catch (Throwable th) {
            int i3 = w9z.a;
            Trace.endSection();
            throw th;
        }
    }

    public void d() {
        notifyDataSetChanged();
    }

    public int findRelativeAdapterPositionIn(c cVar, h hVar, int i) {
        if (cVar == this) {
            return i;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i) {
        return -1L;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    public final njs getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.a();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.b();
    }

    public final void notifyItemChanged(int i) {
        this.mObservable.d(i, 1, null);
    }

    public final void notifyItemMoved(int i, int i2) {
        this.mObservable.c(i, i2);
    }

    public final void notifyItemRangeChanged(int i, int i2) {
        this.mObservable.d(i, i2, null);
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        this.mObservable.e(i, i2);
    }

    public final void notifyItemRangeRemoved(int i, int i2) {
        this.mObservable.f(i, i2);
    }

    public final void notifyItemRemoved(int i) {
        this.mObservable.f(i, 1);
    }

    public void onBindViewHolder(h hVar, int i, List<Object> list) {
        onBindViewHolder(hVar, i);
    }

    public h onCreateViewHolder(ViewGroup viewGroup, int i) {
        int i2 = c0e.a;
        FrameLayout frameLayout = new FrameLayout(viewGroup.getContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        WeakHashMap weakHashMap = tj20.a;
        frameLayout.setId(View.generateViewId());
        frameLayout.setSaveEnabled(false);
        return new c0e(frameLayout);
    }

    public boolean onFailedToRecycleView(h hVar) {
        return false;
    }

    public void registerAdapterDataObserver(pjs pjsVar) {
        this.mObservable.registerObserver(pjsVar);
    }

    public void setHasStableIds(boolean z) {
        if (hasObservers()) {
            k530.f("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
        } else {
            this.mHasStableIds = z;
        }
    }

    public void setStateRestorationPolicy(njs njsVar) {
        this.mStateRestorationPolicy = njsVar;
        this.mObservable.g();
    }

    public void unregisterAdapterDataObserver(pjs pjsVar) {
        this.mObservable.unregisterObserver(pjsVar);
    }

    public void onBindViewHolder(h hVar, int i) {
    }

    public final void notifyItemRangeChanged(int i, int i2, Object obj) {
        this.mObservable.d(i, i2, obj);
    }

    public final void notifyItemChanged(int i, Object obj) {
        this.mObservable.d(i, 1, obj);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public void onViewAttachedToWindow(h hVar) {
    }

    public void onViewDetachedFromWindow(h hVar) {
    }

    public void onViewRecycled(h hVar) {
    }
}
