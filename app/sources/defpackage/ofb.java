package defpackage;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.guides.GuidesLandingPageActivity;
import com.alltrails.alltrails.ui.navigator.NavigatorActivity;
import com.alltrails.alltrails.ui.record.liveshare.LiveShareSettingsFragment;
import com.alltrails.alltrails.ui.report.issue.ReportIssueActivity;
import com.alltrails.alltrails.ui.trail.flyovers.ui.FlyoverFragment;
import com.alltrails.cmty.saving.ui.SaveToListItem;
import com.alltrails.growth.plus.upsell.ui.dialog.PurchaseErrorDialogFragment;
import com.alltrails.growth.plus.upsell.ui.modular.ModularUpsellFragment;
import com.alltrails.guides.ui.GuideLanguageAlertDialogFragment;
import com.alltrails.infra.plus.upsell.domain.UpsellTrigger;
import com.alltrails.trails.ui.flyoverroutedetails.FlyoverRouteDetailsComponent;
import com.alltrails.trails.ui.playpause.PlayPauseComponent;
import com.mapbox.geojson.Point;
import com.mapbox.maps.CameraChangedCoalesced;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ofb implements add {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ ofb(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0077, code lost:
    
        if (r0.c(r9, r1) == r10) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public java.lang.Object b(defpackage.pbj r9, kotlin.coroutines.Continuation r10) {
        /*
            r8 = this;
            java.lang.Object r0 = r8.c
            qaj r0 = (defpackage.qaj) r0
            boolean r1 = r10 instanceof defpackage.naj
            if (r1 == 0) goto L17
            r1 = r10
            naj r1 = (defpackage.naj) r1
            int r2 = r1.k
            r3 = -2147483648(0xffffffff80000000, float:-0.0)
            r4 = r2 & r3
            if (r4 == 0) goto L17
            int r2 = r2 - r3
            r1.k = r2
            goto L1c
        L17:
            naj r1 = new naj
            r1.<init>(r8, r10)
        L1c:
            java.lang.Object r8 = r1.i
            vo6 r10 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r1.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3b
            if (r2 == r5) goto L35
            if (r2 != r4) goto L2f
            defpackage.hzg.W(r8)
            goto L7a
        L2f:
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r8)
            return r3
        L35:
            pbj r9 = r1.h
            defpackage.hzg.W(r8)
            goto L6f
        L3b:
            defpackage.hzg.W(r8)
            ofy r8 = r0.i
            tfj r8 = r8.a()
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r6 = "change to requested status: "
            r2.<init>(r6)
            r2.append(r9)
            java.lang.String r2 = r2.toString()
            r6 = 12
            java.lang.String r7 = "LocationProvider"
            defpackage.tfj.b(r8, r7, r2, r3, r6)
            c3f r8 = r0.n
            r1.h = r9
            r1.k = r5
            j6b r8 = r8.a
            a3f r2 = defpackage.a3f.h
            java.lang.Object r8 = r8.i(r2, r1)
            if (r8 != r10) goto L6a
            goto L6c
        L6a:
            kotlin.Unit r8 = kotlin.Unit.a
        L6c:
            if (r8 != r10) goto L6f
            goto L79
        L6f:
            r1.h = r3
            r1.k = r4
            java.lang.Object r8 = r0.c(r9, r1)
            if (r8 != r10) goto L7a
        L79:
            return r10
        L7a:
            kotlin.Unit r8 = kotlin.Unit.a
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.ofb.b(pbj, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.add
    public final Object emit(Object obj, Continuation continuation) {
        Object value;
        Object value2;
        byte b = this.b;
        int i = 6;
        byte b2 = 0;
        byte b3 = 1;
        Intent[] intentArr = null;
        Object[] objArr = 0;
        Object obj2 = this.c;
        switch (b) {
            case 0:
                ((Boolean) obj).getClass();
                Object objInvoke = ((gb1) obj2).invoke(continuation);
                return objInvoke == vo6.COROUTINE_SUSPENDED ? objInvoke : Unit.a;
            case 1:
                uac uacVar = (uac) obj;
                int i2 = uacVar.a;
                ((fac) obj2).c.a.l(uacVar);
                return Unit.a;
            case 2:
                Object objSend = ((acr) obj2).send(obj, continuation);
                return objSend == vo6.COROUTINE_SUSPENDED ? objSend : Unit.a;
            case 3:
                ((Collection) obj2).add(obj);
                return Unit.a;
            case 4:
                ((els) obj2).b = obj;
                return Unit.a;
            case 5:
                gri griVar = (gri) obj2;
                Object objK0 = ln1.K0(griVar.b, new lki((Object) griVar, obj, (Continuation) (objArr == true ? 1 : 0), (byte) 5), continuation);
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                if (objK0 != vo6Var) {
                    objK0 = Unit.a;
                }
                return objK0 == vo6Var ? objK0 : Unit.a;
            case 6:
                ekd ekdVar = (ekd) obj;
                FlyoverFragment flyoverFragment = (FlyoverFragment) obj2;
                nm00 nm00Var = flyoverFragment.i;
                if (nm00Var != null) {
                    nm00Var.t.setUiModel(ekdVar.a);
                    PlayPauseComponent playPauseComponent = nm00Var.x;
                    playPauseComponent.getClass();
                    l8i viewLifecycleOwner = flyoverFragment.getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    PlayPauseComponent.c(playPauseComponent, viewLifecycleOwner, ekdVar.b);
                    FlyoverRouteDetailsComponent flyoverRouteDetailsComponent = nm00Var.u;
                    flyoverRouteDetailsComponent.getClass();
                    pkd pkdVar = (pkd) flyoverRouteDetailsComponent.getProps();
                    pkdVar.getClass();
                    String string = flyoverFragment.getString(R.string.stats_distance);
                    string.getClass();
                    flyoverRouteDetailsComponent.setProps((Object) new pkd(string, pkdVar.b, ekdVar.c, ekdVar.d));
                    flyoverRouteDetailsComponent.a();
                }
                return Unit.a;
            case 7:
                ((hz0) ((skd) obj2).b).b((sy0) obj);
                return Unit.a;
            case 8:
                rie rieVar = (rie) obj;
                s7f s7fVar = (s7f) obj2;
                if (!s7f.s.c(s7fVar.o, rieVar)) {
                    return Unit.a;
                }
                Object objB6 = s7fVar.B6(eke.a(rieVar), continuation);
                return objB6 == vo6.COROUTINE_SUSPENDED ? objB6 : Unit.a;
            case 9:
                ddf ddfVar = (ddf) obj;
                GuideActivity guideActivity = (GuideActivity) obj2;
                int i3 = GuideActivity.C;
                if (ddfVar != null) {
                    if (ddfVar instanceof xcf) {
                        Object value3 = guideActivity.s.getValue();
                        value3.getClass();
                        ((jiu) value3).a(new SaveToListItem(((xcf) ddfVar).a, x120.Trail, 0L, 12), vbh.B(guideActivity.getLifecycle()));
                    } else if (ddfVar instanceof ucf) {
                        yj yjVar = guideActivity.A;
                        Object value4 = guideActivity.u.getValue();
                        value4.getClass();
                        ucf ucfVar = (ucf) ddfVar;
                        yjVar.a(new rcf((a8e) value4, (pd00) CollectionsKt.U(ucfVar.a), ucfVar.a), null);
                    } else if (ddfVar instanceof cdf) {
                        gn.n(guideActivity, ((cdf) ddfVar).a);
                    } else if (ddfVar instanceof bdf) {
                        r7s r7sVar = guideActivity.v;
                        if (r7sVar == null) {
                            Intrinsics.l("recorderContentManager");
                            throw null;
                        }
                        tew tewVarR = r7sVar.r(((bdf) ddfVar).a, sgm.MAP_INSET);
                        q0b q0bVar = guideActivity.w;
                        if (q0bVar == null) {
                            Intrinsics.l("workerScheduler");
                            throw null;
                        }
                        tewVarR.l(q0bVar).i();
                        int i4 = NavigatorActivity.K;
                        guideActivity.startActivity(vo5.e(guideActivity, null, mm0.Guides, null, null, null, null, null, 250));
                    } else if (ddfVar instanceof adf) {
                        new GuideLanguageAlertDialogFragment().b0(guideActivity.getSupportFragmentManager(), "GuideLanguageAlertDialogFragment");
                    } else if (ddfVar instanceof tcf) {
                        ln1.f0(vbh.B(guideActivity.getLifecycle()), null, null, new y8f(guideActivity, ((tcf) ddfVar).a, null), 3);
                    } else if (ddfVar instanceof ycf) {
                        ycf ycfVar = (ycf) ddfVar;
                        String str = ycfVar.a;
                        d0f.V0(guideActivity, guideActivity.getString(R.string.share_via), str, guideActivity.getString(R.string.share_text, str, ycfVar.b), null, new x8f(guideActivity, b2), new a7f((byte) 11), 16);
                    } else if (ddfVar instanceof wcf) {
                        wcf wcfVar = (wcf) ddfVar;
                        guideActivity.startActivity(fos.t(wcfVar.a, guideActivity, wcfVar.b));
                    } else if (ddfVar instanceof zcf) {
                        v2y v2yVar = gn.a;
                        int i5 = GuidesLandingPageActivity.s;
                        guideActivity.startActivity(pjf.z(guideActivity));
                    } else if (ddfVar instanceof vcf) {
                        int i6 = ReportIssueActivity.s;
                        guideActivity.startActivity(zti.D(guideActivity, ((vcf) ddfVar).a, xy9.GUIDE));
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
            case 10:
                j1g j1gVar = (j1g) obj;
                b6x b6xVar = ((n1g) obj2).c;
                b6xVar.getClass();
                e6x e6xVar = b6xVar.c;
                do {
                    value = e6xVar.getValue();
                    ((j1g) b6xVar.U4()).getClass();
                } while (!e6xVar.k(value, j1gVar));
                return Unit.a;
            case 11:
                Object objInvoke2 = ((qqg) obj2).invoke((prg) obj, continuation);
                return objInvoke2 == vo6.COROUTINE_SUSPENDED ? objInvoke2 : Unit.a;
            case 12:
                ((fqw) obj2).h(1.0f);
                return Unit.a;
            case 13:
                ((nqw) ((m1i) obj2).e).setValue((j15) obj);
                return Unit.a;
            case 14:
                n73 n73Var = (n73) obj;
                LiveShareSettingsFragment liveShareSettingsFragment = (LiveShareSettingsFragment) obj2;
                if (n73Var != null) {
                    if (n73Var instanceof pwi) {
                        pwi pwiVar = (pwi) n73Var;
                        String str2 = pwiVar.a;
                        boolean z = pwiVar.b;
                        Context contextRequireContext = liveShareSettingsFragment.requireContext();
                        contextRequireContext.getClass();
                        Intent intentX = swi.x(contextRequireContext, str2, z);
                        q qVarRequireActivity = liveShareSettingsFragment.requireActivity();
                        qVarRequireActivity.getClass();
                        d0f.V0(qVarRequireActivity, null, null, null, new tnt(intentX, intentArr, i), new gzh(liveShareSettingsFragment, (byte) 18), new iwi(liveShareSettingsFragment, b3), 14);
                    } else if (n73Var instanceof owi) {
                        liveShareSettingsFragment.requireActivity().getOnBackPressedDispatcher().c();
                    }
                }
                return Unit.a;
            case 15:
                return b((pbj) obj, continuation);
            case 16:
                ((e6x) ((vhl) obj2)).l((pm9) obj);
                return Unit.a;
            case 17:
                ((nqw) ((rek) obj2).b).setValue(((CameraChangedCoalesced) obj).getCameraState());
                return Unit.a;
            case 18:
                qvj qvjVar = (qvj) obj;
                jhk jhkVar = (jhk) obj2;
                lcw lcwVar = qvjVar.a;
                ArrayList arrayList = jhkVar.d;
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    ((b9j) it.next()).k(new Point[]{j740.b0(lcwVar)}, new j0b(HttpConstants.CR));
                }
                double d = jhkVar.g;
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    e9j.L((b9j) it2.next(), new double[]{d});
                }
                jhkVar.e.m(null, qvjVar);
                Unit unit = Unit.a;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                return unit;
            case 19:
                mh2 mh2Var = (mh2) obj;
                ry7 ry7Var = (ry7) obj2;
                rrk rrkVar = (rrk) ry7Var.k;
                if (!Intrinsics.f(mh2Var, ih2.a)) {
                    if (mh2Var instanceof hh2) {
                        ((rrk) ry7Var.l).invoke(((hh2) mh2Var).a);
                    } else if (mh2Var instanceof jh2) {
                        rrkVar.invoke(new pm2(((jh2) mh2Var).a));
                    } else if (mh2Var instanceof kh2) {
                        rrkVar.invoke(new qm2(((kh2) mh2Var).a));
                    } else if (!Intrinsics.f(mh2Var, lh2.a)) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            case 20:
                zh2 zh2Var = (zh2) obj;
                ry7 ry7Var2 = (ry7) obj2;
                rrk rrkVar2 = (rrk) ry7Var2.l;
                if (!Intrinsics.f(zh2Var, vh2.a)) {
                    if (zh2Var instanceof uh2) {
                        ((rrk) ry7Var2.m).invoke(((uh2) zh2Var).a);
                    } else if (zh2Var instanceof wh2) {
                        rrkVar2.invoke(new pm2(((wh2) zh2Var).a));
                    } else if (zh2Var instanceof xh2) {
                        rrkVar2.invoke(new qm2(((xh2) zh2Var).a));
                    } else if (!Intrinsics.f(zh2Var, yh2.a)) {
                        k530.a();
                        return null;
                    }
                }
                return Unit.a;
            case 21:
                ModularUpsellFragment modularUpsellFragment = (ModularUpsellFragment) obj2;
                pnx pnxVar = (pnx) obj;
                if (pnxVar != null) {
                    if (pnxVar instanceof urr) {
                        urr urrVar = (urr) pnxVar;
                        if (urrVar instanceof qrr) {
                            ((qrr) urrVar).a.invoke();
                        } else if (urrVar instanceof srr) {
                            sqr sqrVar = ((srr) urrVar).a;
                            xpu xpuVar = modularUpsellFragment.d;
                            if (xpuVar == null) {
                                Intrinsics.l("showPurchaseErrorDialog");
                                throw null;
                            }
                            Context contextRequireContext2 = modularUpsellFragment.requireContext();
                            contextRequireContext2.getClass();
                            modularUpsellFragment.T().J6(new j8l(xpuVar.f(sqrVar, contextRequireContext2)));
                            Unit unit2 = Unit.a;
                        } else if (urrVar instanceof trr) {
                            modularUpsellFragment.U(new v8l(((trr) urrVar).a, modularUpsellFragment));
                            Unit unit3 = Unit.a;
                        } else {
                            if (!(urrVar instanceof rrr)) {
                                k530.a();
                                return null;
                            }
                            dol dolVar = modularUpsellFragment.f;
                            if (dolVar == null) {
                                Intrinsics.l("navController");
                                throw null;
                            }
                            dol.c(dolVar, u8l.INSTANCE, null, 6);
                            Unit unit4 = Unit.a;
                        }
                    } else if (pnxVar instanceof j9l) {
                        j9l j9lVar = (j9l) pnxVar;
                        if (j9lVar instanceof z8l) {
                            if (modularUpsellFragment.getParentFragmentManager().K() > 0) {
                                modularUpsellFragment.getParentFragmentManager().X();
                            } else {
                                q qVarRequireActivity2 = modularUpsellFragment.requireActivity();
                                Intent intent = new Intent();
                                ln10 ln10Var = new ln10(modularUpsellFragment.T().f);
                                t9h t9hVar = modularUpsellFragment.g;
                                try {
                                    t9hVar.getClass();
                                    intent.putExtra("upsell_result", t9hVar.c(qn10.Companion.serializer(), ln10Var)).getClass();
                                    break;
                                } catch (Exception unused) {
                                }
                                Unit unit5 = Unit.a;
                                qVarRequireActivity2.setResult(Level.INFO_INT, intent);
                                modularUpsellFragment.requireActivity().finish();
                            }
                        } else if (j9lVar instanceof h9l) {
                            modularUpsellFragment.V(ji10.INSTANCE);
                        } else if (j9lVar instanceof f9l) {
                            modularUpsellFragment.V(((f9l) j9lVar).a ? xi10.INSTANCE : fi10.INSTANCE);
                        } else if (j9lVar instanceof i9l) {
                            if (!modularUpsellFragment.getChildFragmentManager().T()) {
                                wi10 wi10Var = wi10.INSTANCE;
                                wi10Var.getClass();
                                PurchaseErrorDialogFragment purchaseErrorDialogFragment = new PurchaseErrorDialogFragment();
                                Bundle bundle = new Bundle();
                                t8h t8hVar = u8h.d;
                                try {
                                    t8hVar.getClass();
                                    bundle.putString("purchase_error_dialog_state_key", t8hVar.c(yi10.Companion.serializer(), wi10Var));
                                    break;
                                } catch (Exception unused2) {
                                }
                                purchaseErrorDialogFragment.setArguments(bundle);
                                y childFragmentManager = modularUpsellFragment.getChildFragmentManager();
                                childFragmentManager.getClass();
                                purchaseErrorDialogFragment.b0(childFragmentManager, "PurchaseErrorDialogFragment");
                            }
                        } else if (j9lVar instanceof e9l) {
                            if (!modularUpsellFragment.getChildFragmentManager().T()) {
                                vi10 vi10Var = vi10.INSTANCE;
                                vi10Var.getClass();
                                PurchaseErrorDialogFragment purchaseErrorDialogFragment2 = new PurchaseErrorDialogFragment();
                                Bundle bundle2 = new Bundle();
                                t8h t8hVar2 = u8h.d;
                                try {
                                    t8hVar2.getClass();
                                    bundle2.putString("purchase_error_dialog_state_key", t8hVar2.c(yi10.Companion.serializer(), vi10Var));
                                    break;
                                } catch (Exception unused3) {
                                }
                                purchaseErrorDialogFragment2.setArguments(bundle2);
                                y childFragmentManager2 = modularUpsellFragment.getChildFragmentManager();
                                childFragmentManager2.getClass();
                                purchaseErrorDialogFragment2.b0(childFragmentManager2, "PurchaseErrorDialogFragment");
                            }
                        } else if (j9lVar instanceof a9l) {
                            dol dolVar2 = modularUpsellFragment.f;
                            if (dolVar2 == null) {
                                Intrinsics.l("navController");
                                throw null;
                            }
                            dolVar2.e();
                        } else if (j9lVar instanceof g9l) {
                            if (!modularUpsellFragment.getChildFragmentManager().T()) {
                                hi10 hi10Var = hi10.INSTANCE;
                                r8l r8lVar = new r8l(modularUpsellFragment, b2);
                                hi10Var.getClass();
                                new ftg("PurchaseErrorDialogFragment", modularUpsellFragment, new wwp((byte) 20), new w8r(hi10Var, (byte) 4), new zik(r8lVar, (byte) 10)).q();
                            }
                        } else if (j9lVar instanceof b9l) {
                            b9l b9lVar = (b9l) j9lVar;
                            int i7 = b9lVar.a;
                            if (b9lVar.b) {
                                Uri uriBuild = new Uri.Builder().scheme("https").authority(modularUpsellFragment.getString(R.string.deep_linking_host)).appendEncodedPath(modularUpsellFragment.getString(i7)).build();
                                q qVarRequireActivity3 = modularUpsellFragment.requireActivity();
                                qVarRequireActivity3.getClass();
                                uriBuild.getClass();
                                zi3.H(qVarRequireActivity3, uriBuild);
                            } else {
                                Context contextRequireContext3 = modularUpsellFragment.requireContext();
                                contextRequireContext3.getClass();
                                String string2 = modularUpsellFragment.getString(i7);
                                string2.getClass();
                                l3j.M(contextRequireContext3, Uri.parse(string2), 60);
                            }
                        } else if (j9lVar instanceof c9l) {
                            modularUpsellFragment.U(new xfi((Object) modularUpsellFragment, (Object) j9lVar, (byte) 21));
                        } else {
                            if (!(j9lVar instanceof d9l)) {
                                k530.a();
                                return null;
                            }
                            y parentFragmentManager = modularUpsellFragment.getParentFragmentManager();
                            a aVarD = rr4.d(parentFragmentManager, parentFragmentManager);
                            aVarD.f = 4097;
                            UpsellTrigger.GenericWithParams.UpsellDeeplink upsellDeeplink = new UpsellTrigger.GenericWithParams.UpsellDeeplink(lnx.INSTANCE);
                            ModularUpsellFragment modularUpsellFragment2 = new ModularUpsellFragment();
                            Bundle bundle3 = new Bundle();
                            t9h t9hVar2 = modularUpsellFragment2.g;
                            try {
                                t9hVar2.getClass();
                                bundle3.putString("ModularUpsellFragment:trigger_key", t9hVar2.c(UpsellTrigger.Companion.serializer(), upsellDeeplink));
                                break;
                            } catch (Exception unused4) {
                            }
                            modularUpsellFragment2.setArguments(bundle3);
                            aVarD.j(R.id.full_screen_layout, modularUpsellFragment2, "peak_instance", 1);
                            aVarD.d("peak_instance");
                            aVarD.h(true, true);
                        }
                    }
                }
                return Unit.a;
            case 22:
                ((abl) obj2).d.h(((Number) obj).floatValue());
                return Unit.a;
            case 23:
                xh10 xh10Var = (xh10) obj;
                zt9 zt9Var = (zt9) obj2;
                zt9Var.f = xh10Var;
                ril rilVar = (ril) zt9Var.d;
                if (rilVar != null) {
                    rilVar.a(xh10Var);
                }
                return Unit.a;
            case 24:
                mj6 mj6Var = til.a;
                til.a((ch10) obj2, true);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ((kwl) obj2).l.l((lwl) obj);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ((n1m) obj2).h.l((kpl) obj);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                int i8 = NavigatorActivity.K;
                tfj.i((tfj) ((NavigatorActivity) obj2).w.getValue(), "NavigatorActivity", "Got a " + ((zxj) obj) + ".", null, 12);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Boolean bool = (Boolean) obj;
                bool.getClass();
                ((a5m) obj2).l.m(null, bool);
                return Unit.a;
            default:
                d5m d5mVar = (d5m) obj;
                e6x e6xVar2 = ((pim) obj2).h;
                do {
                    value2 = e6xVar2.getValue();
                } while (!e6xVar2.k(value2, d5mVar));
                return Unit.a;
        }
    }
}
