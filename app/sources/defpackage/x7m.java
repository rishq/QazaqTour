package defpackage;

import android.content.Context;
import android.content.Intent;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import androidx.lifecycle.LifecycleDestroyedException;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.navigator.NavigatorAction$RequestSheetAtState;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.navigator.liveshare.ui.LiveShareNoConnectionDialog;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class x7m implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorComposeFragment c;

    public /* synthetic */ x7m(NavigatorComposeFragment navigatorComposeFragment, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x0074  */
    /* JADX WARN: Code duplicated, block: B:26:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public Object b(Continuation continuation) {
        d8m d8mVar;
        c8m c8mVar;
        if (continuation instanceof d8m) {
            d8mVar = (d8m) continuation;
            int i = d8mVar.j;
            if ((i & Level.ALL_INT) != 0) {
                d8mVar.j = i - Level.ALL_INT;
            } else {
                d8mVar = new d8m(this, continuation);
            }
        } else {
            d8mVar = new d8m(this, continuation);
        }
        d8m d8mVar2 = d8mVar;
        Object obj = d8mVar2.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = d8mVar2.j;
        if (i2 == 0) {
            hzg.W(obj);
            NavigatorComposeFragment navigatorComposeFragment = this.c;
            m7i lifecycle = navigatorComposeFragment.getViewLifecycleOwner().getLifecycle();
            k7i k7iVar = k7i.RESUMED;
            pi9 pi9Var = pi9.a;
            zhf zhfVar = boj.a.e;
            boolean zIsDispatchNeeded = zhfVar.isDispatchNeeded(d8mVar2.getContext());
            if (zIsDispatchNeeded) {
                c8mVar = new c8m(navigatorComposeFragment, (byte) 0);
                d8mVar2.j = 1;
                if (e9j.O(lifecycle, k7iVar, zIsDispatchNeeded, zhfVar, c8mVar, d8mVar2) == vo6Var) {
                    return vo6Var;
                }
            } else {
                if (lifecycle.b() == k7i.DESTROYED) {
                    throw new LifecycleDestroyedException();
                }
                if (lifecycle.b().compareTo(k7iVar) >= 0) {
                    navigatorComposeFragment.k0(a.c(qlo.NearbyTrailsOverlay));
                    Unit unit = Unit.a;
                } else {
                    c8mVar = new c8m(navigatorComposeFragment, (byte) 0);
                    d8mVar2.j = 1;
                    if (e9j.O(lifecycle, k7iVar, zIsDispatchNeeded, zhfVar, c8mVar, d8mVar2) == vo6Var) {
                        return vo6Var;
                    }
                }
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public Object d(boolean z, Continuation continuation) {
        h8m h8mVar;
        if (continuation instanceof h8m) {
            h8mVar = (h8m) continuation;
            int i = h8mVar.j;
            if ((i & Level.ALL_INT) != 0) {
                h8mVar.j = i - Level.ALL_INT;
            } else {
                h8mVar = new h8m(this, continuation);
            }
        } else {
            h8mVar = new h8m(this, continuation);
        }
        Object obj = h8mVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = h8mVar.j;
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        if (i2 == 0) {
            hzg.W(obj);
            ugm ugmVarS0 = navigatorComposeFragment.s0();
            h8mVar.j = 1;
            if (ugmVarS0.H(h8mVar) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        navigatorComposeFragment.t0().R(xyt.b);
        return Unit.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v0, types: [android.content.Intent[]] */
    /* JADX WARN: Type inference failed for: r4v3 */
    /* JADX WARN: Type inference failed for: r4v5 */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        al0 al0Var;
        byte b = this.b;
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        ?? r4 = 0;
        Object obj2 = null;
        switch (b) {
            case 0:
                navigatorComposeFragment.s0().b(((ahm) obj).a);
                return Unit.a;
            case 1:
                return b(continuation);
            case 2:
                if (navigatorComposeFragment.t0().y.p.b.getValue() instanceof hcy) {
                    navigatorComposeFragment.t0().R(zby.b);
                }
                return Unit.a;
            case 3:
                txi txiVar = (txi) obj;
                boolean zF = Intrinsics.f(txiVar, pxi.a);
                NavigatorComposeFragment navigatorComposeFragment2 = this.c;
                if (zF) {
                    LiveShareNoConnectionDialog liveShareNoConnectionDialog = new LiveShareNoConnectionDialog();
                    y childFragmentManager = navigatorComposeFragment2.getChildFragmentManager();
                    childFragmentManager.getClass();
                    liveShareNoConnectionDialog.b0(childFragmentManager, "NoConnectionDialogFragment");
                } else if (Intrinsics.f(txiVar, rxi.a)) {
                    y supportFragmentManager = navigatorComposeFragment2.requireActivity().getSupportFragmentManager();
                    supportFragmentManager.getClass();
                    androidx.fragment.app.a aVar = new androidx.fragment.app.a(supportFragmentManager);
                    aVar.n(R.id.content_root, new LiveShareSettingsFragment(), "LiveShareSettingsFragment");
                    aVar.d("LiveShareSettingsFragment");
                    aVar.h(true, true);
                } else {
                    byte b2 = 6;
                    if (txiVar instanceof sxi) {
                        sxi sxiVar = (sxi) txiVar;
                        String str = sxiVar.a;
                        boolean z = sxiVar.b;
                        Context contextRequireContext = navigatorComposeFragment2.requireContext();
                        contextRequireContext.getClass();
                        Intent intentX = swi.x(contextRequireContext, str, z);
                        q qVarRequireActivity = navigatorComposeFragment2.requireActivity();
                        qVarRequireActivity.getClass();
                        tnt tntVar = new tnt(intentX, (Intent[]) r4, b2);
                        byte b3 = 7;
                        d0f.V0(qVarRequireActivity, null, null, null, tntVar, new j7m(navigatorComposeFragment2, b3), new n7m(navigatorComposeFragment2, b3), 14);
                    } else if (txiVar instanceof nxi) {
                        byte b4 = 17;
                        new ftg("LiveShareIntroDialog", navigatorComposeFragment2, new hpg(b4), new nei((byte) 17), new gzh(new eej(0, navigatorComposeFragment2.p0(), gyi.class, "onIntroCtaClicked", "onIntroCtaClicked()V", 0, (byte) 25), b4)).q();
                    } else if (Intrinsics.f(txiVar, lxi.a)) {
                        byte b5 = 15;
                        new ftg("LiveShareExpiringLinkDialog", navigatorComposeFragment2, new hpg(b5), new nei(HttpConstants.CR), new gzh(new n7m(navigatorComposeFragment2, (byte) 0), b5)).q();
                    } else if (txiVar instanceof oxi) {
                        boolean z2 = ((oxi) txiVar).a;
                        baw bawVarX0 = navigatorComposeFragment2.x0();
                        q qVarRequireActivity2 = navigatorComposeFragment2.requireActivity();
                        qVarRequireActivity2.getClass();
                        ((car) bawVarX0).c(qVarRequireActivity2, z2 ? UpsellTrigger.Feature.Paywall.LiveShareIntroPageCta : UpsellTrigger.Feature.Paywall.LiveShareNavigatorCta, null);
                    } else if (txiVar instanceof mxi) {
                        byte b6 = 16;
                        new ftg("LiveShareExpiringLinkDialog", navigatorComposeFragment2, new hpg(b6), new usa(((mxi) txiVar).a, (byte) 2), new gzh(new eej(0, navigatorComposeFragment2.p0(), gyi.class, "onUpdateEndTimeFromNotification", "onUpdateEndTimeFromNotification()V", 0, (byte) 24), b6)).q();
                    } else {
                        if (!(txiVar instanceof qxi)) {
                            k530.a();
                            return null;
                        }
                        new ftg("EnableNotificationsDialog", navigatorComposeFragment2, new l07((byte) 11), new ga9((byte) 29), new oq9((Object) new n7m(navigatorComposeFragment2, b2), (byte) 10)).q();
                    }
                }
                return Unit.a;
            case 4:
                return d(((Boolean) obj).booleanValue(), continuation);
            case 5:
                i9d i9dVar = (i9d) obj;
                i43 i43VarFromLegacyEquivalent = (i43) navigatorComposeFragment.s0().q().getValue();
                List list = (List) navigatorComposeFragment.s0().d().getValue();
                if (i9dVar != null) {
                    if ((i9dVar instanceof f9d) || (i9dVar instanceof g9d)) {
                        navigatorComposeFragment.w0().E6();
                        navigatorComposeFragment.u0().D6(null);
                        navigatorComposeFragment.n0().C6(null);
                    } else if (i9dVar instanceof h9d) {
                        h9d h9dVar = (h9d) i9dVar;
                        x8k x8kVar = h9dVar.a;
                        c9k c9kVarG = x8kVar.g();
                        int[] iArr = w7m.b;
                        switch (iArr[c9kVarG.ordinal()]) {
                            case 2:
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 7:
                            case 8:
                            case 9:
                                navigatorComposeFragment.w0().E6();
                            case 1:
                                switch (iArr[x8kVar.g().ordinal()]) {
                                    case 1:
                                    case 5:
                                    case 6:
                                    case 7:
                                    case 8:
                                    case 9:
                                        navigatorComposeFragment.u0().D6(null);
                                    case 2:
                                    case 3:
                                    case 4:
                                        if (x8kVar.g() != c9k.GroundReportPin) {
                                            navigatorComposeFragment.n0().C6(null);
                                        }
                                        k9d k9dVar = h9dVar.b;
                                        switch (iArr[x8kVar.g().ordinal()]) {
                                            case 1:
                                                erq erqVarW0 = navigatorComposeFragment.w0();
                                                i43VarFromLegacyEquivalent.getClass();
                                                if (i43VarFromLegacyEquivalent.isLegacyType()) {
                                                    i43VarFromLegacyEquivalent = i43VarFromLegacyEquivalent.fromLegacyEquivalent();
                                                }
                                                switch (cz0.c[i43VarFromLegacyEquivalent.ordinal()]) {
                                                    case 1:
                                                        al0Var = al0.Alltrailsv2;
                                                        break;
                                                    case 2:
                                                        al0Var = al0.Osm;
                                                        break;
                                                    case 3:
                                                        al0Var = al0.Ocm;
                                                        break;
                                                    case 4:
                                                        al0Var = al0.Road;
                                                        break;
                                                    case 5:
                                                        al0Var = al0.Satellite;
                                                        break;
                                                    case 6:
                                                        al0Var = al0.Topo;
                                                        break;
                                                    case 7:
                                                        al0Var = al0.Terrain;
                                                        break;
                                                    case 8:
                                                        al0Var = al0.Worldtopo;
                                                        break;
                                                    case 9:
                                                        al0Var = al0.IgnPlan;
                                                        break;
                                                    case 10:
                                                        al0Var = al0.IgnScan25;
                                                        break;
                                                    case 11:
                                                        al0Var = al0.BritishOs;
                                                        break;
                                                    default:
                                                        al0Var = al0.Unknown;
                                                        break;
                                                }
                                                al0 al0Var2 = al0Var;
                                                ArrayList arrayListV = list != null ? j62.V(list) : null;
                                                k9dVar.getClass();
                                                c9k c9kVarG2 = x8kVar.g();
                                                switch (c9kVarG2 == null ? -1 : uqq.a[c9kVarG2.ordinal()]) {
                                                    case -1:
                                                        erqVarW0.E6();
                                                        break;
                                                    case 0:
                                                    default:
                                                        k530.a();
                                                        return null;
                                                    case 1:
                                                        erq.F6(erqVarW0, x8kVar.c(), k9dVar, al0Var2, arrayListV, null, 16);
                                                        break;
                                                    case 2:
                                                    case 3:
                                                    case 4:
                                                    case 5:
                                                    case 6:
                                                    case 7:
                                                    case 8:
                                                    case 9:
                                                        break;
                                                }
                                                break;
                                            case 2:
                                            case 3:
                                            case 4:
                                                navigatorComposeFragment.w0().E6();
                                                for (Object obj3 : ((tum) navigatorComposeFragment.u0().p.b.getValue()).e.b) {
                                                    if (n9g.a(((gf00) obj3).c(), x8kVar.c())) {
                                                        r4 = obj3;
                                                        navigatorComposeFragment.u0().D6((gf00) r4);
                                                        break;
                                                    }
                                                }
                                                navigatorComposeFragment.u0().D6((gf00) r4);
                                                break;
                                            case 5:
                                            case 6:
                                            case 7:
                                            case 9:
                                                break;
                                            case 8:
                                                navigatorComposeFragment.w0().E6();
                                                for (Object obj4 : ((o7f) navigatorComposeFragment.n0().r.b.getValue()).a) {
                                                    if (n9g.a(((v6f) obj4).i, x8kVar.c())) {
                                                        obj2 = obj4;
                                                        navigatorComposeFragment.n0().C6((v6f) obj2);
                                                        break;
                                                    }
                                                }
                                                navigatorComposeFragment.n0().C6((v6f) obj2);
                                                break;
                                            default:
                                                k530.a();
                                                return null;
                                        }
                                        break;
                                    default:
                                        k530.a();
                                        return null;
                                }
                                break;
                            default:
                                k530.a();
                                return null;
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 6:
                b9k b9kVar = (b9k) obj;
                if (b9kVar == null) {
                    navigatorComposeFragment.l0().f.R(m3u.b);
                } else if (b9kVar instanceof z8k) {
                    navigatorComposeFragment.l0().j(((z8k) b9kVar).a.j);
                } else if (b9kVar instanceof y8k) {
                    navigatorComposeFragment.l0().i(((y8k) b9kVar).a.j);
                } else {
                    if (!(b9kVar instanceof a9k)) {
                        k530.a();
                        return null;
                    }
                    a9k a9kVar = (a9k) b9kVar;
                    g900 g900Var = (g900) CollectionsKt.W(a9kVar.b, a9kVar.c);
                    if (g900Var != null) {
                        if (g900Var instanceof f900) {
                            navigatorComposeFragment.l0().j(((f900) g900Var).a);
                        } else {
                            if (!(g900Var instanceof e900)) {
                                k530.a();
                                return null;
                            }
                            navigatorComposeFragment.l0().i(((e900) g900Var).a);
                        }
                    }
                }
                return Unit.a;
            case 7:
                List list2 = (List) navigatorComposeFragment.s0().d().getValue();
                if (list2 != null) {
                    List<qlo> list3 = list2;
                    if (!(list3 instanceof Collection) || !list3.isEmpty()) {
                        for (qlo qloVar : list3) {
                            qlo.Companion.getClass();
                            if (qlo.e.contains(qloVar)) {
                                navigatorComposeFragment.r0().B6(new NavigatorAction$RequestSheetAtState(f7w.Collapsed));
                            }
                        }
                    }
                }
                return Unit.a;
            default:
                if (((Boolean) obj).booleanValue()) {
                    navigatorComposeFragment.p0().H6();
                }
                return Unit.a;
        }
    }
}
