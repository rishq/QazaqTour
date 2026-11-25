package defpackage;

import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.navigator.a;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class n7m implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ NavigatorComposeFragment c;

    public /* synthetic */ n7m(NavigatorComposeFragment navigatorComposeFragment, byte b) {
        this.b = b;
        this.c = navigatorComposeFragment;
    }

    /* JADX WARN: Code duplicated, block: B:141:0x0253  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        qlo qloVar;
        byte b = this.b;
        NavigatorComposeFragment navigatorComposeFragment = this.c;
        switch (b) {
            case 0:
                navigatorComposeFragment.p0().H6();
                return Unit.a;
            case 1:
                Boolean bool = (Boolean) navigatorComposeFragment.t0().x.i.b.getValue();
                bool.getClass();
                return bool;
            case 2:
                navigatorComposeFragment.u0().D6(null);
                navigatorComposeFragment.w0().E6();
                xak xakVar = navigatorComposeFragment.d;
                if (xakVar != null) {
                    xakVar.a.g(new nak(true));
                    return Unit.a;
                }
                Intrinsics.l("mapSelectionSource");
                throw null;
            case 3:
                return Boolean.valueOf(((Boolean) navigatorComposeFragment.u0().r.b.getValue()).booleanValue() && !((tum) navigatorComposeFragment.u0().p.b.getValue()).e.b.isEmpty());
            case 4:
                return (tum) navigatorComposeFragment.u0().p.b.getValue();
            case 5:
                return (jtq) navigatorComposeFragment.w0().n.b.getValue();
            case 6:
                t2j.T(navigatorComposeFragment);
                return Unit.a;
            case 7:
                navigatorComposeFragment.p0().J6();
                return Unit.a;
            case 8:
                return navigatorComposeFragment.getViewModelFactory();
            case 9:
                return navigatorComposeFragment.getViewModelFactory();
            case 10:
                return navigatorComposeFragment.getViewModelFactory();
            case 11:
                wvh wvhVar = navigatorComposeFragment.B;
                if (wvhVar != null) {
                    return (om9) wvhVar.get();
                }
                Intrinsics.l("downloadIndicatorStatusProvider");
                throw null;
            case 12:
                NavigatorComposeFragment navigatorComposeFragment2 = this.c;
                Context contextRequireContext = navigatorComposeFragment2.requireContext();
                contextRequireContext.getClass();
                ugm ugmVarS0 = navigatorComposeFragment2.s0();
                ofm ofmVarO0 = navigatorComposeFragment2.o0();
                ycd ycdVarQ0 = navigatorComposeFragment2.q0();
                a aVarR0 = navigatorComposeFragment2.r0();
                ipo ipoVarV0 = navigatorComposeFragment2.v0();
                f7k f7kVar = (f7k) navigatorComposeFragment2.S.getValue();
                t2h t2hVar = navigatorComposeFragment2.p;
                if (t2hVar == null) {
                    Intrinsics.l("offTrackRecorderControllerLifecycleObserver");
                    throw null;
                }
                swp swpVar = (swp) navigatorComposeFragment2.z1.getValue();
                swp swpVar2 = (swp) navigatorComposeFragment2.A1.getValue();
                daj dajVar = navigatorComposeFragment2.s;
                if (dajVar == null) {
                    Intrinsics.l("locationObservableBroker");
                    throw null;
                }
                nhf nhfVar = navigatorComposeFragment2.t;
                if (nhfVar == null) {
                    Intrinsics.l("notificationsPermissionHandler");
                    throw null;
                }
                r7s r7sVar = navigatorComposeFragment2.n;
                if (r7sVar == null) {
                    Intrinsics.l("recorderContentManager");
                    throw null;
                }
                chm chmVar = navigatorComposeFragment2.A;
                if (chmVar == null) {
                    Intrinsics.l("navigatorMapTypePreference");
                    throw null;
                }
                om9 om9Var = (om9) navigatorComposeFragment2.M1.getValue();
                Bundle arguments = navigatorComposeFragment2.getArguments();
                if (arguments == null) {
                    qloVar = null;
                } else {
                    qlo qloVar2 = arguments.containsKey("arg:overlay_type") ? qlo.values()[arguments.getInt("arg:overlay_type", qlo.values()[0].ordinal())] : null;
                    if (qloVar2 != null) {
                        Bundle arguments2 = navigatorComposeFragment2.getArguments();
                        if (arguments2 != null) {
                            arguments2.remove("arg:overlay_type");
                        } else {
                            arguments2 = null;
                        }
                        navigatorComposeFragment2.setArguments(arguments2);
                        qloVar = qloVar2;
                    } else {
                        qloVar = null;
                    }
                }
                erq erqVarW0 = navigatorComposeFragment2.w0();
                zum zumVarU0 = navigatorComposeFragment2.u0();
                gyi gyiVarP0 = navigatorComposeFragment2.p0();
                m7i lifecycle = navigatorComposeFragment2.getLifecycle();
                lifecycle.getClass();
                w7i w7iVarB = vbh.B(lifecycle);
                ez6 ez6Var = navigatorComposeFragment2.H;
                if (ez6Var == null) {
                    Intrinsics.l("hideNavigatorCloseButtonEnabledUseCase");
                    throw null;
                }
                wv wvVar = navigatorComposeFragment2.I;
                if (wvVar == null) {
                    Intrinsics.l("multiSegmentStartEnabledUseCase");
                    throw null;
                }
                wv wvVar2 = navigatorComposeFragment2.J;
                if (wvVar2 == null) {
                    Intrinsics.l("postStartNavigatorStatsEnabledUseCase");
                    throw null;
                }
                eej eejVar = new eej(0, navigatorComposeFragment2.t0(), aum.class, "showActivitySelector", "showActivitySelector()V", 0, (byte) 23);
                v4m v4mVar = navigatorComposeFragment2.P1;
                if (v4mVar == null) {
                    Intrinsics.l("navigatorAutoPausePreference");
                    throw null;
                }
                aum aumVarT0 = navigatorComposeFragment2.t0();
                hsk hskVar = new hsk(1, navigatorComposeFragment2, NavigatorComposeFragment.class, "handleDeviceConnectionMessage", "handleDeviceConnectionMessage(Lcom/alltrails/navigator/statecontainer/DeviceIntegrationMessage;)V", 0, (byte) 10);
                ofy telemetry = navigatorComposeFragment2.getTelemetry();
                w4u w4uVar = navigatorComposeFragment2.R1;
                if (w4uVar != null) {
                    return new s6m(contextRequireContext, ugmVarS0, ofmVarO0, ycdVarQ0, aVarR0, aumVarT0, ipoVarV0, f7kVar, t2hVar, swpVar, swpVar2, dajVar, nhfVar, r7sVar, chmVar, om9Var, qloVar, erqVarW0, zumVarU0, gyiVarP0, w7iVarB, ez6Var, wvVar, wvVar2, eejVar, v4mVar, w4uVar, hskVar, telemetry);
                }
                Intrinsics.l("routeSendTimestampRepository");
                throw null;
            case 13:
                NavigatorComposeFragment navigatorComposeFragment3 = this.c;
                y supportFragmentManager = navigatorComposeFragment3.requireActivity().getSupportFragmentManager();
                supportFragmentManager.getClass();
                ugm ugmVarS1 = navigatorComposeFragment3.s0();
                ofm ofmVarO1 = navigatorComposeFragment3.o0();
                qfm qfmVar = navigatorComposeFragment3.i;
                if (qfmVar == null) {
                    Intrinsics.l("legacyMapControllers");
                    throw null;
                }
                g0k g0kVar = (g0k) navigatorComposeFragment3.y1.getValue();
                xak xakVar2 = navigatorComposeFragment3.d;
                if (xakVar2 == null) {
                    Intrinsics.l("mapSelectionSource");
                    throw null;
                }
                a aVarR1 = navigatorComposeFragment3.r0();
                g0r g0rVar = navigatorComposeFragment3.k;
                if (g0rVar == null) {
                    Intrinsics.l("preferencesManager");
                    throw null;
                }
                r7s r7sVar2 = navigatorComposeFragment3.n;
                if (r7sVar2 == null) {
                    Intrinsics.l("recorderContentManager");
                    throw null;
                }
                swp swpVar3 = (swp) navigatorComposeFragment3.z1.getValue();
                nhf nhfVar2 = navigatorComposeFragment3.t;
                if (nhfVar2 == null) {
                    Intrinsics.l("notificationsPermissionHandler");
                    throw null;
                }
                vwh vwhVar = navigatorComposeFragment3.u;
                if (vwhVar == null) {
                    Intrinsics.l("notificationChannelsManager");
                    throw null;
                }
                ofy telemetry2 = navigatorComposeFragment3.getTelemetry();
                baw bawVarX0 = navigatorComposeFragment3.x0();
                pxn pxnVar = navigatorComposeFragment3.U;
                if (pxnVar == null) {
                    Intrinsics.l("observationsNavigation");
                    throw null;
                }
                tab tabVar = navigatorComposeFragment3.V;
                if (tabVar == null) {
                    Intrinsics.l("navigateToCustomRoutesAndMapsListUseCase");
                    throw null;
                }
                ipl iplVar = navigatorComposeFragment3.W;
                if (iplVar == null) {
                    Intrinsics.l("navigateToCustomRouteDetailsUseCase");
                    throw null;
                }
                ykg ykgVar = navigatorComposeFragment3.X;
                if (ykgVar == null) {
                    Intrinsics.l("openDirectionsChooserUseCase");
                    throw null;
                }
                io6 io6Var = navigatorComposeFragment3.P;
                if (io6Var == null) {
                    Intrinsics.l("defaultDispatcher");
                    throw null;
                }
                ozv ozvVar = navigatorComposeFragment3.Q1;
                if (ozvVar == null) {
                    Intrinsics.l("shareMapLinkUseCase");
                    throw null;
                }
                u8h u8hVar = navigatorComposeFragment3.N;
                if (u8hVar == null) {
                    Intrinsics.l("json");
                    throw null;
                }
                qim qimVar = navigatorComposeFragment3.q;
                if (qimVar != null) {
                    return new u8m(navigatorComposeFragment3, supportFragmentManager, ugmVarS1, ofmVarO1, qfmVar, g0kVar, xakVar2, aVarR1, g0rVar, r7sVar2, swpVar3, nhfVar2, vwhVar, telemetry2, bawVarX0, pxnVar, tabVar, iplVar, ykgVar, io6Var, ozvVar, u8hVar, qimVar);
                }
                Intrinsics.l("navigatorOffTrackState");
                throw null;
            case 14:
                Context contextRequireContext2 = navigatorComposeFragment.requireContext();
                contextRequireContext2.getClass();
                return new djm(contextRequireContext2, (boq) navigatorComposeFragment.E1.getValue(), navigatorComposeFragment, new n7m(navigatorComposeFragment, (byte) 25));
            case 15:
                return navigatorComposeFragment.getViewModelFactory();
            case 16:
                l24 l24Var = navigatorComposeFragment.m;
                if (l24Var != null) {
                    return l24Var;
                }
                Intrinsics.l("cameraConfigurationFromActivity");
                throw null;
            case 17:
                return navigatorComposeFragment.getViewModelFactory();
            case 18:
                return navigatorComposeFragment.getViewModelFactory();
            case 19:
                phm phmVar = navigatorComposeFragment.r;
                if (phmVar == null) {
                    Intrinsics.l("permissionManagerFactory");
                    throw null;
                }
                bwp bwpVar = navigatorComposeFragment.w;
                if (bwpVar != null) {
                    return phmVar.w(navigatorComposeFragment, bwpVar);
                }
                Intrinsics.l("locationPermissionDelegate");
                throw null;
            case 20:
                phm phmVar2 = navigatorComposeFragment.r;
                if (phmVar2 == null) {
                    Intrinsics.l("permissionManagerFactory");
                    throw null;
                }
                zvp zvpVar = navigatorComposeFragment.x;
                if (zvpVar != null) {
                    return phmVar2.w(navigatorComposeFragment, zvpVar);
                }
                Intrinsics.l("activityRecognitionPermissionDelegate");
                throw null;
            case 21:
                return navigatorComposeFragment.getViewModelFactory();
            case 22:
                return navigatorComposeFragment.getViewModelFactory();
            case 23:
                return navigatorComposeFragment.getViewModelFactory();
            case 24:
                return navigatorComposeFragment.getViewModelFactory();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dol dolVar = navigatorComposeFragment.O1;
                if (dolVar != null) {
                    dol.d(dolVar, "route-poi-image", null, 6);
                    return Unit.a;
                }
                Intrinsics.l("navController");
                throw null;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                navigatorComposeFragment.u0().D6(null);
                navigatorComposeFragment.t0().R(vjm.b);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                dol dolVar2 = navigatorComposeFragment.O1;
                if (dolVar2 != null) {
                    dolVar2.e();
                    return Unit.a;
                }
                Intrinsics.l("navController");
                throw null;
            default:
                ((nqw) navigatorComposeFragment.b).setValue(null);
                return Unit.a;
        }
    }
}
