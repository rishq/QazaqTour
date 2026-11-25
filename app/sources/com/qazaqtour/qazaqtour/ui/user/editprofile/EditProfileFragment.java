package com.qazaqtour.qazaqtour.ui.user.editprofile;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.q;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import defpackage.au6;
import defpackage.ba20;
import defpackage.bfw;
import defpackage.ca6;
import defpackage.cn1;
import defpackage.ct10;
import defpackage.ddw;
import defpackage.de5;
import defpackage.dz9;
import defpackage.egn;
import defpackage.el20;
import defpackage.ez9;
import defpackage.f2b;
import defpackage.f2i;
import defpackage.fz9;
import defpackage.g0r;
import defpackage.g7;
import defpackage.h6y;
import defpackage.hct;
import defpackage.hm2;
import defpackage.hz0;
import defpackage.i60;
import defpackage.isg;
import defpackage.iz4;
import defpackage.jdr;
import defpackage.jz4;
import defpackage.l8i;
import defpackage.lgw;
import defpackage.ln1;
import defpackage.lz9;
import defpackage.mgl;
import defpackage.mri;
import defpackage.myh;
import defpackage.mz9;
import defpackage.nyi;
import defpackage.oq9;
import defpackage.ot6;
import defpackage.p37;
import defpackage.q0b;
import defpackage.rew;
import defpackage.s7j;
import defpackage.s9;
import defpackage.tcr;
import defpackage.tos;
import defpackage.tuc;
import defpackage.ucr;
import defpackage.uln;
import defpackage.ut3;
import defpackage.wb20;
import defpackage.wco;
import defpackage.ws10;
import defpackage.xb;
import defpackage.xme;
import defpackage.xvh;
import defpackage.yb8;
import defpackage.z13;
import defpackage.z420;
import defpackage.z5e;
import defpackage.z68;
import defpackage.zd5;
import defpackage.zi6;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/user/editprofile/EditProfileFragment;", "Lcom/qazaqtour/qazaqtour/ui/BaseFragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class EditProfileFragment extends BaseFragment {
    public el20 f;
    public zi6 g;
    public hz0 h;
    public final g7 i;

    public EditProfileFragment() {
        p37 p37Var = new p37(this, (byte) 15);
        xvh xvhVarA = myh.a(f2i.NONE, new ca6(new ca6(this, (byte) 6), (byte) 7));
        this.i = new g7(tos.a.b(lz9.class), new ot6(xvhVarA, (byte) 2), p37Var, new ot6(xvhVarA, (byte) 3));
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    public final lz9 a0() {
        return (lz9) this.i.getValue();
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
        super.onCreateOptionsMenu(menu, menuInflater);
        menuInflater.inflate(R.menu.save_menu_item, menu);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        lgw bfwVar;
        layoutInflater.getClass();
        int i = ez9.A;
        ez9 ez9Var = (ez9) z68.c(layoutInflater, R.layout.edit_profile_fragment, viewGroup, false);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s7j.U(ez9Var, viewLifecycleOwner);
        mgl mglVar = a0().i;
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        i60 i60Var = new i60(mglVar, viewLifecycleOwner2, contextRequireContext);
        fz9 fz9Var = (fz9) ez9Var;
        fz9Var.y = i60Var;
        synchronized (fz9Var) {
            fz9Var.N |= 2048;
        }
        fz9Var.m(21);
        fz9Var.p();
        fz9Var.z = this;
        synchronized (fz9Var) {
            fz9Var.N |= 4096;
        }
        fz9Var.m(16);
        fz9Var.p();
        Toolbar toolbar = ez9Var.x;
        toolbar.getClass();
        toolbar.setTitle(getString(R.string.edit_profile_title));
        q activity = getActivity();
        z13 z13Var = activity instanceof z13 ? (z13) activity : null;
        if (z13Var != null) {
            z13Var.setSupportActionBar(toolbar);
        }
        xb xbVarV = V();
        byte b = 1;
        if (xbVarV != null) {
            xbVarV.q(true);
        }
        registerForContextMenu(toolbar);
        mgl mglVar2 = (mgl) i60Var.b;
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        mri.a0(mglVar2, viewLifecycleOwner3, new dz9(this, b));
        mgl mglVar3 = (mgl) i60Var.d;
        l8i viewLifecycleOwner4 = getViewLifecycleOwner();
        viewLifecycleOwner4.getClass();
        mri.a0(mglVar3, viewLifecycleOwner4, new dz9(this, (byte) 2));
        mgl mglVar4 = (mgl) i60Var.e;
        l8i viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        mri.a0(mglVar4, viewLifecycleOwner5, new dz9(this, (byte) 3));
        mgl mglVar5 = (mgl) i60Var.f;
        l8i viewLifecycleOwner6 = getViewLifecycleOwner();
        viewLifecycleOwner6.getClass();
        mri.a0(mglVar5, viewLifecycleOwner6, new dz9(this, (byte) 4));
        mgl mglVar6 = (mgl) i60Var.g;
        l8i viewLifecycleOwner7 = getViewLifecycleOwner();
        viewLifecycleOwner7.getClass();
        mri.a0(mglVar6, viewLifecycleOwner7, new dz9(this, (byte) 5));
        lz9 lz9VarA0 = a0();
        tuc tucVar = lz9VarA0.c;
        s9 s9Var = (s9) tucVar.b;
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        ct10 ct10VarI = ws10Var.a.i();
        String strI = ct10VarI != null ? ct10VarI.I() : null;
        if (strI == null) {
            strI = "";
        }
        ws10 ws10Var2 = s9Var.a.k;
        ws10Var2.getClass();
        ct10 ct10VarI2 = ws10Var2.a.i();
        String strM0 = ct10VarI2 != null ? ct10VarI2.m0() : null;
        if (strM0 == null) {
            strM0 = "";
        }
        ws10 ws10Var3 = s9Var.a.k;
        ws10Var3.getClass();
        String strK = ws10Var3.k();
        jdr jdrVar = new jdr(strI, strM0, strK != null ? strK : "");
        s9 s9Var2 = (s9) tucVar.b;
        s9Var2.getClass();
        ws10 ws10Var4 = s9Var2.a.k;
        ws10Var4.getClass();
        if (ws10Var4.t()) {
            ba20 ba20Var = (ba20) tucVar.c;
            bfwVar = new bfw(ba20Var.f0(ba20Var.t.getMe().A(), "current user").l((q0b) tucVar.d), new wco(new egn((Object) tucVar, (byte) 29), (byte) 11), b);
        } else {
            bfwVar = ddw.e(new RuntimeException("user is not logged in"));
        }
        lz9VarA0.l.a(ln1.B0(ddw.n(bfwVar, lz9VarA0.m, hct.q).g(lz9VarA0.g), "EditProfileViewModel", null, new yb8((Object) lz9VarA0, (Object) jdrVar, (byte) 25), 2));
        View view = ez9Var.d;
        view.getClass();
        return view;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:49:0x0116  */
    /* JADX WARN: Code duplicated, block: B:55:0x013a A[LOOP:1: B:53:0x0134->B:55:0x013a, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x0121 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x0110 A[SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        String str;
        String str2;
        mz9 mz9Var;
        ArrayList arrayList;
        ArrayList arrayList2;
        Iterator it;
        menuItem.getClass();
        int itemId = menuItem.getItemId();
        byte b = 1;
        if (itemId == 16908332) {
            requireActivity().getOnBackPressedDispatcher().c();
            return true;
        }
        if (itemId != R.id.menu_save) {
            return super.onOptionsItemSelected(menuItem);
        }
        lz9 lz9VarA0 = a0();
        zi6 zi6Var = this.g;
        if (zi6Var == null) {
            Intrinsics.l("editProfileErrorStringProvider");
            throw null;
        }
        Context context = zi6Var.a;
        mgl mglVar = lz9VarA0.i;
        mz9 mz9Var2 = (mz9) mglVar.d();
        if (mz9Var2 != null) {
            String str3 = mz9Var2.c;
            String string = "";
            if (StringsKt.T(mz9Var2.a)) {
                String string2 = context.getString(R.string.input_required_firstname);
                string2.getClass();
                str = string2;
            } else {
                str = "";
            }
            if (StringsKt.T(mz9Var2.b)) {
                String string3 = context.getString(R.string.input_required_lastname);
                string3.getClass();
                str2 = string3;
            } else {
                str2 = "";
            }
            if (StringsKt.T(str3)) {
                string = context.getString(R.string.input_required_email);
                string.getClass();
            } else if (!wb20.a(str3)) {
                string = context.getString(R.string.input_rule_email_invalid);
                string.getClass();
            }
            String str4 = string;
            Object objD = mglVar.d();
            if (objD != null) {
                mglVar.k(mz9.a((mz9) objD, null, null, null, null, null, null, null, str, str2, str4, "", false, 2175));
            }
            List listJ = iz4.j(str, str2, str4);
            if ((listJ instanceof Collection) && listJ.isEmpty()) {
                mz9Var = (mz9) mglVar.d();
                if (mz9Var != null) {
                    String str5 = mz9Var.c;
                    tcr tcrVar = lz9VarA0.d;
                    String str6 = mz9Var.a;
                    String str7 = mz9Var.b;
                    String string4 = StringsKt.r0(mz9Var.d).toString();
                    String str8 = mz9Var.f;
                    List list = mz9Var.e;
                    arrayList = new ArrayList();
                    for (Object obj : list) {
                        if (((h6y) obj).c) {
                            arrayList.add(obj);
                        }
                    }
                    arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((h6y) it.next()).a);
                    }
                    string4.getClass();
                    z420 z420Var = tcrVar.a;
                    g0r g0rVar = tcrVar.b;
                    de5 de5VarA0 = z420.a0(z420Var, str6, str7, str5, str8, g0rVar.e(), g0rVar.d(), g0rVar.a(), g0rVar.c(), arrayList2, null, string4, 1024);
                    z420 z420Var2 = tcrVar.a;
                    z420Var2.getClass();
                    zd5 zd5Var = new zd5(de5VarA0, new zd5(new de5(new f2b(false, z420Var2), (byte) 1), cn1.h, b), 0 == true ? 1 : 0);
                    xme xmeVar = lz9VarA0.e;
                    z420 z420Var3 = (z420) xmeVar.b;
                    long jP = ((hm2) xmeVar.c).k.p();
                    z420Var3.getClass();
                    lz9VarA0.l.a(ln1.D0(new bfw(new bfw(new rew(new z5e((Object) z420Var3, jP, (Object) str5, (byte) 10), 0 == true ? 1 : 0).l((q0b) xmeVar.d), new wco(new ucr(zi6Var, 0 == true ? 1 : 0), (byte) 12), b), new au6(new oq9((Object) zd5Var, (byte) 6), (byte) 15), 0 == true ? 1 : 0).m().B(new nyi()).w(lz9VarA0.g), "EditProfileViewModel", null, null, new yb8((Object) lz9VarA0, (Object) zi6Var, (byte) 26), 6));
                    return true;
                }
            } else {
                Iterator it2 = listJ.iterator();
                while (it2.hasNext()) {
                    if (((String) it2.next()).length() == 0) {
                    }
                }
                mz9Var = (mz9) mglVar.d();
                if (mz9Var != null) {
                    String str9 = mz9Var.c;
                    tcr tcrVar2 = lz9VarA0.d;
                    String str10 = mz9Var.a;
                    String str11 = mz9Var.b;
                    String string5 = StringsKt.r0(mz9Var.d).toString();
                    String str12 = mz9Var.f;
                    List list2 = mz9Var.e;
                    arrayList = new ArrayList();
                    while (r3.hasNext()) {
                        if (((h6y) obj).c) {
                            arrayList.add(obj);
                        }
                    }
                    arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(((h6y) it.next()).a);
                    }
                    string5.getClass();
                    z420 z420Var4 = tcrVar2.a;
                    g0r g0rVar2 = tcrVar2.b;
                    de5 de5VarA1 = z420.a0(z420Var4, str10, str11, str9, str12, g0rVar2.e(), g0rVar2.d(), g0rVar2.a(), g0rVar2.c(), arrayList2, null, string5, 1024);
                    z420 z420Var5 = tcrVar2.a;
                    z420Var5.getClass();
                    zd5 zd5Var2 = new zd5(de5VarA1, new zd5(new de5(new f2b(false, z420Var5), (byte) 1), cn1.h, b), 0 == true ? 1 : 0);
                    xme xmeVar2 = lz9VarA0.e;
                    z420 z420Var6 = (z420) xmeVar2.b;
                    long jP2 = ((hm2) xmeVar2.c).k.p();
                    z420Var6.getClass();
                    lz9VarA0.l.a(ln1.D0(new bfw(new bfw(new rew(new z5e((Object) z420Var6, jP2, (Object) str9, (byte) 10), 0 == true ? 1 : 0).l((q0b) xmeVar2.d), new wco(new ucr(zi6Var, 0 == true ? 1 : 0), (byte) 12), b), new au6(new oq9((Object) zd5Var2, (byte) 6), (byte) 15), 0 == true ? 1 : 0).m().B(new nyi()).w(lz9VarA0.g), "EditProfileViewModel", null, null, new yb8((Object) lz9VarA0, (Object) zi6Var, (byte) 26), 6));
                    return true;
                }
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        hz0 hz0Var = this.h;
        if (hz0Var == null) {
            Intrinsics.l("analyticsLogger");
            throw null;
        }
        hz0Var.b(new uln((byte) 10));
        ut3.m0(ln1.D0(a0().k, "EditProfileFragment", null, null, new dz9(this, (byte) 0), 6), this);
    }
}
