package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.hardware.SensorManager;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.apiclient.NetworkLoggingInterceptor;
import com.alltrails.invalid.localmunity.notifications.NotificationsInboxFragment;
import com.alltrails.alltrails.ui.BaseFragment;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.j;
import com.alltrails.alltrails.ui.map.mapviewcontrols.bottomsheet.mapoptions.n;
import com.alltrails.alltrails.ui.map.util.mapcontrols.MapControlsFragment;
import com.alltrails.alltrails.ui.observations.ObservationsActivity;
import com.alltrails.alltrails.ui.parks.ParkDetailsActivity;
import com.alltrails.alltrails.ui.parks.b;
import com.alltrails.alltrails.ui.recordingdetail.edit.RecordingEditActivity;
import com.alltrails.alltrails.ui.recordingdetail.recordingsaveflow.RecordingSaveFlowFragment;
import com.alltrails.alltrails.ui.saved.SavedActivity;
import com.alltrails.alltrails.ui.trail.recordings.RecordingExtendedListActivity;
import com.alltrails.alltrails.ui.user.profile.ProfileActivity;
import com.alltrails.alltrails.ui.user.reviews.otheruserreviews.OtherUserReviewsFragment;
import com.alltrails.alltrails.ui.user.reviews.selfreviews.SelfReviewsFragment;
import com.alltrails.infra.db.database.usercontent.DatabaseUserContent;
import com.alltrails.onboarding.ui.welcome.PlusWelcomeFragment;
import com.alltrails.outdoor.lens.ui.OutdoorLensActivity;
import com.google.gson.Gson;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class e08 implements dor {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final byte c;
    public final p61 d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ e08(p28 p28Var, p61 p61Var, int i, byte b) {
        this.a = b;
        this.b = p28Var;
        this.d = p61Var;
        this.c = i;
    }

    private final Object a() {
        p08 p08Var = (p08) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = p08Var.b;
                p28 p28Var3 = p08Var.b;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) p08Var.c.get(), (tfa) p08Var.d.get(), (lna) p08Var.e.get(), (wca) p08Var.f.get(), (nga) p08Var.g.get()), new zdk((yza) p28Var3.y4.get(), (sda) p08Var.h.get(), (uma) p08Var.i.get(), (cna) p08Var.j.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) p08Var.l.get(), (shs) p08Var.m.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) p08Var.r.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = p08Var.u;
                p28 p28Var4 = p08Var.b;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) p08Var.v.get(), (u8y) p08Var.w.get(), (r6y) p08Var.x.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) p08Var.y.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                return new h08(this);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new i08(this);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new dte(p28Var.h0(), (s9) p28Var.V2.get(), (gjr) p28Var.P8.get(), (vwe) p08Var.A.get(), (uye) p08Var.B.get(), (ioe) p28Var.L8.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return vwe.a;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new uye(p28Var.T0());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new qie((bte) p28Var.v7.get(), (c1e) p08Var.F.get());
            case 30:
                return new c1e((tfj) p28Var.D2.get(), (k1e) p08Var.D.get(), (j1e) p08Var.E.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new k1e((tfj) p28Var.D2.get());
            case 32:
                return new j1e((tfj) p28Var.D2.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new tjq((bte) p28Var.v7.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new j08(this);
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new k08(this);
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new h1e((tfj) p28Var.D2.get(), (k1e) p08Var.D.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new l08(this);
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new m08(this);
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new d1e((tfj) p28Var.D2.get());
            case 40:
                xmx xmxVar = (xmx) p28Var.J8.get();
                dor dorVar2 = p08Var.C;
                p28 p28Var5 = p08Var.b;
                return new hnx(xmxVar, (dte) dorVar2.get(), (bte) p28Var.v7.get(), (tfj) p28Var.D2.get(), new j9t((ote) p28Var5.N8.get()), new hys((dte) p08Var.C.get(), (ote) p28Var5.N8.get(), (s9) p28Var5.V2.get()));
            case 41:
                return new ssr((jeu) p28Var.A9.get(), (z8t) p08Var.R.get(), (zrr) p28Var.E9.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) p08Var.Q.get(), (yza) p08Var.b.y4.get()));
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return t58.s((yct) p28Var.R4.get());
            case 44:
                return new v030((kfa) p28Var.y9.get(), (yza) p28Var.y4.get(), (s0o) p28Var.N3.get(), (ene) p28Var.u4.get(), p28Var.E2(), (s9) p28Var.V2.get(), p28Var.f(), (io6) p28Var.M2.get(), (tfj) p28Var.D2.get());
            case 45:
                return new n08(this);
            case 46:
                return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
            case 47:
                return new y8l((ofy) p28Var.c3.get());
            case 48:
                return new o08(this);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object b() {
        e18 e18Var = (e18) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new hdn((hm2) p28Var.k3.get(), (rcn) ((dor) e18Var.d).get(), (aen) p28Var.Ra.get(), (jkk) p28Var.fb.get(), (uhg) p28Var.Pa.get(), (cdo) p28Var.j6.get(), new ykg((e08) e18Var.p), (i710) p28Var.k6.get());
            case 1:
                return new rcn((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 2:
                s0o s0oVar = (s0o) p28Var.N3.get();
                p28 p28Var2 = (p28) e18Var.c;
                return new rdn(s0oVar, new vge((ydn) p28Var2.Qa.get(), (hm2) p28Var2.k3.get(), (yza) p28Var2.y4.get()), (rcn) ((dor) e18Var.d).get());
            case 3:
                Object obj = e18Var.l;
                BaseFragment baseFragment = (BaseFragment) ((dor) e18Var.e).get();
                k3l k3lVar = new k3l((lnc) ((qy7) e18Var.n).H1.get(), (NotificationsInboxFragment) ((dor) e18Var.f).get(), (NotificationsInboxFragment) ((dor) e18Var.g).get(), (nu5) ((dor) e18Var.h).get(), (NotificationsInboxFragment) ((dor) e18Var.i).get(), (mu5) ((dor) e18Var.j).get());
                rcn rcnVar = (rcn) ((dor) e18Var.d).get();
                baseFragment.getClass();
                rcnVar.getClass();
                return new tcn(baseFragment, k3lVar, rcnVar);
            case 4:
                Object obj2 = e18Var.l;
                return (NotificationsInboxFragment) e18Var.m;
            case 5:
                Object obj3 = e18Var.l;
                return (NotificationsInboxFragment) e18Var.m;
            case 6:
                Object obj4 = e18Var.l;
                return (NotificationsInboxFragment) e18Var.m;
            case 7:
                Object obj5 = e18Var.l;
                return (NotificationsInboxFragment) e18Var.m;
            case 8:
                Object obj6 = e18Var.l;
                return (NotificationsInboxFragment) e18Var.m;
            case 9:
                Object obj7 = e18Var.l;
                return (NotificationsInboxFragment) e18Var.m;
            case 10:
                Object obj8 = e18Var.l;
                tcn tcnVar = (tcn) ((dor) e18Var.k).get();
                tcnVar.getClass();
                return new y7n(tcnVar);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object c() {
        sx7 sx7Var = (sx7) this.d;
        byte b = 0;
        byte b2 = 26;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                return new wy7(p28Var, sx7Var, (byte) 11);
            case 1:
                return new g5q(new sb60((yza) sx7Var.d.y4.get(), (sca) sx7Var.e.get(), (tfa) sx7Var.f.get(), (lna) sx7Var.g.get(), (wca) sx7Var.h.get(), (nga) sx7Var.i.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) sx7Var.d.r3.get(), (byte) 2));
            case 2:
                return hki.c((yct) p28Var.R4.get());
            case 3:
                return hki.f((yct) p28Var.R4.get());
            case 4:
                return hki.j((yct) p28Var.R4.get());
            case 5:
                return hki.d((yct) p28Var.R4.get());
            case 6:
                return hki.g((yct) p28Var.R4.get());
            case 7:
                return new ihs((eit) sx7Var.j.get(), (shs) sx7Var.k.get());
            case 8:
                return new eit((hz0) p28Var.T2.get());
            case 9:
                return new shs((hz0) p28Var.T2.get());
            case 10:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 11:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 12:
                return new art((hz0) p28Var.T2.get());
            case 13:
                return new net((ucs) sx7Var.l.get(), (hz0) p28Var.T2.get());
            case 14:
                return new ucs();
            case 15:
                return new xcp((ybp) p28Var.E7.get());
            case 16:
                dor dorVar = sx7Var.m;
                p28 p28Var2 = sx7Var.d;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) sx7Var.n.get(), (u8y) sx7Var.o.get(), (r6y) sx7Var.p.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) sx7Var.q.get(), new kx50(p28Var2.h0(), b2));
            case 17:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 18:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 19:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 22:
                jiu jiuVar = (jiu) ((e08) sx7Var.M).get();
                mq50 mq50VarS = p28Var.s();
                om9 om9VarF = sx7Var.f();
                p28 p28Var3 = sx7Var.d;
                vo5 vo5Var2 = p28Var3.k0;
                xyb xybVar = (xyb) p28Var3.ea.get();
                xybVar.getClass();
                return hki.q(jiuVar, mq50VarS, om9VarF, xybVar, (ofy) p28Var.c3.get(), p28Var.L(), p28Var.A1(), (dsn) p28Var.q7.get(), (ti00) p28Var.r5.get(), p28Var.W0(), (o220) p28Var.da.get(), (s9) p28Var.V2.get(), p28Var.z1(), (arn) sx7Var.r.get(), (dvn) sx7Var.s.get(), (oon) sx7Var.u.get(), (bpe) sx7Var.t.get(), (x7s) p28Var.hc.get(), (ene) p28Var.u4.get(), sx7Var.l());
            case 23:
                pk5 pk5Var = (pk5) sx7Var.c;
                p28 p28Var4 = sx7Var.d;
                return gzs.f(pk5Var, gzs.a(pk5Var, (hm2) p28Var4.k3.get(), (ObservationsActivity) sx7Var.C, (u8h) p28Var4.p4.get()), sx7Var.o(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var4.c3.get(), sx7Var.o(), (o220) p28Var4.da.get(), (ky10) p28Var4.ka.get(), sx7Var.b(), (hz0) p28Var4.T2.get()), new g1t((ofy) p28Var4.c3.get(), sx7Var.o(), (ky10) p28Var4.ka.get(), sx7Var.b(), (hz0) p28Var4.T2.get()));
            case 24:
                return new arn((ofy) p28Var.c3.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                p28 p28Var5 = sx7Var.d;
                return new dvn(new mxt((nq00) p28Var5.Oa.get(), (s0o) p28Var5.N3.get(), (io6) p28Var5.M2.get()));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                byte b4 = 28;
                return new oon(p28Var.s(), new zz2((ofy) sx7Var.d.c3.get(), new gjk(b4)), new vo5(new gjk(b4)), (bpe) sx7Var.t.get(), (io6) p28Var.M2.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new bpe((ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                mq50 mq50VarS2 = p28Var.s();
                dor dorVar2 = sx7Var.t;
                p28 p28Var6 = sx7Var.d;
                return new emn(mq50VarS2, (bpe) dorVar2.get(), p28Var.m0(), new ynn((ozq) p28Var6.u3.get()), (dsn) p28Var.q7.get(), new qxn((f18) sx7Var.w.get()), p28Var.z1(), (kpe) p28Var.kc.get(), (g830) sx7Var.z.get(), sx7Var.l(), (x7s) p28Var.hc.get(), new unm((g830) sx7Var.z.get(), new ynn((ozq) p28Var6.u3.get())), new yuf(new pqn((ozq) p28Var6.u3.get()), (byte) 19), new v9w(), new tnt((g830) sx7Var.z.get(), p28Var6.z1(), new ynn((ozq) p28Var6.u3.get())), p28Var.A1(), sx7Var.n(), (arn) sx7Var.r.get(), (t5z) p28Var.Ta.get(), (io6) p28Var.M2.get(), (oon) sx7Var.u.get(), (ofy) p28Var.c3.get(), (ene) p28Var.u4.get(), new zxm(il9.a(p28Var6.h7), p28Var6.y1()));
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new f18(this, b);
            case 30:
                return new g18(this, (byte) 0);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new g830((yif) p28Var.y7.get(), (d2h) sx7Var.x.get(), p28Var.W0(), (h2r) p28Var.s4.get(), sx7Var.k(), p28Var.h0(), (tf10) sx7Var.y.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 32:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), sx7Var.k());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                kpe kpeVar = (kpe) p28Var.kc.get();
                dor dorVar3 = sx7Var.z;
                p28 p28Var7 = sx7Var.d;
                return new wpn(kpeVar, (g830) dorVar3.get(), (dsn) p28Var.q7.get(), p28Var.z1(), (ene) p28Var.u4.get(), new tuc((dsn) p28Var7.q7.get(), (kpe) p28Var7.kc.get(), (g830) sx7Var.z.get()), new kx50(p28Var7.h0(), b2), p28Var.A1(), (zct) p28Var.Sa.get(), new aa9((hz0) p28Var7.T2.get(), (byte) 1));
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new jrn((dsn) p28Var.q7.get(), p28Var.A1());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                sx7Var.getClass();
                p28 p28Var8 = sx7Var.d;
                return new da2(new ige(new czj((ozq) p28Var8.u3.get()), (g830) sx7Var.z.get(), (baw) p28Var8.S8.get(), (s0o) p28Var8.N3.get()), sh5.o(p28Var), sx7Var.e(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var8.H5.get(), sx7Var.c(), (tfj) p28Var8.D2.get()));
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new har(p28Var.e2(), new swf((ti00) sx7Var.d.r5.get()), (baw) p28Var.S8.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                Object obj = sx7Var.B;
                ObservationsActivity observationsActivity = (ObservationsActivity) sx7Var.C;
                yvp yvpVarA = p28Var.a();
                wvp wvpVarN = sx7Var.n();
                io6 io6Var = (io6) sx7Var.d.M2.get();
                io6Var.getClass();
                return new fhf(new swp(new owp(observationsActivity), yvpVarA, wvpVarN, io6Var), new vo5());
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object d() {
        ty7 ty7Var = (ty7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = ty7Var.c;
                p28 p28Var3 = ty7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) ty7Var.d.get(), (tfa) ty7Var.e.get(), (lna) ty7Var.f.get(), (wca) ty7Var.g.get(), (nga) ty7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) ty7Var.i.get(), (uma) ty7Var.j.get(), (cna) ty7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) ty7Var.l.get(), (shs) ty7Var.m.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) ty7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = ty7Var.o;
                p28 p28Var4 = ty7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) ty7Var.p.get(), (u8y) ty7Var.q.get(), (r6y) ty7Var.y.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) ty7Var.z.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object e() {
        xe7 xe7Var = (xe7) this.d;
        p28 p28Var = (p28) xe7Var.e;
        p28 p28Var2 = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new fgt(((Long) ((dor) xe7Var.g).get()).longValue(), (s0o) p28Var2.N3.get(), (ast) p28Var2.n6.get(), (hgt) ((dor) xe7Var.h).get());
            case 1:
                return Long.valueOf(((OtherUserReviewsFragment) xe7Var.c).requireArguments().getLong("user remote id key"));
            case 2:
                return new hgt();
            case 3:
                return new tmt((tco) ((dor) xe7Var.j).get(), new uqt(), new vs5(), (tr10) p28Var2.Fa.get(), new hys((nq00) p28Var.Oa.get(), (s0o) p28Var.N3.get(), (io6) p28Var.M2.get()), (s0o) p28Var2.N3.get(), (hm2) p28Var2.k3.get(), (ast) p28Var2.n6.get(), (tgt) p28Var2.qb.get(), (vyx) p28Var2.W3.get(), (hz0) p28Var2.T2.get(), e00.g((vo5) xe7Var.d, il9.a((e08) xe7Var.k), (i710) p28Var.k6.get(), (zz5) ((dor) xe7Var.l).get()), (ta2) p28Var2.w9.get(), (io6) p28Var2.M2.get());
            case 4:
                long jLongValue = ((Long) ((dor) xe7Var.g).get()).longValue();
                ast astVar = (ast) p28Var2.n6.get();
                astVar.getClass();
                return new tco(jLongValue, astVar, (byte) 0);
            case 5:
                oe0 oe0Var = oe0.ThirdPartyProfile;
                cn3.D(oe0Var);
                return oe0Var;
            case 6:
                return new zz5((hz0) p28Var2.T2.get(), (b01) p28Var2.Ea.get(), p28Var2.k(), (Gson) p28Var2.M0.get());
            case 7:
                hz0 hz0Var = (hz0) p28Var2.T2.get();
                yle yleVar = (yle) ((e08) xe7Var.n).get();
                hz0Var.getClass();
                return new gv10(hz0Var, yleVar);
            case 8:
                return new yle((ki) p28Var2.P2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object f() {
        j18 j18Var = (j18) this.d;
        byte b = 26;
        byte b2 = 0;
        byte b3 = 1;
        p28 p28Var = this.b;
        byte b4 = this.c;
        switch (b4) {
            case 0:
                return new g5q(new sb60((yza) j18Var.e.y4.get(), (sca) j18Var.f.get(), (tfa) j18Var.g.get(), (lna) j18Var.h.get(), (wca) j18Var.i.get(), (nga) j18Var.j.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) j18Var.e.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return new ihs((eit) j18Var.l.get(), (shs) j18Var.m.get());
            case 7:
                return new eit((hz0) p28Var.T2.get());
            case 8:
                return new shs((hz0) p28Var.T2.get());
            case 9:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 10:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 11:
                return new art((hz0) p28Var.T2.get());
            case 12:
                return new net((ucs) j18Var.r.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = j18Var.u;
                p28 p28Var2 = j18Var.e;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) j18Var.v.get(), (u8y) j18Var.w.get(), (r6y) j18Var.x.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) j18Var.y.get(), new kx50(p28Var2.h0(), b));
            case 16:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 17:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 18:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 19:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 21:
                return hki.q((jiu) j18Var.B.get(), p28Var.s(), j18Var.f(), p28Var.u0(), (ofy) p28Var.c3.get(), p28Var.L(), p28Var.A1(), (dsn) p28Var.q7.get(), (ti00) p28Var.r5.get(), p28Var.W0(), (o220) p28Var.da.get(), (s9) p28Var.V2.get(), p28Var.z1(), (arn) j18Var.D.get(), (dvn) j18Var.E.get(), (oon) j18Var.G.get(), (bpe) j18Var.F.get(), (x7s) p28Var.hc.get(), (ene) p28Var.u4.get(), j18Var.h());
            case 22:
                pk5 pk5Var = j18Var.b;
                p28 p28Var3 = j18Var.e;
                return gzs.f(pk5Var, j18Var.a(), j18Var.i(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var3.c3.get(), j18Var.i(), (o220) p28Var3.da.get(), (ky10) p28Var3.ka.get(), j18Var.b(), (hz0) p28Var3.T2.get()), new g1t((ofy) p28Var3.c3.get(), j18Var.i(), (ky10) p28Var3.ka.get(), j18Var.b(), (hz0) p28Var3.T2.get()));
            case 23:
                pw5 pw5Var = j18Var.c;
                return j18Var.d;
            case 24:
                pw5 pw5Var2 = j18Var.c;
                OutdoorLensActivity outdoorLensActivity = j18Var.d;
                hm2 hm2Var = (hm2) p28Var.U2.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                cgn cgnVar = (cgn) p28Var.Y4.get();
                v1k v1kVar = (v1k) p28Var.s5.get();
                j1k j1kVar = (j1k) p28Var.f5.get();
                xi50 xi50VarF0 = p28Var.f0();
                hm2Var.getClass();
                sfkVar.getClass();
                cgnVar.getClass();
                v1kVar.getClass();
                j1kVar.getClass();
                al5 al5Var = new al5();
                zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50VarF0);
                outdoorLensActivity.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 7));
                return zyjVar;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new arn((ofy) p28Var.c3.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                p28 p28Var4 = j18Var.e;
                return new dvn(new mxt((nq00) p28Var4.Oa.get(), (s0o) p28Var4.N3.get(), (io6) p28Var4.M2.get()));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                byte b5 = 28;
                return new oon(p28Var.s(), new zz2((ofy) j18Var.e.c3.get(), new gjk(b5)), new vo5(new gjk(b5)), (bpe) j18Var.F.get(), (io6) p28Var.M2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new bpe((ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                ofy ofyVar = (ofy) p28Var.c3.get();
                dor dorVar2 = j18Var.I;
                p28 p28Var5 = j18Var.e;
                cz1 cz1Var = (cz1) dorVar2.get();
                bs1 bs1Var = (bs1) j18Var.M.get();
                ly1 ly1Var = (ly1) j18Var.N.get();
                SensorManager sensorManager = (SensorManager) p28Var5.ma.get();
                ofy ofyVar2 = (ofy) p28Var5.c3.get();
                sensorManager.getClass();
                ofyVar2.getClass();
                xme xmeVar = new xme();
                xmeVar.b = sensorManager;
                xmeVar.c = ofyVar2;
                xmeVar.d = myh.b(new qyn(xmeVar, b3));
                m930 m930VarB1 = p28Var.B1();
                soh sohVar = (soh) j18Var.O.get();
                gs1 gs1Var = (gs1) j18Var.P.get();
                i27 i27Var = (i27) p28Var.t8.get();
                f2w f2wVar = new f2w((iw8) j18Var.S.get(), new loe((ofy) p28Var5.c3.get(), (byte) 0), (io6) p28Var5.l3.get(), (ofy) p28Var5.c3.get());
                wph wphVar = (wph) j18Var.T.get();
                kpe kpeVar = (kpe) p28Var.kc.get();
                g830 g830Var = (g830) j18Var.L.get();
                dph dphVar = new dph((ozq) p28Var5.u3.get());
                kph kphVar = new kph();
                zxm zxmVar = new zxm(kf60.B(p28Var5.c.b), (io6) p28Var5.M2.get());
                io6 io6Var = (io6) p28Var5.M2.get();
                io6Var.getClass();
                ijc ijcVar = new ijc();
                ijcVar.b = zxmVar;
                ijcVar.c = io6Var;
                return new ky1(ofyVar, cz1Var, bs1Var, ly1Var, xmeVar, m930VarB1, sohVar, gs1Var, i27Var, f2wVar, wphVar, kpeVar, g830Var, dphVar, kphVar, ijcVar, (ft3) j18Var.U.get(), (axe) j18Var.V.get());
            case 30:
                return new cz1(new fn3(j18Var.e.c.b), new qv3(), p28Var.L(), p28Var.c.b);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new bs1((g830) j18Var.L.get());
            case 32:
                return new g830((yif) p28Var.y7.get(), (d2h) j18Var.J.get(), p28Var.W0(), (h2r) p28Var.s4.get(), j18Var.g(), p28Var.h0(), (tf10) j18Var.K.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), j18Var.g());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                lda ldaVar = (lda) p28Var.Z9.get();
                yza yzaVar = (yza) p28Var.y4.get();
                ofy ofyVar3 = (ofy) p28Var.c3.get();
                hz1 hz1Var = new hz1();
                ldaVar.getClass();
                yzaVar.getClass();
                ofyVar3.getClass();
                return new ny1(ldaVar, yzaVar, ofyVar3, hz1Var);
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                nf8 nf8Var = new nf8();
                i27 i27Var2 = (i27) p28Var.t8.get();
                j18Var.getClass();
                return new soh(nf8Var, i27Var2, new dph((ozq) j18Var.e.u3.get()));
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                hz0 hz0Var = (hz0) p28Var.T2.get();
                to6 to6Var = (to6) p28Var.L2.get();
                p28 p28Var6 = j18Var.e;
                return new gs1(hz0Var, to6Var, new tb60((ofy) p28Var6.c3.get(), p28Var6.c.b), (i27) p28Var.t8.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                rpv rpvVar = (rpv) p28Var.ad.get();
                yza yzaVar2 = (yza) p28Var.y4.get();
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                io6 io6Var2 = (io6) p28Var.M2.get();
                koe koeVar = (koe) j18Var.Q.get();
                qr6 qr6Var = (qr6) j18Var.R.get();
                rpvVar.getClass();
                yzaVar2.getClass();
                ofyVar4.getClass();
                io6Var2.getClass();
                koeVar.getClass();
                qr6Var.getClass();
                return new iw8(yzaVar2, rpvVar, ofyVar4, io6Var2, koeVar, qr6Var);
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new koe(p28Var.c.b);
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new sr6((koe) j18Var.Q.get(), (ofy) p28Var.c3.get());
            case 40:
                ofy ofyVar5 = (ofy) p28Var.c3.get();
                yza yzaVar3 = (yza) p28Var.y4.get();
                kda kdaVar = (kda) p28Var.bd.get();
                nv5 nv5Var = new nv5();
                dc8 dc8Var = (dc8) p28Var.cd.get();
                dc8 dc8Var2 = (dc8) p28Var.dd.get();
                vs5 vs5Var = new vs5(new qyx((byte) 2));
                io6 io6Var3 = (io6) p28Var.M2.get();
                ofyVar5.getClass();
                yzaVar3.getClass();
                kdaVar.getClass();
                dc8Var.getClass();
                dc8Var2.getClass();
                io6Var3.getClass();
                return new wph(ofyVar5, yzaVar3, kdaVar, nv5Var, dc8Var, dc8Var2, vs5Var, io6Var3);
            case 41:
                return new ft3(kf60.B(p28Var.c.b));
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                ofy ofyVar6 = (ofy) p28Var.c3.get();
                ofyVar6.getClass();
                return new axe(new ov3(), new k930((byte) 3), ofyVar6);
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                mq50 mq50VarS = p28Var.s();
                dor dorVar3 = j18Var.F;
                p28 p28Var7 = j18Var.e;
                return new emn(mq50VarS, (bpe) dorVar3.get(), p28Var.m0(), new ynn((ozq) p28Var7.u3.get()), (dsn) p28Var.q7.get(), new qxn((f18) j18Var.Y.get()), p28Var.z1(), (kpe) p28Var.kc.get(), (g830) j18Var.L.get(), j18Var.h(), (x7s) p28Var.hc.get(), new unm((g830) j18Var.L.get(), new ynn((ozq) p28Var7.u3.get())), new yuf(new pqn((ozq) p28Var7.u3.get()), (byte) 19), new v9w(), new tnt((g830) j18Var.L.get(), p28Var7.z1(), new ynn((ozq) p28Var7.u3.get())), p28Var.A1(), new wvp((hz0) p28Var7.T2.get(), p28Var7.g1(), new gwp((ozq) p28Var7.u3.get()), new awp((ozq) p28Var7.u3.get()), p28Var7.a()), (arn) j18Var.D.get(), (t5z) p28Var.Ta.get(), (io6) p28Var.M2.get(), (oon) j18Var.G.get(), (ofy) p28Var.c3.get(), (ene) p28Var.u4.get(), new zxm(il9.a(p28Var7.h7), p28Var7.y1()));
            case 44:
                return new f18(this, b3);
            case 45:
                return new g18(this, (byte) 1);
            case 46:
                kpe kpeVar2 = (kpe) p28Var.kc.get();
                dor dorVar4 = j18Var.L;
                p28 p28Var8 = j18Var.e;
                return new wpn(kpeVar2, (g830) dorVar4.get(), (dsn) p28Var.q7.get(), p28Var.z1(), (ene) p28Var.u4.get(), new tuc((dsn) p28Var8.q7.get(), (kpe) p28Var8.kc.get(), (g830) j18Var.L.get()), new kx50(p28Var8.h0(), b), p28Var.A1(), (zct) p28Var.Sa.get(), new aa9((hz0) p28Var8.T2.get(), (byte) 1));
            case 47:
                return new jrn((dsn) p28Var.q7.get(), p28Var.A1());
            case 48:
                return new geo((ofy) p28Var.c3.get());
            case 49:
                return new cph(new rp1(j18Var.e.c.b), (ofy) p28Var.c3.get());
            case 50:
                j18Var.getClass();
                p28 p28Var9 = j18Var.e;
                return new da2(new ige(new czj((ozq) p28Var9.u3.get()), (g830) j18Var.L.get(), (baw) p28Var9.S8.get(), (s0o) p28Var9.N3.get()), sh5.o(p28Var), j18Var.e(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var9.H5.get(), j18Var.c(), (tfj) p28Var9.D2.get()));
            case 51:
                pw5 pw5Var3 = j18Var.c;
                hn hnVar = (hn) p28Var.P6.get();
                OutdoorLensActivity outdoorLensActivity2 = j18Var.d;
                hnVar.getClass();
                return new gph(hnVar, outdoorLensActivity2);
            case 52:
                return new aqu(xfg.g(boq.class, (y62) j18Var.D1.get(), eqh.class, (y62) j18Var.F1.get()));
            case 53:
                return new i18(this, b2);
            case 54:
                return new i18(this, b3);
            case 55:
                return new e89(p28Var.c.b);
            case SyslogConstants.LOG_NEWS /* 56 */:
                return new dy7(p28Var, j18Var, b2);
            case 57:
                return new dy7(p28Var, j18Var, b3);
            default:
                r82.g(b4);
                return null;
        }
    }

    private final Object g() {
        m18 m18Var = (m18) this.d;
        byte b = 0;
        byte b2 = 2;
        byte b3 = 1;
        p28 p28Var = this.b;
        byte b4 = this.c;
        switch (b4) {
            case 0:
                return new u38(p28Var, m18Var, b3);
            case 1:
                return new u38(p28Var, m18Var, b);
            case 2:
                m18Var.getClass();
                pl1 pl1VarA = xfg.a(11);
                i3t i3tVar = (i3t) m18Var.j.get();
                lce lceVar = (lce) m18Var.k.get();
                i3tVar.getClass();
                lceVar.getClass();
                pl1VarA.g(b9e.class, new ds7(i3tVar, lceVar, b3));
                i3t i3tVar2 = (i3t) m18Var.j.get();
                lce lceVar2 = (lce) m18Var.k.get();
                i3tVar2.getClass();
                lceVar2.getClass();
                pl1VarA.g(ixx.class, new ds7(i3tVar2, lceVar2, b2));
                pl1VarA.g(j9z.class, m18Var.i());
                pl1VarA.g(vap.class, m18Var.h());
                pl1VarA.g(b.class, m18Var.y.get());
                pl1VarA.g(n1g.class, m18Var.z.get());
                pl1VarA.g(ty.class, m18Var.A.get());
                pl1VarA.g(b9.class, m18Var.B.get());
                pl1VarA.g(bqp.class, m18Var.C.get());
                pl1VarA.g(zdp.class, m18Var.N.get());
                pl1VarA.g(skp.class, m18Var.O.get());
                return new aqu(pl1VarA.d(true));
            case 3:
                return new i3t((hz0) p28Var.T2.get());
            case 4:
                return new lce();
            case 5:
                return new qbe();
            case 6:
                a8z a8zVar = (a8z) m18Var.p.get();
                to6 to6Var = (to6) p28Var.L2.get();
                a8zVar.getClass();
                to6Var.getClass();
                return new x8z(a8zVar, to6Var);
            case 7:
                Application applicationB = kf60.B(p28Var.c.b);
                dce dceVar = (dce) m18Var.m.get();
                n030 n030VarL = p28Var.L();
                k6q k6qVar = (k6q) m18Var.o.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                to6 to6Var2 = (to6) p28Var.L2.get();
                dceVar.getClass();
                k6qVar.getClass();
                ofyVar.getClass();
                to6Var2.getClass();
                return new a8z(applicationB, dceVar, n030VarL, k6qVar, ofyVar, to6Var2);
            case 8:
                ze00 ze00Var = (ze00) p28Var.f8.get();
                ze00Var.getClass();
                return ze00Var;
            case 9:
                return new k6q((zd8) m18Var.n.get());
            case 10:
                return new zd8();
            case 11:
                qbe qbeVar = (qbe) m18Var.l.get();
                to6 to6Var3 = (to6) p28Var.L2.get();
                qbeVar.getClass();
                to6Var3.getClass();
                return new m8z(qbeVar, to6Var3);
            case 12:
                pw5 pw5Var = m18Var.c;
                return new oap();
            case 13:
                return new g830((yif) p28Var.y7.get(), (d2h) m18Var.t.get(), p28Var.W0(), (h2r) p28Var.s4.get(), m18Var.g(), p28Var.h0(), (tf10) m18Var.u.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 14:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), m18Var.g());
            case 15:
                return new k18(this, b);
            case 16:
                p28 p28Var2 = m18Var.g;
                p28 p28Var3 = m18Var.g;
                return new iop(new zdk(p28Var2.Y0(), (kdp) p28Var2.Qb.get(), (ofy) p28Var2.c3.get(), (io6) p28Var2.M2.get()), p28Var.E1(), p28Var.q(), new ko40((yza) p28Var3.y4.get(), (mpv) p28Var3.V7.get(), (ofy) p28Var3.c3.get()), new src((yza) p28Var3.y4.get(), (mpv) p28Var3.V7.get(), (ofy) p28Var3.c3.get(), (byte) 1), new src((yza) p28Var3.y4.get(), (mpv) p28Var3.V7.get(), (ofy) p28Var3.c3.get(), (byte) 0), new tab(m18Var.f(), p28Var3.q()), new p9b(m18Var.f(), p28Var3.q(), b2), m18Var.f(), (ofy) p28Var.c3.get());
            case 17:
                return new lw2();
            case 18:
                return new k18(this, b3);
            case 19:
                return new k18(this, b2);
            case 20:
                return new k18(this, (byte) 3);
            case 21:
                return new k18(this, (byte) 4);
            case 22:
                return new k18(this, (byte) 5);
            case 23:
                dor dorVar = m18Var.E;
                p28 p28Var4 = m18Var.g;
                g8e g8eVar = (g8e) dorVar.get();
                kae kaeVar = (kae) m18Var.F.get();
                l9e l9eVar = (l9e) m18Var.G.get();
                sqf sqfVar = (sqf) m18Var.I.get();
                ofy ofyVar2 = (ofy) p28Var4.c3.get();
                l9eVar.getClass();
                sqfVar.getClass();
                ofyVar2.getClass();
                tuc tucVar = new tuc(l9eVar, sqfVar, ofyVar2);
                l9e l9eVar2 = (l9e) m18Var.G.get();
                z9v z9vVar = (z9v) m18Var.J.get();
                ofy ofyVar3 = (ofy) p28Var4.c3.get();
                l9eVar2.getClass();
                z9vVar.getClass();
                ofyVar3.getClass();
                return new jae(g8eVar, kaeVar, tucVar, new xme(l9eVar2, z9vVar, ofyVar3));
            case 24:
                ajp ajpVar = (ajp) m18Var.D.get();
                ajpVar.getClass();
                return ajpVar;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                g9e g9eVar = (g9e) p28Var.a8.get();
                yza yzaVar = (yza) p28Var.y4.get();
                d9e d9eVar = (d9e) p28Var.d8.get();
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                g9eVar.getClass();
                yzaVar.getClass();
                d9eVar.getClass();
                ofyVar4.getClass();
                return new ajp(g9eVar, yzaVar, d9eVar, ofyVar4);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ajp ajpVar2 = (ajp) m18Var.D.get();
                ajpVar2.getClass();
                return ajpVar2;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new l9e();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new sqf((gbe) m18Var.H.get(), kf60.B(p28Var.c.b));
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new gbe((zd8) m18Var.n.get());
            case 30:
                return new z9v((k6q) m18Var.o.get(), kf60.B(p28Var.c.b));
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                hz0 hz0Var = (hz0) m18Var.g.T2.get();
                hz0Var.getClass();
                return new odp(new lr7(hz0Var, (byte) 1));
            case 32:
                return new l18(this, (byte) 0);
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new k18(this, (byte) 6);
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                p28 p28Var5 = m18Var.g;
                p28 p28Var6 = m18Var.g;
                return new g5q(new sb60((yza) p28Var5.y4.get(), (sca) m18Var.Q.get(), (tfa) m18Var.R.get(), (lna) m18Var.S.get(), (wca) m18Var.T.get(), (nga) m18Var.U.get()), new zdk((yza) p28Var6.y4.get(), (sda) m18Var.V.get(), (uma) m18Var.W.get(), (cna) m18Var.X.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var6.r3.get(), (byte) 2));
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return hki.c((yct) p28Var.R4.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return hki.f((yct) p28Var.R4.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return hki.j((yct) p28Var.R4.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return hki.d((yct) p28Var.R4.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return hki.g((yct) p28Var.R4.get());
            case 40:
                return hki.e((yct) p28Var.R4.get());
            case 41:
                return hki.h((yct) p28Var.R4.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return hki.i((yct) p28Var.R4.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new ihs((eit) m18Var.Z.get(), (shs) m18Var.i1.get());
            case 44:
                return new eit((hz0) p28Var.T2.get());
            case 45:
                return new shs((hz0) p28Var.T2.get());
            case 46:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 47:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 48:
                return new art((hz0) p28Var.T2.get());
            case 49:
                return new net((ucs) m18Var.C1.get(), (hz0) p28Var.T2.get());
            case 50:
                return new ucs();
            case 51:
                return new xcp((ybp) p28Var.E7.get());
            case 52:
                dor dorVar2 = m18Var.F1;
                p28 p28Var7 = m18Var.g;
                return new b9y((ltc) dorVar2.get(), new tnt((s9) p28Var7.V2.get(), (ofy) p28Var7.c3.get(), kf60.B(p28Var7.c.b)), (ofy) p28Var.c3.get(), (htc) m18Var.G1.get(), (u8y) m18Var.H1.get(), (r6y) m18Var.I1.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var7.T2.get(), (s9) p28Var7.V2.get(), (ofy) p28Var7.c3.get()), (m8y) m18Var.J1.get(), new kx50((Object) p28Var7.h0(), (byte) 26));
            case 53:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 54:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 55:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case SyslogConstants.LOG_NEWS /* 56 */:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 57:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 58:
                lce lceVar3 = (lce) m18Var.k.get();
                kpe kpeVar = (kpe) p28Var.kc.get();
                lceVar3.getClass();
                kpeVar.getClass();
                return new z9e(lceVar3, kpeVar);
            case 59:
                return new glp((x8z) m18Var.q.get(), (a8z) m18Var.p.get(), (m8z) m18Var.r.get());
            case MapView.DEFAULT_FPS /* 60 */:
                return new b8z((m8z) m18Var.r.get(), (x8z) m18Var.q.get());
            case 61:
                pk5 pk5Var = m18Var.f;
                p28 p28Var8 = m18Var.g;
                return gzs.f(pk5Var, m18Var.a(), m18Var.k(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var8.c3.get(), m18Var.k(), (o220) p28Var8.da.get(), (ky10) p28Var8.ka.get(), m18Var.b(), (hz0) p28Var8.T2.get()), new g1t((ofy) p28Var8.c3.get(), m18Var.k(), (ky10) p28Var8.ka.get(), m18Var.b(), (hz0) p28Var8.T2.get()));
            case 62:
                return m18Var.e;
            case 63:
                m18Var.getClass();
                p28 p28Var9 = m18Var.g;
                return new da2(new ige(new czj((ozq) p28Var9.u3.get()), (g830) m18Var.v.get(), (baw) p28Var9.S8.get(), (s0o) p28Var9.N3.get()), sh5.o(p28Var), m18Var.e(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var9.H5.get(), m18Var.c(), (tfj) p28Var9.D2.get()));
            case 64:
                return new har(p28Var.e2(), new swf((ti00) m18Var.g.r5.get()), (baw) p28Var.S8.get());
            case 65:
                return new l9p(m18Var.e);
            case 66:
                return new sz1(m18Var.e);
            default:
                r82.g(b4);
                return null;
        }
    }

    private final Object h() {
        xe7 xe7Var = (xe7) this.d;
        p28 p28Var = (p28) xe7Var.e;
        p28 p28Var2 = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new w38(p28Var2, xe7Var, (byte) 1);
            case 1:
                return new w38(p28Var2, xe7Var, (byte) 0);
            case 2:
                return new aqu(xfg.h(x8p.class, (y62) ((dor) xe7Var.h).get()));
            case 3:
                return new vx7(this, (byte) 9);
            case 4:
                return new da2(new ige(new czj((ozq) p28Var.u3.get()), (g830) ((dor) xe7Var.l).get(), (baw) p28Var.S8.get(), (s0o) p28Var.N3.get()), sh5.o(p28Var2), xe7Var.e(), (yif) p28Var2.y7.get(), p28Var2.Y(), new qhf((mlw) p28Var.H5.get(), xe7Var.b(), (tfj) p28Var.D2.get()));
            case 5:
                return new g830((yif) p28Var2.y7.get(), (d2h) ((dor) xe7Var.j).get(), p28Var2.W0(), (h2r) p28Var2.s4.get(), xe7Var.h(), p28Var2.h0(), (tf10) ((dor) xe7Var.k).get(), (hz0) p28Var2.T2.get(), p28Var2.Q(), (yza) p28Var2.y4.get(), (ofy) p28Var2.c3.get(), (g4y) p28Var2.I3.get(), (vk2) p28Var2.t4.get(), (j6b) p28Var2.r3.get(), (io6) p28Var2.M2.get());
            case 6:
                return new d2h((h2r) p28Var2.s4.get(), (s9) p28Var2.V2.get(), (j6b) p28Var2.r3.get(), xe7Var.h());
            case 7:
                return new har(p28Var2.e2(), new swf((ti00) p28Var.r5.get()), (baw) p28Var2.S8.get());
            case 8:
                pk5 pk5Var = (pk5) xe7Var.d;
                return gzs.f(pk5Var, gzs.a(pk5Var, (hm2) p28Var.k3.get(), (ParkDetailsActivity) xe7Var.c, (u8h) p28Var.p4.get()), xe7Var.x(), (o220) p28Var2.da.get(), (hm2) p28Var2.k3.get(), (ky10) p28Var2.ka.get(), (to6) p28Var2.L2.get(), (ofy) p28Var2.c3.get(), new ts((ofy) p28Var.c3.get(), xe7Var.x(), (o220) p28Var.da.get(), (ky10) p28Var.ka.get(), xe7Var.a(), (hz0) p28Var.T2.get()), new g1t((ofy) p28Var.c3.get(), xe7Var.x(), (ky10) p28Var.ka.get(), xe7Var.a(), (hz0) p28Var.T2.get()));
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object i() {
        hy7 hy7Var = (hy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = hy7Var.c;
                p28 p28Var3 = hy7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) hy7Var.d.get(), (tfa) hy7Var.e.get(), (lna) hy7Var.f.get(), (wca) hy7Var.g.get(), (nga) hy7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) hy7Var.i.get(), (uma) hy7Var.j.get(), (cna) hy7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) hy7Var.l.get(), (shs) hy7Var.m.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) hy7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = hy7Var.o;
                p28 p28Var4 = hy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) hy7Var.p.get(), (u8y) hy7Var.q.get(), (r6y) hy7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) hy7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                sx5 sx5Var = (sx5) hy7Var.v;
                p28 p28Var5 = hy7Var.c;
                return new aqu(xfg.h(vap.class, hki.r(sx5Var, (ybp) p28Var5.E7.get(), (oap) ((dor) ((pl40) hy7Var.w).e).get(), (yif) p28Var5.y7.get(), (s0o) p28Var5.N3.get(), (hz0) p28Var5.T2.get(), (tfj) p28Var5.D2.get(), (kpe) p28Var5.kc.get(), new ecf((j6b) p28Var5.r3.get()), (g830) hy7Var.F.get())));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new g830((yif) p28Var.y7.get(), (d2h) hy7Var.t.get(), p28Var.W0(), (h2r) p28Var.s4.get(), hy7Var.b(), p28Var.h0(), (tf10) hy7Var.u.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), hy7Var.b());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object j() {
        n18 n18Var = (n18) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = n18Var.c;
                p28 p28Var3 = n18Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) n18Var.d.get(), (tfa) n18Var.e.get(), (lna) n18Var.f.get(), (wca) n18Var.g.get(), (nga) n18Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) n18Var.i.get(), (uma) n18Var.j.get(), (cna) n18Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) n18Var.l.get(), (shs) n18Var.m.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) n18Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = n18Var.o;
                p28 p28Var4 = n18Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) n18Var.p.get(), (u8y) n18Var.q.get(), (r6y) n18Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) n18Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                return new skq((g8o) p28Var.uc.get(), (ei20) n18Var.t.get(), (j4d) p28Var.N2.get(), (nkq) ((dor) n18Var.v).get(), (hz0) p28Var.T2.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj = n18Var.u;
                return new a5o(p28Var.c.b);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Object obj2 = n18Var.u;
                k98 k98Var = (k98) p28Var.o3.get();
                k98Var.getClass();
                return new nkq(k98Var);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object k() {
        Intent intent;
        String stringExtra;
        n18 n18Var = (n18) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = n18Var.c;
                p28 p28Var3 = n18Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) n18Var.d.get(), (tfa) n18Var.e.get(), (lna) n18Var.f.get(), (wca) n18Var.g.get(), (nga) n18Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) n18Var.i.get(), (uma) n18Var.j.get(), (cna) n18Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) n18Var.l.get(), (shs) n18Var.m.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) n18Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = n18Var.o;
                p28 p28Var4 = n18Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) n18Var.p.get(), (u8y) n18Var.q.get(), (r6y) n18Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) n18Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                return new hlq((dte) p28Var.U9.get(), (nnx) n18Var.t.get(), (hz0) p28Var.T2.get(), new elq((yza) p28Var.y4.get(), (kfa) p28Var.y9.get(), p28Var.E2(), (tf10) p28Var.D9.get(), (tfj) p28Var.D2.get()), (to6) p28Var.L2.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj = n18Var.v;
                q activity = ((PlusWelcomeFragment) n18Var.u).getActivity();
                if (activity != null && (intent = activity.getIntent()) != null && (stringExtra = intent.getStringExtra("extra_tier_for_deferred_sync")) != null) {
                    onx.Companion.getClass();
                    onx onxVarA = inx.a(stringExtra, false);
                    if (onxVarA instanceof nnx) {
                        return (nnx) onxVarA;
                    }
                }
                return null;
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object l() {
        p18 p18Var = (p18) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) ((p28) p18Var.c).y4.get(), (sca) ((dor) p18Var.d).get(), (tfa) ((dor) p18Var.e).get(), (lna) ((dor) p18Var.f).get(), (wca) ((dor) p18Var.g).get(), (nga) ((dor) p18Var.h).get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) ((p28) p18Var.c).r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return new ihs((eit) ((dor) p18Var.i).get(), (shs) ((dor) p18Var.j).get());
            case 7:
                return new eit((hz0) p28Var.T2.get());
            case 8:
                return new shs((hz0) p28Var.T2.get());
            case 9:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 10:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 11:
                return new art((hz0) p28Var.T2.get());
            case 12:
                return new net((ucs) ((dor) p18Var.k).get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = (dor) p18Var.l;
                p28 p28Var2 = (p28) p18Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) ((dor) p18Var.m).get(), (u8y) ((dor) p18Var.n).get(), (r6y) ((dor) p18Var.o).get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) ((dor) p18Var.p).get(), new kx50((Object) p28Var2.h0(), (byte) 26));
            case 16:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 17:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 18:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 19:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 21:
                return new m9r((k8r) p28Var.b6.get(), (z420) p28Var.j4.get(), (o9r) ((dor) p18Var.q).get(), (l9r) ((dor) p18Var.s).get(), (ofy) p28Var.c3.get(), new w17((hgc) ((p28) p18Var.c).r3.get(), (byte) 6));
            case 22:
                return new o9r();
            case 23:
                return new l9r();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object m() {
        q18 q18Var = (q18) this.d;
        byte b = 2;
        byte b2 = 4;
        byte b3 = 1;
        p28 p28Var = this.b;
        byte b4 = this.c;
        switch (b4) {
            case 0:
                return new qz7(p28Var, q18Var, (byte) 6);
            case 1:
                return new qz7(p28Var, q18Var, b2);
            case 2:
                return new qz7(p28Var, q18Var, (byte) 3);
            case 3:
                return new qz7(p28Var, q18Var, b3);
            case 4:
                return new qz7(p28Var, q18Var, (byte) 15);
            case 5:
                return new qz7(p28Var, q18Var, (byte) 16);
            case 6:
                return new mx7(p28Var, q18Var);
            case 7:
                return new qz7(p28Var, q18Var, (byte) 10);
            case 8:
                return new qz7(p28Var, q18Var, (byte) 9);
            case 9:
                return new qz7(p28Var, q18Var, (byte) 11);
            case 10:
                return new qz7(p28Var, q18Var, b);
            case 11:
                return new qz7(p28Var, q18Var, (byte) 12);
            case 12:
                return new qz7(p28Var, q18Var, HttpConstants.CR);
            case 13:
                return new qz7(p28Var, q18Var, (byte) 7);
            case 14:
                return new qz7(p28Var, q18Var, (byte) 14);
            case 15:
                return new qz7(p28Var, q18Var, (byte) 8);
            case 16:
                return new qz7(p28Var, q18Var, (byte) 17);
            case 17:
                return new qz7(p28Var, q18Var, (byte) 5);
            case 18:
                return new qz7(p28Var, q18Var, (byte) 0);
            case 19:
                return new qz7(p28Var, q18Var, (byte) 18);
            case 20:
                return new hbr(p28Var.d2(), (f9w) q18Var.E.get(), (baw) p28Var.S8.get());
            case 21:
                return new j9w((f3h) p28Var.L9.get(), (dte) p28Var.U9.get(), (h64) p28Var.ja.get(), (f2h) q18Var.C.get(), (io6) p28Var.M2.get(), (aaw) q18Var.D.get());
            case 22:
                return new f2h((yn10) p28Var.F7.get());
            case 23:
                return new aaw(p28Var.c.b, (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
            case 24:
                ga6 ga6Var = q18Var.b;
                ProfileActivity profileActivity = q18Var.c;
                s9 s9Var = (s9) p28Var.V2.get();
                u8h u8hVar = (u8h) p28Var.p4.get();
                u8hVar.getClass();
                y supportFragmentManager = profileActivity.getSupportFragmentManager();
                supportFragmentManager.getClass();
                return new ldr(profileActivity, supportFragmentManager, s9Var, u8hVar);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                p28 p28Var2 = q18Var.h;
                p28 p28Var3 = q18Var.h;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) q18Var.H.get(), (tfa) q18Var.I.get(), (lna) q18Var.J.get(), (wca) q18Var.K.get(), (nga) q18Var.L.get()), new zdk((yza) p28Var3.y4.get(), (sda) q18Var.M.get(), (uma) q18Var.N.get(), (cna) q18Var.O.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return hki.c((yct) p28Var.R4.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return hki.f((yct) p28Var.R4.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return hki.j((yct) p28Var.R4.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return hki.d((yct) p28Var.R4.get());
            case 30:
                return hki.g((yct) p28Var.R4.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return hki.e((yct) p28Var.R4.get());
            case 32:
                return hki.h((yct) p28Var.R4.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return hki.i((yct) p28Var.R4.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new ihs((eit) q18Var.Q.get(), (shs) q18Var.R.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new eit((hz0) p28Var.T2.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new shs((hz0) p28Var.T2.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new art((hz0) p28Var.T2.get());
            case 40:
                return new net((ucs) q18Var.W.get(), (hz0) p28Var.T2.get());
            case 41:
                return new ucs();
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                dor dorVar = q18Var.Z;
                p28 p28Var4 = q18Var.h;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) q18Var.i1.get(), (u8y) q18Var.y1.get(), (r6y) q18Var.z1.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) q18Var.A1.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 44:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 45:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 46:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 47:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 48:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 49:
                q18Var.getClass();
                p28 p28Var5 = q18Var.h;
                return new dms(new hjf((ozq) p28Var5.u3.get(), (s9) p28Var5.V2.get()), new jjf((ozq) p28Var5.u3.get(), (s9) p28Var5.V2.get()), (cms) q18Var.C1.get());
            case 50:
                return new cms((hz0) p28Var.T2.get());
            case 51:
                return new mcr();
            case 52:
                vo5 vo5Var2 = p28Var.g0;
                q9w q9wVar = (q9w) p28Var.m4.get();
                aa aaVarW0 = p28Var.W0();
                q9wVar.getClass();
                return new zup(q9wVar, aaVarW0);
            case 53:
                ga6 ga6Var2 = q18Var.b;
                y supportFragmentManager2 = q18Var.c.getSupportFragmentManager();
                supportFragmentManager2.getClass();
                return new azu(supportFragmentManager2);
            case 54:
                ga6 ga6Var3 = q18Var.b;
                return new pxn(q18Var.c);
            case 55:
                ga6 ga6Var4 = q18Var.b;
                return new beo(q18Var.c);
            case SyslogConstants.LOG_NEWS /* 56 */:
                ga6 ga6Var5 = q18Var.b;
                cdo cdoVar = (cdo) p28Var.j6.get();
                cdoVar.getClass();
                return new pil(cdoVar);
            case 57:
                ga6 ga6Var6 = q18Var.b;
                ldr ldrVar = (ldr) q18Var.G.get();
                ldrVar.getClass();
                return ldrVar;
            case 58:
                ga6 ga6Var7 = q18Var.b;
                g0r g0rVar = (g0r) p28Var.A2.get();
                g0rVar.getClass();
                return g0rVar;
            case 59:
                ga6 ga6Var8 = q18Var.b;
                ldr ldrVar2 = (ldr) q18Var.G.get();
                ldrVar2.getClass();
                return ldrVar2;
            case MapView.DEFAULT_FPS /* 60 */:
                iyu iyuVar = q18Var.d;
                g0r g0rVar2 = (g0r) p28Var.A2.get();
                hm2 hm2Var = (hm2) p28Var.U2.get();
                z13 z13Var = (z13) q18Var.N1.get();
                g0rVar2.getClass();
                hm2Var.getClass();
                z13Var.getClass();
                return new b95(g0rVar2, hm2Var, z13Var);
            case 61:
                ga6 ga6Var9 = q18Var.b;
                return q18Var.c;
            case 62:
                ga6 ga6Var10 = q18Var.b;
                b55 b55Var = (b55) q18Var.P1.get();
                b55Var.getClass();
                return b55Var;
            case 63:
                ga6 ga6Var11 = q18Var.b;
                z13 z13Var2 = (z13) q18Var.N1.get();
                hm2 hm2Var2 = (hm2) p28Var.k3.get();
                a8e a8eVar = (a8e) p28Var.va.get();
                u8h u8hVar2 = (u8h) p28Var.p4.get();
                sl slVar = new sl((z13) q18Var.N1.get(), new w17((hgc) q18Var.h.r3.get(), (byte) 4));
                z13Var2.getClass();
                a8eVar.getClass();
                u8hVar2.getClass();
                return new b55(z13Var2, hm2Var2, a8eVar, u8hVar2, slVar);
            case 64:
                ga6 ga6Var12 = q18Var.b;
                return q18Var.c;
            case 65:
                ga6 ga6Var13 = q18Var.b;
                return new z45(q18Var.c, b3);
            case 66:
                return e00.B(q18Var.f, (z13) q18Var.N1.get());
            case 67:
                return e00.r(q18Var.f, (b0h) p28Var.ib.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 68:
                return e00.d(q18Var.f, (uu4) q18Var.V1.get(), (o220) p28Var.da.get(), (qx4) q18Var.W1.get(), (ofy) p28Var.c3.get());
            case 69:
                ss4 ss4Var = q18Var.f;
                pyx pyxVarO2 = p28Var.o2();
                z13 z13Var3 = (z13) q18Var.N1.get();
                z13Var3.getClass();
                return new uu4(pyxVarO2, z13Var3);
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                ss4 ss4Var2 = q18Var.f;
                return new qx4(q18Var.a());
            case 71:
                return e00.A(q18Var.f, (to6) p28Var.L2.get(), (qt4) q18Var.Y1.get(), (qhx) q18Var.Z1.get(), (wcj) q18Var.a2.get());
            case SyslogConstants.LOG_CRON /* 72 */:
                return e00.c(q18Var.f, (ow4) p28Var.jb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 73:
                ss4 ss4Var3 = q18Var.f;
                Context context = p28Var.c.b;
                q810 q810Var = (q810) p28Var.M7.get();
                q810Var.getClass();
                return new qhx(context, q810Var);
            case 74:
                ss4 ss4Var4 = q18Var.f;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                return new wcj(hz0Var);
            case 75:
                ss4 ss4Var5 = q18Var.f;
                Context context2 = p28Var.c.b;
                q810 q810Var2 = (q810) p28Var.M7.get();
                q810Var2.getClass();
                return new us00(context2, q810Var2);
            case 76:
                ss4 ss4Var6 = q18Var.f;
                Context context3 = p28Var.c.b;
                q810 q810Var3 = (q810) p28Var.M7.get();
                q810Var3.getClass();
                return new v2i(context3, q810Var3);
            default:
                r82.g(b4);
                return null;
        }
    }

    private final Object n() {
        s18 s18Var = (s18) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = (p28) s18Var.c;
                p28 p28Var3 = (p28) s18Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) ((dor) s18Var.d).get(), (tfa) ((dor) s18Var.e).get(), (lna) ((dor) s18Var.f).get(), (wca) ((dor) s18Var.g).get(), (nga) ((dor) s18Var.h).get()), new zdk((yza) p28Var3.y4.get(), (sda) ((dor) s18Var.i).get(), (uma) ((dor) s18Var.j).get(), (cna) ((dor) s18Var.k).get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) ((dor) s18Var.l).get(), (shs) ((dor) s18Var.m).get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) ((dor) s18Var.n).get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = (dor) s18Var.o;
                p28 p28Var4 = (p28) s18Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) ((dor) s18Var.p).get(), (u8y) ((dor) s18Var.q).get(), (r6y) ((dor) s18Var.r).get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) ((dor) s18Var.s).get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                return new r18(this, (byte) 0);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new i3t((hz0) p28Var.T2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object o() {
        w18 w18Var = (w18) this.d;
        byte b = 1;
        byte b2 = 3;
        byte b3 = 2;
        byte b4 = 0;
        p28 p28Var = this.b;
        byte b5 = this.c;
        switch (b5) {
            case 0:
                return new x18(p28Var, w18Var, (byte) 0);
            case 1:
                return new x18(p28Var, w18Var, b);
            case 2:
                return new x18(p28Var, w18Var, b3);
            case 3:
                return new x18(p28Var, w18Var, b2);
            case 4:
                p28 p28Var2 = w18Var.f;
                p28 p28Var3 = w18Var.f;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) w18Var.k.get(), (tfa) w18Var.l.get(), (lna) w18Var.m.get(), (wca) w18Var.n.get(), (nga) w18Var.o.get()), new zdk((yza) p28Var3.y4.get(), (sda) w18Var.p.get(), (uma) w18Var.q.get(), (cna) w18Var.r.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 5:
                return hki.c((yct) p28Var.R4.get());
            case 6:
                return hki.f((yct) p28Var.R4.get());
            case 7:
                return hki.j((yct) p28Var.R4.get());
            case 8:
                return hki.d((yct) p28Var.R4.get());
            case 9:
                return hki.g((yct) p28Var.R4.get());
            case 10:
                return hki.e((yct) p28Var.R4.get());
            case 11:
                return hki.h((yct) p28Var.R4.get());
            case 12:
                return hki.i((yct) p28Var.R4.get());
            case 13:
                return new ihs((eit) w18Var.t.get(), (shs) w18Var.u.get());
            case 14:
                return new eit((hz0) p28Var.T2.get());
            case 15:
                return new shs((hz0) p28Var.T2.get());
            case 16:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 17:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 18:
                return new art((hz0) p28Var.T2.get());
            case 19:
                return new net((ucs) w18Var.z.get(), (hz0) p28Var.T2.get());
            case 20:
                return new ucs();
            case 21:
                return new xcp((ybp) p28Var.E7.get());
            case 22:
                dor dorVar = w18Var.C;
                p28 p28Var4 = w18Var.f;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) w18Var.D.get(), (u8y) w18Var.E.get(), (r6y) w18Var.F.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) w18Var.G.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 23:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 24:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                nv5 nv5Var = new nv5();
                ti00 ti00Var = (ti00) p28Var.r5.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                io6 io6Var = (io6) p28Var.M2.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                dor dorVar2 = w18Var.I;
                p28 p28Var5 = w18Var.f;
                return new dfs(nv5Var, ti00Var, g0rVar, io6Var, hz0Var, (i3t) dorVar2.get(), e00.g(w18Var.b, il9.a(w18Var.J), (i710) p28Var5.k6.get(), (zz5) w18Var.K.get()), (nxe) p28Var.w9.get(), (sfk) p28Var.E5.get(), (k8r) p28Var.b6.get(), (ofy) p28Var.c3.get(), new e0t(), new a64((s9) p28Var5.V2.get()), (vyx) p28Var.W3.get(), (ete) w18Var.L.get(), (s0o) p28Var.N3.get(), (xte) w18Var.M.get(), new p9b((s9) p28Var5.V2.get(), p28Var5.c.b), w18Var.c(), new zt9(p28Var5.u(), new qd4((hz0) p28Var5.T2.get(), (byte) 0)), p28Var.z2(), new hys((yif) p28Var5.y7.get(), p28Var5.z2(), (s0o) p28Var5.N3.get()));
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new i3t((hz0) p28Var.T2.get());
            case 30:
                vs5 vs5Var = w18Var.c;
                oe0 oe0Var = oe0.ThirdPartyProfile;
                cn3.D(oe0Var);
                return oe0Var;
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 32:
                return new ete(p28Var.c.b);
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new zte((nxe) p28Var.w9.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new hze(p28Var.c.b, p28Var.x(), (io6) p28Var.M2.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new m3r((hze) w18Var.N.get(), new k3h(), (vm6) p28Var.z8.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new qoa(il9.a(p28Var.h7), (ofy) p28Var.c3.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new zqe((tpv) p28Var.u8.get(), (yza) p28Var.y4.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new u64(il9.a(p28Var.h7), (xil) p28Var.y8.get(), (vm6) p28Var.z8.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new i89((g89) p28Var.B8.get());
            case 40:
                return new mn();
            case 41:
                return new ids((hz0) p28Var.T2.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new t18(this, b4);
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new u18(this);
            case 44:
                pk5 pk5Var = w18Var.e;
                p28 p28Var6 = w18Var.f;
                return gzs.f(pk5Var, gzs.a(pk5Var, (hm2) p28Var6.k3.get(), w18Var.d, (u8h) p28Var6.p4.get()), w18Var.d(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var6.c3.get(), w18Var.d(), (o220) p28Var6.da.get(), (ky10) p28Var6.ka.get(), w18Var.a(), (hz0) p28Var6.T2.get()), new g1t((ofy) p28Var6.c3.get(), w18Var.d(), (ky10) p28Var6.ka.get(), w18Var.a(), (hz0) p28Var6.T2.get()));
            case 45:
                y62 y62Var = (y62) w18Var.i1.get();
                y62 y62Var2 = (y62) w18Var.z1.get();
                y62 y62Var3 = (y62) w18Var.A1.get();
                y62 y62Var4 = (y62) w18Var.B1.get();
                y62 y62Var5 = (y62) w18Var.C1.get();
                szr.l(nrt.class, y62Var);
                szr.l(a8q.class, y62Var2);
                szr.l(myr.class, y62Var3);
                szr.l(hb30.class, y62Var4);
                szr.l(s5t.class, y62Var5);
                return new aqu(hqs.k(5, new Object[]{nrt.class, y62Var, a8q.class, y62Var2, myr.class, y62Var3, hb30.class, y62Var4, s5t.class, y62Var5}, null));
            case 46:
                return new v18(this, b4);
            case 47:
                return new roe((xst) p28Var.tb.get(), p28Var.M());
            case 48:
                return new v18(this, b);
            case 49:
                return new jo4(p28Var.x(), (io6) p28Var.M2.get());
            case 50:
                return new v18(this, b3);
            case 51:
                return new v18(this, b2);
            case 52:
                return new v18(this, (byte) 4);
            default:
                r82.g(b5);
                return null;
        }
    }

    private final Object p() {
        hy7 hy7Var = (hy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new wy7(p28Var, hy7Var, (byte) 5);
            case 1:
                p28 p28Var2 = hy7Var.c;
                p28 p28Var3 = hy7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) hy7Var.d.get(), (tfa) hy7Var.e.get(), (lna) hy7Var.f.get(), (wca) hy7Var.g.get(), (nga) hy7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) hy7Var.i.get(), (uma) hy7Var.j.get(), (cna) hy7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 2:
                return hki.c((yct) p28Var.R4.get());
            case 3:
                return hki.f((yct) p28Var.R4.get());
            case 4:
                return hki.j((yct) p28Var.R4.get());
            case 5:
                return hki.d((yct) p28Var.R4.get());
            case 6:
                return hki.g((yct) p28Var.R4.get());
            case 7:
                return hki.e((yct) p28Var.R4.get());
            case 8:
                return hki.h((yct) p28Var.R4.get());
            case 9:
                return hki.i((yct) p28Var.R4.get());
            case 10:
                return new ihs((eit) hy7Var.l.get(), (shs) hy7Var.m.get());
            case 11:
                return new eit((hz0) p28Var.T2.get());
            case 12:
                return new shs((hz0) p28Var.T2.get());
            case 13:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 14:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 15:
                return new art((hz0) p28Var.T2.get());
            case 16:
                return new net((ucs) hy7Var.n.get(), (hz0) p28Var.T2.get());
            case 17:
                return new ucs();
            case 18:
                return new xcp((ybp) p28Var.E7.get());
            case 19:
                dor dorVar = hy7Var.o;
                p28 p28Var4 = hy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) hy7Var.p.get(), (u8y) hy7Var.q.get(), (r6y) hy7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) hy7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 20:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 24:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                k8r k8rVar = (k8r) p28Var.b6.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                fn3 fn3VarI2 = p28Var.i2();
                ta2 ta2Var3 = (ta2) p28Var.w9.get();
                p28 p28Var5 = hy7Var.c;
                return new mgs(k8rVar, sfkVar, fn3VarI2, ta2Var3, new lng(new z340((cgn) p28Var5.kb.get()), (v1k) p28Var5.s5.get()), (hz0) p28Var.T2.get(), (io6) p28Var.l3.get(), (io6) p28Var.M2.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Object obj = hy7Var.v;
                return (RecordingEditActivity) hy7Var.w;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Object obj2 = hy7Var.v;
                return (RecordingEditActivity) hy7Var.w;
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object q() {
        c28 c28Var = (c28) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = c28Var.b;
                p28 p28Var3 = c28Var.b;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) c28Var.d.get(), (tfa) c28Var.e.get(), (lna) c28Var.f.get(), (wca) c28Var.g.get(), (nga) c28Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) c28Var.i.get(), (uma) c28Var.j.get(), (cna) c28Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) c28Var.m.get(), (shs) c28Var.n.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) c28Var.s.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = c28Var.v;
                p28 p28Var4 = c28Var.b;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) c28Var.w.get(), (u8y) c28Var.x.get(), (r6y) c28Var.y.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) c28Var.z.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                return new ums((rms) c28Var.B.get(), (pms) c28Var.C.get(), (tms) c28Var.D.get(), (ba20) p28Var.U3.get(), (io6) p28Var.l3.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new rms();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new pms((hz0) p28Var.T2.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new tms((hz0) p28Var.T2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new zls((bms) c28Var.F.get(), (ba20) p28Var.U3.get(), (hm2) p28Var.U2.get(), (io6) p28Var.l3.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new bms();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object r() {
        d28 d28Var = (d28) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = d28Var.c;
                p28 p28Var3 = d28Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) d28Var.d.get(), (tfa) d28Var.e.get(), (lna) d28Var.f.get(), (wca) d28Var.g.get(), (nga) d28Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) d28Var.i.get(), (uma) d28Var.j.get(), (cna) d28Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) d28Var.l.get(), (shs) d28Var.m.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) d28Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = d28Var.o;
                p28 p28Var4 = d28Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) d28Var.p.get(), (u8y) d28Var.q.get(), (r6y) d28Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) d28Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                return new ums((rms) d28Var.t.get(), (pms) d28Var.u.get(), (tms) ((dor) d28Var.v).get(), (ba20) p28Var.U3.get(), (io6) p28Var.l3.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new rms();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new pms((hz0) p28Var.T2.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new tms((hz0) p28Var.T2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object s() {
        hy7 hy7Var = (hy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = hy7Var.c;
                p28 p28Var3 = hy7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) hy7Var.d.get(), (tfa) hy7Var.e.get(), (lna) hy7Var.f.get(), (wca) hy7Var.g.get(), (nga) hy7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) hy7Var.i.get(), (uma) hy7Var.j.get(), (cna) hy7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return hki.e((yct) p28Var.R4.get());
            case 7:
                return hki.h((yct) p28Var.R4.get());
            case 8:
                return hki.i((yct) p28Var.R4.get());
            case 9:
                return new ihs((eit) hy7Var.l.get(), (shs) hy7Var.m.get());
            case 10:
                return new eit((hz0) p28Var.T2.get());
            case 11:
                return new shs((hz0) p28Var.T2.get());
            case 12:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 13:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 14:
                return new art((hz0) p28Var.T2.get());
            case 15:
                return new net((ucs) hy7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = hy7Var.o;
                p28 p28Var4 = hy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) hy7Var.p.get(), (u8y) hy7Var.q.get(), (r6y) hy7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) hy7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 19:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 21:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 22:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 23:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 24:
                return new ums((rms) hy7Var.t.get(), (pms) hy7Var.u.get(), (tms) hy7Var.F.get(), (ba20) p28Var.U3.get(), (io6) p28Var.l3.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new rms();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new pms((hz0) p28Var.T2.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new tms((hz0) p28Var.T2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object t() {
        f08 f08Var = (f08) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) f08Var.c.y4.get(), (sca) f08Var.d.get(), (tfa) f08Var.e.get(), (lna) f08Var.f.get(), (wca) f08Var.g.get(), (nga) f08Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) f08Var.c.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return new ihs((eit) f08Var.i.get(), (shs) f08Var.j.get());
            case 7:
                return new eit((hz0) p28Var.T2.get());
            case 8:
                return new shs((hz0) p28Var.T2.get());
            case 9:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 10:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 11:
                return new art((hz0) p28Var.T2.get());
            case 12:
                return new net((ucs) f08Var.k.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = f08Var.l;
                p28 p28Var2 = f08Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) f08Var.m.get(), (u8y) f08Var.n.get(), (r6y) f08Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) f08Var.p.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
            case 16:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 17:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 18:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 19:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 21:
                return new c1t(new z0t(), new cv5(), (o16) p28Var.Da.get(), (hm2) p28Var.k3.get(), (s0o) p28Var.N3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object u() {
        ty7 ty7Var = (ty7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) ty7Var.c.y4.get(), (sca) ty7Var.d.get(), (tfa) ty7Var.e.get(), (lna) ty7Var.f.get(), (wca) ty7Var.g.get(), (nga) ty7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) ty7Var.c.r3.get(), (byte) 2));
            case 1:
                return hki.c((yct) p28Var.R4.get());
            case 2:
                return hki.f((yct) p28Var.R4.get());
            case 3:
                return hki.j((yct) p28Var.R4.get());
            case 4:
                return hki.d((yct) p28Var.R4.get());
            case 5:
                return hki.g((yct) p28Var.R4.get());
            case 6:
                return new ihs((eit) ty7Var.i.get(), (shs) ty7Var.j.get());
            case 7:
                return new eit((hz0) p28Var.T2.get());
            case 8:
                return new shs((hz0) p28Var.T2.get());
            case 9:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 10:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 11:
                return new art((hz0) p28Var.T2.get());
            case 12:
                return new net((ucs) ty7Var.k.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = ty7Var.l;
                p28 p28Var2 = ty7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) ty7Var.m.get(), (u8y) ty7Var.n.get(), (r6y) ty7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) ty7Var.p.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
            case 16:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 17:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 18:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 19:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 20:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 21:
                return new h5t((z3t) ty7Var.z.get(), new vi((hz0) p28Var.T2.get(), (byte) 5));
            case 22:
                nxe nxeVar = (nxe) p28Var.w9.get();
                anc ancVarM0 = p28Var.m0();
                ofy ofyVar = (ofy) p28Var.c3.get();
                io6 io6Var = (io6) p28Var.M2.get();
                dor dorVar2 = ty7Var.q;
                p28 p28Var3 = ty7Var.c;
                return new k4t(nxeVar, ancVarM0, ofyVar, io6Var, (rd8) dorVar2.get(), new l3t(), (g4y) p28Var.I3.get(), (kgz) p28Var.h3.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 3), (sga) p28Var.ec.get(), (yza) p28Var.y4.get(), new iib((j6b) p28Var3.r3.get(), (byte) 1), (s9) p28Var.V2.get());
            case 23:
                DatabaseUserContent databaseUserContent = (DatabaseUserContent) p28Var.e3.get();
                databaseUserContent.getClass();
                rd8 rd8VarZ = databaseUserContent.z();
                cn3.D(rd8VarZ);
                return rd8VarZ;
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object v() {
        e28 e28Var = (e28) this.d;
        byte b = 3;
        byte b2 = 26;
        byte b3 = 1;
        byte b4 = 7;
        byte b5 = 2;
        byte b6 = 0;
        p28 p28Var = this.b;
        byte b7 = this.c;
        switch (b7) {
            case 0:
                return new f28(p28Var, e28Var, b);
            case 1:
                return new f28(p28Var, e28Var, b4);
            case 2:
                return new f28(p28Var, e28Var, (byte) 9);
            case 3:
                return new f28(p28Var, e28Var, (byte) 8);
            case 4:
                return new f28(p28Var, e28Var, (byte) 4);
            case 5:
                return new f28(p28Var, e28Var, (byte) 5);
            case 6:
                return new f48(p28Var, e28Var, b);
            case 7:
                return new f28(p28Var, e28Var, (byte) 6);
            case 8:
                return new f28(p28Var, e28Var, b3);
            case 9:
                return new f28(p28Var, e28Var, b5);
            case 10:
                return new f28(p28Var, e28Var, b6);
            case 11:
                return new hbr(p28Var.d2(), (f9w) e28Var.v.get(), (baw) p28Var.S8.get());
            case 12:
                return new j9w((f3h) p28Var.L9.get(), (dte) p28Var.U9.get(), (h64) p28Var.ja.get(), (f2h) e28Var.t.get(), (io6) p28Var.M2.get(), (aaw) e28Var.u.get());
            case 13:
                return new f2h((yn10) p28Var.F7.get());
            case 14:
                return new aaw(p28Var.c.b, (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
            case 15:
                return new l9p(e28Var.b);
            case 16:
                return new sz1(e28Var.b);
            case 17:
                p28 p28Var2 = e28Var.h;
                p28 p28Var3 = e28Var.h;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) e28Var.z.get(), (tfa) e28Var.A.get(), (lna) e28Var.B.get(), (wca) e28Var.C.get(), (nga) e28Var.D.get()), new zdk((yza) p28Var3.y4.get(), (sda) e28Var.E.get(), (uma) e28Var.F.get(), (cna) e28Var.G.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 18:
                return hki.c((yct) p28Var.R4.get());
            case 19:
                return hki.f((yct) p28Var.R4.get());
            case 20:
                return hki.j((yct) p28Var.R4.get());
            case 21:
                return hki.d((yct) p28Var.R4.get());
            case 22:
                return hki.g((yct) p28Var.R4.get());
            case 23:
                return hki.e((yct) p28Var.R4.get());
            case 24:
                return hki.h((yct) p28Var.R4.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return hki.i((yct) p28Var.R4.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ihs((eit) e28Var.I.get(), (shs) e28Var.J.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new eit((hz0) p28Var.T2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new shs((hz0) p28Var.T2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 30:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new art((hz0) p28Var.T2.get());
            case 32:
                return new net((ucs) e28Var.O.get(), (hz0) p28Var.T2.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new ucs();
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                dor dorVar = e28Var.R;
                p28 p28Var4 = e28Var.h;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) e28Var.S.get(), (u8y) e28Var.T.get(), (r6y) e28Var.U.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) e28Var.V.get(), new kx50(p28Var4.h0(), b2));
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 40:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 41:
                ybp ybpVar = (ybp) p28Var.E7.get();
                kx50 kx50Var = new kx50(e28Var.h.h0(), b2);
                v9 v9VarH0 = p28Var.h0();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                p28 p28Var5 = e28Var.h;
                return new btu(ybpVar, kx50Var, v9VarH0, hz0Var, new zxm(new x66((hgc) p28Var5.r3.get(), (byte) 0), p28Var5.B0(), (byte) 15));
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new imi((o220) p28Var.da.get(), (s9) p28Var.V2.get(), p28Var.m1(), (hmu) e28Var.Y.get(), e28Var.o(), p28Var.V(), (jiu) e28Var.y1.get(), e28Var.n(), (g830) e28Var.B1.get(), (z8w) e28Var.C1.get(), (s0o) p28Var.N3.get(), (ycd) e28Var.D1.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                SavedActivity savedActivity = e28Var.b;
                u8h u8hVar = (u8h) p28Var.p4.get();
                baw bawVar = (baw) p28Var.S8.get();
                u8hVar.getClass();
                bawVar.getClass();
                return new imu(savedActivity, u8hVar, bawVar);
            case 44:
                pk5 pk5Var = e28Var.c;
                p28 p28Var6 = e28Var.h;
                return gzs.f(pk5Var, e28Var.a(), e28Var.u(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var6.c3.get(), e28Var.u(), (o220) p28Var6.da.get(), (ky10) p28Var6.ka.get(), e28Var.b(), (hz0) p28Var6.T2.get()), new g1t((ofy) p28Var6.c3.get(), e28Var.u(), (ky10) p28Var6.ka.get(), e28Var.b(), (hz0) p28Var6.T2.get()));
            case 45:
                return new g830((yif) p28Var.y7.get(), (d2h) e28Var.z1.get(), p28Var.W0(), (h2r) p28Var.s4.get(), e28Var.j(), p28Var.h0(), (tf10) e28Var.A1.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 46:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), e28Var.j());
            case 47:
                return new z8w(p28Var.h0(), (s9) p28Var.V2.get());
            case 48:
                o220 o220Var = (o220) p28Var.da.get();
                s9 s9Var = (s9) p28Var.V2.get();
                o220Var.getClass();
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                return j740.v(new vog(((p320) o220Var).d(ws10Var.p()), b5));
            case 49:
                auf aufVar = (auf) e28Var.G1.get();
                s9 s9Var2 = (s9) p28Var.V2.get();
                dl dlVarM = e28Var.m();
                p28 p28Var7 = e28Var.h;
                return new usf(aufVar, s9Var2, dlVarM, new xme((hz0) p28Var7.T2.get(), (io6) p28Var7.M2.get()));
            case 50:
                return new auf((zca) e28Var.F1.get(), (yza) p28Var.y4.get());
            case 51:
                return t58.f((yct) p28Var.R4.get());
            case 52:
                fv5 fv5Var = e28Var.d;
                p28 p28Var8 = e28Var.h;
                return e00.z(fv5Var, new zk60(new nu50(p28Var8.c.b, (byte) 2), (ofy) p28Var8.c3.get()), (yza) p28Var.y4.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), (bov) p28Var.Sb.get(), (gma) p28Var.Vb.get());
            case 53:
                fmu fmuVarV1 = p28Var.V1();
                anc ancVarM0 = p28Var.m0();
                q2h q2hVar = (q2h) p28Var.i9.get();
                usu usuVar = new usu(b6);
                p28 p28Var9 = e28Var.h;
                p28 p28Var10 = e28Var.h;
                n030 n030VarL = p28Var9.L();
                o220 o220Var2 = (o220) p28Var9.da.get();
                s9 s9Var3 = (s9) p28Var9.V2.get();
                xyb xybVar = (xyb) p28Var9.ea.get();
                xybVar.getClass();
                xyb xybVar2 = (xyb) p28Var9.ea.get();
                xybVar2.getClass();
                return new osu(fmuVarV1, ancVarM0, q2hVar, usuVar, new zn3(new vxe(n030VarL, o220Var2, s9Var3, new voe(xybVar, xybVar2, (slw) p28Var9.K7.get()), p28Var9.u0(), new sx5(), new hw5(), (slw) p28Var9.K7.get(), (tfj) p28Var9.D2.get(), (io6) p28Var9.l3.get()), p28Var9.p(), new kn3(p28Var10.L())), new xib((hz0) p28Var10.T2.get(), (byte) 4), e28Var.r(), e28Var.s(), (yif) p28Var.y7.get(), (ofy) p28Var.c3.get(), new unm((hz0) p28Var10.T2.get()), (io6) p28Var.M2.get());
            case 54:
                return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
            case 55:
                p28 p28Var11 = e28Var.h;
                return new epu(new ftg((o220) p28Var11.da.get(), new hqe((dc8) p28Var11.D4.get(), (io6) p28Var11.M2.get(), (byte) 0), (wou) p28Var11.Cc.get(), new tnt(p28Var11.V1(), (ybp) p28Var11.E7.get(), p28Var11.g()), (s9) p28Var11.V2.get(), (io6) p28Var11.M2.get()), new w5u(b3), new aa9((hz0) e28Var.h.T2.get(), (byte) 4), (Resources) p28Var.J2.get(), (io6) p28Var.l3.get());
            case SyslogConstants.LOG_NEWS /* 56 */:
                e28Var.getClass();
                p28 p28Var12 = e28Var.h;
                return new dms(new hjf((ozq) p28Var12.u3.get(), (s9) p28Var12.V2.get()), new jjf((ozq) p28Var12.u3.get(), (s9) p28Var12.V2.get()), (cms) e28Var.M1.get());
            case 57:
                return new cms((hz0) p28Var.T2.get());
            case 58:
                auf aufVar2 = (auf) e28Var.G1.get();
                dl dlVarM2 = e28Var.m();
                p28 p28Var13 = e28Var.h;
                return new fs6(aufVar2, dlVarM2, new xme((hz0) p28Var13.T2.get(), (io6) p28Var13.M2.get()));
            case 59:
                ige igeVarI = e28Var.i();
                n nVarO = sh5.o(p28Var);
                ftg ftgVarG = e28Var.g();
                yif yifVar = (yif) p28Var.y7.get();
                gw7 gw7VarY = p28Var.Y();
                p28 p28Var14 = e28Var.h;
                return new da2(igeVarI, nVarO, ftgVarG, yifVar, gw7VarY, new qhf((mlw) p28Var14.H5.get(), e28Var.d(), (tfj) p28Var14.D2.get()));
            case MapView.DEFAULT_FPS /* 60 */:
                return new j4y();
            case 61:
                return new fx7(this, b4);
            case 62:
                return e00.B(e28Var.e, (z13) e28Var.S1.get());
            case 63:
                return e00.r(e28Var.e, (b0h) p28Var.ib.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 64:
                return e00.d(e28Var.e, (uu4) e28Var.V1.get(), (o220) p28Var.da.get(), (qx4) e28Var.W1.get(), (ofy) p28Var.c3.get());
            case 65:
                ss4 ss4Var = e28Var.e;
                pyx pyxVarO2 = p28Var.o2();
                z13 z13Var = (z13) e28Var.S1.get();
                z13Var.getClass();
                return new uu4(pyxVarO2, z13Var);
            case 66:
                ss4 ss4Var2 = e28Var.e;
                return new qx4(e28Var.e());
            case 67:
                return e00.A(e28Var.e, (to6) p28Var.L2.get(), (qt4) e28Var.Y1.get(), (qhx) e28Var.Z1.get(), (wcj) e28Var.a2.get());
            case 68:
                return e00.c(e28Var.e, (ow4) p28Var.jb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 69:
                ss4 ss4Var3 = e28Var.e;
                Context context = p28Var.c.b;
                q810 q810Var = (q810) p28Var.M7.get();
                q810Var.getClass();
                return new qhx(context, q810Var);
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                ss4 ss4Var4 = e28Var.e;
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                hz0Var2.getClass();
                return new wcj(hz0Var2);
            case 71:
                ss4 ss4Var5 = e28Var.e;
                Context context2 = p28Var.c.b;
                q810 q810Var2 = (q810) p28Var.M7.get();
                q810Var2.getClass();
                return new us00(context2, q810Var2);
            case SyslogConstants.LOG_CRON /* 72 */:
                ss4 ss4Var6 = e28Var.e;
                Context context3 = p28Var.c.b;
                q810 q810Var3 = (q810) p28Var.M7.get();
                q810Var3.getClass();
                return new v2i(context3, q810Var3);
            case 73:
                SavedActivity savedActivity2 = e28Var.b;
                baw bawVar2 = (baw) p28Var.S8.get();
                ptb ptbVar = (ptb) p28Var.Bb.get();
                bawVar2.getClass();
                ptbVar.getClass();
                return new rmu(savedActivity2, bawVar2, ptbVar);
            case 74:
                SavedActivity savedActivity3 = e28Var.b;
                baw bawVar3 = (baw) p28Var.S8.get();
                bawVar3.getClass();
                return new hku(savedActivity3, bawVar3);
            default:
                r82.g(b7);
                return null;
        }
    }

    @Override // defpackage.eor
    public final Object get() {
        Object b9yVar;
        Object g5qVar;
        Object rhvVar;
        byte b = this.a;
        byte b2 = 0;
        byte b3 = 26;
        byte b4 = 1;
        byte b5 = this.c;
        p28 p28Var = this.b;
        p61 p61Var = this.d;
        byte b6 = 2;
        switch (b) {
            case 0:
                f08 f08Var = (f08) p61Var;
                switch (b5) {
                    case 0:
                        return new g5q(new sb60((yza) f08Var.c.y4.get(), (sca) f08Var.d.get(), (tfa) f08Var.e.get(), (lna) f08Var.f.get(), (wca) f08Var.g.get(), (nga) f08Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) f08Var.c.r3.get(), (byte) 2));
                    case 1:
                        return hki.c((yct) p28Var.R4.get());
                    case 2:
                        return hki.f((yct) p28Var.R4.get());
                    case 3:
                        return hki.j((yct) p28Var.R4.get());
                    case 4:
                        return hki.d((yct) p28Var.R4.get());
                    case 5:
                        return hki.g((yct) p28Var.R4.get());
                    case 6:
                        return new ihs((eit) f08Var.i.get(), (shs) f08Var.j.get());
                    case 7:
                        return new eit((hz0) p28Var.T2.get());
                    case 8:
                        return new shs((hz0) p28Var.T2.get());
                    case 9:
                        ta2 ta2Var = (ta2) p28Var.w9.get();
                        a0t a0tVar = new a0t();
                        q0b q0bVar = tvu.a;
                        cn3.D(q0bVar);
                        gif gifVar = tvu.e;
                        cn3.D(gifVar);
                        return new iet(ta2Var, a0tVar, q0bVar, gifVar);
                    case 10:
                        ta2 ta2Var2 = (ta2) p28Var.w9.get();
                        vo5 vo5Var = new vo5();
                        q0b q0bVar2 = tvu.a;
                        cn3.D(q0bVar2);
                        gif gifVar2 = tvu.e;
                        cn3.D(gifVar2);
                        return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
                    case 11:
                        return new art((hz0) p28Var.T2.get());
                    case 12:
                        return new net((ucs) f08Var.k.get(), (hz0) p28Var.T2.get());
                    case 13:
                        return new ucs();
                    case 14:
                        return new xcp((ybp) p28Var.E7.get());
                    case 15:
                        dor dorVar = f08Var.l;
                        p28 p28Var2 = f08Var.c;
                        return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) f08Var.m.get(), (u8y) f08Var.n.get(), (r6y) f08Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) f08Var.p.get(), new kx50(p28Var2.h0(), b3));
                    case 16:
                        return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 17:
                        return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 18:
                        return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 19:
                        return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 20:
                        return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
                    case 21:
                        return new xdj((zdj) p28Var.C3.get(), (NetworkLoggingInterceptor) p28Var.D3.get(), (io6) p28Var.M2.get());
                    default:
                        r82.g(b5);
                        return null;
                }
            case 1:
                xy7 xy7Var = (xy7) p61Var;
                switch (b5) {
                    case 0:
                        Object obj = xy7Var.u;
                        MapControlsFragment mapControlsFragment = (MapControlsFragment) xy7Var.v;
                        bwp bwpVarG1 = p28Var.g1();
                        p28 p28Var3 = xy7Var.c;
                        wvp wvpVar = new wvp((hz0) p28Var3.T2.get(), p28Var3.g1(), new gwp((ozq) p28Var3.u3.get()), new awp((ozq) p28Var3.u3.get()), new yvp((ozq) p28Var3.u3.get()));
                        io6 io6Var = (io6) p28Var3.M2.get();
                        io6Var.getClass();
                        return new swp(new pwp(mapControlsFragment), bwpVarG1, wvpVar, io6Var);
                    case 1:
                        p28 p28Var4 = xy7Var.c;
                        p28 p28Var5 = xy7Var.c;
                        return new g5q(new sb60((yza) p28Var4.y4.get(), (sca) xy7Var.e.get(), (tfa) xy7Var.f.get(), (lna) xy7Var.g.get(), (wca) xy7Var.h.get(), (nga) xy7Var.i.get()), new zdk((yza) p28Var5.y4.get(), (sda) xy7Var.j.get(), (uma) xy7Var.k.get(), (cna) xy7Var.l.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var5.r3.get(), (byte) 2));
                    case 2:
                        return hki.c((yct) p28Var.R4.get());
                    case 3:
                        return hki.f((yct) p28Var.R4.get());
                    case 4:
                        return hki.j((yct) p28Var.R4.get());
                    case 5:
                        return hki.d((yct) p28Var.R4.get());
                    case 6:
                        return hki.g((yct) p28Var.R4.get());
                    case 7:
                        return hki.e((yct) p28Var.R4.get());
                    case 8:
                        return hki.h((yct) p28Var.R4.get());
                    case 9:
                        return hki.i((yct) p28Var.R4.get());
                    case 10:
                        return new ihs((eit) xy7Var.m.get(), (shs) xy7Var.n.get());
                    case 11:
                        return new eit((hz0) p28Var.T2.get());
                    case 12:
                        return new shs((hz0) p28Var.T2.get());
                    case 13:
                        ta2 ta2Var3 = (ta2) p28Var.w9.get();
                        a0t a0tVar2 = new a0t();
                        q0b q0bVar3 = tvu.a;
                        cn3.D(q0bVar3);
                        gif gifVar3 = tvu.e;
                        cn3.D(gifVar3);
                        return new iet(ta2Var3, a0tVar2, q0bVar3, gifVar3);
                    case 14:
                        ta2 ta2Var4 = (ta2) p28Var.w9.get();
                        vo5 vo5Var2 = new vo5();
                        q0b q0bVar4 = tvu.a;
                        cn3.D(q0bVar4);
                        gif gifVar4 = tvu.e;
                        cn3.D(gifVar4);
                        return new mgt(ta2Var4, vo5Var2, q0bVar4, gifVar4);
                    case 15:
                        return new art((hz0) p28Var.T2.get());
                    case 16:
                        return new net((ucs) xy7Var.o.get(), (hz0) p28Var.T2.get());
                    case 17:
                        return new ucs();
                    case 18:
                        return new xcp((ybp) p28Var.E7.get());
                    case 19:
                        dor dorVar2 = xy7Var.p;
                        p28 p28Var6 = xy7Var.c;
                        return new b9y((ltc) dorVar2.get(), new tnt((s9) p28Var6.V2.get(), (ofy) p28Var6.c3.get(), kf60.B(p28Var6.c.b)), (ofy) p28Var.c3.get(), (htc) xy7Var.q.get(), (u8y) xy7Var.r.get(), (r6y) xy7Var.s.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var6.T2.get(), (s9) p28Var6.V2.get(), (ofy) p28Var6.c3.get()), (m8y) ((dor) xy7Var.t).get(), new kx50(p28Var6.h0(), b3));
                    case 20:
                        return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 21:
                        return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 22:
                        return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 23:
                        return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 24:
                        return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
                    default:
                        r82.g(b5);
                        return null;
                }
            case 2:
                xz7 xz7Var = (xz7) p61Var;
                switch (b5) {
                    case 0:
                        return new g5q(new sb60((yza) xz7Var.c.y4.get(), (sca) xz7Var.d.get(), (tfa) xz7Var.e.get(), (lna) xz7Var.f.get(), (wca) xz7Var.g.get(), (nga) xz7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) xz7Var.c.r3.get(), (byte) 2));
                    case 1:
                        return hki.c((yct) p28Var.R4.get());
                    case 2:
                        return hki.f((yct) p28Var.R4.get());
                    case 3:
                        return hki.j((yct) p28Var.R4.get());
                    case 4:
                        return hki.d((yct) p28Var.R4.get());
                    case 5:
                        return hki.g((yct) p28Var.R4.get());
                    case 6:
                        return new ihs((eit) xz7Var.i.get(), (shs) xz7Var.j.get());
                    case 7:
                        return new eit((hz0) p28Var.T2.get());
                    case 8:
                        return new shs((hz0) p28Var.T2.get());
                    case 9:
                        ta2 ta2Var5 = (ta2) p28Var.w9.get();
                        a0t a0tVar3 = new a0t();
                        q0b q0bVar5 = tvu.a;
                        cn3.D(q0bVar5);
                        gif gifVar5 = tvu.e;
                        cn3.D(gifVar5);
                        return new iet(ta2Var5, a0tVar3, q0bVar5, gifVar5);
                    case 10:
                        ta2 ta2Var6 = (ta2) p28Var.w9.get();
                        vo5 vo5Var3 = new vo5();
                        q0b q0bVar6 = tvu.a;
                        cn3.D(q0bVar6);
                        gif gifVar6 = tvu.e;
                        cn3.D(gifVar6);
                        return new mgt(ta2Var6, vo5Var3, q0bVar6, gifVar6);
                    case 11:
                        return new art((hz0) p28Var.T2.get());
                    case 12:
                        return new net((ucs) xz7Var.k.get(), (hz0) p28Var.T2.get());
                    case 13:
                        return new ucs();
                    case 14:
                        return new xcp((ybp) p28Var.E7.get());
                    case 15:
                        dor dorVar3 = xz7Var.l;
                        p28 p28Var7 = xz7Var.c;
                        b9yVar = new b9y((ltc) dorVar3.get(), new tnt((s9) p28Var7.V2.get(), (ofy) p28Var7.c3.get(), kf60.B(p28Var7.c.b)), (ofy) p28Var.c3.get(), (htc) xz7Var.m.get(), (u8y) xz7Var.n.get(), (r6y) xz7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var7.T2.get(), (s9) p28Var7.V2.get(), (ofy) p28Var7.c3.get()), (m8y) xz7Var.p.get(), new kx50(p28Var7.h0(), b3));
                        break;
                    case 16:
                        return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 17:
                        return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 18:
                        return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 19:
                        return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 20:
                        return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
                    case 21:
                        return new g0k((i0k) xz7Var.q.get());
                    case 22:
                        return new i0k();
                    case 23:
                        p28 p28Var8 = xz7Var.c;
                        p28 p28Var9 = xz7Var.c;
                        v1k v1kVar = (v1k) p28Var8.s5.get();
                        ofy ofyVar = (ofy) p28Var8.c3.get();
                        v1kVar.getClass();
                        ofyVar.getClass();
                        tab tabVar = new tab();
                        tabVar.b = v1kVar;
                        tabVar.c = ofyVar;
                        b9yVar = new j(new tuc(tabVar, (io6) p28Var8.M2.get(), (ofy) p28Var8.c3.get()), new hv8((v1k) p28Var.s5.get(), (ya30) p28Var.Z4.get(), (sfk) p28Var.E5.get(), (io6) p28Var.M2.get()), new ykg((ybp) p28Var9.E7.get()), new zt9((ybp) p28Var9.E7.get(), (ws00) p28Var9.h8.get(), (ofy) p28Var9.c3.get(), (io6) p28Var9.M2.get(), (io6) p28Var9.x8.get()), p28Var.H());
                        break;
                    case 24:
                        return new f7k((g830) xz7Var.t.get(), (g830) xz7Var.t.get(), (ofy) p28Var.c3.get());
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        b9yVar = new g830((yif) p28Var.y7.get(), (d2h) xz7Var.r.get(), p28Var.W0(), (h2r) p28Var.s4.get(), xz7Var.b(), p28Var.h0(), (tf10) xz7Var.s.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
                        break;
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), xz7Var.b());
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        return new g08(this);
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        Object obj2 = xz7Var.w;
                        hz0 hz0Var = (hz0) p28Var.T2.get();
                        hz0Var.getClass();
                        return new y1k(hz0Var);
                    default:
                        r82.g(b5);
                        return null;
                }
                return b9yVar;
            case 3:
                return a();
            case 4:
                uy7 uy7Var = (uy7) p61Var;
                switch (b5) {
                    case 0:
                        g5qVar = new g5q(new sb60((yza) uy7Var.c.y4.get(), (sca) uy7Var.d.get(), (tfa) uy7Var.e.get(), (lna) uy7Var.f.get(), (wca) uy7Var.g.get(), (nga) uy7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) uy7Var.c.r3.get(), (byte) 2));
                        break;
                    case 1:
                        return hki.c((yct) p28Var.R4.get());
                    case 2:
                        return hki.f((yct) p28Var.R4.get());
                    case 3:
                        return hki.j((yct) p28Var.R4.get());
                    case 4:
                        return hki.d((yct) p28Var.R4.get());
                    case 5:
                        return hki.g((yct) p28Var.R4.get());
                    case 6:
                        return new ihs((eit) uy7Var.i.get(), (shs) uy7Var.j.get());
                    case 7:
                        return new eit((hz0) p28Var.T2.get());
                    case 8:
                        return new shs((hz0) p28Var.T2.get());
                    case 9:
                        ta2 ta2Var7 = (ta2) p28Var.w9.get();
                        a0t a0tVar4 = new a0t();
                        q0b q0bVar7 = tvu.a;
                        cn3.D(q0bVar7);
                        gif gifVar7 = tvu.e;
                        cn3.D(gifVar7);
                        return new iet(ta2Var7, a0tVar4, q0bVar7, gifVar7);
                    case 10:
                        ta2 ta2Var8 = (ta2) p28Var.w9.get();
                        vo5 vo5Var4 = new vo5();
                        q0b q0bVar8 = tvu.a;
                        cn3.D(q0bVar8);
                        gif gifVar8 = tvu.e;
                        cn3.D(gifVar8);
                        return new mgt(ta2Var8, vo5Var4, q0bVar8, gifVar8);
                    case 11:
                        return new art((hz0) p28Var.T2.get());
                    case 12:
                        return new net((ucs) uy7Var.k.get(), (hz0) p28Var.T2.get());
                    case 13:
                        return new ucs();
                    case 14:
                        return new xcp((ybp) p28Var.E7.get());
                    case 15:
                        dor dorVar4 = uy7Var.l;
                        p28 p28Var10 = uy7Var.c;
                        return new b9y((ltc) dorVar4.get(), new tnt((s9) p28Var10.V2.get(), (ofy) p28Var10.c3.get(), kf60.B(p28Var10.c.b)), (ofy) p28Var.c3.get(), (htc) uy7Var.m.get(), (u8y) uy7Var.n.get(), (r6y) uy7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var10.T2.get(), (s9) p28Var10.V2.get(), (ofy) p28Var10.c3.get()), (m8y) uy7Var.p.get(), new kx50(p28Var10.h0(), b3));
                    case 16:
                        return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 17:
                        return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 18:
                        return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 19:
                        return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 20:
                        return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
                    case 21:
                        g5qVar = new dcn((fcn) uy7Var.y.get(), (s0o) p28Var.N3.get(), p28Var.v1(), (kf10) p28Var.Oc.get(), (hz0) p28Var.T2.get(), (hgc) p28Var.r3.get(), new vzp((ozq) p28Var.u3.get()));
                        break;
                    case 22:
                        return new fcn();
                    default:
                        r82.g(b5);
                        return null;
                }
                return g5qVar;
            case 5:
                return b();
            case 6:
                return c();
            case 7:
                return d();
            case 8:
                return e();
            case 9:
                return f();
            case 10:
                return g();
            case 11:
                return h();
            case 12:
                return i();
            case 13:
                return j();
            case 14:
                return k();
            case 15:
                return l();
            case 16:
                return m();
            case 17:
                return n();
            case 18:
                return o();
            case 19:
                return p();
            case 20:
                xs4 xs4Var = (xs4) p61Var;
                if (b5 == 0) {
                    return new d48(p28Var, xs4Var, b4);
                }
                if (b5 == 1) {
                    return new d48(p28Var, xs4Var, b2);
                }
                if (b5 == 2) {
                    return (RecordingExtendedListActivity) xs4Var.d;
                }
                r82.g(b5);
                return null;
            case 21:
                ftg ftgVar = (ftg) p61Var;
                if (b5 == 0) {
                    return new z18(this, b2);
                }
                if (b5 == 1) {
                    return new a28(this);
                }
                if (b5 != 2) {
                    r82.g(b5);
                    return null;
                }
                RecordingSaveFlowFragment recordingSaveFlowFragment = (RecordingSaveFlowFragment) ftgVar.c;
                yvp yvpVarA = p28Var.a();
                p28 p28Var11 = (p28) ftgVar.d;
                wvp wvpVar2 = new wvp((hz0) p28Var11.T2.get(), p28Var11.g1(), new gwp((ozq) p28Var11.u3.get()), new awp((ozq) p28Var11.u3.get()), p28Var11.a());
                io6 io6Var2 = (io6) p28Var11.M2.get();
                io6Var2.getClass();
                return new fhf(new swp(new pwp(recordingSaveFlowFragment), yvpVarA, wvpVar2, io6Var2), new vo5());
            case 22:
                gw7 gw7Var = (gw7) p61Var;
                if (b5 == 0) {
                    return new b28(p28Var, gw7Var, b6);
                }
                if (b5 == 1) {
                    return new b28(p28Var, gw7Var, b4);
                }
                if (b5 == 2) {
                    return new b28(p28Var, gw7Var, b2);
                }
                r82.g(b5);
                return null;
            case 23:
                return q();
            case 24:
                return r();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return s();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return t();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return u();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return v();
            default:
                b350 b350Var = (b350) p61Var;
                switch (b5) {
                    case 0:
                        long jLongValue = ((Long) ((dor) b350Var.h).get()).longValue();
                        ast astVar = (ast) p28Var.n6.get();
                        qgn qgnVar = (qgn) ((dor) b350Var.j).get();
                        kqt kqtVar = (kqt) p28Var.p6.get();
                        ia30 ia30Var = (ia30) ((dor) b350Var.l).get();
                        q0b q0bVar9 = tvu.a;
                        cn3.D(q0bVar9);
                        gif gifVar9 = tvu.e;
                        cn3.D(gifVar9);
                        rhvVar = new rhv(jLongValue, astVar, qgnVar, kqtVar, ia30Var, q0bVar9, gifVar9);
                        break;
                    case 1:
                        Object obj3 = b350Var.c;
                        hm2 hm2Var = (hm2) p28Var.U2.get();
                        hm2Var.getClass();
                        return Long.valueOf(hm2Var.k.p());
                    case 2:
                        Object obj4 = b350Var.c;
                        lhx lhxVar = (lhx) ((dor) b350Var.i).get();
                        lhxVar.getClass();
                        return new phn(new nhn(lhxVar, (byte) 1), new b7s(new gru((byte) 27), (byte) 19), cn1.f, cn1.e);
                    case 3:
                        Object obj5 = b350Var.c;
                        return new x93();
                    case 4:
                        Object obj6 = b350Var.c;
                        long jLongValue2 = ((Long) ((dor) b350Var.h).get()).longValue();
                        ast astVar2 = (ast) p28Var.n6.get();
                        lhx lhxVar2 = (lhx) ((dor) b350Var.i).get();
                        l8i l8iVar = (l8i) ((dor) b350Var.k).get();
                        astVar2.getClass();
                        lhxVar2.getClass();
                        l8iVar.getClass();
                        ia30 ia30Var2 = new ia30(astVar2, new ce2(jLongValue2, b6), new c5d(lhxVar2, b4), null);
                        l8iVar.getLifecycle().a(new t2h(ia30Var2, b6));
                        return ia30Var2;
                    case 5:
                        Object obj7 = b350Var.c;
                        return (SelfReviewsFragment) b350Var.d;
                    case 6:
                        uqt uqtVar = new uqt();
                        vs5 vs5Var = new vs5();
                        tr10 tr10Var = (tr10) p28Var.Fa.get();
                        p28 p28Var12 = (p28) b350Var.f;
                        rhvVar = new hnt(uqtVar, vs5Var, tr10Var, new hys((nq00) p28Var12.Oa.get(), (s0o) p28Var12.N3.get(), (io6) p28Var12.M2.get()), (s0o) p28Var.N3.get(), (hm2) p28Var.k3.get(), (ast) p28Var.n6.get(), (tgt) p28Var.qb.get(), (vyx) p28Var.W3.get(), (hz0) p28Var.T2.get(), e00.g((vo5) b350Var.e, il9.a((e08) b350Var.n), (i710) ((p28) b350Var.f).k6.get(), (zz5) ((dor) b350Var.o).get()), (ta2) p28Var.w9.get(), (io6) p28Var.M2.get());
                        break;
                    case 7:
                        Object obj8 = b350Var.c;
                        oe0 oe0Var = oe0.Unknown;
                        cn3.D(oe0Var);
                        return oe0Var;
                    case 8:
                        return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
                    case 9:
                        Object obj9 = b350Var.c;
                        hz0 hz0Var2 = (hz0) p28Var.T2.get();
                        yle yleVar = (yle) ((e08) b350Var.q).get();
                        hz0Var2.getClass();
                        return new gv10(hz0Var2, yleVar);
                    case 10:
                        return new yle((ki) p28Var.P2.get());
                    default:
                        r82.g(b5);
                        return null;
                }
                return rhvVar;
        }
    }
}
