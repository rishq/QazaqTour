package com.alltrails.invalid.localmunity.localfeed.search.ui;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import androidx.recyclerview.widget.RecyclerView;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.localfeed.search.ui.LocalFeedSearchFragment;
import com.alltrails.alltrails.ui.BaseFragment;
import defpackage.c55;
import defpackage.dgh;
import defpackage.dni;
import defpackage.e1s;
import defpackage.e78;
import defpackage.el20;
import defpackage.f2i;
import defpackage.fv5;
import defpackage.g4j;
import defpackage.g7;
import defpackage.gh5;
import defpackage.go;
import defpackage.h2f;
import defpackage.h7z;
import defpackage.k530;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nn1;
import defpackage.ot6;
import defpackage.p03;
import defpackage.p5j;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.unf;
import defpackage.uos;
import defpackage.vbh;
import defpackage.w4j;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.z4j;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\t²\u0006\f\u0010\u0006\u001a\u00020\u00058\nX\u008a\u0084\u0002²\u0006\u000e\u0010\b\u001a\u00020\u00078\n@\nX\u008a\u008e\u0002"}, d2 = {"Lcom/alltrails/alltrails/community/localfeed/search/ui/LocalFeedSearchFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "fv5", "Lp2v;", "searchBoxViewState", "", "wasKeyboardShown", "cmty-general"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LocalFeedSearchFragment extends BaseFragment {
    public el20 f;
    public final g7 g;
    public final g7 h;
    public final zn2 i;
    public boolean j;
    public static final /* synthetic */ dgh[] l = {new khl(LocalFeedSearchFragment.class, "binding", "getBinding()Lcom/alltrails/cmty/general/databinding/LocalFeedLocationSearchFragmentBinding;", 0)};
    public static final fv5 k = new fv5();

    public LocalFeedSearchFragment() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: u4j
            public final /* synthetic */ LocalFeedSearchFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                LocalFeedSearchFragment localFeedSearchFragment = this.c;
                switch (b2) {
                    case 0:
                        fv5 fv5Var = LocalFeedSearchFragment.k;
                        el20 el20Var = localFeedSearchFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        fv5 fv5Var2 = LocalFeedSearchFragment.k;
                        el20 el20Var2 = localFeedSearchFragment.f;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        uos uosVar = tos.a;
        final byte b2 = 1;
        this.g = new g7(uosVar.b(c55.class), new z4j(this, b), function0, new z4j(this, b2));
        Function0 function1 = new Function0(this) { // from class: u4j
            public final /* synthetic */ LocalFeedSearchFragment c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                LocalFeedSearchFragment localFeedSearchFragment = this.c;
                switch (b3) {
                    case 0:
                        fv5 fv5Var = LocalFeedSearchFragment.k;
                        el20 el20Var = localFeedSearchFragment.f;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    default:
                        fv5 fv5Var2 = LocalFeedSearchFragment.k;
                        el20 el20Var2 = localFeedSearchFragment.f;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                }
            }
        };
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new z4j(this, (byte) 2), (byte) 4));
        this.h = new g7(uosVar.b(p5j.class), new ot6(xvhVarA, (byte) 26), function1, new ot6(xvhVarA, (byte) 27));
        this.i = e78.h(this);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final g4j a0() {
        return (g4j) this.i.getValue(this, l[0]);
    }

    public final p5j b0() {
        return (p5j) this.h.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = layoutInflater.inflate(R.layout.local_feed_location_search_fragment, viewGroup, false);
        int i = R.id.cancelButton;
        TextView textView = (TextView) h7z.a(viewInflate, R.id.cancelButton);
        if (textView != null) {
            i = R.id.searchBar;
            if (((ConstraintLayout) h7z.a(viewInflate, R.id.searchBar)) != null) {
                i = R.id.searchBarCompose;
                ComposeView composeView = (ComposeView) h7z.a(viewInflate, R.id.searchBarCompose);
                if (composeView != null) {
                    i = R.id.searchList;
                    View viewA = h7z.a(viewInflate, R.id.searchList);
                    if (viewA != null) {
                        int i2 = R.id.composeNullStateContainer;
                        if (((ComposeView) h7z.a(viewA, R.id.composeNullStateContainer)) != null) {
                            i2 = R.id.noSearchResultsImage;
                            ImageView imageView = (ImageView) h7z.a(viewA, R.id.noSearchResultsImage);
                            if (imageView != null) {
                                i2 = R.id.noSearchResultsMessage;
                                TextView textView2 = (TextView) h7z.a(viewA, R.id.noSearchResultsMessage);
                                if (textView2 != null) {
                                    i2 = R.id.noSearchResultsMidGuide;
                                    if (((Guideline) h7z.a(viewA, R.id.noSearchResultsMidGuide)) != null) {
                                        i2 = R.id.noSearchResultsTitle;
                                        TextView textView3 = (TextView) h7z.a(viewA, R.id.noSearchResultsTitle);
                                        if (textView3 != null) {
                                            FrameLayout frameLayout = (FrameLayout) viewA;
                                            i2 = R.id.searchContainer;
                                            if (((ConstraintLayout) h7z.a(viewA, R.id.searchContainer)) != null) {
                                                i2 = R.id.searchRecycler;
                                                RecyclerView recyclerView = (RecyclerView) h7z.a(viewA, R.id.searchRecycler);
                                                if (recyclerView != null) {
                                                    g4j g4jVar = new g4j((ConstraintLayout) viewInflate, textView, composeView, new p03(frameLayout, imageView, textView2, textView3, frameLayout, recyclerView));
                                                    dgh dghVar = l[0];
                                                    zn2 zn2Var = this.i;
                                                    zn2Var.getClass();
                                                    dghVar.getClass();
                                                    zn2Var.d = g4jVar;
                                                    ConstraintLayout constraintLayout = a0().a;
                                                    constraintLayout.getClass();
                                                    return constraintLayout;
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        k530.j("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i2)));
                        return null;
                    }
                }
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("LocalFeedSearchFragment.Keys.WasKeyboardShown", this.j);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        this.j = bundle != null ? bundle.getBoolean("LocalFeedSearchFragment.Keys.WasKeyboardShown") : this.j;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        e1s e1sVar = b0().c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf(un8VarC, k7i.RESUMED, (ycd) e1sVar, (Continuation) null, (Object) this, (byte) 4), 3);
        g4j g4jVarA0 = a0();
        g4jVarA0.c.setContent(new gh5(true, 812647167, new w4j(this, (byte) 0)));
        g4jVarA0.b.setOnClickListener(new go(this, (byte) 24));
        ln1.f0(nn1.H(this), null, null, new h2f(this, null, (byte) 27), 3);
    }
}
