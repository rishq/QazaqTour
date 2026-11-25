package com.qazaqtour.qazaqtour.ui.user.reviews.selfreviews;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.recyclerview.widget.RecyclerView;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.google.android.material.appbar.MaterialToolbar;
import defpackage.a3k;
import defpackage.a5d;
import defpackage.b8v;
import defpackage.bis;
import defpackage.c6x;
import defpackage.dcs;
import defpackage.djq;
import defpackage.eh4;
import defpackage.el20;
import defpackage.eo1;
import defpackage.f2i;
import defpackage.g7;
import defpackage.gfi;
import defpackage.gru;
import defpackage.hm2;
import defpackage.hnt;
import defpackage.hz0;
import defpackage.isg;
import defpackage.k7i;
import defpackage.kiu;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.mcu;
import defpackage.mgl;
import defpackage.myh;
import defpackage.nhv;
import defpackage.ohv;
import defpackage.qin;
import defpackage.rhv;
import defpackage.s7j;
import defpackage.suu;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vnh;
import defpackage.vtt;
import defpackage.w7f;
import defpackage.wxo;
import defpackage.xb;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.z13;
import defpackage.z68;
import defpackage.z85;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/user/reviews/selfreviews/SelfReviewsFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class SelfReviewsFragment extends BaseFragment {
    public el20 f;
    public hm2 g;
    public hz0 h;
    public z85 i;
    public final g7 j;
    public final g7 k;
    public final long l;
    public final v2y m;
    public final v2y n;

    public SelfReviewsFragment() {
        nhv nhvVar = new nhv(this, (byte) 0);
        ohv ohvVar = new ohv(this, (byte) 0);
        f2i f2iVar = f2i.NONE;
        xvh xvhVarA = myh.a(f2iVar, new dcs(ohvVar, (byte) 8));
        uos uosVar = tos.a;
        this.j = new g7(uosVar.b(rhv.class), new a3k(xvhVarA, (byte) 26), nhvVar, new a3k(xvhVarA, (byte) 27));
        nhv nhvVar2 = new nhv(this, (byte) 2);
        xvh xvhVarA2 = myh.a(f2iVar, new dcs(new ohv(this, (byte) 1), (byte) 9));
        this.k = new g7(uosVar.b(hnt.class), new a3k(xvhVarA2, (byte) 28), nhvVar2, new a3k(xvhVarA2, (byte) 29));
        this.l = UUID.randomUUID().getLeastSignificantBits();
        this.m = myh.b(new mcu((byte) 18));
        this.n = myh.b(new nhv(this, (byte) 3));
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

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = gfi.z;
        gfi gfiVar = (gfi) z68.c(layoutInflater, R.layout.list_content_with_collapsing_header, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(gfiVar, viewLifecycleOwner);
        RecyclerView recyclerView = gfiVar.s;
        gfiVar.u(false);
        MaterialToolbar materialToolbar = gfiVar.w;
        materialToolbar.getClass();
        materialToolbar.setTitle(getString(R.string.user_reviews));
        q activity = getActivity();
        z13 z13Var = activity instanceof z13 ? (z13) activity : null;
        if (z13Var != null) {
            z13Var.setSupportActionBar(materialToolbar);
        }
        xb xbVarV = V();
        if (xbVarV != null) {
            xbVarV.q(true);
        }
        registerForContextMenu(materialToolbar);
        g7 g7Var = this.j;
        ((rhv) g7Var.getValue()).B6();
        w7f w7fVar = new w7f();
        recyclerView.setAdapter(w7fVar);
        recyclerView.setItemAnimator(null);
        b8v b8vVar = new b8v();
        w7fVar.a(b8vVar);
        mgl mglVar = ((rhv) g7Var.getValue()).j;
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        vnh vnhVarD0 = ln1.D0(new qin(eo1.p(new qin(ut3.T0(viewLifecycleOwner2, mglVar), new bis(new gru((byte) 25), (byte) 17), (byte) 0)), new bis(new kiu(this, (byte) 15), (byte) 18), (byte) 0), "SelfReviewsFragment", null, null, new a5d(b8vVar, (byte) 1), 6);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        ut3.l0(vnhVarD0, viewLifecycleOwner3);
        mgl mglVar2 = ((rhv) g7Var.getValue()).j;
        l8i viewLifecycleOwner4 = getViewLifecycleOwner();
        viewLifecycleOwner4.getClass();
        vnh vnhVarD1 = ln1.D0(new qin(ut3.T0(viewLifecycleOwner4, mglVar2), new bis(new gru((byte) 26), (byte) 16), (byte) 0), "SelfReviewsFragment", null, null, new suu(b8vVar, this, (byte) 15), 6);
        l8i viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        ut3.l0(vnhVarD1, viewLifecycleOwner5);
        l8i viewLifecycleOwner6 = getViewLifecycleOwner();
        viewLifecycleOwner6.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner6.getLifecycle()), null, null, new wxo(new un8(viewLifecycleOwner6), k7i.STARTED, (ycd) eo1.q((c6x) ((hnt) this.k.getValue()).p.getValue(), 1), (Continuation) null, (Object) b8vVar, (Object) this, (byte) 9), 3);
        View view = gfiVar.d;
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
    public final void onResume() {
        super.onResume();
        ((rhv) this.j.getValue()).g.b();
        hz0 hz0Var = this.h;
        if (hz0Var == null) {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
        hm2 hm2Var = this.g;
        if (hm2Var != null) {
            hz0Var.b(new vtt(String.valueOf(hm2Var.k.p()), true));
        } else {
            Intrinsics.l("authenticationManager");
            throw null;
        }
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((hnt) this.k.getValue()).d.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8VarC, k7i.STARTED, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 15), 3);
    }
}
