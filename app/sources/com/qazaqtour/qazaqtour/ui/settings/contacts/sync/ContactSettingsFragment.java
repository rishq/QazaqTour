package com.qazaqtour.qazaqtour.ui.settings.contacts.sync;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import defpackage.ca6;
import defpackage.dgh;
import defpackage.e78;
import defpackage.ea6;
import defpackage.eh4;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g7;
import defpackage.hw;
import defpackage.hw5;
import defpackage.in3;
import defpackage.isg;
import defpackage.iw;
import defpackage.k7i;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mvv;
import defpackage.myh;
import defpackage.nn1;
import defpackage.s36;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.vbh;
import defpackage.w7i;
import defpackage.xs4;
import defpackage.xvd;
import defpackage.xvh;
import defpackage.yvd;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/settings/contacts/sync/ContactSettingsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "hw5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ContactSettingsFragment extends Fragment {
    public el20 b;
    public final g7 c;
    public final zn2 d;
    public mvv e;
    public static final /* synthetic */ dgh[] g = {new khl(ContactSettingsFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentContactSettingsBinding;", 0)};
    public static final hw5 f = new hw5();

    public ContactSettingsFragment() {
        in3 in3Var = new in3(this, (byte) 24);
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new hw(this, (byte) 29), (byte) 0));
        this.c = new g7(tos.a.b(ea6.class), new iw(xvhVarA, (byte) 24), in3Var, new iw(xvhVarA, (byte) 25));
        this.d = e78.h(this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = xvd.z;
        xvd xvdVar = (xvd) z68.c(layoutInflater, R.layout.fragment_contact_settings, viewGroup, false);
        xvdVar.s(getViewLifecycleOwner());
        ea6 ea6Var = (ea6) this.c.getValue();
        w7i w7iVarH = nn1.H(this);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        xs4 xs4Var = new xs4(ea6Var, w7iVarH, contextRequireContext);
        yvd yvdVar = (yvd) xvdVar;
        yvdVar.y = xs4Var;
        synchronized (yvdVar) {
            yvdVar.B |= 16;
        }
        yvdVar.m(3);
        yvdVar.p();
        zn2 zn2Var = this.d;
        dgh[] dghVarArr = g;
        dgh dghVar = dghVarArr[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = xvdVar;
        View view = ((xvd) this.d.getValue(this, dghVarArr[0])).d;
        view.getClass();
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

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((ea6) this.c.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new s36(un8VarC, k7i.STARTED, eh4Var, (Continuation) null, this, (byte) 3), 3);
    }
}
