package com.alltrails.alltrails.ui.list.createactivity;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.content.ListId;
import com.alltrails.cmty.collab.lists.ui.ListLeaveArguments;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;
import defpackage.a9;
import defpackage.a930;
import defpackage.ca6;
import defpackage.ced;
import defpackage.ck0;
import defpackage.cu6;
import defpackage.dgh;
import defpackage.dm;
import defpackage.du6;
import defpackage.e78;
import defpackage.el20;
import defpackage.emy;
import defpackage.et4;
import defpackage.f2i;
import defpackage.fv5;
import defpackage.g7;
import defpackage.gt6;
import defpackage.isg;
import defpackage.j740;
import defpackage.k0;
import defpackage.k530;
import defpackage.khl;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mgl;
import defpackage.mk1;
import defpackage.myh;
import defpackage.nn1;
import defpackage.nt6;
import defpackage.ot6;
import defpackage.p36;
import defpackage.p9q;
import defpackage.pt6;
import defpackage.q6c;
import defpackage.qt6;
import defpackage.r36;
import defpackage.rt6;
import defpackage.tos;
import defpackage.tt6;
import defpackage.tvu;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.ut6;
import defpackage.w8b;
import defpackage.ws6;
import defpackage.x2j;
import defpackage.xb;
import defpackage.xs6;
import defpackage.xvh;
import defpackage.ys6;
import defpackage.z68;
import defpackage.zn2;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0004B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, d2 = {"Lcom/alltrails/alltrails/ui/list/createactivity/CreateListFragment;", "Lcom/alltrails/alltrails/ui/BaseFragment;", "<init>", "()V", "fv5", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CreateListFragment extends BaseFragment {
    public el20 f;
    public final g7 g;
    public final zn2 h;
    public boolean i;
    public final xvh j;
    public static final /* synthetic */ dgh[] l = {new khl(CreateListFragment.class, "binding", "getBinding()Lcom/alltrails/databinding/CreateListFragmentBinding;", 0)};
    public static final fv5 k = new fv5();

    public CreateListFragment() {
        xs6 xs6Var = new xs6(this, (byte) 1);
        ca6 ca6Var = new ca6(this, (byte) 3);
        f2i f2iVar = f2i.NONE;
        xvh xvhVarA = myh.a(f2iVar, new ca6(ca6Var, (byte) 4));
        this.g = new g7(tos.a.b(du6.class), new ot6(xvhVarA, (byte) 0), xs6Var, new ot6(xvhVarA, (byte) 1));
        this.h = e78.h(this);
        this.j = myh.a(f2iVar, new xs6(this, (byte) 2));
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final pt6 a0() {
        return (pt6) this.h.getValue(this, l[0]);
    }

    public final ListId b0() {
        Bundle arguments = getArguments();
        long j = arguments != null ? arguments.getLong("existing list remote id key") : 0L;
        Bundle arguments2 = getArguments();
        return new ListId(j, arguments2 != null ? arguments2.getLong("existing list local id key") : 0L);
    }

    public final du6 c0() {
        return (du6) this.g.getValue();
    }

    public final void d0() {
        ut6 ut6Var;
        q qVarRequireActivity = requireActivity();
        xvh xvhVar = this.j;
        ListLeaveArguments listLeaveArguments = (ListLeaveArguments) xvhVar.getValue();
        if ((listLeaveArguments instanceof ListLeaveArguments.LeaveAsOwnerWithInstantTransfer) || Intrinsics.f(listLeaveArguments, ListLeaveArguments.LeaveListAsCollaborator.b)) {
            ut6Var = ut6.ListLeft;
        } else if (Intrinsics.f(listLeaveArguments, ListLeaveArguments.DeleteList.b)) {
            ut6Var = ut6.ListDeleted;
        } else {
            if (!Intrinsics.f(listLeaveArguments, ListLeaveArguments.LeaveListAsOwnerRequiringTransferSelection.b)) {
                k530.a();
                return;
            }
            ut6Var = ut6.RequiresOwnershipTransfer;
        }
        Bundle arguments = getArguments();
        long j = arguments != null ? arguments.getLong("existing list local id key") : 0L;
        Intent intent = new Intent();
        intent.putExtra("existing list local id key", j);
        intent.putExtra("CreateListActivity.Keys.ListLeaveArguments", (ListLeaveArguments) xvhVar.getValue());
        qVarRequireActivity.setResult(ut6Var.getCode(), intent);
        qVarRequireActivity.finish();
    }

    public final void e0(int i, TextInputLayout textInputLayout, Function1 function1) {
        uq50.O(new ced(j740.v(new a9(p9q.q(c0().l), function1, (byte) 18)), new nt6(this, textInputLayout, i, null), (byte) 2), nn1.H(this));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        tt6 tt6Var;
        ck0 ck0Var;
        layoutInflater.getClass();
        int i = pt6.E;
        byte b = 0;
        pt6 pt6Var = (pt6) z68.c(layoutInflater, R.layout.create_list_fragment, viewGroup, false);
        mgl mglVar = c0().l;
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        du6 du6VarC0 = c0();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        qt6 qt6Var = (qt6) pt6Var;
        qt6Var.D = new ws6(mglVar, viewLifecycleOwner, du6VarC0, contextRequireContext, (ListLeaveArguments) this.j.getValue());
        synchronized (qt6Var) {
            qt6Var.K |= 128;
        }
        qt6Var.m(21);
        qt6Var.p();
        pt6Var.s(getViewLifecycleOwner());
        zn2 zn2Var = this.h;
        dgh dghVar = l[0];
        zn2Var.getClass();
        dghVar.getClass();
        zn2Var.d = pt6Var;
        String string = x2j.l0(b0().b) == null ? getString(R.string.create_a_new_list) : getString(R.string.menu_edit_list_details);
        string.getClass();
        q activity = getActivity();
        Continuation continuation = null;
        mk1 mk1Var = activity instanceof mk1 ? (mk1) activity : null;
        byte b2 = 1;
        if (mk1Var != null) {
            mk1Var.setSupportActionBar(a0().C.s);
            xb supportActionBar = mk1Var.getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.z(string);
            }
            xb supportActionBar2 = mk1Var.getSupportActionBar();
            if (supportActionBar2 != null) {
                supportActionBar2.q(true);
            }
            xb supportActionBar3 = mk1Var.getSupportActionBar();
            if (supportActionBar3 != null) {
                supportActionBar3.v();
            }
        }
        setHasOptionsMenu(true);
        du6 du6VarC1 = c0();
        ListId listIdB0 = b0();
        Bundle arguments = getArguments();
        if (arguments == null || (tt6Var = (tt6) q6c.k(arguments, "create list mode", tt6.class)) == null) {
            tt6Var = rt6.b;
        }
        tt6 tt6Var2 = tt6Var;
        Bundle arguments2 = getArguments();
        if (arguments2 == null || (ck0Var = (ck0) q6c.k(arguments2, "creation screen", ck0.class)) == null) {
            k530.f("CREATION_SCREEN was not provided");
            return null;
        }
        ln1.f0(a930.G(du6VarC1), null, null, new cu6(listIdB0, tt6Var2, du6VarC1, ck0Var, null), 3);
        getChildFragmentManager().k0(getViewLifecycleOwner(), new p36(this, (byte) 27));
        TextInputEditText textInputEditText = a0().t;
        textInputEditText.getClass();
        textInputEditText.setOnEditorActionListener(new emy(new xs6(this, b), b2));
        uq50.O(new ced(j740.v(new k0(p9q.q(c0().l), (byte) 21)), new gt6(this, continuation, b2), (byte) 2), nn1.H(this));
        View view = a0().d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        q activity = getActivity();
        if (activity == null) {
            return true;
        }
        activity.finish();
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        ut3.m0(ln1.D0(c0().o.w(tvu.e), "CreateListFragment", null, null, new et4(this, (byte) 1), 6), this);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onSaveInstanceState(Bundle bundle) {
        bundle.getClass();
        super.onSaveInstanceState(bundle);
        bundle.putBoolean("CreateListFragment.Keys.WasStartFocusApplied", this.i);
    }

    @Override // com.alltrails.alltrails.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        this.i = bundle != null ? bundle.getBoolean("CreateListFragment.Keys.WasStartFocusApplied") : this.i;
        byte b = 0;
        uq50.O(new ced(new w8b(new dm(new dm(new k0(p9q.q(c0().l), (byte) 20), (byte) 6), (byte) 5), (byte) 1), new gt6(this, null, b), (byte) 2), nn1.H(this));
        TextInputEditText textInputEditText = a0().t;
        textInputEditText.setImeOptions(6);
        textInputEditText.setRawInputType(1);
        TextInputLayout textInputLayout = a0().x;
        textInputLayout.getClass();
        e0(100, textInputLayout, new r36((byte) 29));
        TextInputLayout textInputLayout2 = a0().u;
        textInputLayout2.getClass();
        e0(1000, textInputLayout2, new ys6(b));
    }
}
