package com.qazaqtour.qazaqtour.ui.map.layermenu;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.MapOptionsArgs;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import com.qazaqtour.model.MapIdentifier;
import defpackage.a3k;
import defpackage.a6h;
import defpackage.aa9;
import defpackage.alg;
import defpackage.b3b;
import defpackage.b3k;
import defpackage.b6x;
import defpackage.baw;
import defpackage.cf7;
import defpackage.chj;
import defpackage.cm9;
import defpackage.cpg;
import defpackage.dni;
import defpackage.e1s;
import defpackage.e6x;
import defpackage.euw;
import defpackage.f2i;
import defpackage.f6s;
import defpackage.f7k;
import defpackage.ftg;
import defpackage.g08;
import defpackage.g0k;
import defpackage.g4k;
import defpackage.g7;
import defpackage.gsj;
import defpackage.gv6;
import defpackage.gxj;
import defpackage.h4k;
import defpackage.hm2;
import defpackage.hpg;
import defpackage.huj;
import defpackage.hvo;
import defpackage.i1r;
import defpackage.ijf;
import defpackage.io6;
import defpackage.isg;
import defpackage.jk;
import defpackage.k530;
import defpackage.k5y;
import defpackage.k7i;
import defpackage.kpe;
import defpackage.l8i;
import defpackage.ln1;
import defpackage.m4k;
import defpackage.m930;
import defpackage.myh;
import defpackage.n0j;
import defpackage.n5y;
import defpackage.oo3;
import defpackage.p45;
import defpackage.pbf;
import defpackage.pk5;
import defpackage.q2j;
import defpackage.qdf;
import defpackage.qhf;
import defpackage.qk5;
import defpackage.r3j;
import defpackage.rk5;
import defpackage.rwm;
import defpackage.ryj;
import defpackage.s2k;
import defpackage.sfk;
import defpackage.syj;
import defpackage.szr;
import defpackage.t2k;
import defpackage.ti00;
import defpackage.tos;
import defpackage.u;
import defpackage.u2k;
import defpackage.u8h;
import defpackage.ufe;
import defpackage.uhl;
import defpackage.un8;
import defpackage.unf;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v1k;
import defpackage.v5k;
import defpackage.vbh;
import defpackage.w2k;
import defpackage.w7;
import defpackage.wce;
import defpackage.wwd;
import defpackage.x2k;
import defpackage.xh;
import defpackage.xvh;
import defpackage.y2e;
import defpackage.y2k;
import defpackage.y5h;
import defpackage.y7k;
import defpackage.ycd;
import defpackage.yj;
import defpackage.z2k;
import defpackage.z7k;
import defpackage.zac;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u00032\u00020\u0004:\u0001\u0007B\u0007¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0010²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000b\u001a\u00020\n8\nX\u008a\u0084\u0002²\u0006\u000e\u0010\r\u001a\u0004\u0018\u00010\f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000f\u001a\u00020\u000e8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/map/layermenu/MapLayerMenuSheetFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "Lryj;", "", "Lcm9;", "<init>", "()V", "f9j", "Lh4k;", "viewState", "Lu1o;", "offlineRetryState", "Ly7k;", "hostPerspectiveState", "Li1r;", "threeDMapBadge", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class MapLayerMenuSheetFragment extends ComposeFragment implements ryj, cm9 {
    public g08 b;
    public u8h c;
    public final g7 d;
    public final g7 e;
    public final g7 f;
    public final g7 g;
    public final g7 h;
    public xh i;
    public baw j;
    public final yj k;
    public m930 l;
    public euw m;
    public aa9 n;
    public qhf o;
    public kpe p;
    public cf7 q;

    public MapLayerMenuSheetFragment() {
        uos uosVar = tos.a;
        this.d = p45.z(this, uosVar.b(g4k.class), new a6h(this, (byte) 17), new y5h(this, this, HttpConstants.CR));
        byte b = 0;
        this.e = new g7(uosVar.b(g0k.class), new z2k(this, b), new s2k(this, b), new z2k(this, (byte) 1));
        byte b2 = 2;
        byte b3 = 3;
        this.f = new g7(uosVar.b(f7k.class), new z2k(this, b2), new s2k(this, b2), new z2k(this, b3));
        byte b4 = 4;
        this.g = new g7(uosVar.b(gxj.class), new z2k(this, b4), new s2k(this, b3), new z2k(this, (byte) 5));
        s2k s2kVar = new s2k(this, b4);
        xvh xvhVarA = myh.a(f2i.NONE, new dni(new z2k(this, (byte) 6), (byte) 11));
        this.h = new g7(uosVar.b(j.class), new a3k(xvhVarA, (byte) 0), s2kVar, new a3k(xvhVarA, (byte) 1));
        this.k = q2j.U(this, new u2k(this, b));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00b9  */
    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        Object value;
        huj hujVar;
        boolean z;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(789859608);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        boolean z2 = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(X().c.d, wceVar, 0);
            uhl uhlVarU = hvo.u(X().E, wceVar, 0);
            wceVar.F0(-1154117346);
            h4k h4kVar = (h4k) uhlVarD0.getValue();
            boolean z3 = (Z().c || Z().b || !h4kVar.l || ((b3k) CollectionsKt.U(h4kVar.b)).d) ? false : true;
            if (z3) {
                wceVar.F0(-898426463);
                value = ut3.d0(((gxj) this.g.getValue()).J1, wceVar, 0).getValue();
                wceVar.w(false);
            } else {
                wceVar.F0(-2081344500);
                wceVar.w(false);
                value = null;
            }
            wceVar.w(false);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (objO0 == pk5Var) {
                m4k m4kVarY = Y();
                if (m4kVarY == null) {
                    objO0 = null;
                } else {
                    if (!Z().c) {
                        m4kVarY = null;
                    }
                    if (m4kVarY != null) {
                        objO0 = m4kVarY.x();
                    } else {
                        objO0 = null;
                    }
                }
                wceVar.R0(objO0);
            }
            z7k z7kVar = (z7k) objO0;
            if (z7kVar == null || ((h4k) uhlVarD0.getValue()).r == null) {
                z7kVar = null;
            }
            boolean zH = wceVar.h(z7kVar);
            Object objO1 = wceVar.o0();
            if (zH || objO1 == pk5Var) {
                objO1 = z7kVar != null ? z7kVar.a : new gv6(null, (byte) 2);
                wceVar.R0(objO1);
            }
            z7k z7kVar2 = z7kVar;
            uhl uhlVarT = hvo.t((ycd) objO1, null, null, null, null, wceVar, 48, 14);
            y7k y7kVar = (y7k) uhlVarT.getValue();
            if (y7kVar != null) {
                z2 = y7kVar.a;
            } else if (!z3 || (hujVar = (huj) value) == null || !hujVar.d) {
                z2 = false;
            }
            y7k y7kVar2 = (y7k) uhlVarT.getValue();
            if (y7kVar2 != null) {
                z = y7kVar2.b;
            } else {
                huj hujVar2 = (huj) value;
                z = hujVar2 != null ? hujVar2.e : false;
            }
            Function0 function0 = z7kVar2 != null ? z7kVar2.b : null;
            if (function0 == null) {
                wceVar.F0(-1417094100);
                boolean zJ = wceVar.j(this);
                Object objO2 = wceVar.o0();
                if (zJ || objO2 == pk5Var) {
                    objO2 = new s2k(this, (byte) 5);
                    wceVar.R0(objO2);
                }
                function0 = (Function0) objO2;
            } else {
                wceVar.F0(-1154092300);
            }
            wceVar.w(false);
            Function0 function1 = z7kVar2 != null ? z7kVar2.c : null;
            if (function1 == null) {
                wceVar.F0(-1416978532);
                boolean zJ2 = wceVar.j(this);
                Object objO3 = wceVar.o0();
                if (zJ2 || objO3 == pk5Var) {
                    objO3 = new s2k(this, (byte) 6);
                    wceVar.R0(objO3);
                }
                function1 = (Function0) objO3;
            } else {
                wceVar.F0(-1154088572);
            }
            wceVar.w(false);
            ufe ufeVar = ufe.b;
            i1r i1rVarZ = chj.Z(ufe.c);
            boolean zJ3 = wceVar.j(this);
            Object objO4 = wceVar.o0();
            if (zJ3 || objO4 == pk5Var) {
                objO4 = new n0j(this, null, (byte) 10);
                wceVar.R0(objO4);
            }
            rwm.a(((h4k) uhlVarD0.getValue()).k, szr.K(-1773018446, wceVar, new b3b(this, z2, z, function1, function0, uhlVarD0, oo3.P(wceVar, i1rVarZ, (Function2) objO4), uhlVarU)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new pbf(this, i, (byte) 24);
        }
    }

    @Override // defpackage.cm9
    public final void L(String str, String str2) {
        str.getClass();
        str2.getClass();
        new ftg("LayerMenuOfflineDialog", this, new hpg((byte) 6), new y2e((Object) str, (Object) str2, (byte) 26), new cpg((byte) 17)).q();
    }

    public final void T(ycd ycdVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1921415114);
        int i2 = (wceVar.h(ycdVar) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        byte b = 0;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(this) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new w2k(ycdVar, this, null, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t2k(this, ycdVar, i, b);
        }
    }

    public final void U(ycd ycdVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-6798015);
        int i2 = (wceVar.h(ycdVar) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        byte b = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(this) | ((i2 & 14) == 4);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new w2k(ycdVar, this, null, b);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, unit, (Function2) objO0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new t2k(this, ycdVar, i, b);
        }
    }

    public final void V() {
        if (getParentFragmentManager().T()) {
            return;
        }
        y parentFragmentManager = getParentFragmentManager();
        parentFragmentManager.getClass();
        parentFragmentManager.x(new wwd(parentFragmentManager, "MapLayerMenuSheetFragment", -1, 1), false);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final m4k W(List list) {
        m4k m4kVarW;
        Iterator it = list.iterator();
        do {
            if (!it.hasNext()) {
                jk activity = getActivity();
                if (activity instanceof m4k) {
                    return (m4k) activity;
                }
                return null;
            }
            Fragment fragment = (Fragment) it.next();
            m4k m4kVar = fragment instanceof m4k ? (m4k) fragment : null;
            if (m4kVar != null) {
                return m4kVar;
            }
            List listF = fragment.getChildFragmentManager().c.f();
            listF.getClass();
            m4kVarW = W(listF);
        } while (m4kVarW == null);
        return m4kVarW;
    }

    public final g4k X() {
        return (g4k) this.d.getValue();
    }

    public final m4k Y() {
        ijf parentFragment = getParentFragment();
        m4k m4kVar = parentFragment instanceof m4k ? (m4k) parentFragment : null;
        if (m4kVar != null) {
            return m4kVar;
        }
        List listF = getParentFragmentManager().c.f();
        listF.getClass();
        return W(listF);
    }

    public final MapOptionsArgs Z() {
        MapOptionsArgs mapOptionsArgs;
        Bundle arguments = getArguments();
        if (arguments != null && (mapOptionsArgs = (MapOptionsArgs) w7.l(arguments, "ShowMapOptionsArgs", MapOptionsArgs.class)) != null) {
            return mapOptionsArgs;
        }
        k530.f("mapOptionsArgs is required to launch map layer menu sheet");
        return null;
    }

    @Override // defpackage.cm9
    public final void i(String str) {
        if (str != null) {
            new ftg("LayerMenuErrorDialog", this, new hpg((byte) 5), new alg((byte) 19), new zac(str, (byte) 19)).q();
        }
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        n5y n5yVar;
        Object value;
        super.onCreate(bundle);
        g4k g4kVarX = X();
        MapOptionsArgs.InitialTab initialTab = Z().j;
        n5y.Companion.getClass();
        int i = initialTab == null ? -1 : k5y.a[initialTab.ordinal()];
        if (i == -1) {
            n5yVar = null;
        } else if (i == 1) {
            n5yVar = n5y.BaseMap;
        } else if (i == 2) {
            n5yVar = n5y.Conditions;
        } else {
            if (i != 3) {
                k530.a();
                return;
            }
            n5yVar = n5y.Extras;
        }
        Integer numValueOf = n5yVar != null ? Integer.valueOf(n5y.getEntries().indexOf(n5yVar)) : null;
        if (numValueOf != null) {
            int iIntValue = numValueOf.intValue();
            b6x b6xVar = g4kVarX.c;
            b6xVar.getClass();
            e6x e6xVar = b6xVar.c;
            do {
                value = e6xVar.getValue();
                ((h4k) b6xVar.U4()).getClass();
            } while (!e6xVar.k(value, g4kVarX.e.f(g4kVarX.U4(), iIntValue)));
        }
        m930 m930Var = this.l;
        if (m930Var == null) {
            Intrinsics.l("mapDownloadProviderFactory");
            throw null;
        }
        MapIdentifier mapIdentifier = Z().e.b;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        syj syjVar = new syj(mapIdentifier, contextRequireContext, (hm2) m930Var.b, this, (sfk) m930Var.c, (ti00) m930Var.d, this, this, (io6) m930Var.e);
        euw euwVar = this.m;
        if (euwVar != null) {
            this.q = new cf7((Context) euwVar.c, syjVar, (v1k) euwVar.e, this, (hm2) euwVar.d, (qdf) euwVar.f);
        } else {
            Intrinsics.l("tileLayerSelectorHelperFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        Object value;
        super.onResume();
        g4k g4kVarX = X();
        b6x b6xVar = g4kVarX.c;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((h4k) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, g4kVarX.e.c(g4kVarX.U4())));
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        view.getClass();
        super.onViewCreated(view, bundle);
        g7 g7Var = this.h;
        this.i = new xh("MapOptionsConfirmationDialogFragment", this, new gsj((byte) 6), new r3j((byte) 25), new v5k((Object) new x2k(1, (j) g7Var.getValue(), j.class, "onPrimaryButtonClick", "onPrimaryButtonClick(Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;)V", 0), (Object) new y2k(1, (j) g7Var.getValue(), j.class, "onSecondaryButtonClick", "onSecondaryButtonClick(Lcom/qazaqtour/qazaqtour/ui/map/mapviewcontrols/bottomsheet/mapoptions/MapOptionsConfirmationDialogFragment$Parameters;)V", 0), (byte) 1));
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        e1s e1sVar = ((j) g7Var.getValue()).c.e;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf(un8VarC, k7i.STARTED, (ycd) e1sVar, (Continuation) null, (Object) this, (byte) 9), 3);
    }

    @Override // defpackage.ryj
    public final void B(syj syjVar) {
    }
}
