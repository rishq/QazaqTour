package defpackage;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Toast;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.invalid.localmunity.feedpages.tabs.CommunityTab;
import com.alltrails.invalid.localmunity.page.CommunityActivity;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.gallery.GalleryPagerActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.navigator.overflowmenu.settings.SettingsFragment;
import com.alltrails.alltrails.ui.record.telemetry.RecordingTelemetryFragment;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailActivity;
import com.alltrails.alltrails.ui.recordingdetail.RecordingDetailException;
import com.alltrails.infra.deeplink.navtypes.CameraEntryPoint;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.model.MapIdentifier;
import com.alltrails.navigator.ui.changeroute.ChangeRouteFragment;
import io.netty.handler.codec.http.HttpConstants;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class zrm implements add {
    public final /* synthetic */ dsm b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ pam d;

    public zrm(dsm dsmVar, Context context, m4m m4mVar, pam pamVar) {
        this.b = dsmVar;
        this.c = context;
        this.d = pamVar;
    }

    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) throws RecordingDetailException {
        wyr vyrVar;
        x0 tpjVar;
        p45 p45Var;
        n73 n73Var = (n73) obj;
        if (n73Var != null) {
            boolean z = n73Var instanceof xsm;
            dsm dsmVar = this.b;
            if (z) {
                trm trmVar = new trm(dsmVar, (byte) 5);
                dsmVar.getClass();
                NavigatorComposeFragment navigatorComposeFragment = dsmVar.a;
                Resources resources = navigatorComposeFragment.getResources();
                resources.getClass();
                ConfirmationDialogFragment confirmationDialogFragment = new ConfirmationDialogFragment();
                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 2, confirmationDialogFragment);
                confirmationDialogFragment.g0(resources.getString(R.string.off_track_info_alert_title));
                confirmationDialogFragment.c0(resources.getString(R.string.off_track_dismiss_alert_body));
                confirmationDialogFragment.f0(resources.getString(R.string.off_track_dismiss_positive_button));
                String string = resources.getString(R.string.off_track_dismiss_negative_button);
                string.getClass();
                confirmationDialogFragment.d0(string);
                confirmationDialogFragment.u = new xrm(trmVar, dsmVar, (byte) 0);
                confirmationDialogFragment.b0(navigatorComposeFragment.getChildFragmentManager(), "OnShowOffRouteDismissAlert");
            } else {
                if (n73Var instanceof lsm) {
                    boolean z2 = ((lsm) n73Var).a;
                    dsmVar.getClass();
                    Object objB = dsm.b(dsmVar, z2, continuation);
                    return objB == vo6.COROUTINE_SUSPENDED ? objB : Unit.a;
                }
                boolean z3 = n73Var instanceof tsm;
                Context context = this.c;
                if (z3) {
                    Activity activityP = vzd.p(context);
                    if (activityP != null) {
                        tsm tsmVar = (tsm) n73Var;
                        mcs mcsVar = tsmVar.a;
                        String str = tsmVar.b;
                        long j = tsmVar.c;
                        boolean z4 = tsmVar.d;
                        dsmVar.getClass();
                        int i = RecordingDetailActivity.B1;
                        Intent intentD = us5.d(activityP, mcsVar, (1952 & 4) != 0 ? false : true, (1952 & 8) != 0 ? null : str, (1952 & 16) != 0 ? null : Long.valueOf(j), (1952 & 32) != 0 ? false : z4, false, false, null, null, null);
                        int i2 = CommunityActivity.N;
                        activityP.startActivity(wv7.x(activityP, CommunityTab.You.b));
                        activityP.startActivity(intentD);
                        activityP.finish();
                    }
                } else if (n73Var instanceof ssm) {
                    Activity activityP2 = vzd.p(context);
                    if (activityP2 != null) {
                        ssm ssmVar = (ssm) n73Var;
                        List list = ssmVar.a;
                        a8k a8kVar = ssmVar.b;
                        a8e a8eVar = ssmVar.c;
                        dsmVar.getClass();
                        a8eVar.getClass();
                        int i3 = GalleryPagerActivity.r;
                        activityP2.startActivity(us5.j(activityP2, a8eVar, new o8e(list, a8kVar)));
                    }
                } else if (n73Var instanceof usm) {
                    Activity activityP3 = vzd.p(context);
                    if (activityP3 != null) {
                        usm usmVar = (usm) n73Var;
                        List list2 = usmVar.a;
                        pd00 pd00Var = usmVar.b;
                        a8e a8eVar2 = usmVar.c;
                        dsmVar.getClass();
                        pd00Var.getClass();
                        a8eVar2.getClass();
                        int i4 = GalleryPagerActivity.r;
                        activityP3.startActivity(us5.j(activityP3, a8eVar2, new p8e(pd00Var, list2)));
                    }
                } else if (n73Var instanceof vsm) {
                    rak rakVar = ((vsm) n73Var).a;
                    dsmVar.getClass();
                    y.e("NavigatorEvent", "OnMapSelection");
                    boolean z5 = rakVar instanceof mak;
                    if (z5) {
                        mak makVar = (mak) rakVar;
                        tpjVar = new spj(makVar.c, makVar.b, makVar.d);
                    } else if (rakVar instanceof vak) {
                        Unit unit = Unit.a;
                    } else if (rakVar instanceof uak) {
                        uak uakVar = (uak) rakVar;
                        tpjVar = new tpj(uakVar.b, uakVar.d, uakVar.c);
                    }
                    if (z5) {
                        p45Var = ph3.i;
                    } else if (rakVar instanceof uak) {
                        p45Var = qh3.i;
                    }
                    opv opvVar = dsmVar.x;
                    if (opvVar != null) {
                        opvVar.e((p45) tpjVar.c).b(tpjVar);
                        muu muuVarA = opvVar.e(p45Var).a();
                        if (!Intrinsics.f(muuVarA, (muu) ((ViewGroup) opvVar.b).getTag(R.id.transition_current_scene))) {
                            xp00.c(muuVarA);
                        }
                    }
                    Unit unit2 = Unit.a;
                } else if (n73Var instanceof rsm) {
                    View view = ((u8m) dsmVar).E.getView();
                    if (view != null) {
                        view.performHapticFeedback(1);
                    }
                } else if (n73Var instanceof qsm) {
                    Activity activityP4 = vzd.p(context);
                    if (activityP4 != null) {
                        dsmVar.getClass();
                        activityP4.finish();
                    }
                } else if (n73Var instanceof nsm) {
                    nsm nsmVar = (nsm) n73Var;
                    a8k a8kVar2 = nsmVar.a;
                    String str2 = nsmVar.b;
                    dsmVar.getClass();
                    a8kVar2.getClass();
                    dsmVar.g.b.g(new mak(a8kVar2, str2, y9a.b));
                } else if (n73Var instanceof osm) {
                    osm osmVar = (osm) n73Var;
                    pd00 pd00Var2 = osmVar.a;
                    String str3 = osmVar.b;
                    dsmVar.getClass();
                    dsmVar.g.b.g(new uak(str3, y9a.b, pd00Var2.getRemoteId()));
                } else if (n73Var instanceof rtm) {
                    y.e("NavigatorUIBehaviorDelegate", "ShowMapDetailsEvent");
                    Activity activityP5 = vzd.p(context);
                    if (activityP5 != null) {
                        rtm rtmVar = (rtm) n73Var;
                        long j2 = rtmVar.a;
                        long j3 = rtmVar.b;
                        qd0 qd0Var = rtmVar.c;
                        if (qd0Var == null) {
                            qd0Var = qd0.Unknown;
                        }
                        dsmVar.getClass();
                        qd0Var.getClass();
                        ipl.a(dsmVar.r, activityP5, Long.valueOf(j3), Long.valueOf(j2), qd0Var);
                    }
                } else if (n73Var instanceof ctm) {
                    dsmVar.d.e();
                } else if (n73Var instanceof zsm) {
                    dsmVar.d.S();
                } else if (n73Var instanceof btm) {
                    dsmVar.d.m();
                } else {
                    if (n73Var instanceof ntm) {
                        u8m u8mVar = (u8m) dsmVar;
                        NavigatorComposeFragment navigatorComposeFragment2 = u8mVar.E;
                        if (((bum) navigatorComposeFragment2.t0().M.b.getValue()).c.a() != null) {
                            e6x e6xVar = ((lg4) navigatorComposeFragment2.G1.getValue()).j;
                            Boolean bool = Boolean.TRUE;
                            e6xVar.getClass();
                            e6xVar.m(null, bool);
                        } else {
                            y yVar = u8mVar.b;
                            a aVarD = rr4.d(yVar, yVar);
                            aVarD.n(R.id.content_root, new ChangeRouteFragment(), "ChangeRouteFragment");
                            aVarD.d("ChangeRouteFragment");
                            aVarD.g();
                        }
                    } else if (n73Var instanceof atm) {
                        if (vzd.p(context) != null) {
                            boolean z6 = ((atm) n73Var).a;
                            dsmVar.getClass();
                            NavigatorComposeFragment navigatorComposeFragment3 = dsmVar.a;
                            Resources resources2 = navigatorComposeFragment3.getResources();
                            resources2.getClass();
                            if (z6) {
                                ConfirmationDialogFragment confirmationDialogFragment2 = new ConfirmationDialogFragment();
                                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 901, confirmationDialogFragment2);
                                confirmationDialogFragment2.g0(resources2.getString(R.string.navigator_liveshare_clear_title));
                                confirmationDialogFragment2.c0(resources2.getString(R.string.navigator_liveshare_clear_text));
                                confirmationDialogFragment2.f0(resources2.getString(R.string.navigator_liveshare_delete_and_end_cta));
                                String string2 = resources2.getString(R.string.cancel);
                                string2.getClass();
                                confirmationDialogFragment2.d0(string2);
                                confirmationDialogFragment2.u = new ecf(dsmVar, HttpConstants.CR);
                                if (!navigatorComposeFragment3.requireActivity().isFinishing()) {
                                    confirmationDialogFragment2.b0(navigatorComposeFragment3.getChildFragmentManager(), "ConfirmationDialogFragment");
                                }
                            } else {
                                ConfirmationDialogFragment confirmationDialogFragment3 = new ConfirmationDialogFragment();
                                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 113, confirmationDialogFragment3);
                                confirmationDialogFragment3.g0(resources2.getString(R.string.discard_track));
                                confirmationDialogFragment3.c0(resources2.getString(R.string.discard_track_message));
                                confirmationDialogFragment3.f0(resources2.getString(R.string.delete));
                                String string3 = resources2.getString(R.string.button_cancel);
                                string3.getClass();
                                confirmationDialogFragment3.d0(string3);
                                confirmationDialogFragment3.u = new vwh(dsmVar, (byte) 5);
                                if (!navigatorComposeFragment3.requireActivity().isFinishing()) {
                                    confirmationDialogFragment3.b0(navigatorComposeFragment3.getChildFragmentManager(), "DIALOG_TAG_TRACKER_DISCARD");
                                    dsmVar.h.b2.c.b(new w((byte) 10));
                                }
                            }
                        }
                    } else if (n73Var instanceof msm) {
                        ((u8m) dsmVar).E.o0().k();
                    } else if (n73Var instanceof utm) {
                        Activity activityP6 = vzd.p(context);
                        if (activityP6 != null) {
                            long j4 = ((utm) n73Var).a;
                            dsmVar.getClass();
                            int i5 = RecordingDetailActivity.B1;
                            activityP6.startActivity(us5.d(activityP6, new pcs(j4), (1952 & 4) != 0 ? false : false, (1952 & 8) != 0 ? null : null, (1952 & 16) != 0 ? null : null, (1952 & 32) != 0 ? false : false, false, false, null, null, null));
                        }
                    } else if (n73Var instanceof ftm) {
                        y yVar2 = dsmVar.b;
                        a aVarD2 = rr4.d(yVar2, yVar2);
                        aVarD2.n(R.id.content_root, new RecordingTelemetryFragment(), "RecordingTelemetryFragment");
                        aVarD2.d("RecordingTelemetryFragment");
                        aVarD2.g();
                    } else if (n73Var instanceof gtm) {
                        y yVar3 = dsmVar.b;
                        a aVarD3 = rr4.d(yVar3, yVar3);
                        aVarD3.n(R.id.content_root, new SettingsFragment(), "SettingsFragment");
                        aVarD3.d("SettingsFragment");
                        aVarD3.g();
                    } else if (n73Var instanceof stm) {
                        ((u8m) dsmVar).E.t0().R(ewl.b);
                    } else if (n73Var instanceof xtm) {
                        y60 y60Var = ((xtm) n73Var).a;
                        dsmVar.getClass();
                        y60Var.getClass();
                        y.e("NavigatorUIBehaviorDelegate", "ShowTrailDetailsEvent");
                        q qVarRequireActivity = dsmVar.a.requireActivity();
                        qVarRequireActivity.getClass();
                        gn.l(qVarRequireActivity, y60Var, true, true);
                    } else if (n73Var instanceof itm) {
                        itm itmVar = (itm) n73Var;
                        boolean z7 = itmVar.a;
                        boolean z8 = itmVar.b;
                        NavigatorComposeFragment navigatorComposeFragment4 = dsmVar.a;
                        q activity = navigatorComposeFragment4.getActivity();
                        Window window = activity != null ? activity.getWindow() : null;
                        if (z7) {
                            if (window != null) {
                                window.addFlags(128);
                            }
                            if (z8) {
                                Resources resources3 = navigatorComposeFragment4.getResources();
                                resources3.getClass();
                                ConfirmationDialogFragment confirmationDialogFragment4 = new ConfirmationDialogFragment();
                                sh5.s(5, "KEY_CONFIRMATION_ACTION_CODE", 1, confirmationDialogFragment4);
                                confirmationDialogFragment4.c0(resources3.getString(R.string.navigator_bottom_sheet_action_keep_screen_on_warning));
                                confirmationDialogFragment4.f0(resources3.getString(R.string.button_ok));
                                confirmationDialogFragment4.b0(navigatorComposeFragment4.getChildFragmentManager(), "OnShowKeepScreenOnAlert");
                            }
                        } else if (window != null) {
                            window.clearFlags(128);
                        }
                    } else if (n73Var instanceof qtm) {
                        swp swpVar = dsmVar.k;
                        if (swpVar.b()) {
                            dsmVar.h.B6(d0m.b);
                        } else {
                            Context contextRequireContext = dsmVar.a.requireContext();
                            String string4 = contextRequireContext != null ? contextRequireContext.getString(R.string.permission_rationale_location_title) : null;
                            String string5 = contextRequireContext != null ? contextRequireContext.getString(R.string.permission_rationale_location) : null;
                            String string6 = contextRequireContext != null ? contextRequireContext.getString(R.string.permission_rejected_location_title) : null;
                            String string7 = contextRequireContext != null ? contextRequireContext.getString(R.string.permission_rejected_location) : null;
                            boolean zH0 = mbj.h0(string4);
                            wyr vyrVar2 = tyr.a;
                            if (zH0) {
                                if (string5 == null) {
                                    string5 = "";
                                }
                                vyrVar = new vyr(string4, string5, (String) null, 12);
                            } else {
                                vyrVar = vyrVar2;
                            }
                            if (mbj.h0(string6)) {
                                if (string6 == null) {
                                    string6 = "";
                                }
                                if (string7 == null) {
                                    string7 = "";
                                }
                                vyrVar2 = new vyr(string6, string7, (String) null, 12);
                            }
                            swpVar.j(vyrVar, vyrVar2, (8 & 4) == 0, zwp.Unknown);
                        }
                    } else if (n73Var instanceof ttm) {
                        ln1.f0(nn1.H(dsmVar.a), null, null, new vrm(dsmVar, null, (byte) 4), 3);
                    } else if (n73Var instanceof ytm) {
                        UpsellTrigger upsellTrigger = ((ytm) n73Var).a;
                        baw bawVar = dsmVar.o;
                        q qVarRequireActivity2 = dsmVar.a.requireActivity();
                        qVarRequireActivity2.getClass();
                        ((car) bawVar).c(qVarRequireActivity2, upsellTrigger, null);
                    } else if (n73Var instanceof ysm) {
                        ysm ysmVar = (ysm) n73Var;
                        if (dsmVar.s.d(context, ysmVar.a, ysmVar.b) instanceof r8o) {
                            Toast.makeText(context, R.string.message_map_support_not_present, 0).show();
                        }
                    } else if (n73Var instanceof etm) {
                        etm etmVar = (etm) n73Var;
                        trm trmVar2 = etmVar.a;
                        trm trmVar3 = etmVar.b;
                        trm trmVar4 = etmVar.c;
                        dsmVar.getClass();
                        y.a("GetDirectionsToTrailModalDialog", "Showing directions dialog");
                        new ftg("GetDirectionsToTrailModalDialog", dsmVar.a, new iqc(HttpConstants.CR), new bwc((byte) 25), new gd8(trmVar2, trmVar3, trmVar4, (byte) 18)).q();
                    } else if (n73Var instanceof dtm) {
                        MapIdentifier mapIdentifier = ((dtm) n73Var).a;
                        NavigatorComposeFragment navigatorComposeFragment5 = dsmVar.a;
                        q qVarRequireActivity3 = navigatorComposeFragment5.requireActivity();
                        Long trailRemoteId = mapIdentifier.getTrailRemoteId();
                        if (trailRemoteId != null) {
                            ln1.f0(nn1.H(navigatorComposeFragment5), null, null, new lv8(qVarRequireActivity3, trailRemoteId.longValue(), null, (byte) 7), 3);
                        } else {
                            ln1.f0(nn1.H(navigatorComposeFragment5), null, null, new yz0(dsmVar, mapIdentifier, null, (byte) 15), 3);
                            Unit unit3 = Unit.a;
                        }
                    } else if (n73Var instanceof mtm) {
                        ln1.f0(nn1.H(dsmVar.a), null, null, new tim(dsmVar, ((mtm) n73Var).a, (Continuation) null, (byte) 4), 3);
                    } else if (n73Var instanceof jtm) {
                        Activity activityP7 = vzd.p(context);
                        if (activityP7 != null) {
                            dsmVar.c(activityP7);
                        }
                    } else if (n73Var instanceof ztm) {
                        Activity activityP8 = vzd.p(context);
                        if (activityP8 != null) {
                            dsmVar.d(activityP8);
                        }
                    } else if (n73Var instanceof wtm) {
                        Activity activityP9 = vzd.p(context);
                        mk1 mk1Var = activityP9 instanceof mk1 ? (mk1) activityP9 : null;
                        if (mk1Var != null) {
                            dsmVar.getClass();
                            NavigatorActivity navigatorActivity = mk1Var instanceof NavigatorActivity ? (NavigatorActivity) mk1Var : null;
                            ((car) dsmVar.o).c(mk1Var, UpsellTrigger.Behavioral.TrailMapScreenshotDetected, navigatorActivity != null ? navigatorActivity.I : null);
                        }
                    } else if (n73Var instanceof hsm) {
                        Activity activityP10 = vzd.p(context);
                        if (activityP10 != null) {
                            dsmVar.getClass();
                            dsmVar.e(activityP10, ob7.INSTANCE);
                        }
                    } else if (n73Var instanceof ism) {
                        Activity activityP11 = vzd.p(context);
                        if (activityP11 != null) {
                            long j5 = ((ism) n73Var).a;
                            dsmVar.getClass();
                            dsmVar.e(activityP11, new ub7(6, j5, false));
                        }
                    } else if (n73Var instanceof jsm) {
                        Activity activityP12 = vzd.p(context);
                        if (activityP12 != null) {
                            jsm jsmVar = (jsm) n73Var;
                            long j6 = jsmVar.a;
                            Long l = jsmVar.b;
                            boolean z9 = jsmVar.c;
                            dsmVar.getClass();
                            dsmVar.e(activityP12, z9 ? new cb7(j6, l) : new gb7(j6, l));
                        }
                    } else if (n73Var instanceof ptm) {
                        Activity activityP13 = vzd.p(context);
                        if (activityP13 != null) {
                            baw bawVar2 = dsmVar.o;
                            UpsellTrigger.Feature.Paywall paywall = UpsellTrigger.Feature.Paywall.CustomRouteEditorNavigatorCta;
                            NavigatorActivity navigatorActivity2 = activityP13 instanceof NavigatorActivity ? (NavigatorActivity) activityP13 : null;
                            ((car) bawVar2).c(activityP13, paywall, navigatorActivity2 != null ? navigatorActivity2.H : null);
                        }
                    } else if (n73Var instanceof fsm) {
                        this.d.invoke();
                    } else if (n73Var instanceof wsm) {
                        pxn pxnVar = dsmVar.p;
                        CameraEntryPoint cameraEntryPoint = CameraEntryPoint.Navigator;
                        pxnVar.getClass();
                        cameraEntryPoint.getClass();
                        pxnVar.a(new mwn(cameraEntryPoint));
                    } else if (n73Var instanceof htm) {
                        dsmVar.e.s(((htm) n73Var).a);
                    } else if (n73Var instanceof psm) {
                        dsmVar.q.C(context);
                    } else if (n73Var instanceof vtm) {
                        ((u8m) dsmVar).E.t0().R(new r4t(s3t.a, ((vtm) n73Var).b));
                    } else if (n73Var instanceof ktm) {
                        dsmVar.c.p(((ktm) n73Var).a, null, (2 & 4) != 0);
                    } else if (n73Var instanceof ltm) {
                        dsmVar.c.p(((ltm) n73Var).a, new Double(11.0d), false);
                    } else if (n73Var instanceof gsm) {
                        com.alltrails.alltrails.ui.navigator.a aVar = dsmVar.h;
                        l8i viewLifecycleOwner = dsmVar.a.getViewLifecycleOwner();
                        viewLifecycleOwner.getClass();
                        aVar.H6(vbh.B(viewLifecycleOwner.getLifecycle()));
                    } else if (n73Var instanceof ksm) {
                        yy3 yy3Var = dsmVar.h.F1;
                        y1x y1xVar = (y1x) yy3Var.d;
                        if (y1xVar != null) {
                            y1xVar.a(null);
                        }
                        yy3Var.d = null;
                    } else if (n73Var instanceof otm) {
                        ((u8m) dsmVar).E.t0().R(n07.b);
                    }
                }
            }
        }
        return Unit.a;
    }
}
