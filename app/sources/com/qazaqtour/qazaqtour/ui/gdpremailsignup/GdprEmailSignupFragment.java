package com.qazaqtour.qazaqtour.ui.gdpremailsignup;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import defpackage.ca6;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gwd;
import defpackage.isg;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.myh;
import defpackage.ot6;
import defpackage.s36;
import defpackage.s7c;
import defpackage.tb20;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.vbh;
import defpackage.vge;
import defpackage.xb;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.yge;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/gdpremailsignup/GdprEmailSignupFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "p510", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class GdprEmailSignupFragment extends BaseFragment {
    public el20 f;
    public final g7 g;

    public GdprEmailSignupFragment() {
        s7c s7cVar = new s7c(this, (byte) 16);
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new ca6(this, (byte) 22), (byte) 23));
        this.g = new g7(tos.a.b(yge.class), new ot6(xvhVarA, (byte) 18), s7cVar, new ot6(xvhVarA, (byte) 19));
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        setHasOptionsMenu(true);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        menu.getClass();
        menuInflater.getClass();
        menu.clear();
        menuInflater.inflate(R.menu.empty_menu, menu);
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        gwd gwdVarU = gwd.u(layoutInflater, viewGroup);
        gwdVarU.s(getViewLifecycleOwner());
        View view = gwdVarU.d;
        gwdVarU.v(new vge((yge) this.g.getValue()));
        Toolbar toolbar = (Toolbar) gwdVarU.u.c;
        toolbar.setTitle("");
        q activity = getActivity();
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar(toolbar);
        }
        xb xbVarV = V();
        if (xbVarV != null) {
            xbVarV.q(true);
        }
        registerForContextMenu(toolbar);
        TypedValue typedValue = new TypedValue();
        requireContext().getTheme().resolveAttribute(R.attr.denaliColorTextPrimary, typedValue, true);
        int color = requireContext().getColor(typedValue.resourceId);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        Drawable drawable = contextRequireContext.getDrawable(R.drawable.ic_denali_close);
        Drawable drawable2 = drawable != null ? drawable : null;
        if (drawable2 != null) {
            drawable2.setTint(color);
        }
        toolbar.setNavigationIcon(drawable2);
        view.getClass();
        tb20.A(view);
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        y supportFragmentManager;
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        q activity = getActivity();
        if (activity == null || (supportFragmentManager = activity.getSupportFragmentManager()) == null) {
            return true;
        }
        supportFragmentManager.X();
        return true;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        ycd ycdVarB6 = ((yge) this.g.getValue()).B6();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7i.STARTED, ycdVarB6, (Continuation) null, (Object) this, (byte) 27), 3);
    }
}
