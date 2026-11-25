package com.alltrails.alltrails.ui.map.util.mapcontrols;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.map.MapPageContext;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.google.android.material.floatingactionbutton.FloatingActionButton;
import dagger.android.support.DaggerFragment;
import defpackage.a930;
import defpackage.auj;
import defpackage.buj;
import defpackage.cuj;
import defpackage.dgh;
import defpackage.e78;
import defpackage.el20;
import defpackage.euj;
import defpackage.f0k;
import defpackage.fuj;
import defpackage.g1s;
import defpackage.g7;
import defpackage.gwj;
import defpackage.gxj;
import defpackage.hd5;
import defpackage.i43;
import defpackage.ijf;
import defpackage.jy9;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.q1d;
import defpackage.qwt;
import defpackage.swp;
import defpackage.swv;
import defpackage.tos;
import defpackage.tqj;
import defpackage.twp;
import defpackage.un8;
import defpackage.unf;
import defpackage.vbh;
import defpackage.xtj;
import defpackage.xvh;
import defpackage.xvj;
import defpackage.xws;
import defpackage.ycd;
import defpackage.zn2;
import defpackage.zqj;
import defpackage.ztj;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u0000 N2\u00020\u00012\u00020\u0002:\u0001OB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ+\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001d\u001a\u00020\b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\bH\u0002¢\u0006\u0004\b\u001f\u0010\u0004J\u0017\u0010!\u001a\u00020\b2\u0006\u0010 \u001a\u00020\u000bH\u0002¢\u0006\u0004\b!\u0010\u000eJ\u000f\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0004\b\"\u0010\u0004J\u0017\u0010$\u001a\u00020\b2\u0006\u0010#\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u000eJ\u000f\u0010%\u001a\u00020\bH\u0002¢\u0006\u0004\b%\u0010\u0004J\u000f\u0010&\u001a\u00020\bH\u0002¢\u0006\u0004\b&\u0010\u0004J\u000f\u0010'\u001a\u00020\bH\u0002¢\u0006\u0004\b'\u0010\u0004J\u000f\u0010(\u001a\u00020\bH\u0002¢\u0006\u0004\b(\u0010\u0004J\u000f\u0010)\u001a\u00020\bH\u0002¢\u0006\u0004\b)\u0010\u0004J\u000f\u0010*\u001a\u00020\bH\u0002¢\u0006\u0004\b*\u0010\u0004R+\u00103\u001a\u00020+2\u0006\u0010,\u001a\u00020+8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b-\u0010.\u001a\u0004\b/\u00100\"\u0004\b1\u00102R(\u00105\u001a\u0002048\u0006@\u0006X\u0087.¢\u0006\u0018\n\u0004\b5\u00106\u0012\u0004\b;\u0010\u0004\u001a\u0004\b7\u00108\"\u0004\b9\u0010:R\"\u0010=\u001a\u00020<8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001b\u0010H\u001a\u00020C8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u001b\u0010M\u001a\u00020I8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010E\u001a\u0004\bK\u0010L¨\u0006P"}, d2 = {"Lcom/alltrails/alltrails/ui/map/util/mapcontrols/MapControlsFragment;", "Ldagger/android/support/DaggerFragment;", "", "<init>", "()V", "", "position", "trailCount", "", "updateCardCount", "(II)V", "", "isVisible", "updateCardVisibility", "(Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "", "mapLayerUid", "tileLayerSelected", "(Ljava/lang/String;)V", "setUpSplitButton", "isHalfPill", "setMapOptionsAppearance", "onOverflowMenuClicked", "isIn3dMode", "bind3d2dToggle", "onCompassButtonClicked", "onCenterMapButtonClicked", "requestLocationPermission", "onMapOptionsButtonClicked", "on3dButtonClicked", "on2dButtonClicked", "Lcuj;", "<set-?>", "binding$delegate", "Lzn2;", "getBinding", "()Lcuj;", "setBinding", "(Lcuj;)V", "binding", "Ltwp;", "locationPermissionManager", "Ltwp;", "getLocationPermissionManager", "()Ltwp;", "setLocationPermissionManager", "(Ltwp;)V", "getLocationPermissionManager$annotations", "Lel20;", "viewModelFactory", "Lel20;", "getViewModelFactory", "()Lel20;", "setViewModelFactory", "(Lel20;)V", "Lgxj;", "mapDisplayViewModel$delegate", "Lxvh;", "getMapDisplayViewModel", "()Lgxj;", "mapDisplayViewModel", "Lfuj;", "splitButtonMode$delegate", "getSplitButtonMode", "()Lfuj;", "splitButtonMode", "Companion", "ztj", "ui"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapControlsFragment extends DaggerFragment {
    public static final String CONTROLS_SPLIT_BUTTON_MODE = "arg:controls_split_button_mode";
    private static final float MAP_LAYER_BUTTON_CORNER_PERCENTAGE = 0.5f;
    public static final String TAG = "MapControlsFragment";

    /* JADX INFO: renamed from: binding$delegate, reason: from kotlin metadata */
    private final zn2 binding = e78.h(this);
    public twp locationPermissionManager;

    /* JADX INFO: renamed from: mapDisplayViewModel$delegate, reason: from kotlin metadata */
    private final xvh mapDisplayViewModel;

    /* JADX INFO: renamed from: splitButtonMode$delegate, reason: from kotlin metadata */
    private final xvh splitButtonMode;
    public el20 viewModelFactory;
    static final /* synthetic */ dgh[] $$delegatedProperties = {new khl(MapControlsFragment.class, "binding", "getBinding()Lcom/alltrails/map_ui/databinding/MapControlsFragmentBinding;", 0)};
    public static final ztj Companion = new ztj();
    public static final int $stable = 8;

    public MapControlsFragment() {
        final byte b = 0;
        final byte b2 = 1;
        this.mapDisplayViewModel = new g7(tos.a.b(gxj.class), new buj(this, b), new Function0(this) { // from class: ytj
            public final /* synthetic */ MapControlsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b;
                MapControlsFragment mapControlsFragment = this.c;
                switch (b3) {
                    case 0:
                        return mapControlsFragment.getViewModelFactory();
                    default:
                        return MapControlsFragment.splitButtonMode_delegate$lambda$0(mapControlsFragment);
                }
            }
        }, new buj(this, b2));
        this.splitButtonMode = myh.b(new Function0(this) { // from class: ytj
            public final /* synthetic */ MapControlsFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                MapControlsFragment mapControlsFragment = this.c;
                switch (b3) {
                    case 0:
                        return mapControlsFragment.getViewModelFactory();
                    default:
                        return MapControlsFragment.splitButtonMode_delegate$lambda$0(mapControlsFragment);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void bind3d2dToggle(boolean isIn3dMode) {
        int dimensionPixelSize;
        int i;
        if (isIn3dMode) {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.map_3d_fab_size_default);
            getBinding().f.setOnClickListener(new xtj(this, (byte) 0));
            i = R.drawable.ic_denali_2d;
        } else {
            dimensionPixelSize = getResources().getDimensionPixelSize(R.dimen.map_3d_fab_size_default);
            getBinding().f.setOnClickListener(new xtj(this, (byte) 1));
            i = R.drawable.ic_denali_3d;
        }
        getBinding().f.setImageResource(i);
        getBinding().f.setMaxImageSize(dimensionPixelSize);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final cuj getBinding() {
        return (cuj) this.binding.getValue(this, $$delegatedProperties[0]);
    }

    private final gxj getMapDisplayViewModel() {
        return (gxj) this.mapDisplayViewModel.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final fuj getSplitButtonMode() {
        return (fuj) this.splitButtonMode.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void on2dButtonClicked() {
        gxj mapDisplayViewModel = getMapDisplayViewModel();
        mapDisplayViewModel.getClass();
        ln1.f0(a930.G(mapDisplayViewModel), null, null, new xvj(mapDisplayViewModel, null, (byte) 8), 3);
        mapDisplayViewModel.J6(zqj.a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void on3dButtonClicked() {
        ijf parentFragment = getParentFragment();
        f0k f0kVar = parentFragment instanceof f0k ? (f0k) parentFragment : null;
        if (f0kVar != null) {
            getMapDisplayViewModel().L6(f0kVar.getA2());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCenterMapButtonClicked() {
        if (!((swp) getLocationPermissionManager()).b()) {
            requestLocationPermission();
            return;
        }
        ijf parentFragment = getParentFragment();
        if ((parentFragment instanceof f0k ? (f0k) parentFragment : null) != null) {
            getMapDisplayViewModel().J6(tqj.a);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onCompassButtonClicked() {
        gxj mapDisplayViewModel = getMapDisplayViewModel();
        mapDisplayViewModel.d.b(new hd5());
        ln1.f0(a930.G(mapDisplayViewModel), null, null, new xvj(mapDisplayViewModel, null, (byte) 5), 3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onMapOptionsButtonClicked() {
        ijf parentFragment = getParentFragment();
        f0k f0kVar = parentFragment instanceof f0k ? (f0k) parentFragment : null;
        if (f0kVar != null) {
            gxj mapDisplayViewModel = getMapDisplayViewModel();
            MapPageContext mapPageContextJ = f0kVar.getA2();
            dgh[] dghVarArr = gxj.M1;
            mapDisplayViewModel.getClass();
            mapPageContextJ.getClass();
            mapDisplayViewModel.p.c(mapPageContextJ, false);
            ln1.f0(a930.G(mapDisplayViewModel), null, null, new gwj(mapDisplayViewModel, mapPageContextJ, null, null), 3);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void onOverflowMenuClicked() {
        getParentFragment();
    }

    private final void requestLocationPermission() {
        ln1.f0(vbh.B(getLifecycle()), null, null, new q1d(this, null, (byte) 17), 3);
    }

    private final void setBinding(cuj cujVar) {
        zn2 zn2Var = this.binding;
        dgh dghVar = $$delegatedProperties[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = cujVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setMapOptionsAppearance(boolean isHalfPill) {
        byte b = 0;
        if (isHalfPill) {
            getBinding().j.setVisibility(0);
            getBinding().g.setShapeAppearanceModel(swv.a(requireContext(), R.style.TopHalfPillFloatingActionButton, R.style.TopHalfPillFloatingActionButton).a());
            getBinding().h.setShapeAppearanceModel(swv.a(requireContext(), R.style.BottomHalfPillFloatingActionButton, R.style.BottomHalfPillFloatingActionButton).a());
            return;
        }
        getBinding().j.setVisibility(8);
        FloatingActionButton floatingActionButton = getBinding().g;
        jy9 jy9Var = new jy9(b);
        jy9 jy9Var2 = new jy9(b);
        jy9 jy9Var3 = new jy9(b);
        jy9 jy9Var4 = new jy9(b);
        qwt qwtVar = new qwt();
        xws xwsVar = new xws(0.5f);
        swv swvVar = new swv();
        swvVar.a = qwtVar;
        swvVar.b = qwtVar;
        swvVar.c = qwtVar;
        swvVar.d = qwtVar;
        swvVar.e = xwsVar;
        swvVar.f = xwsVar;
        swvVar.g = xwsVar;
        swvVar.h = xwsVar;
        swvVar.i = jy9Var;
        swvVar.j = jy9Var2;
        swvVar.k = jy9Var3;
        swvVar.l = jy9Var4;
        floatingActionButton.setShapeAppearanceModel(swvVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setUpSplitButton() {
        int i = auj.a[getSplitButtonMode().ordinal()];
        if (i == 1) {
            getBinding().f.setVisibility(0);
            getBinding().h.setVisibility(4);
            FloatingActionButton floatingActionButton = getBinding().g;
            ViewGroup.LayoutParams layoutParams = floatingActionButton.getLayoutParams();
            if (layoutParams == null) {
                k530.j("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
                return;
            }
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
            marginLayoutParams.setMargins(marginLayoutParams.leftMargin, getResources().getDimensionPixelOffset(R.dimen.space_16), marginLayoutParams.rightMargin, marginLayoutParams.bottomMargin);
            floatingActionButton.setLayoutParams(layoutParams);
            return;
        }
        if (i != 2) {
            k530.a();
            return;
        }
        getBinding().f.setVisibility(4);
        getBinding().h.setVisibility(0);
        FloatingActionButton floatingActionButton2 = getBinding().g;
        ViewGroup.LayoutParams layoutParams2 = floatingActionButton2.getLayoutParams();
        if (layoutParams2 == null) {
            k530.j("null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            return;
        }
        ViewGroup.MarginLayoutParams marginLayoutParams2 = (ViewGroup.MarginLayoutParams) layoutParams2;
        marginLayoutParams2.setMargins(marginLayoutParams2.leftMargin, 0, marginLayoutParams2.rightMargin, marginLayoutParams2.bottomMargin);
        floatingActionButton2.setLayoutParams(layoutParams2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final fuj splitButtonMode_delegate$lambda$0(MapControlsFragment mapControlsFragment) {
        String string;
        euj eujVar = fuj.Companion;
        Bundle arguments = mapControlsFragment.getArguments();
        if (arguments == null || (string = arguments.getString(CONTROLS_SPLIT_BUTTON_MODE)) == null) {
            string = "";
        }
        eujVar.getClass();
        return euj.a(string);
    }

    public final twp getLocationPermissionManager() {
        twp twpVar = this.locationPermissionManager;
        if (twpVar != null) {
            return twpVar;
        }
        Intrinsics.l("locationPermissionManager");
        throw null;
    }

    public final el20 getViewModelFactory() {
        el20 el20Var = this.viewModelFactory;
        if (el20Var != null) {
            return el20Var;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        inflater.getClass();
        setBinding(cuj.b(inflater, container));
        ConstraintLayout constraintLayoutA = getBinding().a();
        constraintLayoutA.getClass();
        return constraintLayoutA;
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        view.getClass();
        super.onViewCreated(view, savedInstanceState);
        getBinding().d.d();
        getBinding().d.setOnClickListener(new xtj(this, (byte) 2));
        getBinding().g.setOnClickListener(new xtj(this, (byte) 3));
        getBinding().c.setOnClickListener(new xtj(this, (byte) 4));
        getBinding().i.setOnClickListener(new xtj(this, (byte) 5));
        getBinding().h.setOnClickListener(new xtj(this, (byte) 6));
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        un8 un8Var = new un8(viewLifecycleOwner);
        g1s g1sVar = getMapDisplayViewModel().J1;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf(un8Var, k7i.RESUMED, (ycd) g1sVar, (Continuation) null, (Object) this, (byte) 7), 3);
    }

    public final void setLocationPermissionManager(twp twpVar) {
        twpVar.getClass();
        this.locationPermissionManager = twpVar;
    }

    public final void setViewModelFactory(el20 el20Var) {
        el20Var.getClass();
        this.viewModelFactory = el20Var;
    }

    public void tileLayerSelected(String mapLayerUid) {
        i43 i43Var;
        i43[] i43VarArrValues = i43.values();
        int length = i43VarArrValues.length;
        int i = 0;
        while (true) {
            if (i >= length) {
                i43Var = null;
                break;
            }
            i43Var = i43VarArrValues[i];
            if (Intrinsics.f(i43Var.getLayerUid(), mapLayerUid)) {
                break;
            } else {
                i++;
            }
        }
        if (i43Var != null) {
            getMapDisplayViewModel().N6(i43Var);
        }
    }

    public final void updateCardCount(int position, int trailCount) {
        getBinding().e.setText(getString(R.string.photo_exhibit_position, Integer.valueOf(position + 1), Integer.valueOf(trailCount)));
    }

    public final void updateCardVisibility(boolean isVisible) {
        getBinding().e.setVisibility(isVisible ? 0 : 8);
    }

    public static /* synthetic */ void getLocationPermissionManager$annotations() {
    }
}
