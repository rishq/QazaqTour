package com.qazaqtour.qazaqtour.ui.photo;

import android.database.DataSetObserver;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import com.qazaqtour.qazaqtour.ui.photo.UserPhotoFragment;
import com.qazaqtour.qazaqtour.ui.util.HackyViewPager;
import defpackage.al5;
import defpackage.ba20;
import defpackage.baj;
import defpackage.ccq;
import defpackage.cn1;
import defpackage.el20;
import defpackage.euw;
import defpackage.f420;
import defpackage.fm2;
import defpackage.g5e;
import defpackage.gfw;
import defpackage.gif;
import defpackage.h5e;
import defpackage.hm2;
import defpackage.hw6;
import defpackage.hz0;
import defpackage.isg;
import defpackage.ji1;
import defpackage.ll20;
import defpackage.ncq;
import defpackage.o91;
import defpackage.oo3;
import defpackage.pd00;
import defpackage.pnk;
import defpackage.q0b;
import defpackage.qhn;
import defpackage.qin;
import defpackage.r01;
import defpackage.r96;
import defpackage.rew;
import defpackage.syi;
import defpackage.tos;
import defpackage.tvu;
import defpackage.ud00;
import defpackage.uk8;
import defpackage.vaz;
import defpackage.vf3;
import defpackage.vyi;
import defpackage.wq10;
import defpackage.z420;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.List;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public class UserPhotoFragment extends BasePhotoFragment {
    public ncq A;
    public pd00 l;
    public List m;
    public long n;
    public String o;
    public long p;
    public long q;
    public wq10 r;
    public ud00 s;
    public int t = -2;
    public z420 u;
    public ba20 v;
    public vyi w;
    public hm2 x;
    public hz0 y;
    public el20 z;

    public static UserPhotoFragment f0(long j, long j2, long j3, String str) {
        UserPhotoFragment userPhotoFragment = new UserPhotoFragment();
        Bundle bundle = new Bundle(4);
        bundle.putLong("KEY_USER_REMOTE_ID", j);
        bundle.putString("KEY_USER_UUID", str);
        bundle.putLong("KEY_PHOTO_LOCAL_ID", j2);
        bundle.putLong("KEY_PHOTO_REMOTE_ID", j3);
        userPhotoFragment.setArguments(bundle);
        return userPhotoFragment;
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return false;
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment
    public final void a0(int i) {
        this.A.F6(i);
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment
    public final void b0() {
        h5e h5eVar = cn1.f;
        g5e g5eVar = cn1.e;
        final byte b = 3;
        final byte b2 = 2;
        final byte b3 = 1;
        if (this.x.k.t() && this.x.k.p() == this.n) {
            al5 al5VarW = W();
            z420 z420Var = this.u;
            long j = this.n;
            z420Var.getClass();
            vf3 vf3Var = new vf3(new uk8(z420Var, j, (byte) 4), (byte) 2);
            q0b q0bVar = tvu.a;
            qhn qhnVarE = vf3Var.E(q0bVar);
            gif gifVar = tvu.e;
            al5VarW.a(new qin(qhnVarE.w(gifVar), new vaz((byte) 17), (byte) 1).C(new r96(this) { // from class: g33
                public final /* synthetic */ UserPhotoFragment c;

                {
                    this.c = this;
                }

                @Override // defpackage.r96
                public final void accept(Object obj) {
                    byte b4 = b2;
                    UserPhotoFragment userPhotoFragment = this.c;
                    switch (b4) {
                        case 0:
                            userPhotoFragment.X().g(Boolean.TRUE);
                            break;
                        case 1:
                            userPhotoFragment.X().g(Boolean.FALSE);
                            break;
                        case 2:
                            List list = (List) obj;
                            if (userPhotoFragment.s != null) {
                                int currentItem = ((HackyViewPager) userPhotoFragment.i.c).getCurrentItem();
                                userPhotoFragment.t = currentItem;
                                if (currentItem > list.size() - 1) {
                                    userPhotoFragment.t = list.size() - 1;
                                }
                            }
                            ud00 ud00Var = new ud00();
                            ud00Var.e = false;
                            ud00Var.f = new v93();
                            ud00Var.c = new ArrayList();
                            userPhotoFragment.s = ud00Var;
                            userPhotoFragment.d0(ud00Var);
                            if (userPhotoFragment.x.k.t()) {
                                ud00 ud00Var2 = userPhotoFragment.s;
                                userPhotoFragment.x.c();
                                ud00Var2.getClass();
                            }
                            List list2 = (List) new bfw(qgn.t(list).I(), new xi50(new e420((byte) 0), (byte) 25), (byte) 1).d();
                            userPhotoFragment.m = list2;
                            if (list2 != null && !list2.isEmpty()) {
                                userPhotoFragment.l = (pd00) qgn.t(userPhotoFragment.m).q(new ozz(userPhotoFragment, (byte) 27)).e(null);
                                userPhotoFragment.p = 0L;
                                userPhotoFragment.q = 0L;
                            }
                            if (userPhotoFragment.isVisible()) {
                                userPhotoFragment.g0();
                            }
                            break;
                        default:
                            userPhotoFragment.r = (wq10) obj;
                            break;
                    }
                }
            }, new pnk("UserPhotoFragment", "Error retrieving user photos", (byte) 1), g5eVar, h5eVar));
            W().a(this.v.c0(this.n).E(q0bVar).w(gifVar).C(new r96(this) { // from class: g33
                public final /* synthetic */ UserPhotoFragment c;

                {
                    this.c = this;
                }

                @Override // defpackage.r96
                public final void accept(Object obj) {
                    byte b4 = b;
                    UserPhotoFragment userPhotoFragment = this.c;
                    switch (b4) {
                        case 0:
                            userPhotoFragment.X().g(Boolean.TRUE);
                            break;
                        case 1:
                            userPhotoFragment.X().g(Boolean.FALSE);
                            break;
                        case 2:
                            List list = (List) obj;
                            if (userPhotoFragment.s != null) {
                                int currentItem = ((HackyViewPager) userPhotoFragment.i.c).getCurrentItem();
                                userPhotoFragment.t = currentItem;
                                if (currentItem > list.size() - 1) {
                                    userPhotoFragment.t = list.size() - 1;
                                }
                            }
                            ud00 ud00Var = new ud00();
                            ud00Var.e = false;
                            ud00Var.f = new v93();
                            ud00Var.c = new ArrayList();
                            userPhotoFragment.s = ud00Var;
                            userPhotoFragment.d0(ud00Var);
                            if (userPhotoFragment.x.k.t()) {
                                ud00 ud00Var2 = userPhotoFragment.s;
                                userPhotoFragment.x.c();
                                ud00Var2.getClass();
                            }
                            List list2 = (List) new bfw(qgn.t(list).I(), new xi50(new e420((byte) 0), (byte) 25), (byte) 1).d();
                            userPhotoFragment.m = list2;
                            if (list2 != null && !list2.isEmpty()) {
                                userPhotoFragment.l = (pd00) qgn.t(userPhotoFragment.m).q(new ozz(userPhotoFragment, (byte) 27)).e(null);
                                userPhotoFragment.p = 0L;
                                userPhotoFragment.q = 0L;
                            }
                            if (userPhotoFragment.isVisible()) {
                                userPhotoFragment.g0();
                            }
                            break;
                        default:
                            userPhotoFragment.r = (wq10) obj;
                            break;
                    }
                }
            }, new pnk("UserPhotoFragment", "Error retrieving user", (byte) 1), g5eVar, h5eVar));
            return;
        }
        al5 al5VarW2 = W();
        vyi vyiVar = this.w;
        long j2 = this.n;
        String str = this.o;
        vyiVar.getClass();
        rew rewVarS = oo3.S(h.b, new ji1(vyiVar, j2, str, (Continuation) null, HttpConstants.CR));
        q0b q0bVar2 = tvu.a;
        gfw gfwVarL = rewVarS.l(q0bVar2);
        gif gifVar2 = tvu.e;
        final byte b4 = 0;
        al5VarW2.a(new qhn(gfwVarL.g(gifVar2).m(), new r96(this) { // from class: g33
            public final /* synthetic */ UserPhotoFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.r96
            public final void accept(Object obj) {
                byte b5 = b4;
                UserPhotoFragment userPhotoFragment = this.c;
                switch (b5) {
                    case 0:
                        userPhotoFragment.X().g(Boolean.TRUE);
                        break;
                    case 1:
                        userPhotoFragment.X().g(Boolean.FALSE);
                        break;
                    case 2:
                        List list = (List) obj;
                        if (userPhotoFragment.s != null) {
                            int currentItem = ((HackyViewPager) userPhotoFragment.i.c).getCurrentItem();
                            userPhotoFragment.t = currentItem;
                            if (currentItem > list.size() - 1) {
                                userPhotoFragment.t = list.size() - 1;
                            }
                        }
                        ud00 ud00Var = new ud00();
                        ud00Var.e = false;
                        ud00Var.f = new v93();
                        ud00Var.c = new ArrayList();
                        userPhotoFragment.s = ud00Var;
                        userPhotoFragment.d0(ud00Var);
                        if (userPhotoFragment.x.k.t()) {
                            ud00 ud00Var2 = userPhotoFragment.s;
                            userPhotoFragment.x.c();
                            ud00Var2.getClass();
                        }
                        List list2 = (List) new bfw(qgn.t(list).I(), new xi50(new e420((byte) 0), (byte) 25), (byte) 1).d();
                        userPhotoFragment.m = list2;
                        if (list2 != null && !list2.isEmpty()) {
                            userPhotoFragment.l = (pd00) qgn.t(userPhotoFragment.m).q(new ozz(userPhotoFragment, (byte) 27)).e(null);
                            userPhotoFragment.p = 0L;
                            userPhotoFragment.q = 0L;
                        }
                        if (userPhotoFragment.isVisible()) {
                            userPhotoFragment.g0();
                        }
                        break;
                    default:
                        userPhotoFragment.r = (wq10) obj;
                        break;
                }
            }
        }, (byte) 0).n(new fm2(this, b3)).o(new r96(this) { // from class: g33
            public final /* synthetic */ UserPhotoFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.r96
            public final void accept(Object obj) {
                byte b5 = b3;
                UserPhotoFragment userPhotoFragment = this.c;
                switch (b5) {
                    case 0:
                        userPhotoFragment.X().g(Boolean.TRUE);
                        break;
                    case 1:
                        userPhotoFragment.X().g(Boolean.FALSE);
                        break;
                    case 2:
                        List list = (List) obj;
                        if (userPhotoFragment.s != null) {
                            int currentItem = ((HackyViewPager) userPhotoFragment.i.c).getCurrentItem();
                            userPhotoFragment.t = currentItem;
                            if (currentItem > list.size() - 1) {
                                userPhotoFragment.t = list.size() - 1;
                            }
                        }
                        ud00 ud00Var = new ud00();
                        ud00Var.e = false;
                        ud00Var.f = new v93();
                        ud00Var.c = new ArrayList();
                        userPhotoFragment.s = ud00Var;
                        userPhotoFragment.d0(ud00Var);
                        if (userPhotoFragment.x.k.t()) {
                            ud00 ud00Var2 = userPhotoFragment.s;
                            userPhotoFragment.x.c();
                            ud00Var2.getClass();
                        }
                        List list2 = (List) new bfw(qgn.t(list).I(), new xi50(new e420((byte) 0), (byte) 25), (byte) 1).d();
                        userPhotoFragment.m = list2;
                        if (list2 != null && !list2.isEmpty()) {
                            userPhotoFragment.l = (pd00) qgn.t(userPhotoFragment.m).q(new ozz(userPhotoFragment, (byte) 27)).e(null);
                            userPhotoFragment.p = 0L;
                            userPhotoFragment.q = 0L;
                        }
                        if (userPhotoFragment.isVisible()) {
                            userPhotoFragment.g0();
                        }
                        break;
                    default:
                        userPhotoFragment.r = (wq10) obj;
                        break;
                }
            }
        }).C(new r96(this) { // from class: g33
            public final /* synthetic */ UserPhotoFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.r96
            public final void accept(Object obj) {
                byte b5 = b2;
                UserPhotoFragment userPhotoFragment = this.c;
                switch (b5) {
                    case 0:
                        userPhotoFragment.X().g(Boolean.TRUE);
                        break;
                    case 1:
                        userPhotoFragment.X().g(Boolean.FALSE);
                        break;
                    case 2:
                        List list = (List) obj;
                        if (userPhotoFragment.s != null) {
                            int currentItem = ((HackyViewPager) userPhotoFragment.i.c).getCurrentItem();
                            userPhotoFragment.t = currentItem;
                            if (currentItem > list.size() - 1) {
                                userPhotoFragment.t = list.size() - 1;
                            }
                        }
                        ud00 ud00Var = new ud00();
                        ud00Var.e = false;
                        ud00Var.f = new v93();
                        ud00Var.c = new ArrayList();
                        userPhotoFragment.s = ud00Var;
                        userPhotoFragment.d0(ud00Var);
                        if (userPhotoFragment.x.k.t()) {
                            ud00 ud00Var2 = userPhotoFragment.s;
                            userPhotoFragment.x.c();
                            ud00Var2.getClass();
                        }
                        List list2 = (List) new bfw(qgn.t(list).I(), new xi50(new e420((byte) 0), (byte) 25), (byte) 1).d();
                        userPhotoFragment.m = list2;
                        if (list2 != null && !list2.isEmpty()) {
                            userPhotoFragment.l = (pd00) qgn.t(userPhotoFragment.m).q(new ozz(userPhotoFragment, (byte) 27)).e(null);
                            userPhotoFragment.p = 0L;
                            userPhotoFragment.q = 0L;
                        }
                        if (userPhotoFragment.isVisible()) {
                            userPhotoFragment.g0();
                        }
                        break;
                    default:
                        userPhotoFragment.r = (wq10) obj;
                        break;
                }
            }
        }, new pnk("UserPhotoFragment", "Unable to retrieve user's photos", (byte) 1), g5eVar, h5eVar));
        W().a(this.v.g0(this.n).l(q0bVar2).g(gifVar2).h(new r96(this) { // from class: g33
            public final /* synthetic */ UserPhotoFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.r96
            public final void accept(Object obj) {
                byte b5 = b;
                UserPhotoFragment userPhotoFragment = this.c;
                switch (b5) {
                    case 0:
                        userPhotoFragment.X().g(Boolean.TRUE);
                        break;
                    case 1:
                        userPhotoFragment.X().g(Boolean.FALSE);
                        break;
                    case 2:
                        List list = (List) obj;
                        if (userPhotoFragment.s != null) {
                            int currentItem = ((HackyViewPager) userPhotoFragment.i.c).getCurrentItem();
                            userPhotoFragment.t = currentItem;
                            if (currentItem > list.size() - 1) {
                                userPhotoFragment.t = list.size() - 1;
                            }
                        }
                        ud00 ud00Var = new ud00();
                        ud00Var.e = false;
                        ud00Var.f = new v93();
                        ud00Var.c = new ArrayList();
                        userPhotoFragment.s = ud00Var;
                        userPhotoFragment.d0(ud00Var);
                        if (userPhotoFragment.x.k.t()) {
                            ud00 ud00Var2 = userPhotoFragment.s;
                            userPhotoFragment.x.c();
                            ud00Var2.getClass();
                        }
                        List list2 = (List) new bfw(qgn.t(list).I(), new xi50(new e420((byte) 0), (byte) 25), (byte) 1).d();
                        userPhotoFragment.m = list2;
                        if (list2 != null && !list2.isEmpty()) {
                            userPhotoFragment.l = (pd00) qgn.t(userPhotoFragment.m).q(new ozz(userPhotoFragment, (byte) 27)).e(null);
                            userPhotoFragment.p = 0L;
                            userPhotoFragment.q = 0L;
                        }
                        if (userPhotoFragment.isVisible()) {
                            userPhotoFragment.g0();
                        }
                        break;
                    default:
                        userPhotoFragment.r = (wq10) obj;
                        break;
                }
            }
        }, new pnk("UserPhotoFragment", "Error retrieving user", (byte) 1)));
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment
    public final void e0() {
        Y().setTitle("");
    }

    public final void g0() {
        int iIndexOf;
        ud00 ud00Var = this.s;
        if (ud00Var == null) {
            return;
        }
        List<pd00> list = this.m;
        if (list != null) {
            ArrayList arrayList = ud00Var.c;
            for (pd00 pd00Var : list) {
                if (!arrayList.contains(pd00Var)) {
                    arrayList.add(pd00Var);
                }
            }
            ncq ncqVar = this.A;
            ArrayList arrayList2 = new ArrayList(this.s.c);
            ncqVar.getClass();
            ncqVar.m.k(arrayList2);
            ud00 ud00Var2 = this.s;
            synchronized (ud00Var2) {
                try {
                    DataSetObserver dataSetObserver = ud00Var2.b;
                    if (dataSetObserver != null) {
                        dataSetObserver.onChanged();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ud00Var2.a.notifyChanged();
        }
        int i = this.t;
        if (i != -2 && i < this.s.d()) {
            int i2 = this.t;
            HackyViewPager hackyViewPager = (HackyViewPager) this.i.c;
            hackyViewPager.v = false;
            hackyViewPager.v(i2, 0, false, false);
            a0(i2);
            this.t = -2;
        }
        pd00 pd00Var2 = this.l;
        if (pd00Var2 != null && (iIndexOf = this.s.c.indexOf(pd00Var2)) != -1) {
            HackyViewPager hackyViewPager2 = (HackyViewPager) this.i.c;
            hackyViewPager2.v = false;
            hackyViewPager2.v(iIndexOf, 0, false, false);
            a0(iIndexOf);
        }
        e0();
    }

    @Override // com.qazaqtour.qazaqtour.ui.photo.BasePhotoFragment, androidx.fragment.app.Fragment
    public final void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.A.r.e(getViewLifecycleOwner(), new f420(this, (byte) 0));
        this.A.t.e(getViewLifecycleOwner(), new f420(this, (byte) 1));
        this.A.v.e(getViewLifecycleOwner(), new f420(this, (byte) 2));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        isg.J(this);
        super.onCreate(bundle);
        this.n = getArguments().getLong("KEY_USER_REMOTE_ID");
        this.o = getArguments().getString("KEY_USER_UUID");
        this.p = getArguments().getLong("KEY_PHOTO_LOCAL_ID", 0L);
        this.q = getArguments().getLong("KEY_PHOTO_REMOTE_ID", 0L);
        setHasOptionsMenu(true);
        el20 el20Var = this.z;
        el20Var.getClass();
        ll20 viewModelStore = getViewModelStore();
        hw6 hw6VarS = baj.S(this);
        viewModelStore.getClass();
        hw6VarS.getClass();
        this.A = (ncq) euw.m(new euw(viewModelStore, el20Var, hw6VarS), tos.a.b(ncq.class));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPrepareOptionsMenu(Menu menu) {
        super.onPrepareOptionsMenu(menu);
        menu.clear();
        ccq[] ccqVarArr = (ccq[]) this.A.t.d();
        if (ccqVarArr != null) {
            for (ccq ccqVar : ccqVarArr) {
                MenuItem onMenuItemClickListener = menu.add(ccqVar.getTitleStringRes()).setOnMenuItemClickListener(new o91(this, ccqVar, (byte) 4));
                if (ccqVar == ccq.BLOCK_AND_REPORT) {
                    syi.O(onMenuItemClickListener, getContext());
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        g0();
        b0();
        r01.e("Track Photos", getActivity());
    }
}
