package defpackage;

import android.os.Bundle;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import com.alltrails.alltrails.ui.map.util.MapDisplayFragment;
import com.alltrails.alltrails.ui.navigator.NavigatorAction$RequestSheetAtState;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.navigator.a;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.shared.tooltips.domain.Tooltip;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class j7m implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorComposeFragment c;

    public /* synthetic */ j7m(NavigatorComposeFragment navigatorComposeFragment, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        UpsellTrigger.Feature.Paywall paywall;
        yj yjVar;
        byte b = this.b;
        byte b2 = 0;
        byte b3 = 3;
        byte b4 = 1;
        byte b5 = 2;
        Continuation continuation = null;
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        switch (b) {
            case 0:
                tfj.i(navigatorComposeFragment.getTelemetry().a(), "NavigatorComposeFragment", rr4.l("downloadClicked: ", ((b40) obj).getName()), null, 12);
                return Unit.a;
            case 1:
                u330 u330Var = (u330) obj;
                u330Var.getClass();
                navigatorComposeFragment.getClass();
                ((nqw) navigatorComposeFragment.b).setValue(new k330(u330Var.c, u330Var.b, u330Var.a));
                return Unit.a;
            case 2:
                navigatorComposeFragment.t0().R(new ea0(((Boolean) obj).booleanValue()));
                return Unit.a;
            case 3:
                r8i r8iVar = (r8i) obj;
                r8iVar.getClass();
                s7f s7fVarN0 = navigatorComposeFragment.n0();
                y1x y1xVar = s7fVarN0.n;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                s7fVarN0.n = null;
                s7fVarN0.o = null;
                s7fVarN0.n = ln1.f0(a930.G(s7fVarN0), s7fVarN0.e, null, new h2f(s7fVarN0, continuation, b5), 2);
                return new psd(r8iVar, navigatorComposeFragment, b4);
            case 4:
                b40 b40Var = (b40) obj;
                ayj ayjVar = new ayj(String.valueOf(b40Var.getOriginalMapId() != 0 ? b40Var.getOriginalMapId() : b40Var.getRemoteId()));
                hz0 hz0Var = navigatorComposeFragment.o;
                if (hz0Var != null) {
                    hz0Var.b(ayjVar);
                    return Unit.a;
                }
                Intrinsics.l("analyticsLogger");
                throw null;
            case 5:
                navigatorComposeFragment.t0().R(new inm(((Integer) obj).intValue()));
                return Unit.a;
            case 6:
                dcy dcyVar = (dcy) obj;
                dcyVar.getClass();
                navigatorComposeFragment.t0().R(new dcy(dcyVar.b, dcyVar.c, new hsk(1, navigatorComposeFragment.r0(), a.class, "canAddWaypointAtTap", "canAddWaypointAtTap(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0, (byte) 11)));
                navigatorComposeFragment.r0().L6(rsm.a);
                ((q5z) navigatorComposeFragment.C1.getValue()).E6(kotlin.collections.a.c(Tooltip.Navigator.TakeMeThere.INSTANCE));
                return Unit.a;
            case 7:
                gyi gyiVarP0 = navigatorComposeFragment.p0();
                vfm vfmVar = (vfm) gyiVarP0.w.b.getValue();
                b2 = ((vfmVar instanceof rfm) || (vfmVar instanceof tfm)) ? (byte) 1 : (byte) 0;
                hz0 hz0Var2 = gyiVarP0.l;
                usi usiVar = new usi(b2 != 0 ? cd0.ActiveRecording : cd0.BeforeRecording, uk0.Cta);
                hz0Var2.getClass();
                hz0Var2.b(usiVar);
                navigatorComposeFragment.p0().J6();
                return Unit.a;
            case 8:
                qn10 qn10Var = (qn10) obj;
                qn10Var.getClass();
                if (qn10Var instanceof pn10) {
                    navigatorComposeFragment.t0().R(fcy.b);
                }
                return Unit.a;
            case 9:
                qn10 qn10Var2 = (qn10) obj;
                qn10Var2.getClass();
                if (qn10Var2 instanceof pn10) {
                    navigatorComposeFragment.t0().R(yby.b);
                }
                return Unit.a;
            case 10:
                qn10 qn10Var3 = (qn10) obj;
                qn10Var3.getClass();
                if (qn10Var3 instanceof pn10) {
                    navigatorComposeFragment.y0(va9.b);
                }
                return Unit.a;
            case 11:
                qn10 qn10Var4 = (qn10) obj;
                qn10Var4.getClass();
                if (qn10Var4 instanceof pn10) {
                    navigatorComposeFragment.y0(ua9.b);
                }
                return Unit.a;
            case 12:
                h0k h0kVar = (h0k) obj;
                h0kVar.getClass();
                if (!(h0kVar instanceof h0k)) {
                    k530.a();
                    return null;
                }
                a aVarR0 = navigatorComposeFragment.r0();
                List list = h0kVar.a;
                list.getClass();
                aVarR0.i.v(list);
                return Unit.a;
            case 13:
                ((nk5) obj).getClass();
                Fragment fragmentF = navigatorComposeFragment.getChildFragmentManager().F(MapDisplayFragment.TAG);
                MapDisplayFragment mapDisplayFragment = fragmentF instanceof MapDisplayFragment ? (MapDisplayFragment) fragmentF : null;
                if (mapDisplayFragment != null) {
                    if (navigatorComposeFragment.Y == mapDisplayFragment) {
                        tfj.h(navigatorComposeFragment.getTelemetry().a(), "NavigatorComposeFragment", "MapDisplayFragment instance already created for Navigator", null, null, null, 28);
                    } else {
                        navigatorComposeFragment.Y = mapDisplayFragment;
                        if (mapDisplayFragment.getArguments() == null) {
                            try {
                                Bundle bundle = new Bundle();
                                bundle.putBoolean(MapDisplayFragment.SAVE_RESTORE_CAMERA_STATE_POSITION, true);
                                bundle.putString(MapDisplayFragment.SAVE_CAMERA_STATE_POSITION_TAG, "navigator");
                                mapDisplayFragment.setArguments(bundle);
                            } catch (IllegalStateException e) {
                                tfj.k(navigatorComposeFragment.getTelemetry().a(), "NavigatorComposeFragment", "Could not set MapDisplayFragment camera-state arguments", e, null, null, 24);
                            }
                        }
                        if (navigatorComposeFragment.f == null) {
                            Intrinsics.l("mapHostDelegate");
                            throw null;
                        }
                        new WeakReference(mapDisplayFragment);
                        ugm ugmVarS0 = navigatorComposeFragment.s0();
                        q5i q5iVar = ugmVarS0 instanceof q5i ? (q5i) ugmVarS0 : null;
                        byte b6 = HttpConstants.CR;
                        if (q5iVar != null) {
                            q5iVar.b = new WeakReference(mapDisplayFragment);
                            q5iVar.c = new p2d(mapDisplayFragment.getMapBoundsChangeFlow(), HttpConstants.CR);
                        }
                        mapDisplayFragment.onLocationSourceReady(navigatorComposeFragment.l0().A);
                        mapDisplayFragment.onOverlayLocationSourceReady(navigatorComposeFragment.l0().C);
                        a aVarR1 = navigatorComposeFragment.r0();
                        ijf ijfVarF = navigatorComposeFragment.getChildFragmentManager().F(MapDisplayFragment.TAG);
                        pvj pvjVar = ijfVarF instanceof pvj ? (pvj) ijfVarF : null;
                        if (pvjVar != null) {
                            pvjVar.setMapContent(new gh5(true, 1692543468, new k7m(navigatorComposeFragment, b5)));
                        }
                        ijf ijfVarF2 = navigatorComposeFragment.getChildFragmentManager().F(MapDisplayFragment.TAG);
                        pvj pvjVar2 = ijfVarF2 instanceof pvj ? (pvj) ijfVarF2 : null;
                        if (pvjVar2 != null) {
                            pvjVar2.setLayerPositionedContent(new ixj(new jxj(new gh5(true, 1099857208, new k7m(navigatorComposeFragment, b3)), new gh5(true, 531884985, new l7m(navigatorComposeFragment, aVarR1, b2))), b2));
                        }
                        navigatorComposeFragment.A0(mapDisplayFragment.getAppliedOverlayFlow());
                        l8i viewLifecycleOwner = navigatorComposeFragment.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new w8l(navigatorComposeFragment, mapDisplayFragment, continuation, b6), 3);
                    }
                    break;
                } else {
                    tfj.k(navigatorComposeFragment.getTelemetry().a(), "NavigatorComposeFragment", "MapDisplayFragment missing from childFragmentManager", null, null, null, 28);
                }
                return Unit.a;
            case 14:
                jg4 jg4Var = (jg4) obj;
                jg4Var.getClass();
                jg4Var.a(navigatorComposeFragment);
                return Unit.a;
            case 15:
                navigatorComposeFragment.t0().R(new inm(((Integer) obj).intValue()));
                navigatorComposeFragment.r0().B6(new NavigatorAction$RequestSheetAtState(f7w.MidExpanded));
                return Unit.a;
            case 16:
                ViewGroup viewGroup = (ViewGroup) obj;
                viewGroup.getClass();
                l8i viewLifecycleOwner2 = navigatorComposeFragment.getViewLifecycleOwner();
                viewLifecycleOwner2.getClass();
                ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new ewj(navigatorComposeFragment, viewGroup, continuation, (byte) 26), 3);
                return Unit.a;
            case 17:
                List list2 = (List) obj;
                list2.getClass();
                s6m s6mVarL0 = navigatorComposeFragment.l0();
                s6mVarL0.getClass();
                if (s6mVarL0.g()) {
                    Long l = (Long) CollectionsKt.firstOrNull(list2);
                    if (l != null) {
                        s6mVarL0.f.R(new s3u(l.longValue(), sgm.NAVIGATOR_SUGGESTED_TRAIL_PILL));
                    }
                } else {
                    s6mVarL0.e.B6(new wyl(list2));
                }
                return Unit.a;
            default:
                iy5 iy5Var = (iy5) obj;
                iy5Var.getClass();
                baw bawVarX0 = navigatorComposeFragment.x0();
                q qVarRequireActivity = navigatorComposeFragment.requireActivity();
                qVarRequireActivity.getClass();
                int[] iArr = w7m.a;
                int i = iArr[iy5Var.ordinal()];
                if (i == 1) {
                    paywall = UpsellTrigger.Feature.Paywall.SendToGarminCta;
                } else {
                    if (i != 2) {
                        k530.a();
                        return null;
                    }
                    paywall = UpsellTrigger.Feature.Paywall.SendToCorosCta;
                }
                int i2 = iArr[iy5Var.ordinal()];
                if (i2 == 1) {
                    yjVar = navigatorComposeFragment.X1;
                } else {
                    if (i2 != 2) {
                        k530.a();
                        return null;
                    }
                    yjVar = navigatorComposeFragment.Y1;
                }
                ((car) bawVarX0).c(qVarRequireActivity, paywall, yjVar);
                return Unit.a;
        }
    }
}
