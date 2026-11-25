package com.qazaqtour.qazaqtour.ui.settings.contacts.remove;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import com.qazaqtour.qazaqtour.R;
import defpackage.a3k;
import defpackage.c1t;
import defpackage.dcs;
import defpackage.djq;
import defpackage.dl;
import defpackage.eh4;
import defpackage.el20;
import defpackage.f2i;
import defpackage.g1s;
import defpackage.g7;
import defpackage.isg;
import defpackage.k7i;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.myh;
import defpackage.nn1;
import defpackage.pyd;
import defpackage.qyd;
import defpackage.tos;
import defpackage.u;
import defpackage.un8;
import defpackage.vbh;
import defpackage.w7i;
import defpackage.w8r;
import defpackage.xvh;
import defpackage.ycd;
import defpackage.z68;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/settings/contacts/remove/RemoveContactsFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class RemoveContactsFragment extends Fragment {
    public el20 b;
    public final g7 c;

    public RemoveContactsFragment() {
        w8r w8rVar = new w8r(this, (byte) 14);
        xvh xvhVarA = myh.a(f2i.NONE, new dcs(new dcs(this, (byte) 5), (byte) 6));
        this.c = new g7(tos.a.b(c1t.class), new a3k(xvhVarA, (byte) 24), w8rVar, new a3k(xvhVarA, (byte) 25));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        int i = pyd.y;
        pyd pydVar = (pyd) z68.c(layoutInflater, R.layout.fragment_remove_contacts, viewGroup, false);
        pydVar.s(getViewLifecycleOwner());
        g1s g1sVar = ((c1t) this.c.getValue()).d.d;
        c1t c1tVar = (c1t) this.c.getValue();
        w7i w7iVarH = nn1.H(this);
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        dl dlVar = new dl(g1sVar, c1tVar, w7iVarH, contextRequireContext);
        qyd qydVar = (qyd) pydVar;
        qydVar.x = dlVar;
        synchronized (qydVar) {
            qydVar.B |= 128;
        }
        qydVar.m(3);
        qydVar.p();
        View view = pydVar.d;
        view.getClass();
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = ((c1t) this.c.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new djq(un8VarC, k7i.STARTED, (ycd) eh4Var, (Continuation) null, (Object) this, (byte) 9), 3);
    }
}
