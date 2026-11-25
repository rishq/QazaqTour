package com.qazaqtour.qazaqtour.ui.map;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.map.TrackingSaveTrailSelectionListFragment;
import com.qazaqtour.model.MapIdentifier;
import defpackage.a4y;
import defpackage.al5;
import defpackage.b40;
import defpackage.cn1;
import defpackage.dgh;
import defpackage.e3z;
import defpackage.e78;
import defpackage.edq;
import defpackage.ene;
import defpackage.ffz;
import defpackage.fmy;
import defpackage.g0r;
import defpackage.h7z;
import defpackage.k530;
import defpackage.kdw;
import defpackage.khl;
import defpackage.kx50;
import defpackage.lzd;
import defpackage.m7i;
import defpackage.myh;
import defpackage.q6p;
import defpackage.sfk;
import defpackage.tvu;
import defpackage.v2y;
import defpackage.w7f;
import defpackage.xe6;
import defpackage.y60;
import defpackage.ygz;
import defpackage.ylx;
import defpackage.zf20;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0005\u0006\u0007B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\b"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/TrackingSaveTrailSelectionListFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "Lygz;", "<init>", "()V", "ffz", "com/qazaqtour/qazaqtour/ui/map/TrackingSaveTrailSelectionListActivity", "kdw", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TrackingSaveTrailSelectionListFragment extends BaseFragment implements ygz {
    public final v2y f = myh.b(new e3z((byte) 5));
    public final zn2 g = e78.h(this);
    public long h;
    public b40 i;
    public sfk j;
    public g0r k;
    public kx50 l;
    public ffz m;
    public xe6 n;
    public a4y o;
    public ene p;
    public final v2y q;
    public TrackingSaveTrailSelectionListActivity r;
    public final v2y s;
    public static final /* synthetic */ dgh[] u = {new khl(TrackingSaveTrailSelectionListFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentTrailSelectionListBinding;", 0)};
    public static final kdw t = new kdw(4);
    public static final double v = 160934.44978925632d;

    public TrackingSaveTrailSelectionListFragment() {
        final byte b = 0;
        this.q = myh.b(new Function0(this) { // from class: efz
            public final /* synthetic */ TrackingSaveTrailSelectionListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment = this.c;
                switch (b2) {
                    case 0:
                        g0r g0rVar = trackingSaveTrailSelectionListFragment.k;
                        if (g0rVar != null) {
                            return Boolean.valueOf(g0rVar.e());
                        }
                        Intrinsics.l("preferencesManager");
                        throw null;
                    default:
                        kdw kdwVar = TrackingSaveTrailSelectionListFragment.t;
                        a4y a4yVar = trackingSaveTrailSelectionListFragment.o;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return xc5.b(new vf3(v93Var, (byte) 5));
                }
            }
        });
        final byte b2 = 1;
        this.s = myh.b(new Function0(this) { // from class: efz
            public final /* synthetic */ TrackingSaveTrailSelectionListFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragment = this.c;
                switch (b3) {
                    case 0:
                        g0r g0rVar = trackingSaveTrailSelectionListFragment.k;
                        if (g0rVar != null) {
                            return Boolean.valueOf(g0rVar.e());
                        }
                        Intrinsics.l("preferencesManager");
                        throw null;
                    default:
                        kdw kdwVar = TrackingSaveTrailSelectionListFragment.t;
                        a4y a4yVar = trackingSaveTrailSelectionListFragment.o;
                        if (a4yVar == null) {
                            Intrinsics.l("systemListMonitor");
                            throw null;
                        }
                        v93 v93Var = a4yVar.h;
                        v93Var.getClass();
                        return xc5.b(new vf3(v93Var, (byte) 5));
                }
            }
        });
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final void a0(TrackingSaveTrailSelectionListActivity trackingSaveTrailSelectionListActivity) {
        this.r = trackingSaveTrailSelectionListActivity;
    }

    @Override // defpackage.ygz
    public final void f(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m7i lifecycle = getLifecycle();
        a4y a4yVar = this.o;
        if (a4yVar == null) {
            Intrinsics.l("systemListMonitor");
            throw null;
        }
        lifecycle.a(a4yVar);
        this.h = requireArguments().getLong("KEY_MAP_LOCAL_ID", 0L);
        requireArguments().getLong("KEY_TRAIL_REMOTE_ID");
        if (bundle != null) {
            bundle.getInt("KEY_LIST_POSITION", -1);
            bundle.getInt("KEY_LIST_OFFSET", -1);
        }
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.fragment_trail_selection_list, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.fragment_trail_selection_list, viewGroup, false);
        int i = R.id.trail_selection_add_new_trail_button;
        TextView textView = (TextView) h7z.a(viewInflate, R.id.trail_selection_add_new_trail_button);
        if (textView != null) {
            i = R.id.trail_selection_recyclerview;
            RecyclerView recyclerView = (RecyclerView) h7z.a(viewInflate, R.id.trail_selection_recyclerview);
            if (recyclerView != null) {
                lzd lzdVar = new lzd((ConstraintLayout) viewInflate, textView, recyclerView);
                dgh[] dghVarArr = u;
                dgh dghVar = dghVarArr[0];
                zn2 zn2Var = this.g;
                zn2Var.getClass();
                dghVar.getClass();
                zn2Var.d = lzdVar;
                RecyclerView recyclerView2 = ((lzd) zn2Var.getValue(this, dghVarArr[0])).c;
                recyclerView2.setLayoutManager(new LinearLayoutManager(recyclerView2.getContext()));
                recyclerView2.setAdapter((w7f) this.f.getValue());
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                recyclerView2.i(new zf20(contextRequireContext.getResources().getDimensionPixelSize(R.dimen.space_8), contextRequireContext.getResources().getDimensionPixelSize(R.dimen.space_8), 0, 0));
                ((lzd) zn2Var.getValue(this, dghVarArr[0])).b.setOnClickListener(new edq(this, (byte) 20));
                ConstraintLayout constraintLayout = ((lzd) zn2Var.getValue(this, dghVarArr[0])).a;
                constraintLayout.getClass();
                return constraintLayout;
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != R.id.menu_clear_selected_trail) {
            return super.onOptionsItemSelected(menuItem);
        }
        TrackingSaveTrailSelectionListActivity trackingSaveTrailSelectionListActivity = this.r;
        if (trackingSaveTrailSelectionListActivity == null) {
            return true;
        }
        trackingSaveTrailSelectionListActivity.setResult(2);
        trackingSaveTrailSelectionListActivity.finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        if (this.i == null) {
            al5 al5VarW = W();
            sfk sfkVar = this.j;
            if (sfkVar == null) {
                Intrinsics.l("mapWorker");
                throw null;
            }
            al5VarW.a(cn1.k0(sfkVar.c0(this.h).E(tvu.a).w(tvu.e), new fmy((byte) 20), null, new ylx(1, this, TrackingSaveTrailSelectionListFragment.class, "handleMap", "handleMap(Lcom/qazaqtour/model/QazaqTourMap;)V", 0, (byte) 17), 2));
        }
    }

    @Override // defpackage.ygz
    public final void z(y60 y60Var, Integer num, boolean z) {
        y60Var.getClass();
        TrackingSaveTrailSelectionListActivity trackingSaveTrailSelectionListActivity = this.r;
        if (trackingSaveTrailSelectionListActivity != null) {
            long j = y60Var.b;
            Intent intent = new Intent();
            intent.putExtra("SELECTED_TRAIL_REMOTE_ID", j);
            trackingSaveTrailSelectionListActivity.setResult(3, intent);
            trackingSaveTrailSelectionListActivity.finish();
        }
    }

    @Override // defpackage.ygz
    public final void k(long j) {
    }

    @Override // defpackage.ygz
    public final void D(MapIdentifier mapIdentifier, Integer num, q6p q6pVar) {
    }
}
