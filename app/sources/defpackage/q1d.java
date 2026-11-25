package defpackage;

import android.app.Dialog;
import android.content.Context;
import android.view.Window;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.alltrails.alltrails.ui.contentlist.collablists.invite.InviteInformationModalDialog;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.alltrails.alltrails.ui.navigator.NavigatorComposeFragment;
import com.alltrails.alltrails.ui.trail.flyovers.ui.b;
import com.google.android.material.timepicker.MaterialTimePicker;
import io.ktor.http.auth.HttpAuthHeader;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class q1d extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ Object i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ q1d(Object obj, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.i = obj;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                return new q1d((ist) obj2, continuation, (byte) 0);
            case 1:
                return new q1d((b) obj2, continuation, (byte) 1);
            case 2:
                return new q1d((zt9) obj2, continuation, (byte) 2);
            case 3:
                return new q1d((yge) obj2, continuation, (byte) 3);
            case 4:
                return new q1d((anc) obj2, continuation, (byte) 4);
            case 5:
                return new q1d((yse) obj2, continuation, (byte) 5);
            case 6:
                return new q1d((usf) obj2, continuation, (byte) 6);
            case 7:
                return new q1d((hxf) obj2, continuation, (byte) 7);
            case 8:
                return new q1d((c61) obj2, continuation, (byte) 8);
            case 9:
                return new q1d((tuc) obj2, continuation, (byte) 9);
            case 10:
                return new q1d((zt9) obj2, continuation, (byte) 10);
            case 11:
                return new q1d((xzg) obj2, continuation, (byte) 11);
            case 12:
                return new q1d((InviteInformationModalDialog) obj2, continuation, (byte) 12);
            case 13:
                return new q1d((cph) obj2, continuation, HttpConstants.CR);
            case 14:
                return new q1d((q3j) obj2, continuation, (byte) 14);
            case 15:
                return new q1d((MaterialTimePicker) obj2, continuation, (byte) 15);
            case 16:
                return new q1d((kxi) obj2, continuation, (byte) 16);
            case 17:
                return new q1d((MapControlsFragment) obj2, continuation, (byte) 17);
            case 18:
                return new q1d((gxj) obj2, continuation, (byte) 18);
            case 19:
                return new q1d((g4k) obj2, continuation, (byte) 19);
            case 20:
                return new q1d((ry7) obj2, continuation, (byte) 20);
            case 21:
                return new q1d((ufl) obj2, continuation, (byte) 21);
            case 22:
                return new q1d((uql) obj2, continuation, (byte) 22);
            case 23:
                return new q1d((s6m) obj2, continuation, (byte) 23);
            case 24:
                return new q1d((NavigatorComposeFragment) obj2, continuation, (byte) 24);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new q1d((aum) obj2, continuation, (byte) 25);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new q1d((kif) obj2, continuation, (byte) 26);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new q1d((emn) obj2, continuation, (byte) 27);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new q1d((m1i) obj2, continuation, (byte) 28);
            default:
                return new q1d((geo) obj2, continuation, (byte) 29);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 1:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 2:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 3:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 4:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 5:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 6:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 7:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 8:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 9:
                return ((q1d) create(Long.valueOf(((Number) obj).longValue()), (Continuation) obj2)).invokeSuspend(Unit.a);
            case 10:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 11:
                return ((q1d) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 12:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 13:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 14:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 15:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 16:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 17:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 18:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 19:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((q1d) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 20:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 21:
                return ((q1d) create((add) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 22:
                return ((q1d) create((b40) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 23:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case 24:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((q1d) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        Window window;
        Object value;
        Object value2;
        b40 map;
        Object value3;
        byte b = this.h;
        long remoteId = 0;
        byte b2 = 15;
        byte b3 = 12;
        char c = 3;
        byte b4 = 2;
        byte b5 = 0;
        char c2 = 1;
        Continuation continuation = null;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ist istVar = (ist) obj2;
                e6x e6xVar = istVar.k;
                bps bpsVar = istVar.m;
                Continuation continuation2 = null;
                ced cedVar = new ced(j740.v(o41.t(new k85(new nfd(e6xVar, bpsVar, hst.b), (byte) 5), 300L)), new jit((Object) istVar, continuation2, (byte) 6), (byte) 2);
                io6 io6Var = istVar.h;
                uq50.O(p45.G(cedVar, io6Var), a930.G(istVar));
                ln1.f0(a930.G(istVar), io6Var, null, new egt(istVar, continuation2, (byte) 4), 2);
                bpsVar.g();
                return Unit.a;
            case 1:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                int i = b.y;
                ((b) obj2).M6();
                return Unit.a;
            case 2:
                vo6 vo6Var3 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                dfn dfnVar = (dfn) ((zt9) obj2).c;
                sb60 sb60Var = new sb60(ye20.POST, dfnVar.e.a);
                sb60Var.d(HttpAuthHeader.Parameters.OAuthCallback, "https://invalid.local.inval/users/auth/garmin_connect/callback");
                dfnVar.a(sb60Var, "");
                dfnVar.b(sb60Var);
                mbt mbtVarC = dfnVar.c(sb60Var);
                try {
                    int i2 = gfn.d;
                    gfn gfnVar = ifn.a;
                    gfnVar.getClass();
                    String strA = mbtVarC.a();
                    String str = "Response body is incorrect. Can't extract a token from an empty string";
                    if (!scj.B(strA)) {
                        if (!scj.B("Response body is incorrect. Can't extract a token from an empty string")) {
                            str = "Received an invalid parameter";
                        }
                        throw new IllegalArgumentException(str);
                    }
                    hfn hfnVar = (hfn) gfnVar.a(gfn.b(strA, gfn.b), gfn.b(strA, gfn.c), strA);
                    mbtVarC.close();
                    kr2 kr2Var = dfnVar.e;
                    jkh jkhVar = new jkh((byte) 1);
                    jkhVar.a.add(new s2p(HttpAuthHeader.Parameters.OAuthToken, hfnVar.b));
                    return new Pair(hfnVar, jkhVar.a(kr2Var.c));
                } catch (Throwable th) {
                    try {
                        mbtVarC.close();
                        throw th;
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                        throw th;
                    }
                }
            case 3:
                vo6 vo6Var4 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yge ygeVar = (yge) obj2;
                g0r g0rVar = ygeVar.d;
                hm2 hm2Var = ygeVar.e;
                long jP = hm2Var.k.p();
                g0rVar.getClass();
                int i3 = g0rVar.a.getInt("GDPR_EMAIL_SIGNUP_COLDSTART_COUNT" + jP, 0);
                long jP2 = hm2Var.k.p();
                g0rVar.getClass();
                g0rVar.i(i3 + 1, "GDPR_EMAIL_SIGNUP_COLDSTART_COUNT" + jP2);
                return Unit.a;
            case 4:
                vo6 vo6Var5 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return ((anc) obj2).u();
            case 5:
                vo6 vo6Var6 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yse yseVar = (yse) obj2;
                chm chmVar = yseVar.a;
                v0s v0sVar = chmVar.b;
                dgh[] dghVarArr = chm.c;
                y50 y50VarA = ((String) v0sVar.getValue(chmVar, dghVarArr[0])).length() > 0 ? chmVar.a.a((String) v0sVar.getValue(chmVar, dghVarArr[0])) : null;
                if (y50VarA == null) {
                    y50VarA = yseVar.b.a();
                }
                g43 g43Var = i43.Companion;
                String layerUid = y50VarA.getLayerUid();
                g43Var.getClass();
                i43 i43VarA = g43.a(layerUid);
                return i43VarA == null ? i43.c : i43VarA;
            case 6:
                vo6 vo6Var7 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((usf) obj2).C6();
                return Unit.a;
            case 7:
                vo6 vo6Var8 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hxf hxfVar = (hxf) obj2;
                g0r g0rVar2 = hxfVar.d;
                long jP3 = hxfVar.e.k.p();
                g0rVar2.getClass();
                return new Integer(g0rVar2.a.getInt("GDPR_EMAIL_SIGNUP_COLDSTART_COUNT" + jP3, 0));
            case 8:
                vo6 vo6Var9 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                td8 td8Var = (td8) ((c61) obj2).c;
                ln1.f0(td8Var.c, null, null, new sd8(td8Var, continuation, b5), 3);
                return Unit.a;
            case 9:
                vo6 vo6Var10 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                tuc tucVar = (tuc) obj2;
                ln1.f0((to6) tucVar.d, null, null, new h2f(tucVar, null, (byte) 12), 3);
                return Unit.a;
            case 10:
                vo6 vo6Var11 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                zt9 zt9Var = (zt9) obj2;
                wvh wvhVar = (wvh) zt9Var.c;
                Object obj3 = ((wvh) zt9Var.d).get();
                obj3.getClass();
                lf20 lf20Var = (lf20) obj3;
                int i4 = lf20Var.f;
                try {
                    if (lf20Var.b || lf20Var.c) {
                        ((d30) ((wvh) zt9Var.e).get()).a(lf20Var.e, i4, ((hm2) wvhVar.get()).k.p());
                    }
                    break;
                } catch (Exception e) {
                    y.b("AllTrails", "Unable to update app version", e);
                }
                hm2 hm2Var2 = (hm2) wvhVar.get();
                ws10 ws10Var = hm2Var2.k;
                long jP4 = ws10Var.p();
                if (jP4 == -1) {
                    jP4 = 0;
                }
                String strL = ws10Var.l();
                boolean zT = hm2Var2.k.t();
                onx onxVar = ws10Var.i().a;
                ct10 ct10VarI = ws10Var.a.i();
                hm2Var2.a(jP4, strL, zT, onxVar, ct10VarI != null ? ct10VarI.S() : null, ws10Var.o());
                lf20Var.a.i(i4, "APP_VERSION_CODE");
                return Unit.a;
            case 11:
                vo6 vo6Var12 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((xzg) obj2).e.incrementAndGet();
                return Unit.a;
            case 12:
                vo6 vo6Var13 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                InviteInformationModalDialog inviteInformationModalDialog = (InviteInformationModalDialog) obj2;
                xcj xcjVar = inviteInformationModalDialog.t;
                if (xcjVar == null) {
                    Intrinsics.l("logCollabListModalAnalytics");
                    throw null;
                }
                long j = ((l220) inviteInformationModalDialog.v.getValue()).a;
                f6l f6lVar = f6l.InviteCollaboratorsModal;
                f6lVar.getClass();
                xcjVar.a.b(new su4((String) null, String.valueOf(j), f6lVar.getModalType(), (Boolean) null, 25));
                return Unit.a;
            case 13:
                vo6 vo6Var14 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ect ectVar = gct.c;
                lo9 lo9Var = lo9.UserInitiated;
                List listJ = iz4.j(new bph(1, "Yosemite National Park", 37.81f, -119.81f, 37.61f, -119.41f, lo9Var), new bph(2, "Yellowstone National Park", 44.61f, -110.41f, 44.41f, -110.61f, lo9.LandmarkLensInitiated), new bph(3, "Zion National Park", 37.31f, -112.91f, 37.11f, -113.11f, lo9Var), new bph(4, "Yosemite National Park", 37.87f, -119.45f, 37.67f, -119.65f, lo9Var));
                cph cphVar = (cph) obj2;
                e6x e6xVar2 = cphVar.e;
                Throwable thB = gct.b(listJ);
                if (thB == null) {
                    List list = listJ;
                    while (true) {
                        Object value4 = e6xVar2.getValue();
                        aph aphVar = (aph) value4;
                        ArrayList arrayList = new ArrayList();
                        for (Object obj4 : list) {
                            byte b6 = b5;
                            if (((bph) obj4).g == lo9.UserInitiated) {
                                arrayList.add(obj4);
                            }
                            b5 = b6;
                        }
                        byte b7 = b5;
                        List<bph> listB0 = CollectionsKt.B0(arrayList, new lff(b3));
                        ArrayList arrayList2 = new ArrayList(jz4.q(10, listB0));
                        for (bph bphVar : listB0) {
                            rp1 rp1Var = cphVar.c;
                            char c3 = c;
                            double d = bphVar.c;
                            char c4 = c2;
                            double d2 = bphVar.d;
                            e6x e6xVar3 = e6xVar2;
                            double d3 = bphVar.e;
                            byte b8 = b4;
                            double d4 = bphVar.f;
                            rp1Var.getClass();
                            ri1 ri1Var = ri1.a;
                            Context context = rp1Var.b;
                            ri1Var.getClass();
                            String strA2 = ri1.a(context);
                            v2y v2yVar = xph.a;
                            List listJ2 = iz4.j(Double.valueOf(d2), Double.valueOf(d));
                            List list2 = list;
                            List listJ3 = iz4.j(Double.valueOf(d2), Double.valueOf(d3));
                            List listJ4 = iz4.j(Double.valueOf(d4), Double.valueOf(d3));
                            List listJ5 = iz4.j(Double.valueOf(d4), Double.valueOf(d));
                            List listJ6 = iz4.j(Double.valueOf(d2), Double.valueOf(d));
                            List[] listArr = new List[5];
                            listArr[b7] = listJ2;
                            listArr[c4] = listJ3;
                            listArr[b8] = listJ4;
                            listArr[c3] = listJ5;
                            listArr[4] = listJ6;
                            uje ujeVar = new uje(a.c(iz4.j(listArr)));
                            u8h u8hVar = (u8h) xph.a.getValue();
                            u8hVar.getClass();
                            String strC = u8hVar.c(uje.Companion.serializer(), ujeVar);
                            Base64.Encoder encoderWithoutPadding = Base64.getUrlEncoder().withoutPadding();
                            byte[] bytes = strC.getBytes(Charsets.UTF_8);
                            bytes.getClass();
                            String strEncodeToString = encoderWithoutPadding.encodeToString(bytes);
                            strEncodeToString.getClass();
                            arrayList2.add(new yoh(bphVar.a, bphVar.b, new oeg(strA2, "v4/polygons/static_map", new ydg(640, 480), tdg.b, null, false, null, false, false, null, strEncodeToString, null, null, null, null, 64496).p));
                            list = list2;
                            c = c3;
                            c2 = c4;
                            e6xVar2 = e6xVar3;
                            b4 = b8;
                        }
                        List list3 = list;
                        e6x e6xVar4 = e6xVar2;
                        char c5 = c;
                        char c6 = c2;
                        if (!e6xVar4.k(value4, aph.a(aphVar, isg.c0(arrayList2), null, b4))) {
                            list = list3;
                            e6xVar2 = e6xVar4;
                            b5 = b7;
                            c = c5;
                            c2 = c6;
                            b3 = 12;
                            b4 = 2;
                        }
                    }
                } else {
                    int i5 = 1;
                    tfg tfgVar = null;
                    while (true) {
                        Object value5 = e6xVar2.getValue();
                        if (e6xVar2.k(value5, aph.a((aph) value5, tfgVar, dm9.FetchDBError, i5))) {
                            tfj.k(cphVar.d.a(), "LandmarkLensDownloadListViewModel", rr4.l("Failed to fetch downloaded areas: ", thB.getMessage()), thB, null, null, 24);
                        } else {
                            tfgVar = null;
                            i5 = 1;
                        }
                    }
                }
                return Unit.a;
            case 14:
                vo6 vo6Var15 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((q3j) obj2).b(true);
                return Unit.a;
            case 15:
                vo6 vo6Var16 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                MaterialTimePicker materialTimePicker = (MaterialTimePicker) obj2;
                Dialog dialog = materialTimePicker.m;
                if (dialog != null && (window = dialog.getWindow()) != null) {
                    Dialog dialog2 = materialTimePicker.m;
                    if (dialog2 != null) {
                        dialog2.setCanceledOnTouchOutside(true);
                    }
                    window.addFlags(2);
                    window.setDimAmount(0.5f);
                }
                return Unit.a;
            case 16:
                vo6 vo6Var17 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                yti ytiVar = ((kxi) obj2).f;
                if (ytiVar.l == null) {
                    ytiVar.l = ln1.f0(ytiVar.i, null, null, new ra0((Object) ytiVar, continuation, (byte) 7), 3);
                }
                return Unit.a;
            case 17:
                vo6 vo6Var18 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                MapControlsFragment mapControlsFragment = (MapControlsFragment) obj2;
                twp locationPermissionManager = mapControlsFragment.getLocationPermissionManager();
                String string = mapControlsFragment.getString(R.string.permission_rationale_location_title);
                string.getClass();
                String string2 = mapControlsFragment.getString(R.string.permission_rationale_location);
                string2.getClass();
                vyr vyrVar = new vyr(string, string2, (String) null, 12);
                String string3 = mapControlsFragment.getString(R.string.permission_rejected_location_title);
                string3.getClass();
                String string4 = mapControlsFragment.getString(R.string.permission_rejected_location);
                string4.getClass();
                ((swp) locationPermissionManager).j(vyrVar, new vyr(string3, string4, (String) null, 12), (8 & 4) == 0, zwp.Unknown);
                return Unit.a;
            case 18:
                vo6 vo6Var19 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar5 = ((gxj) obj2).I;
                do {
                    value = e6xVar5.getValue();
                } while (!e6xVar5.k(value, hxj.a((hxj) value, false, null, null, null, null, null, false, false, null, 2015)));
                return Unit.a;
            case 19:
                vo6 vo6Var20 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                g4k g4kVar = (g4k) obj2;
                b6x b6xVar = g4kVar.c;
                b6xVar.getClass();
                e6x e6xVar6 = b6xVar.c;
                do {
                    value2 = e6xVar6.getValue();
                } while (!e6xVar6.k(value2, g4kVar.e.c(g4kVar.U4())));
                return Unit.a;
            case 20:
                vo6 vo6Var21 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((AuthBottomSheetFragment) ((ry7) obj2).f).T().F6(true);
                return Unit.a;
            case 21:
                vo6 vo6Var22 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                return Unit.a;
            case 22:
                vo6 vo6Var23 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar7 = ((uql) obj2).t;
                Boolean bool = Boolean.FALSE;
                e6xVar7.getClass();
                e6xVar7.m(null, bool);
                return Unit.a;
            case 23:
                vo6 vo6Var24 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((s6m) obj2).e.B6(lzl.b);
                return Unit.a;
            case 24:
                vo6 vo6Var25 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) obj2;
                s6m s6mVarL0 = navigatorComposeFragment.l0();
                t60 t60Var = (t60) navigatorComposeFragment.r0().Q1.b.getValue();
                long j2 = t60Var != null ? t60Var.f.b : 0L;
                bf20 bf20Var = navigatorComposeFragment.r0().U1;
                if (bf20Var != null && (map = bf20Var.getMap()) != null) {
                    remoteId = map.getRemoteId();
                }
                s6mVarL0.e.B6(exl.b);
                uq50.O(new ced(j740.v(new mdl(s6mVarL0.p.a(j2, remoteId), (byte) 1)), new wdj(s6mVarL0, continuation, b2), b4), s6mVarL0.t);
                return Unit.a;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vo6 vo6Var26 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                hpl hplVar = ((aum) obj2).C;
                hplVar.i = true;
                hplVar.e.m(null, epl.a);
                return Unit.a;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                vo6 vo6Var27 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((dfq) ((kif) obj2)).a(0);
                return Unit.a;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vo6 vo6Var28 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                emn emnVar = (emn) obj2;
                emnVar.getClass();
                ln1.f0(a930.G(emnVar), null, null, new ibd(emnVar, continuation, b2), 3);
                return Unit.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                vo6 vo6Var29 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                ((m1i) obj2).c.e();
                return Unit.a;
            default:
                vo6 vo6Var30 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                e6x e6xVar8 = ((geo) obj2).d;
                do {
                    value3 = e6xVar8.getValue();
                } while (!e6xVar8.k(value3, heo.a((heo) value3, null, null, false, false, false, 29)));
                return Unit.a;
        }
    }
}
