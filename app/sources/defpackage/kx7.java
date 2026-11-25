package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.apiclient.ServiceUsersV4;
import com.qazaqtour.invalid.localmunity.activitytabs.ActivityTabsFragment;
import com.qazaqtour.invalid.localmunity.connections.connectpage.ConnectionsFragment;
import com.qazaqtour.invalid.localmunity.feed.community.CommunityFeedConfiguration;
import com.qazaqtour.invalid.localmunity.feed.community.PagedCommunityFeedFragment;
import com.qazaqtour.invalid.localmunity.feedpages.CommunityFeedPagesFragment;
import com.qazaqtour.qazaqtour.ui.BaseFragment;
import com.qazaqtour.qazaqtour.ui.connections.ConnectionsListFragment;
import com.qazaqtour.qazaqtour.ui.contentlist.ContentListFragment;
import com.qazaqtour.qazaqtour.ui.homepage.c;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.n;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.qazaqtour.ui.navigator.a;
import com.qazaqtour.qazaqtour.ui.recordingdetail.RecordingDetailFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.feed.UserProfileFeedFragment;
import com.qazaqtour.qazaqtour.ui.user.stats.v2.UserStatsV2Fragment;
import com.qazaqtour.cmty.collab.lists.ui.b;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class kx7 implements dor {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final byte c;
    public final Object d;
    public final Object e;

    /* JADX WARN: Multi-variable type inference failed */
    public kx7(p28 p28Var, lx7 lx7Var, wz7 wz7Var, int i) {
        this.a = (byte) 6;
        this.b = p28Var;
        this.e = lx7Var;
        this.d = wz7Var;
        this.c = i;
    }

    private final Object a() {
        cy7 cy7Var = (cy7) this.e;
        byte b = 2;
        byte b2 = 1;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                s9 s9Var = (s9) p28Var.V2.get();
                zrr zrrVar = (zrr) p28Var.E9.get();
                p28 p28Var2 = cy7Var.b;
                return new ea2(s9Var, zrrVar, new dgn((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), p28Var.A2());
            case 1:
                return new g5q(new sb60((yza) cy7Var.b.y4.get(), (sca) cy7Var.e.get(), (tfa) cy7Var.f.get(), (lna) cy7Var.g.get(), (wca) cy7Var.h.get(), (nga) cy7Var.i.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) cy7Var.b.r3.get(), (byte) 2));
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
                return new ihs((eit) cy7Var.k.get(), (shs) cy7Var.l.get());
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
                return new net((ucs) cy7Var.q.get(), (hz0) p28Var.T2.get());
            case 14:
                return new ucs();
            case 15:
                return new xcp((ybp) p28Var.E7.get());
            case 16:
                dor dorVar = cy7Var.t;
                p28 p28Var3 = cy7Var.b;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var3.V2.get(), (ofy) p28Var3.c3.get(), kf60.B(p28Var3.c.b)), (ofy) p28Var.c3.get(), (htc) cy7Var.u.get(), (u8y) cy7Var.v.get(), (r6y) cy7Var.w.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var3.T2.get(), (s9) p28Var3.V2.get(), (ofy) p28Var3.c3.get()), (m8y) cy7Var.x.get(), new kx50((Object) p28Var3.h0(), (byte) 26));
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
                pcz pczVar = (pcz) p28Var.Q7.get();
                r7s r7sVar = (r7s) p28Var.d7.get();
                fa faVar = (fa) p28Var.k7.get();
                io6 io6Var = (io6) p28Var.M2.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                zx7 zx7Var = (zx7) this.d;
                zx7Var.getClass();
                op opVar = new op((ozq) zx7Var.d.u3.get());
                p28 p28Var4 = cy7Var.b;
                p28 p28Var5 = cy7Var.b;
                return new j10(pczVar, r7sVar, faVar, io6Var, hz0Var, opVar, new skd(p28Var4.B(), (dte) p28Var4.U9.get(), new ez6((hgc) p28Var4.r3.get(), (byte) 0), new ez6((hgc) p28Var4.r3.get(), (byte) 1)), new tab(new tq1((hgc) p28Var5.r3.get(), (byte) 4), p28Var5.B()), (s9) p28Var.V2.get(), (s0o) p28Var.N3.get(), new xs4(new czj((ozq) p28Var5.u3.get()), new plw((ozq) p28Var5.u3.get()), p28Var5.h2(), (slw) p28Var5.K7.get(), (yif) p28Var5.y7.get()), new kx50((Object) p28Var5.h0(), (byte) 26), (slw) p28Var.K7.get(), p28Var.j0(), (tfj) p28Var.D2.get(), new w0y((fzx) p28Var5.Lc.get(), (pyx) p28Var5.g4.get()));
            case 23:
                Context context = p28Var.c.b;
                noe noeVar = (noe) p28Var.J7.get();
                p28 p28Var6 = cy7Var.b;
                skd skdVar = new skd(new j3h(new swf((id8) p28Var6.a3.get()), b), (ofy) p28Var6.c3.get(), (io6) p28Var6.M2.get());
                zdk zdkVar = new zdk(new yuf(new ecf((id8) p28Var6.a3.get()), (byte) 18), (ofy) p28Var6.c3.get(), (io6) p28Var6.M2.get());
                ymg ymgVar = new ymg((id8) p28Var6.a3.get());
                ofy ofyVar = (ofy) p28Var6.c3.get();
                io6 io6Var2 = (io6) p28Var6.M2.get();
                ofyVar.getClass();
                io6Var2.getClass();
                xme xmeVar = new xme();
                xmeVar.b = ymgVar;
                xmeVar.c = ofyVar;
                xmeVar.d = io6Var2;
                return new wiv(context, noeVar, new sb60(skdVar, zdkVar, xmeVar, new mpd((io6) p28Var6.M2.get()), (ofy) p28Var6.c3.get(), (io6) p28Var6.M2.get()), (ofy) p28Var.c3.get(), (to6) p28Var.L2.get(), (io6) p28Var.M2.get(), (io6) p28Var.x8.get());
            case 24:
                return SubscriptionManagementActivity.d;
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ay7(this);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new zoe((oom) cy7Var.D.get(), (yvz) cy7Var.G.get(), (u2m) cy7Var.H.get(), (dte) p28Var.U9.get(), (ovk) cy7Var.I.get(), (tmb) cy7Var.L.get(), (vdb) cy7Var.M.get(), (her) cy7Var.O.get(), (bvv) cy7Var.Q.get(), (vmz) cy7Var.R.get(), (szz) cy7Var.S.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new oom((dte) p28Var.U9.get(), (kpe) p28Var.kc.get(), (e1e) cy7Var.C.get(), (xmx) p28Var.J8.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new e1e((tfj) p28Var.D2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new yvz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get(), (j6b) p28Var.r3.get(), (i1e) cy7Var.F.get());
            case 30:
                return new i1e((tfj) p28Var.D2.get(), (k1e) cy7Var.E.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new k1e((tfj) p28Var.D2.get());
            case 32:
                return new u2m((yif) p28Var.y7.get(), (bte) p28Var.v7.get(), (dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (xmx) p28Var.J8.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new ovk((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new tmb((dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (s5a) cy7Var.J.get(), (ctx) p28Var.Mb.get(), (q9t) cy7Var.K.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new vdb((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (s5a) cy7Var.J.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new her((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (xmx) p28Var.J8.get(), (f1e) cy7Var.N.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new f1e((tfj) p28Var.D2.get());
            case 40:
                return new bvv((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (g1e) cy7Var.P.get());
            case 41:
                return new g1e((tfj) p28Var.D2.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new vmz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new szz((dte) p28Var.U9.get(), (s0o) p28Var.N3.get());
            case 44:
                return new orr((ssr) cy7Var.W.get());
            case 45:
                return new ssr((jeu) p28Var.A9.get(), (z8t) cy7Var.V.get(), (zrr) p28Var.E9.get());
            case 46:
                return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) cy7Var.U.get(), (yza) cy7Var.b.y4.get()));
            case 47:
                return t58.s((yct) p28Var.R4.get());
            case 48:
                ypu ypuVar = new ypu(b2);
                xpu xpuVar = new xpu(b2);
                fa faVar2 = (fa) p28Var.k7.get();
                p28 p28Var7 = cy7Var.b;
                return new crr(ypuVar, xpuVar, faVar2, new zt9(p28Var7.B2(), (s9) p28Var7.V2.get(), (aqr) cy7Var.Y.get()), (to6) p28Var.L2.get(), (io6) p28Var.x8.get(), (tfj) p28Var.D2.get(), (aqr) cy7Var.Y.get());
            case 49:
                return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
            case 50:
                return new fwe((sma) cy7Var.i1.get(), (yza) p28Var.y4.get(), p28Var.W0(), (ofy) p28Var.c3.get());
            case 51:
                return t58.g((yct) p28Var.R4.get());
            case 52:
                return new by7(this);
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object b() {
        zz7 zz7Var = (zz7) this.d;
        lz7 lz7Var = (lz7) this.e;
        byte b = 1;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                hw5 hw5Var = lz7Var.b;
                return zz7Var.w().w(lz7Var.c, p28Var.g1());
            case 1:
                return new aqu(xfg.i(hvb.class, (y62) lz7Var.A.get(), c.class, (y62) lz7Var.C.get(), uad.class, (y62) lz7Var.D.get()));
            case 2:
                return new hz7(this, (byte) 0);
            case 3:
                return new zoe((oom) lz7Var.j.get(), (yvz) lz7Var.m.get(), (u2m) lz7Var.n.get(), (dte) p28Var.U9.get(), (ovk) lz7Var.o.get(), (tmb) lz7Var.r.get(), (vdb) lz7Var.s.get(), (her) lz7Var.u.get(), (bvv) lz7Var.w.get(), (vmz) lz7Var.x.get(), (szz) lz7Var.y.get());
            case 4:
                return new oom((dte) p28Var.U9.get(), (kpe) lz7Var.h.get(), (e1e) lz7Var.i.get(), (xmx) p28Var.J8.get());
            case 5:
                return new kpe((yif) p28Var.y7.get(), (bte) p28Var.v7.get());
            case 6:
                return new e1e((tfj) p28Var.D2.get());
            case 7:
                return new yvz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get(), (j6b) p28Var.r3.get(), (i1e) lz7Var.l.get());
            case 8:
                return new i1e((tfj) p28Var.D2.get(), (k1e) lz7Var.k.get());
            case 9:
                return new k1e((tfj) p28Var.D2.get());
            case 10:
                return new u2m((yif) p28Var.y7.get(), (bte) p28Var.v7.get(), (dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (xmx) p28Var.J8.get());
            case 11:
                return new ovk((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case 12:
                return new tmb((dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (s5a) lz7Var.p.get(), (ctx) p28Var.Mb.get(), (q9t) lz7Var.q.get());
            case 13:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case 14:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            case 15:
                return new vdb((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (s5a) lz7Var.p.get());
            case 16:
                return new her((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (xmx) p28Var.J8.get(), (f1e) lz7Var.t.get());
            case 17:
                return new f1e((tfj) p28Var.D2.get());
            case 18:
                return new bvv((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (g1e) lz7Var.v.get());
            case 19:
                return new g1e((tfj) p28Var.D2.get());
            case 20:
                return new vmz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get());
            case 21:
                return new szz((dte) p28Var.U9.get(), (s0o) p28Var.N3.get());
            case 22:
                return new hz7(this, b);
            case 23:
                return new g4i((yif) p28Var.y7.get());
            case 24:
                return new hz7(this, (byte) 2);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                pk5 pk5Var = lz7Var.d;
                p28 p28Var2 = lz7Var.e;
                return gzs.f(pk5Var, lz7Var.a(), lz7Var.d(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var2.c3.get(), lz7Var.d(), (o220) p28Var2.da.get(), (ky10) p28Var2.ka.get(), lz7Var.b(), (hz0) p28Var2.T2.get()), new g1t((ofy) p28Var2.c3.get(), lz7Var.d(), (ky10) p28Var2.ka.get(), lz7Var.b(), (hz0) p28Var2.T2.get()));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new fx7(this, (byte) 3);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new iz7(this);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                p28 p28Var3 = lz7Var.e;
                tq1 tq1VarH2 = p28Var3.h2();
                yif yifVar = (yif) p28Var3.y7.get();
                s0o s0oVar = (s0o) p28Var3.N3.get();
                ene eneVar = (ene) p28Var3.u4.get();
                zz7 zz7Var2 = lz7Var.f;
                ov9 ov9Var = new ov9(tq1VarH2, yifVar, s0oVar, eneVar, zz7Var2.v(), new plw((ozq) zz7Var2.e.u3.get()), (hz0) p28Var3.T2.get());
                p28 p28Var4 = lz7Var.e;
                return new ys00(ov9Var, new pl40((slw) p28Var4.K7.get(), (tfj) p28Var4.D2.get(), (hz0) p28Var4.T2.get()), (ti00) p28Var.r5.get(), (slw) p28Var.K7.get(), zz7Var.c(), (tfj) p28Var.D2.get(), p28Var.Y());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return SubscriptionManagementActivity.d;
            case 30:
                return new jz7(this);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new orr((ssr) lz7Var.M.get());
            case 32:
                return new ssr((jeu) p28Var.A9.get(), (z8t) lz7Var.L.get(), (zrr) p28Var.E9.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) lz7Var.K.get(), (yza) lz7Var.e.y4.get()));
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return t58.s((yct) p28Var.R4.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                ypu ypuVar = new ypu(b);
                xpu xpuVar = new xpu(b);
                fa faVar = (fa) p28Var.k7.get();
                p28 p28Var5 = lz7Var.e;
                return new crr(ypuVar, xpuVar, faVar, new zt9(p28Var5.B2(), (s9) p28Var5.V2.get(), (aqr) lz7Var.O.get()), (to6) p28Var.L2.get(), (io6) p28Var.x8.get(), (tfj) p28Var.D2.get(), (aqr) lz7Var.O.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new fwe((sma) lz7Var.Q.get(), (yza) p28Var.y4.get(), p28Var.W0(), (ofy) p28Var.c3.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return t58.g((yct) p28Var.R4.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new kz7(this);
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object c() {
        wz7 wz7Var = (wz7) this.d;
        byte b = 1;
        byte b2 = 3;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                return SubscriptionManagementActivity.d;
            case 1:
                return new sz7(this);
            case 2:
                return new zoe((oom) wz7Var.f.get(), (yvz) wz7Var.i.get(), (u2m) wz7Var.j.get(), (dte) p28Var.U9.get(), (ovk) wz7Var.k.get(), (tmb) wz7Var.n.get(), (vdb) wz7Var.o.get(), (her) wz7Var.q.get(), (bvv) wz7Var.s.get(), (vmz) wz7Var.t.get(), (szz) wz7Var.u.get());
            case 3:
                return new oom((dte) p28Var.U9.get(), (kpe) p28Var.kc.get(), (e1e) wz7Var.e.get(), (xmx) p28Var.J8.get());
            case 4:
                return new e1e((tfj) p28Var.D2.get());
            case 5:
                return new yvz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get(), (j6b) p28Var.r3.get(), (i1e) wz7Var.h.get());
            case 6:
                return new i1e((tfj) p28Var.D2.get(), (k1e) wz7Var.g.get());
            case 7:
                return new k1e((tfj) p28Var.D2.get());
            case 8:
                return new u2m((yif) p28Var.y7.get(), (bte) p28Var.v7.get(), (dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (xmx) p28Var.J8.get());
            case 9:
                return new ovk((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case 10:
                return new tmb((dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (s5a) wz7Var.l.get(), (ctx) p28Var.Mb.get(), (q9t) wz7Var.m.get());
            case 11:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case 12:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            case 13:
                return new vdb((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (s5a) wz7Var.l.get());
            case 14:
                return new her((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (xmx) p28Var.J8.get(), (f1e) wz7Var.p.get());
            case 15:
                return new f1e((tfj) p28Var.D2.get());
            case 16:
                return new bvv((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (g1e) wz7Var.r.get());
            case 17:
                return new g1e((tfj) p28Var.D2.get());
            case 18:
                return new vmz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get());
            case 19:
                return new szz((dte) p28Var.U9.get(), (s0o) p28Var.N3.get());
            case 20:
                return new orr((ssr) wz7Var.y.get());
            case 21:
                return new ssr((jeu) p28Var.A9.get(), (z8t) wz7Var.x.get(), (zrr) p28Var.E9.get());
            case 22:
                return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) wz7Var.w.get(), (yza) wz7Var.a.y4.get()));
            case 23:
                return t58.s((yct) p28Var.R4.get());
            case 24:
                ypu ypuVar = new ypu(b);
                xpu xpuVar = new xpu(b);
                fa faVar = (fa) p28Var.k7.get();
                p28 p28Var2 = wz7Var.a;
                return new crr(ypuVar, xpuVar, faVar, new zt9(p28Var2.B2(), (s9) p28Var2.V2.get(), (aqr) wz7Var.A.get()), (to6) p28Var.L2.get(), (io6) p28Var.x8.get(), (tfj) p28Var.D2.get(), (aqr) wz7Var.A.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new tz7(this);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                wde wdeVar = (wde) p28Var.Wa.get();
                zt9 zt9VarD0 = p28Var.d0();
                dor dorVar = wz7Var.E;
                p28 p28Var3 = wz7Var.a;
                return new blv(wdeVar, zt9VarD0, (yde) dorVar.get(), new x66((hgc) p28Var3.r3.get(), (byte) 3), new xcj((hz0) p28Var3.T2.get(), (byte) 3), (yif) p28Var.y7.get(), p28Var.o2(), (ofy) p28Var.c3.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new yde(p28Var.c0(), (wde) p28Var.Wa.get(), (ofy) p28Var.c3.get(), p28Var.K());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new vjv((ao6) p28Var.ha.get(), p28Var.s2(), (tfj) p28Var.D2.get(), p28Var.y(), (yif) p28Var.y7.get(), new xcj((hz0) wz7Var.a.T2.get(), (byte) 3), p28Var.o2());
            case 30:
                wde wdeVar2 = (wde) p28Var.Wa.get();
                zt9 zt9VarD1 = p28Var.d0();
                wz7Var.getClass();
                p28 p28Var4 = wz7Var.a;
                return new nz5(wdeVar2, zt9VarD1, new iee((ozq) p28Var4.u3.get()), p28Var.z(), (kpe) p28Var.kc.get(), (yif) p28Var.y7.get(), new vi((hz0) p28Var4.T2.get(), (byte) 1), new wv((hgc) p28Var4.r3.get(), (byte) 5), p28Var.b1(), p28Var.y(), (ao6) p28Var.ha.get(), (tfj) p28Var.D2.get(), (qlf) p28Var.z5.get(), p28Var.o2(), new x66((hgc) p28Var4.r3.get(), (byte) 3), (yde) wz7Var.E.get(), p28Var.K());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                y62 y62Var = (y62) wz7Var.J.get();
                y62 y62Var2 = (y62) wz7Var.L.get();
                y62 y62Var3 = (y62) wz7Var.M.get();
                y62 y62Var4 = (y62) wz7Var.N.get();
                y62 y62Var5 = (y62) wz7Var.O.get();
                szr.l(nrt.class, y62Var);
                szr.l(a8q.class, y62Var2);
                szr.l(myr.class, y62Var3);
                szr.l(hb30.class, y62Var4);
                szr.l(s5t.class, y62Var5);
                return new aqu(hqs.k(5, new Object[]{nrt.class, y62Var, a8q.class, y62Var2, myr.class, y62Var3, hb30.class, y62Var4, s5t.class, y62Var5}, null));
            case 32:
                return new uz7(this, (byte) 0);
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new roe((xst) p28Var.tb.get(), p28Var.M());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new uz7(this, b);
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new jo4(p28Var.x(), (io6) p28Var.M2.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new uz7(this, (byte) 2);
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new uz7(this, b2);
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new uz7(this, (byte) 4);
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                wz7Var.getClass();
                p28 p28Var5 = wz7Var.a;
                return new da2(new ige(new czj((ozq) p28Var5.u3.get()), (g830) wz7Var.S.get(), (baw) p28Var5.S8.get(), (s0o) p28Var5.N3.get()), sh5.o(p28Var), wz7Var.c(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var5.H5.get(), wz7Var.a(), (tfj) p28Var5.D2.get()));
            case 40:
                return new g830((yif) p28Var.y7.get(), (d2h) wz7Var.Q.get(), p28Var.W0(), (h2r) p28Var.s4.get(), wz7Var.d(), p28Var.h0(), (tf10) wz7Var.R.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 41:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), wz7Var.d());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new har(p28Var.e2(), new swf((ti00) ((lx7) this.e).c.r5.get()), (baw) p28Var.S8.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                p28 p28Var6 = wz7Var.a;
                p28 p28Var7 = wz7Var.a;
                return new ys00(new ov9(p28Var6.h2(), (yif) p28Var6.y7.get(), (s0o) p28Var6.N3.get(), (ene) p28Var6.u4.get(), new czj((ozq) p28Var7.u3.get()), new plw((ozq) p28Var6.u3.get()), (hz0) p28Var6.T2.get()), new pl40((slw) p28Var7.K7.get(), (tfj) p28Var7.D2.get(), (hz0) p28Var7.T2.get()), (ti00) p28Var.r5.get(), (slw) p28Var.K7.get(), wz7Var.c(), (tfj) p28Var.D2.get(), p28Var.Y());
            case 44:
                return new vz7(this);
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object d() {
        xy7 xy7Var = (xy7) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new aqu(xfg.i(hvb.class, (y62) xy7Var.x.get(), c.class, (y62) xy7Var.z.get(), uad.class, (y62) xy7Var.A.get()));
            case 1:
                return new a08(this, (byte) 0);
            case 2:
                return new zoe((oom) xy7Var.f.get(), (yvz) xy7Var.i.get(), (u2m) xy7Var.j.get(), (dte) p28Var.U9.get(), (ovk) xy7Var.k.get(), (tmb) xy7Var.n.get(), (vdb) xy7Var.o.get(), (her) xy7Var.q.get(), (bvv) xy7Var.s.get(), (vmz) ((dor) xy7Var.t).get(), (szz) ((dor) xy7Var.v).get());
            case 3:
                return new oom((dte) p28Var.U9.get(), (kpe) xy7Var.d.get(), (e1e) xy7Var.e.get(), (xmx) p28Var.J8.get());
            case 4:
                return new kpe((yif) p28Var.y7.get(), (bte) p28Var.v7.get());
            case 5:
                return new e1e((tfj) p28Var.D2.get());
            case 6:
                return new yvz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get(), (j6b) p28Var.r3.get(), (i1e) xy7Var.h.get());
            case 7:
                return new i1e((tfj) p28Var.D2.get(), (k1e) xy7Var.g.get());
            case 8:
                return new k1e((tfj) p28Var.D2.get());
            case 9:
                return new u2m((yif) p28Var.y7.get(), (bte) p28Var.v7.get(), (dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (xmx) p28Var.J8.get());
            case 10:
                return new ovk((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case 11:
                return new tmb((dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (s5a) xy7Var.l.get(), (ctx) p28Var.Mb.get(), (q9t) xy7Var.m.get());
            case 12:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case 13:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            case 14:
                return new vdb((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (s5a) xy7Var.l.get());
            case 15:
                return new her((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (xmx) p28Var.J8.get(), (f1e) xy7Var.p.get());
            case 16:
                return new f1e((tfj) p28Var.D2.get());
            case 17:
                return new bvv((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (g1e) xy7Var.r.get());
            case 18:
                return new g1e((tfj) p28Var.D2.get());
            case 19:
                return new vmz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get());
            case 20:
                return new szz((dte) p28Var.U9.get(), (s0o) p28Var.N3.get());
            case 21:
                return new a08(this, (byte) 1);
            case 22:
                return new g4i((yif) p28Var.y7.get());
            case 23:
                return new a08(this, (byte) 2);
            case 24:
                return new ob3();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new fx7(this, (byte) 4);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object e() {
        y08 y08Var = (y08) this.d;
        d18 d18Var = (d18) this.e;
        byte b = 1;
        byte b2 = 4;
        String str = null;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                y08 y08Var2 = (y08) d18Var.G;
                y62 y62Var = (y62) y08Var2.U2.get();
                y62 y62Var2 = (y62) y08Var2.W2.get();
                y62 y62Var3 = (y62) d18Var.g.get();
                y62 y62Var4 = (y62) d18Var.h.get();
                szr.l(a.class, y62Var);
                szr.l(uad.class, y62Var2);
                szr.l(erq.class, y62Var3);
                szr.l(boq.class, y62Var4);
                return new aqu(hqs.k(4, new Object[]{a.class, y62Var, uad.class, y62Var2, erq.class, y62Var3, boq.class, y62Var4}, null));
            case 1:
                return new z08(this, (byte) 0);
            case 2:
                sfk sfkVar = (sfk) p28Var.E5.get();
                q0b q0bVar = tvu.b;
                cn3.D(q0bVar);
                sfkVar.getClass();
                tab tabVar = new tab();
                tabVar.b = sfkVar;
                tabVar.c = q0bVar;
                return new wre(tabVar, (mme) p28Var.Zb.get(), (ure) p28Var.ac.get());
            case 3:
                return new rmq((io6) p28Var.l3.get(), p28Var.J1());
            case 4:
                return new z08(this, b);
            case 5:
                pk5 pk5Var = d18Var.c;
                p28 p28Var2 = d18Var.d;
                return gzs.f(pk5Var, d18Var.a(), d18Var.g(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var2.c3.get(), d18Var.g(), (o220) p28Var2.da.get(), (ky10) p28Var2.ka.get(), d18Var.b(), (hz0) p28Var2.T2.get()), new g1t((ofy) p28Var2.c3.get(), d18Var.g(), (ky10) p28Var2.ka.get(), d18Var.b(), (hz0) p28Var2.T2.get()));
            case 6:
                Object obj = d18Var.E;
                NavigatorComposeFragment navigatorComposeFragment = (NavigatorComposeFragment) d18Var.F;
                g0r g0rVar = (g0r) p28Var.A2.get();
                gwp gwpVar = new gwp((ozq) d18Var.d.u3.get());
                phm phmVarF = d18Var.f();
                g0rVar.getClass();
                swp swpVarW = phmVarF.w(navigatorComposeFragment, gwpVar);
                Context contextRequireContext = navigatorComposeFragment.requireContext();
                contextRequireContext.getClass();
                String string = contextRequireContext.getString(R.string.notification_permission_title);
                return new nhf(swpVarW, new vyr(string, sh5.p(contextRequireContext, R.string.navigator_notification_permission_description, string), str, 12), new aq8("android.permission.POST_NOTIFICATIONS", xl6.d, g0rVar));
            case 7:
                d18Var.getClass();
                y08 y08Var3 = (y08) d18Var.G;
                p28 p28Var3 = d18Var.d;
                return new da2(new ige(new czj((ozq) p28Var3.u3.get()), (g830) y08Var3.A1.get(), (baw) p28Var3.S8.get(), (s0o) p28Var3.N3.get()), sh5.o(p28Var), new ftg(p28Var3.i1(), (v1k) p28Var3.s5.get(), p28Var3.G(), p28Var3.P(), d18Var.c(), (mgm) y08Var3.f3.get()), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var3.H5.get(), d18Var.c(), (tfj) p28Var3.D2.get()));
            case 8:
                return SubscriptionManagementActivity.d;
            case 9:
                return new a18(this);
            case 10:
                return new orr((ssr) d18Var.n.get());
            case 11:
                return new ssr((jeu) p28Var.A9.get(), (z8t) d18Var.m.get(), (zrr) p28Var.E9.get());
            case 12:
                return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) d18Var.l.get(), (yza) d18Var.d.y4.get()));
            case 13:
                return t58.s((yct) p28Var.R4.get());
            case 14:
                ypu ypuVar = new ypu(b);
                xpu xpuVar = new xpu(b);
                fa faVar = (fa) p28Var.k7.get();
                p28 p28Var4 = d18Var.d;
                return new crr(ypuVar, xpuVar, faVar, new zt9(p28Var4.B2(), (s9) p28Var4.V2.get(), (aqr) ((kx7) d18Var.P).get()), (to6) p28Var.L2.get(), (io6) p28Var.x8.get(), (tfj) p28Var.D2.get(), (aqr) ((kx7) d18Var.P).get());
            case 15:
                return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
            case 16:
                return new fwe((sma) d18Var.o.get(), (yza) p28Var.y4.get(), p28Var.W0(), (ofy) p28Var.c3.get());
            case 17:
                return t58.g((yct) p28Var.R4.get());
            case 18:
                return new b18(this);
            case 19:
                return new c18(this);
            case 20:
                gsv gsvVar = y08Var.h;
                upv upvVar = (upv) d18Var.s.get();
                yza yzaVar = (yza) p28Var.y4.get();
                n030 n030VarL = p28Var.L();
                ofy ofyVar = (ofy) p28Var.c3.get();
                upvVar.getClass();
                yzaVar.getClass();
                ofyVar.getClass();
                return new wy20(upvVar, yzaVar, n030VarL, ofyVar);
            case 21:
                gsv gsvVar2 = y08Var.h;
                return (upv) rr4.e((yct) p28Var.R4.get(), upv.class);
            case 22:
                return new nlo(p28Var.c.b);
            case 23:
                return new iz20((rp5) d18Var.w.get(), (jp5) d18Var.x.get(), (fq5) d18Var.y.get(), (z48) d18Var.z.get(), (p48) d18Var.A.get(), (urx) d18Var.B.get(), (wws) d18Var.C.get(), (pqh) d18Var.D.get());
            case 24:
                return new rp5(new fn3(d18Var.d.c.b), p28Var.L(), (yfy) d18Var.v.get(), (Resources) p28Var.J2.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new yfy(p28Var.L());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new jp5(new fn3(d18Var.d.c.b), p28Var.L(), (ofy) p28Var.c3.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new fq5((ofy) p28Var.c3.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new z48((yfy) d18Var.v.get(), p28Var.L());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new p48();
            case 30:
                return new urx((nlo) d18Var.u.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new wws((s9) p28Var.V2.get());
            case 32:
                return new pqh((g4y) p28Var.I3.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new v2a(new vwh(y08Var.f(), b2), (w2a) y08Var.p2.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new q6f(p28Var.L(), (ofy) p28Var.c3.get(), (w2a) y08Var.p2.get(), new vwh(y08Var.f(), b2));
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new fx7(this, (byte) 5);
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object f() {
        oe0 oe0Var;
        y supportFragmentManager;
        qy7 qy7Var = (qy7) this.d;
        yy7 yy7Var = (yy7) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new aqu(xfg.h(l85.class, (y62) yy7Var.k.get()));
            case 1:
                return new vx7(this, (byte) 8);
            case 2:
                Object obj = yy7Var.E;
                return new knc();
            case 3:
                p28 p28Var2 = yy7Var.e;
                coc cocVar = (coc) p28Var2.Ba.get();
                cdr cdrVar = new cdr((coc) p28Var2.Ba.get(), new rlc(new slc()), (yza) p28Var2.y4.get());
                hm2 hm2VarK = p28Var2.k();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                ov9 ov9Var = new ov9(cocVar, cdrVar, hm2VarK, q0bVar, new rlc(new slc()), (to6) p28Var2.L2.get(), new tab((haj) p28Var2.V6.get(), (egd) p28Var2.h9.get()));
                s0o s0oVar = (s0o) p28Var.N3.get();
                af0 af0Var = (af0) yy7Var.h.get();
                p28 p28Var3 = yy7Var.e;
                return new imc(ov9Var, s0oVar, af0Var, new tab((hz0) p28Var3.T2.get(), (a5j) p28Var3.Ca.get()), (ene) p28Var.u4.get(), (tfj) p28Var.D2.get());
            case 4:
                Object obj2 = yy7Var.F;
                CommunityFeedConfiguration communityFeedConfiguration = (CommunityFeedConfiguration) yy7Var.g.get();
                communityFeedConfiguration.getClass();
                af0 af0VarA = zic.a(communityFeedConfiguration);
                cn3.D(af0VarA);
                return af0VarA;
            case 5:
                Object obj3 = yy7Var.G;
                return ta20.A((PagedCommunityFeedFragment) yy7Var.H);
            case 6:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 7:
                Object obj4 = yy7Var.G;
                wvh wvhVarA = il9.a(yy7Var.g);
                wvhVarA.getClass();
                CommunityFeedConfiguration communityFeedConfiguration2 = (CommunityFeedConfiguration) wvhVarA.get();
                if (communityFeedConfiguration2 != null) {
                    if (communityFeedConfiguration2 instanceof CommunityFeedConfiguration.Local) {
                        oe0Var = oe0.LocationFeed;
                    } else if (communityFeedConfiguration2 instanceof CommunityFeedConfiguration.ProfileFeed) {
                        oe0Var = oe0.ThirdPartyProfile;
                    } else if (communityFeedConfiguration2 instanceof CommunityFeedConfiguration.Single) {
                        oe0Var = oe0.IndividualFeedPost;
                    } else if (communityFeedConfiguration2 instanceof CommunityFeedConfiguration.Timeline) {
                        oe0Var = oe0.FollowingFeed;
                    } else if (communityFeedConfiguration2 instanceof CommunityFeedConfiguration.MyFeed) {
                        oe0Var = oe0.Unknown;
                    }
                    cn3.D(oe0Var);
                    return oe0Var;
                }
                k530.a();
                return null;
            case 8:
                return new g2q(p28Var.m1(), (io6) p28Var.M2.get());
            case 9:
                us5 us5Var = (us5) yy7Var.J;
                p28 p28Var4 = yy7Var.e;
                return t58.j(us5Var, (BaseFragment) yy7Var.m.get(), new pic((lnc) ((qy7) yy7Var.K).H1.get(), (knc) yy7Var.f.get(), new hys((xhu) p28Var4.h3.get(), (io6) p28Var4.M2.get(), (ofy) p28Var4.c3.get())), (ygz) yy7Var.t.get(), new ijc(yy7Var.f(), (wic) p28Var4.Ia.get()), yy7Var.f(), (jb6) yy7Var.A.get(), (prj) yy7Var.w.get(), (b95) qy7Var.G1.get(), (yjc) yy7Var.B.get(), (wic) p28Var.Ia.get(), (hz0) p28Var.T2.get(), (ofw) yy7Var.C.get(), new joc((hz0) p28Var4.T2.get(), (b01) p28Var4.Ea.get(), (Gson) p28Var4.M0.get()), (rz0) p28Var.Ha.get(), (b0s) p28Var.Na.get(), (ae0) yy7Var.D.get(), (if0) yy7Var.P.get(), (af0) yy7Var.h.get(), (CommunityFeedConfiguration) yy7Var.g.get(), (b55) qy7Var.B.get(), (tnc) yy7Var.R.get(), (yle) qy7Var.E1.get(), (mlw) p28Var.H5.get());
            case 10:
                Object obj5 = yy7Var.G;
                return (PagedCommunityFeedFragment) yy7Var.H;
            case 11:
                Object obj6 = yy7Var.E;
                mk1 mk1Var = (mk1) ((qy7) yy7Var.K).I1.get();
                p28 p28Var5 = yy7Var.e;
                return new g23(mk1Var, (hn) p28Var5.P6.get(), (BaseFragment) yy7Var.m.get(), (jiu) ((kx7) yy7Var.N).get(), (da2) ((kx7) yy7Var.O).get(), (s7s) p28Var5.d7.get());
            case 12:
                pk5 pk5Var = yy7Var.c;
                p28 p28Var6 = yy7Var.e;
                return gzs.f(pk5Var, yy7Var.a(), yy7Var.i(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var6.c3.get(), yy7Var.i(), (o220) p28Var6.da.get(), (ky10) p28Var6.ka.get(), yy7Var.b(), (hz0) p28Var6.T2.get()), new g1t((ofy) p28Var6.c3.get(), yy7Var.i(), (ky10) p28Var6.ka.get(), yy7Var.b(), (hz0) p28Var6.T2.get()));
            case 13:
                yy7Var.getClass();
                p28 p28Var7 = yy7Var.e;
                return new da2(new ige(new czj((ozq) p28Var7.u3.get()), (g830) yy7Var.p.get(), (baw) p28Var7.S8.get(), (s0o) p28Var7.N3.get()), sh5.o(p28Var), new ftg(p28Var7.i1(), (v1k) p28Var7.s5.get(), p28Var7.G(), p28Var7.P(), yy7Var.d(), (mgm) p28Var7.p8.get()), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var7.H5.get(), yy7Var.d(), (tfj) p28Var7.D2.get()));
            case 14:
                return new g830((yif) p28Var.y7.get(), (d2h) yy7Var.n.get(), p28Var.W0(), (h2r) p28Var.s4.get(), yy7Var.h(), p28Var.h0(), (tf10) yy7Var.o.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 15:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), yy7Var.h());
            case 16:
                return new wde((io6) p28Var.M2.get(), (yza) p28Var.y4.get(), (s9) p28Var.V2.get(), p28Var.A0(), (ofy) p28Var.c3.get(), (yov) yy7Var.q.get(), (zov) yy7Var.r.get(), (w4u) p28Var.ga.get(), (Gson) p28Var.F3.get());
            case 17:
                return t58.q(p28Var.l0, (yct) p28Var.P3.get());
            case 18:
                return t58.r(p28Var.l0, (yct) p28Var.R4.get());
            case 19:
                Object obj7 = yy7Var.G;
                return (PagedCommunityFeedFragment) yy7Var.H;
            case 20:
                Object obj8 = yy7Var.E;
                mk1 mk1Var2 = (mk1) ((qy7) yy7Var.K).I1.get();
                p28 p28Var8 = yy7Var.e;
                hn hnVar = (hn) p28Var8.P6.get();
                Fragment fragment = (Fragment) yy7Var.u.get();
                b23 b23Var = (b23) yy7Var.v.get();
                hz0 hz0Var = (hz0) p28Var8.T2.get();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                return new e23(mk1Var2, hnVar, fragment, b23Var, hz0Var, gifVar, q0bVar2, (jiu) ((kx7) yy7Var.N).get(), (s7s) p28Var8.d7.get(), (da2) ((kx7) yy7Var.O).get(), (s9) p28Var8.V2.get());
            case 21:
                dwx dwxVar = p28Var.n;
                sfk sfkVar = (sfk) p28Var.E5.get();
                sfkVar.getClass();
                return sfkVar;
            case 22:
                Object obj9 = yy7Var.E;
                jpi jpiVar = (jpi) p28Var.a6.get();
                jpiVar.getClass();
                return jpiVar;
            case 23:
                Object obj10 = yy7Var.E;
                zyj zyjVar = (zyj) yy7Var.z.get();
                zyjVar.getClass();
                return new jb6(zyjVar.l);
            case 24:
                return t58.m((bkc) yy7Var.E, (m7i) yy7Var.y.get(), (hm2) p28Var.U2.get(), (sfk) p28Var.E5.get(), (cgn) p28Var.Y4.get(), (v1k) p28Var.s5.get(), (j1k) p28Var.f5.get(), p28Var.f0());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj11 = yy7Var.E;
                BaseFragment baseFragment = (BaseFragment) yy7Var.m.get();
                baseFragment.getClass();
                m7i lifecycle = baseFragment.getLifecycle();
                lifecycle.getClass();
                return lifecycle;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return t58.h((bkc) yy7Var.E, (BaseFragment) yy7Var.m.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ofw((hz0) p28Var.T2.get(), (rz0) p28Var.Ha.get(), (hm2) p28Var.k3.get(), (a5j) p28Var.Ca.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return t58.l((xic) yy7Var.F, (CommunityFeedConfiguration) yy7Var.g.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return t58.i((bkc) yy7Var.E, (CommunityFeedConfiguration) yy7Var.g.get());
            case 30:
                bkc bkcVar = (bkc) yy7Var.E;
                BaseFragment baseFragment2 = (BaseFragment) yy7Var.m.get();
                p28 p28Var9 = yy7Var.e;
                return t58.k(bkcVar, baseFragment2, new hys((nq00) p28Var9.Oa.get(), (s0o) p28Var9.N3.get(), (io6) p28Var9.M2.get()), (pnc) yy7Var.Q.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                Object obj12 = yy7Var.E;
                return new pnc();
            case 32:
                bkc bkcVar2 = (bkc) yy7Var.E;
                BaseFragment baseFragment3 = (BaseFragment) yy7Var.m.get();
                dor dorVar = yy7Var.S;
                z85 z85Var = (z85) yy7Var.T.get();
                io6 io6Var = (io6) yy7Var.e.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                return t58.b(bkcVar2, baseFragment3, dorVar, z85Var, new l75(io6Var, firebaseCrashlytics, (byte) 0), (io6) p28Var.M2.get(), (eyv) yy7Var.U.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                Object obj13 = yy7Var.E;
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                yle yleVar = (yle) qy7Var.E1.get();
                hz0Var2.getClass();
                return new gv10(hz0Var2, yleVar);
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new eyv((ozq) p28Var.u3.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                Object obj14 = yy7Var.G;
                j16 j16Var = new j16((y) yy7Var.W.get());
                zz5 zz5Var = (zz5) yy7Var.j.get();
                zz5Var.getClass();
                return new yqh(j16Var, zz5Var);
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                Object obj15 = yy7Var.G;
                Fragment fragment2 = (Fragment) yy7Var.u.get();
                fragment2.getClass();
                q activity = fragment2.getActivity();
                if (activity != null && (supportFragmentManager = activity.getSupportFragmentManager()) != null) {
                    return supportFragmentManager;
                }
                y parentFragmentManager = fragment2.getParentFragmentManager();
                parentFragmentManager.getClass();
                return parentFragmentManager;
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                Object obj16 = yy7Var.E;
                ((BaseFragment) yy7Var.m.get()).getClass();
                return new akc();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object g() {
        w18 w18Var = (w18) this.d;
        xe7 xe7Var = (xe7) this.e;
        p28 p28Var = (p28) xe7Var.d;
        p28 p28Var2 = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                nv5 nv5Var = new nv5();
                ti00 ti00Var = (ti00) p28Var2.r5.get();
                g0r g0rVar = (g0r) p28Var2.A2.get();
                io6 io6Var = (io6) p28Var2.M2.get();
                hz0 hz0Var = (hz0) p28Var2.T2.get();
                dor dorVar = w18Var.I;
                p28 p28Var3 = w18Var.f;
                i3t i3tVar = (i3t) dorVar.get();
                w18 w18Var2 = (w18) xe7Var.e;
                return new dfs(nv5Var, ti00Var, g0rVar, io6Var, hz0Var, i3tVar, e00.g(w18Var2.b, il9.a(w18Var2.J), (i710) p28Var.k6.get(), (zz5) w18Var2.K.get()), (nxe) p28Var2.w9.get(), (sfk) p28Var2.E5.get(), (k8r) p28Var2.b6.get(), (ofy) p28Var2.c3.get(), new e0t(), new a64((s9) p28Var3.V2.get()), (vyx) p28Var2.W3.get(), (ete) w18Var.L.get(), (s0o) p28Var2.N3.get(), (xte) w18Var.M.get(), new p9b((s9) p28Var3.V2.get(), p28Var3.c.b), w18Var.c(), new zt9(p28Var3.u(), new qd4((hz0) p28Var3.T2.get(), (byte) 0)), p28Var2.z2(), new hys((yif) p28Var3.y7.get(), p28Var3.z2(), (s0o) p28Var3.N3.get()));
            case 1:
                return new gt20(new kmu((byte) 9), new p8b((hz0) p28Var.T2.get(), (byte) 4), new tnt((nq00) p28Var.Oa.get(), (s0o) p28Var.N3.get(), (io6) p28Var.M2.get()), (s0o) p28Var2.N3.get(), (xk9) ((dor) xe7Var.g).get());
            case 2:
                return new xk9((hm2) p28Var2.k3.get(), (sfk) p28Var2.E5.get());
            case 3:
                return new df();
            case 4:
                return new fhf(xe7Var.o().w((RecordingDetailFragment) xe7Var.c, p28Var2.a()), new vo5());
            case 5:
                return new da2(new ige(new czj((ozq) p28Var.u3.get()), (g830) ((dor) xe7Var.m).get(), (baw) p28Var.S8.get(), (s0o) p28Var.N3.get()), sh5.o(p28Var2), new ftg(p28Var.i1(), (v1k) p28Var.s5.get(), p28Var.G(), p28Var.P(), xe7Var.b(), (mgm) p28Var.p8.get()), (yif) p28Var2.y7.get(), p28Var2.Y(), new qhf((mlw) p28Var.H5.get(), xe7Var.b(), (tfj) p28Var.D2.get()));
            case 6:
                return new g830((yif) p28Var2.y7.get(), (d2h) ((dor) xe7Var.k).get(), p28Var2.W0(), (h2r) p28Var2.s4.get(), xe7Var.h(), p28Var2.h0(), (tf10) ((dor) xe7Var.l).get(), (hz0) p28Var2.T2.get(), p28Var2.Q(), (yza) p28Var2.y4.get(), (ofy) p28Var2.c3.get(), (g4y) p28Var2.I3.get(), (vk2) p28Var2.t4.get(), (j6b) p28Var2.r3.get(), (io6) p28Var2.M2.get());
            case 7:
                return new d2h((h2r) p28Var2.s4.get(), (s9) p28Var2.V2.get(), (j6b) p28Var2.r3.get(), xe7Var.h());
            case 8:
                return new fx7(this, (byte) 6);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object h() {
        sx7 sx7Var = (sx7) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = sx7Var.d;
                p28 p28Var3 = sx7Var.d;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) sx7Var.e.get(), (tfa) sx7Var.f.get(), (lna) sx7Var.g.get(), (wca) sx7Var.h.get(), (nga) sx7Var.i.get()), new zdk((yza) p28Var3.y4.get(), (sda) sx7Var.j.get(), (uma) sx7Var.k.get(), (cna) sx7Var.l.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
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
                return new ihs((eit) sx7Var.m.get(), (shs) sx7Var.n.get());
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
                return new net((ucs) sx7Var.o.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = sx7Var.p;
                p28 p28Var4 = sx7Var.d;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) sx7Var.q.get(), (u8y) sx7Var.r.get(), (r6y) sx7Var.s.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) sx7Var.t.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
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
                return new aqu(xfg.h(p1w.class, (y62) sx7Var.P.get()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new vx7(this, (byte) 11);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dor dorVar2 = sx7Var.u;
                p28 p28Var5 = sx7Var.d;
                zd8 zd8Var = (zd8) dorVar2.get();
                tyk tykVar = (tyk) sx7Var.v.get();
                v8k v8kVar = (v8k) sx7Var.w.get();
                e89 e89Var = (e89) sx7Var.x.get();
                Context context = p28Var5.c.b;
                ki8 ki8Var = new ki8((hgc) p28Var5.r3.get(), (byte) 1);
                dz2 dz2Var = new dz2((j6b) p28Var5.r3.get(), (byte) 5);
                d1a d1aVar = (d1a) sx7Var.y.get();
                ez6 ez6Var = new ez6((hgc) p28Var5.r3.get(), (byte) 7);
                tfz tfzVar = (tfz) sx7Var.z.get();
                wv wvVar = new wv((hgc) p28Var5.r3.get(), (byte) 8);
                hyw hywVar = (hyw) sx7Var.A.get();
                d1aVar.getClass();
                tfzVar.getClass();
                hywVar.getClass();
                m45 m45Var = new m45();
                m45Var.b = context;
                m45Var.c = ki8Var;
                m45Var.d = dz2Var;
                m45Var.e = d1aVar;
                m45Var.f = ez6Var;
                m45Var.g = tfzVar;
                m45Var.h = wvVar;
                m45Var.i = hywVar;
                return new x1w(zd8Var, tykVar, v8kVar, e89Var, m45Var, new qf4((hgc) p28Var5.r3.get(), (byte) 1), new wv((hgc) p28Var5.r3.get(), (byte) 7));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new zd8();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new tyk(p28Var.L());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new v8k(p28Var.c.b);
            case 30:
                return new e89(p28Var.c.b);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new d1a(p28Var.L(), (tyk) sx7Var.v.get(), (io6) p28Var.l3.get());
            case 32:
                return new tfz((zd8) sx7Var.u.get(), (tyk) sx7Var.v.get(), (ti00) p28Var.r5.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new hyw(p28Var.L());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new re1(new tab((axt) sx7Var.S.get(), (s0u) sx7Var.J.get()));
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new axt();
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new s0u();
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new ft3(kf60.B(p28Var.c.b));
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new i1t((io6) p28Var.M2.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new twk((hz0) p28Var.T2.get());
            case 40:
                return new n4i((yif) p28Var.y7.get(), (kpe) p28Var.kc.get(), (dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object i() {
        d28 d28Var = (d28) this.d;
        m28 m28Var = (m28) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                chg chgVar = new chg((byte) 29);
                p28 p28Var2 = m28Var.h;
                return new aqu(xfg.g(la5.class, new vx7(new la5(chgVar, new anc((coc) p28Var2.Ba.get(), (yza) p28Var2.y4.get()), new ox50((Object) m28Var.k, (byte) 14), (i710) p28Var2.k6.get(), (hz0) p28Var2.T2.get(), e00.g(m28Var.b, il9.a(m28Var.l), (i710) m28Var.h.k6.get(), (zz5) m28Var.m.get())), (byte) 19), oew.class, (y62) m28Var.o.get()));
            case 1:
                return new u35(m28Var.j);
            case 2:
                coc cocVar = (coc) p28Var.Ba.get();
                yza yzaVar = (yza) p28Var.y4.get();
                m28Var.getClass();
                return new w25(cocVar, new rlc(new slc()), yzaVar);
            case 3:
                eew eewVar = m28Var.c;
                oe0 oe0Var = oe0.IndividualFeedPost;
                cn3.D(oe0Var);
                return oe0Var;
            case 4:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 5:
                return new vx7(this, (byte) 12);
            case 6:
                bkc bkcVar = m28Var.d;
                return new knc();
            case 7:
                us5 us5Var = m28Var.e;
                p28 p28Var3 = m28Var.h;
                return t58.j(us5Var, (BaseFragment) m28Var.q.get(), new pic((lnc) m28Var.i.t.get(), (knc) m28Var.n.get(), new hys((xhu) p28Var3.h3.get(), (io6) p28Var3.M2.get(), (ofy) p28Var3.c3.get())), (ygz) m28Var.w.get(), new ijc(m28Var.d(), (wic) p28Var3.Ia.get()), m28Var.d(), (jb6) m28Var.D.get(), (prj) m28Var.z.get(), (b95) d28Var.u.get(), (yjc) m28Var.E.get(), (wic) p28Var.Ia.get(), (hz0) p28Var.T2.get(), (ofw) m28Var.F.get(), new joc((hz0) p28Var3.T2.get(), (b01) p28Var3.Ea.get(), (Gson) p28Var3.M0.get()), (rz0) p28Var.Ha.get(), (b0s) p28Var.Na.get(), (ae0) m28Var.G.get(), (if0) m28Var.I.get(), (af0) m28Var.J.get(), (CommunityFeedConfiguration) m28Var.H.get(), (b55) d28Var.s.get(), (tnc) m28Var.L.get(), (yle) m28Var.M.get(), (mlw) p28Var.H5.get());
            case 8:
                eew eewVar2 = m28Var.c;
                return m28Var.f;
            case 9:
                bkc bkcVar2 = m28Var.d;
                mk1 mk1Var = (mk1) m28Var.i.r.get();
                p28 p28Var4 = m28Var.h;
                return new g23(mk1Var, (hn) p28Var4.P6.get(), (BaseFragment) m28Var.q.get(), (jiu) m28Var.r.get(), (da2) m28Var.v.get(), (s7s) p28Var4.d7.get());
            case 10:
                pk5 pk5Var = m28Var.g;
                p28 p28Var5 = m28Var.h;
                return gzs.f(pk5Var, m28Var.a(), m28Var.f(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var5.c3.get(), m28Var.f(), (o220) p28Var5.da.get(), (ky10) p28Var5.ka.get(), m28Var.b(), (hz0) p28Var5.T2.get()), new g1t((ofy) p28Var5.c3.get(), m28Var.f(), (ky10) p28Var5.ka.get(), m28Var.b(), (hz0) p28Var5.T2.get()));
            case 11:
                m28Var.getClass();
                p28 p28Var6 = m28Var.h;
                return new da2(new ige(new czj((ozq) p28Var6.u3.get()), (g830) m28Var.u.get(), (baw) p28Var6.S8.get(), (s0o) p28Var6.N3.get()), sh5.o(p28Var), new ftg(p28Var6.i1(), (v1k) p28Var6.s5.get(), p28Var6.G(), p28Var6.P(), m28Var.c(), (mgm) p28Var6.p8.get()), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var6.H5.get(), m28Var.c(), (tfj) p28Var6.D2.get()));
            case 12:
                return new g830((yif) p28Var.y7.get(), (d2h) m28Var.s.get(), p28Var.W0(), (h2r) p28Var.s4.get(), m28Var.e(), p28Var.h0(), (tf10) m28Var.t.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 13:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), m28Var.e());
            case 14:
                eew eewVar3 = m28Var.c;
                return m28Var.f;
            case 15:
                bkc bkcVar3 = m28Var.d;
                mk1 mk1Var2 = (mk1) m28Var.i.r.get();
                p28 p28Var7 = m28Var.h;
                hn hnVar = (hn) p28Var7.P6.get();
                Fragment fragment = (Fragment) m28Var.x.get();
                b23 b23Var = (b23) m28Var.y.get();
                hz0 hz0Var = (hz0) p28Var7.T2.get();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                return new e23(mk1Var2, hnVar, fragment, b23Var, hz0Var, gifVar, q0bVar, (jiu) m28Var.r.get(), (s7s) p28Var7.d7.get(), (da2) m28Var.v.get(), (s9) p28Var7.V2.get());
            case 16:
                dwx dwxVar = p28Var.n;
                sfk sfkVar = (sfk) p28Var.E5.get();
                sfkVar.getClass();
                return sfkVar;
            case 17:
                bkc bkcVar4 = m28Var.d;
                jpi jpiVar = (jpi) p28Var.a6.get();
                jpiVar.getClass();
                return jpiVar;
            case 18:
                bkc bkcVar5 = m28Var.d;
                zyj zyjVar = (zyj) m28Var.C.get();
                zyjVar.getClass();
                return new jb6(zyjVar.l);
            case 19:
                return t58.m(m28Var.d, (m7i) m28Var.B.get(), (hm2) p28Var.U2.get(), (sfk) p28Var.E5.get(), (cgn) p28Var.Y4.get(), (v1k) p28Var.s5.get(), (j1k) p28Var.f5.get(), p28Var.f0());
            case 20:
                bkc bkcVar6 = m28Var.d;
                BaseFragment baseFragment = (BaseFragment) m28Var.q.get();
                baseFragment.getClass();
                m7i lifecycle = baseFragment.getLifecycle();
                lifecycle.getClass();
                return lifecycle;
            case 21:
                return t58.h(m28Var.d, (BaseFragment) m28Var.q.get());
            case 22:
                return new ofw((hz0) p28Var.T2.get(), (rz0) p28Var.Ha.get(), (hm2) p28Var.k3.get(), (a5j) p28Var.Ca.get());
            case 23:
                eew eewVar4 = m28Var.c;
                ae0 ae0Var = ae0.CommunityTabFeedView;
                cn3.D(ae0Var);
                return ae0Var;
            case 24:
                return t58.i(m28Var.d, (CommunityFeedConfiguration) m28Var.H.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                eew eewVar5 = m28Var.c;
                return m28Var.f.f0();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                eew eewVar6 = m28Var.c;
                af0 af0Var = m28Var.f.f0().c ? af0.IndividualFirstPartyPost : af0.IndividualThirdPartyPost;
                cn3.D(af0Var);
                return af0Var;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                bkc bkcVar7 = m28Var.d;
                BaseFragment baseFragment2 = (BaseFragment) m28Var.q.get();
                p28 p28Var8 = m28Var.h;
                return t58.k(bkcVar7, baseFragment2, new hys((nq00) p28Var8.Oa.get(), (s0o) p28Var8.N3.get(), (io6) p28Var8.M2.get()), (pnc) m28Var.K.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                bkc bkcVar8 = m28Var.d;
                return new pnc();
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new yle((ki) p28Var.P2.get());
            case 30:
                eew eewVar7 = m28Var.c;
                l8i l8iVar = (l8i) m28Var.O.get();
                io6 io6Var = (io6) m28Var.h.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                l75 l75Var = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                l8iVar.getClass();
                return new o35(l8iVar, l75Var);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                eew eewVar8 = m28Var.c;
                return m28Var.f;
            case 32:
                return new eyv((ozq) p28Var.u3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object j() {
        xz7 xz7Var = (xz7) this.e;
        byte b = 2;
        byte b2 = 1;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                lce lceVar = (lce) ((tx7) this.d).g.get();
                kpe kpeVar = (kpe) p28Var.kc.get();
                lceVar.getClass();
                kpeVar.getClass();
                return new z9e(lceVar, kpeVar);
            case 1:
                return new c8z((x8z) xz7Var.h.get(), (a8z) xz7Var.g.get(), (m8z) xz7Var.j.get());
            case 2:
                Object obj = xz7Var.w;
                a8z a8zVar = (a8z) xz7Var.g.get();
                to6 to6Var = (to6) p28Var.L2.get();
                a8zVar.getClass();
                to6Var.getClass();
                return new x8z(a8zVar, to6Var);
            case 3:
                Object obj2 = xz7Var.w;
                Application applicationB = kf60.B(p28Var.c.b);
                dce dceVar = (dce) xz7Var.d.get();
                n030 n030VarL = p28Var.L();
                k6q k6qVar = (k6q) xz7Var.f.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                to6 to6Var2 = (to6) p28Var.L2.get();
                dceVar.getClass();
                k6qVar.getClass();
                ofyVar.getClass();
                to6Var2.getClass();
                return new a8z(applicationB, dceVar, n030VarL, k6qVar, ofyVar, to6Var2);
            case 4:
                Object obj3 = xz7Var.w;
                ze00 ze00Var = (ze00) p28Var.f8.get();
                ze00Var.getClass();
                return ze00Var;
            case 5:
                return new k6q((zd8) xz7Var.e.get());
            case 6:
                return new zd8();
            case 7:
                Object obj4 = xz7Var.w;
                qbe qbeVar = (qbe) xz7Var.i.get();
                to6 to6Var3 = (to6) p28Var.L2.get();
                qbeVar.getClass();
                to6Var3.getClass();
                return new m8z(qbeVar, to6Var3);
            case 8:
                Object obj5 = xz7Var.w;
                return new qbe();
            case 9:
                xz7Var.getClass();
                pl1 pl1VarA = xfg.a(9);
                pl1VarA.g(nrt.class, xz7Var.l.get());
                pl1VarA.g(a8q.class, xz7Var.n.get());
                pl1VarA.g(myr.class, xz7Var.o.get());
                pl1VarA.g(hb30.class, xz7Var.p.get());
                pl1VarA.g(s5t.class, xz7Var.q.get());
                lx7 lx7Var = (lx7) xz7Var.y;
                i3t i3tVar = (i3t) lx7Var.a0.get();
                tx7 tx7Var = (tx7) xz7Var.x;
                lce lceVar2 = (lce) tx7Var.g.get();
                i3tVar.getClass();
                lceVar2.getClass();
                pl1VarA.g(b9e.class, new ds7(i3tVar, lceVar2, b2));
                i3t i3tVar2 = (i3t) lx7Var.a0.get();
                lce lceVar3 = (lce) tx7Var.g.get();
                i3tVar2.getClass();
                lceVar3.getClass();
                pl1VarA.g(ixx.class, new ds7(i3tVar2, lceVar3, b));
                pl1VarA.g(b900.class, xz7Var.G.get());
                pl1VarA.g(j9z.class, xz7Var.H.get());
                return new aqu(pl1VarA.d(true));
            case 10:
                return new w28(this, (byte) 0);
            case 11:
                return new roe((xst) p28Var.tb.get(), p28Var.M());
            case 12:
                return new w28(this, b2);
            case 13:
                return new jo4(p28Var.x(), (io6) p28Var.M2.get());
            case 14:
                return new w28(this, b);
            case 15:
                return new w28(this, (byte) 3);
            case 16:
                return new w28(this, (byte) 4);
            case 17:
                return new w28(this, (byte) 5);
            case 18:
                Object obj6 = xz7Var.w;
                ze00 ze00Var2 = (ze00) p28Var.f8.get();
                ze00Var2.getClass();
                return ze00Var2;
            case 19:
                Object obj7 = xz7Var.w;
                ze00 ze00Var3 = (ze00) p28Var.f8.get();
                ze00Var3.getClass();
                return ze00Var3;
            case 20:
                return new sqf((gbe) xz7Var.t.get(), kf60.B(p28Var.c.b));
            case 21:
                return new gbe((zd8) xz7Var.e.get());
            case 22:
                return new z9v((k6q) xz7Var.f.get(), kf60.B(p28Var.c.b));
            case 23:
                return new c800();
            case 24:
                return new z8w(p28Var.h0(), (s9) p28Var.V2.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new r700((lr7) xz7Var.D.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                Object obj8 = xz7Var.w;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                return new lr7(hz0Var, (byte) 2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new l18(this, (byte) 1);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new w28(this, (byte) 6);
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object k() {
        q18 q18Var = (q18) this.d;
        sx7 sx7Var = (sx7) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new aqu(xfg.h(l85.class, (y62) sx7Var.j.get()));
            case 1:
                return new vx7(this, HttpConstants.CR);
            case 2:
                Object obj = sx7Var.B;
                return new knc();
            case 3:
                p28 p28Var2 = sx7Var.d;
                coc cocVar = (coc) p28Var2.Ba.get();
                cdr cdrVar = new cdr((coc) p28Var2.Ba.get(), new rlc(new slc()), (yza) p28Var2.y4.get());
                hm2 hm2VarK = p28Var2.k();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                ov9 ov9Var = new ov9(cocVar, cdrVar, hm2VarK, q0bVar, new rlc(new slc()), (to6) p28Var2.L2.get(), new tab((haj) p28Var2.V6.get(), (egd) p28Var2.h9.get()));
                s0o s0oVar = (s0o) p28Var.N3.get();
                af0 af0Var = (af0) sx7Var.g.get();
                p28 p28Var3 = sx7Var.d;
                return new imc(ov9Var, s0oVar, af0Var, new tab((hz0) p28Var3.T2.get(), (a5j) p28Var3.Ca.get()), (ene) p28Var.u4.get(), (tfj) p28Var.D2.get());
            case 4:
                Object obj2 = sx7Var.C;
                CommunityFeedConfiguration communityFeedConfiguration = (CommunityFeedConfiguration) sx7Var.f.get();
                communityFeedConfiguration.getClass();
                af0 af0VarA = zic.a(communityFeedConfiguration);
                cn3.D(af0VarA);
                return af0VarA;
            case 5:
                Object obj3 = sx7Var.D;
                Bundle arguments = ((UserProfileFeedFragment) sx7Var.E).getArguments();
                CommunityFeedConfiguration.ProfileFeed profileFeed = arguments != null ? (CommunityFeedConfiguration.ProfileFeed) arguments.getParcelable("UserCommunityFeedFragment.Key.Config") : null;
                if (profileFeed == null) {
                    profileFeed = null;
                }
                if (profileFeed != null) {
                    return profileFeed;
                }
                k530.f("Expected configuration not provided");
                return null;
            case 6:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 7:
                Object obj4 = sx7Var.D;
                CommunityFeedConfiguration communityFeedConfiguration2 = (CommunityFeedConfiguration) sx7Var.f.get();
                communityFeedConfiguration2.getClass();
                oe0 oe0Var = (!(communityFeedConfiguration2 instanceof CommunityFeedConfiguration.ProfileFeed) || ((CommunityFeedConfiguration.ProfileFeed) communityFeedConfiguration2).c) ? oe0.Unknown : oe0.ThirdPartyProfile;
                cn3.D(oe0Var);
                return oe0Var;
            case 8:
                return new g2q(p28Var.m1(), (io6) p28Var.M2.get());
            case 9:
                bkc bkcVar = (bkc) sx7Var.B;
                BaseFragment baseFragment = (BaseFragment) sx7Var.l.get();
                dor dorVar = sx7Var.N;
                z85 z85Var = (z85) sx7Var.O.get();
                io6 io6Var = (io6) sx7Var.d.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                return t58.b(bkcVar, baseFragment, dorVar, z85Var, new l75(io6Var, firebaseCrashlytics, (byte) 0), (io6) p28Var.M2.get(), (eyv) sx7Var.P.get());
            case 10:
                Object obj5 = sx7Var.D;
                return (UserProfileFeedFragment) sx7Var.E;
            case 11:
                us5 us5Var = (us5) sx7Var.G;
                p28 p28Var4 = sx7Var.d;
                return t58.j(us5Var, (BaseFragment) sx7Var.l.get(), new pic((lnc) ((q18) sx7Var.H).Q1.get(), (knc) sx7Var.e.get(), new hys((xhu) p28Var4.h3.get(), (io6) p28Var4.M2.get(), (ofy) p28Var4.c3.get())), (ygz) sx7Var.p.get(), new ijc(sx7Var.h(), (wic) p28Var4.Ia.get()), sx7Var.h(), (jb6) sx7Var.w.get(), (prj) sx7Var.s.get(), (b95) q18Var.O1.get(), (yjc) sx7Var.x.get(), (wic) p28Var.Ia.get(), (hz0) p28Var.T2.get(), (ofw) sx7Var.y.get(), new joc((hz0) p28Var4.T2.get(), (b01) p28Var4.Ea.get(), (Gson) p28Var4.M0.get()), (rz0) p28Var.Ha.get(), (b0s) p28Var.Na.get(), (ae0) sx7Var.z.get(), (if0) sx7Var.A.get(), (af0) sx7Var.g.get(), (CommunityFeedConfiguration) sx7Var.f.get(), (b55) q18Var.P1.get(), (tnc) sx7Var.S.get(), (yle) ((kx7) sx7Var.M).get(), (mlw) p28Var.H5.get());
            case 12:
                Object obj6 = sx7Var.B;
                mk1 mk1Var = (mk1) ((q18) sx7Var.H).R1.get();
                p28 p28Var5 = sx7Var.d;
                return new g23(mk1Var, (hn) p28Var5.P6.get(), (BaseFragment) sx7Var.l.get(), (jiu) ((kx7) sx7Var.K).get(), (da2) ((kx7) sx7Var.L).get(), (s7s) p28Var5.d7.get());
            case 13:
                pk5 pk5Var = (pk5) sx7Var.c;
                p28 p28Var6 = sx7Var.d;
                return gzs.f(pk5Var, sx7Var.a(), sx7Var.o(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var6.c3.get(), sx7Var.o(), (o220) p28Var6.da.get(), (ky10) p28Var6.ka.get(), sx7Var.b(), (hz0) p28Var6.T2.get()), new g1t((ofy) p28Var6.c3.get(), sx7Var.o(), (ky10) p28Var6.ka.get(), sx7Var.b(), (hz0) p28Var6.T2.get()));
            case 14:
                sx7Var.getClass();
                p28 p28Var7 = sx7Var.d;
                return new da2(new ige(new czj((ozq) p28Var7.u3.get()), (g830) sx7Var.o.get(), (baw) p28Var7.S8.get(), (s0o) p28Var7.N3.get()), sh5.o(p28Var), new ftg(p28Var7.i1(), (v1k) p28Var7.s5.get(), p28Var7.G(), p28Var7.P(), sx7Var.c(), (mgm) p28Var7.p8.get()), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var7.H5.get(), sx7Var.c(), (tfj) p28Var7.D2.get()));
            case 15:
                return new g830((yif) p28Var.y7.get(), (d2h) sx7Var.m.get(), p28Var.W0(), (h2r) p28Var.s4.get(), sx7Var.k(), p28Var.h0(), (tf10) sx7Var.n.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 16:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), sx7Var.k());
            case 17:
                Object obj7 = sx7Var.D;
                return (UserProfileFeedFragment) sx7Var.E;
            case 18:
                Object obj8 = sx7Var.B;
                mk1 mk1Var2 = (mk1) ((q18) sx7Var.H).R1.get();
                p28 p28Var8 = sx7Var.d;
                hn hnVar = (hn) p28Var8.P6.get();
                Fragment fragment = (Fragment) sx7Var.q.get();
                b23 b23Var = (b23) sx7Var.r.get();
                hz0 hz0Var = (hz0) p28Var8.T2.get();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                return new e23(mk1Var2, hnVar, fragment, b23Var, hz0Var, gifVar, q0bVar2, (jiu) ((kx7) sx7Var.K).get(), (s7s) p28Var8.d7.get(), (da2) ((kx7) sx7Var.L).get(), (s9) p28Var8.V2.get());
            case 19:
                dwx dwxVar = p28Var.n;
                sfk sfkVar = (sfk) p28Var.E5.get();
                sfkVar.getClass();
                return sfkVar;
            case 20:
                Object obj9 = sx7Var.B;
                jpi jpiVar = (jpi) p28Var.a6.get();
                jpiVar.getClass();
                return jpiVar;
            case 21:
                Object obj10 = sx7Var.B;
                zyj zyjVar = (zyj) sx7Var.v.get();
                zyjVar.getClass();
                return new jb6(zyjVar.l);
            case 22:
                return t58.m((bkc) sx7Var.B, (m7i) sx7Var.u.get(), (hm2) p28Var.U2.get(), (sfk) p28Var.E5.get(), (cgn) p28Var.Y4.get(), (v1k) p28Var.s5.get(), (j1k) p28Var.f5.get(), p28Var.f0());
            case 23:
                Object obj11 = sx7Var.B;
                BaseFragment baseFragment2 = (BaseFragment) sx7Var.l.get();
                baseFragment2.getClass();
                m7i lifecycle = baseFragment2.getLifecycle();
                lifecycle.getClass();
                return lifecycle;
            case 24:
                return t58.h((bkc) sx7Var.B, (BaseFragment) sx7Var.l.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ofw((hz0) p28Var.T2.get(), (rz0) p28Var.Ha.get(), (hm2) p28Var.k3.get(), (a5j) p28Var.Ca.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return t58.l((xic) sx7Var.C, (CommunityFeedConfiguration) sx7Var.f.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return t58.i((bkc) sx7Var.B, (CommunityFeedConfiguration) sx7Var.f.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                bkc bkcVar2 = (bkc) sx7Var.B;
                BaseFragment baseFragment3 = (BaseFragment) sx7Var.l.get();
                p28 p28Var9 = sx7Var.d;
                return t58.k(bkcVar2, baseFragment3, new hys((nq00) p28Var9.Oa.get(), (s0o) p28Var9.N3.get(), (io6) p28Var9.M2.get()), (pnc) sx7Var.R.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                Object obj12 = sx7Var.B;
                return new pnc();
            case 30:
                return new yle((ki) p28Var.P2.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                Object obj13 = sx7Var.B;
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                yle yleVar = (yle) ((kx7) sx7Var.M).get();
                hz0Var2.getClass();
                return new gv10(hz0Var2, yleVar);
            case 32:
                return new eyv((ozq) p28Var.u3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object l() {
        gw7 gw7Var = (gw7) this.d;
        d18 d18Var = (d18) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) d18Var.d.y4.get(), (sca) d18Var.e.get(), (tfa) d18Var.f.get(), (lna) d18Var.g.get(), (wca) d18Var.h.get(), (nga) d18Var.i.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) d18Var.d.r3.get(), (byte) 2));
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
                return new ihs((eit) d18Var.j.get(), (shs) d18Var.k.get());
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
                return new net((ucs) d18Var.l.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = d18Var.m;
                p28 p28Var2 = d18Var.d;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) d18Var.n.get(), (u8y) d18Var.o.get(), (r6y) d18Var.p.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) d18Var.q.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                Object obj = d18Var.E;
                mk1 mk1Var = (mk1) ((dor) ((gw7) d18Var.G).f).get();
                p28 p28Var3 = d18Var.d;
                hn hnVar = (hn) p28Var3.P6.get();
                Fragment fragment = (Fragment) d18Var.r.get();
                b23 b23Var = (b23) d18Var.s.get();
                hz0 hz0Var = (hz0) p28Var3.T2.get();
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                return new e23(mk1Var, hnVar, fragment, b23Var, hz0Var, gifVar3, q0bVar3, (jiu) ((kx7) d18Var.P).get(), (s7s) p28Var3.d7.get(), (da2) ((kx7) d18Var.Q).get(), (s9) p28Var3.V2.get());
            case 22:
                Object obj2 = d18Var.E;
                return (UserStatsV2Fragment) d18Var.F;
            case 23:
                dwx dwxVar = p28Var.n;
                sfk sfkVar = (sfk) p28Var.E5.get();
                sfkVar.getClass();
                return sfkVar;
            case 24:
                pk5 pk5Var = d18Var.c;
                p28 p28Var4 = d18Var.d;
                return gzs.f(pk5Var, d18Var.a(), d18Var.g(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var4.c3.get(), d18Var.g(), (o220) p28Var4.da.get(), (ky10) p28Var4.ka.get(), d18Var.b(), (hz0) p28Var4.T2.get()), new g1t((ofy) p28Var4.c3.get(), d18Var.g(), (ky10) p28Var4.ka.get(), d18Var.b(), (hz0) p28Var4.T2.get()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                d18Var.getClass();
                p28 p28Var5 = d18Var.d;
                return new da2(new ige(new czj((ozq) p28Var5.u3.get()), (g830) d18Var.v.get(), (baw) p28Var5.S8.get(), (s0o) p28Var5.N3.get()), sh5.o(p28Var), new ftg(p28Var5.i1(), (v1k) p28Var5.s5.get(), p28Var5.G(), p28Var5.P(), d18Var.c(), (mgm) p28Var5.p8.get()), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var5.H5.get(), d18Var.c(), (tfj) p28Var5.D2.get()));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new g830((yif) p28Var.y7.get(), (d2h) d18Var.t.get(), p28Var.W0(), (h2r) p28Var.s4.get(), d18Var.e(), p28Var.h0(), (tf10) d18Var.u.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), d18Var.e());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new aqu(xfg.h(v820.class, (y62) d18Var.C.get()));
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new vx7(this, (byte) 14);
            case 30:
                Object obj3 = d18Var.E;
                ov9 ov9VarZ = gw7Var.z();
                s0o s0oVar = (s0o) p28Var.N3.get();
                s0oVar.getClass();
                return new zye(ov9VarZ, s0oVar);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                Object obj4 = d18Var.E;
                ov9 ov9VarZ2 = gw7Var.z();
                s0o s0oVar2 = (s0o) p28Var.N3.get();
                s0oVar2.getClass();
                return new qwe(ov9VarZ2, s0oVar2);
            case 32:
                Object obj5 = d18Var.E;
                Context context = p28Var.c.b;
                ri1.a.getClass();
                return new pdg(ri1.a(context), z7v.a("VSVyEmxVWhNSCAQKbj1aG3k0ZlRQJWEbbzV0EX85XAs="));
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                Object obj6 = d18Var.E;
                return new b820();
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                Object obj7 = d18Var.E;
                return new w1h((hm2) d18Var.d.U2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object m() {
        tx7 tx7Var = (tx7) this.d;
        l38 l38Var = (l38) this.e;
        byte b = 27;
        int i = 0;
        byte b2 = 26;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                return new rm((cl00) tx7Var.m.get(), (Resources) p28Var.J2.get(), (ofy) p28Var.c3.get());
            case 1:
                return new bv((cl00) tx7Var.m.get(), new chg(b), tx7Var.b(), (o4i) l38Var.h.get(), (yif) p28Var.y7.get(), (s0o) p28Var.N3.get());
            case 2:
                return new o4i();
            case 3:
                s9 s9Var = (s9) p28Var.V2.get();
                pxm pxmVar = new pxm((byte) 21);
                dor dorVar = l38Var.j;
                p28 p28Var2 = l38Var.e;
                return new ztd(s9Var, pxmVar, new ctd((jsd) dorVar.get(), l38Var.f.a(), p28Var2.L(), p28Var2.m0(), (gwo) l38Var.D.get(), (tfj) p28Var2.D2.get()), new ktd(p28Var2.h0(), new kx50(p28Var2.h0(), b2)), new zt9(new zdk((g4y) p28Var2.I3.get()), new urd((hz0) p28Var2.T2.get()), (g4y) p28Var2.I3.get()), new dz2((j6b) p28Var2.r3.get(), (byte) 1), new urd((hz0) p28Var2.T2.get()));
            case 4:
                return new jsd((xov) p28Var.sd.get(), (yza) p28Var.y4.get(), new ijc(new v12((u8h) l38Var.e.kd.get(), (byte) 1), l38Var.c()), (ofy) p28Var.c3.get());
            case 5:
                return new gwo((zoe) l38Var.B.get(), (a4i) l38Var.C.get(), new w17((hgc) l38Var.e.r3.get(), (byte) 3));
            case 6:
                return new zoe((oom) l38Var.l.get(), (yvz) l38Var.o.get(), (u2m) l38Var.p.get(), (dte) p28Var.U9.get(), (ovk) l38Var.q.get(), (tmb) l38Var.t.get(), (vdb) l38Var.u.get(), (her) l38Var.w.get(), (bvv) l38Var.y.get(), (vmz) l38Var.z.get(), (szz) l38Var.A.get());
            case 7:
                return new oom((dte) p28Var.U9.get(), (kpe) p28Var.kc.get(), (e1e) l38Var.k.get(), (xmx) p28Var.J8.get());
            case 8:
                return new e1e((tfj) p28Var.D2.get());
            case 9:
                return new yvz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get(), (j6b) p28Var.r3.get(), (i1e) l38Var.n.get());
            case 10:
                return new i1e((tfj) p28Var.D2.get(), (k1e) l38Var.m.get());
            case 11:
                return new k1e((tfj) p28Var.D2.get());
            case 12:
                return new u2m((yif) p28Var.y7.get(), (bte) p28Var.v7.get(), (dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (xmx) p28Var.J8.get());
            case 13:
                return new ovk((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case 14:
                return new tmb((dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (s5a) l38Var.r.get(), (ctx) p28Var.Mb.get(), (q9t) l38Var.s.get());
            case 15:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case 16:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            case 17:
                return new vdb((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (s5a) l38Var.r.get());
            case 18:
                return new her((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (xmx) p28Var.J8.get(), (f1e) l38Var.v.get());
            case 19:
                return new f1e((tfj) p28Var.D2.get());
            case 20:
                return new bvv((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (g1e) l38Var.x.get());
            case 21:
                return new g1e((tfj) p28Var.D2.get());
            case 22:
                return new vmz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get());
            case 23:
                return new szz((dte) p28Var.U9.get(), (s0o) p28Var.N3.get());
            case 24:
                return new a4i((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new vof((cl00) tx7Var.m.get(), kf60.B(p28Var.c.b), l38Var.a, (lmz) l38Var.F.get(), (ze00) p28Var.f8.get(), (ebe) p28Var.g3.get(), (ofy) p28Var.c3.get(), (ene) p28Var.u4.get(), new r53((j6b) l38Var.e.r3.get(), (byte) 2), (z8w) l38Var.G.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new lmz((hz0) p28Var.T2.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new z8w(p28Var.h0(), (s9) p28Var.V2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new xck((cl00) tx7Var.m.get(), kf60.B(p28Var.c.b));
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                dor dorVar2 = l38Var.J;
                p28 p28Var3 = l38Var.e;
                return new rwk(new vl40((xvk) dorVar2.get(), (gwo) l38Var.D.get(), l38Var.f.a(), p28Var3.L()), new rvk((j6b) p28Var3.r3.get(), (byte) 0), new qj2((hz0) p28Var3.T2.get(), (byte) 3), new e4n(), p28Var.h0(), new kx50(p28Var3.h0(), b2), (s9) p28Var.V2.get());
            case 30:
                return new xvk((ipv) p28Var.td.get(), (yza) p28Var.y4.get(), new anc(new v12((u8h) l38Var.e.kd.get(), (byte) 1), l38Var.c(), b2), (ofy) p28Var.c3.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new drq(l38Var.a, (wpq) p28Var.Q4.get());
            case 32:
                return new j4r(l38Var.a, (cl00) tx7Var.m.get(), kf60.B(p28Var.c.b), (ze00) p28Var.f8.get(), tx7Var.b(), (ene) p28Var.u4.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                vo5 vo5Var = l38Var.b;
                p28 p28Var4 = l38Var.e;
                return new wlt(new swf(e00.g(vo5Var, il9.a(l38Var.N), (i710) p28Var4.k6.get(), (zz5) l38Var.O.get()), b2), (hz0) p28Var.T2.get(), (xst) p28Var.tb.get(), (tqt) l38Var.P.get(), new unm((tgt) p28Var4.rb.get(), (wr10) p28Var4.tc.get()), new vge((xst) p28Var4.tb.get(), (bkt) p28Var4.ud.get(), (hz0) p28Var4.T2.get()));
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                oe0 oe0Var = oe0.TrailPageReview;
                cn3.D(oe0Var);
                return oe0Var;
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                p28 p28Var5 = l38Var.e;
                return new tqt(new hys((nq00) p28Var5.Oa.get(), (s0o) p28Var5.N3.get(), (io6) p28Var5.M2.get()));
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new nst(l38Var.a, (xst) p28Var.tb.get(), (lnt) l38Var.S.get(), (tfj) p28Var.D2.get(), (s9) p28Var.V2.get(), (tqt) l38Var.P.get(), (wr10) p28Var.tc.get(), (s0o) p28Var.N3.get(), (roe) l38Var.T.get(), new tq1((hgc) l38Var.e.r3.get(), (byte) 1), (bkt) p28Var.ud.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new lnt((jmt) l38Var.R.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new jmt(p28Var.c.b, (nxe) p28Var.w9.get());
            case 40:
                return new roe((xst) p28Var.tb.get(), p28Var.M());
            case 41:
                return new d7x(l38Var.a, kf60.B(p28Var.c.b), p28Var.G(), (lmz) l38Var.F.get(), (hz0) p28Var.T2.get(), (cl00) tx7Var.m.get(), new zxm((z8w) l38Var.G.get(), (j6b) l38Var.e.r3.get()));
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new n7x((cl00) tx7Var.m.get(), p28Var.L(), (lmz) l38Var.F.get(), new vua());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                p28 p28Var6 = l38Var.e;
                return new mux(new dgn((Object) p28Var6.m2(), (Object) new phm(p28Var6.L(), new fn3(p28Var6.c.b), b), (byte) 23), l38Var.a);
            case 44:
                return new c6z((cl00) tx7Var.m.get(), (lmz) l38Var.F.get());
            case 45:
                spu spuVar = l38Var.a;
                akz akzVar = (akz) p28Var.od.get();
                kv kvVar = (kv) l38Var.c0.get();
                wy20 wy20Var = (wy20) l38Var.e0.get();
                ho5 ho5Var = (ho5) l38Var.f0.get();
                ne8 ne8Var = (ne8) l38Var.g0.get();
                kmu kmuVar = new kmu((byte) 5);
                g830 g830Var = (g830) l38Var.b0.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                return new qkz(spuVar, akzVar, kvVar, wy20Var, ho5Var, ne8Var, kmuVar, g830Var, new p8b(hz0Var, i), (cko) p28Var.Rb.get());
            case 46:
                return new kv((g830) l38Var.b0.get());
            case 47:
                return new g830((yif) p28Var.y7.get(), (d2h) l38Var.Z.get(), p28Var.W0(), (h2r) p28Var.s4.get(), l38Var.b(), p28Var.h0(), (tf10) l38Var.a0.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 48:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), l38Var.b());
            case 49:
                gsv gsvVar = l38Var.c;
                upv upvVar = (upv) l38Var.d0.get();
                yza yzaVar = (yza) p28Var.y4.get();
                n030 n030VarL = p28Var.L();
                ofy ofyVar = (ofy) p28Var.c3.get();
                upvVar.getClass();
                yzaVar.getClass();
                ofyVar.getClass();
                return new wy20(upvVar, yzaVar, n030VarL, ofyVar);
            case 50:
                gsv gsvVar2 = l38Var.c;
                return (upv) rr4.e((yct) p28Var.R4.get(), upv.class);
            case 51:
                return new ho5(p28Var.c.b, (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), (kpe) p28Var.kc.get());
            case 52:
                return new ne8();
            case 53:
                return new imz((cl00) tx7Var.m.get(), (lmz) l38Var.F.get());
            case 54:
                cl00 cl00Var = (cl00) tx7Var.m.get();
                spv spvVar = (spv) p28Var.x4.get();
                yza yzaVar2 = (yza) p28Var.y4.get();
                n030 n030VarL2 = p28Var.L();
                spvVar.getClass();
                yzaVar2.getClass();
                mxt mxtVar = new mxt();
                mxtVar.b = spvVar;
                mxtVar.c = yzaVar2;
                mxtVar.d = n030VarL2;
                return new fvz(cl00Var, mxtVar, (pdf) l38Var.j0.get(), new r53((j6b) l38Var.e.r3.get(), (byte) 1), (s0o) p28Var.N3.get(), (lmz) l38Var.F.get(), new hys(new qf4((hgc) p28Var.r3.get(), (byte) 6), p28Var.H1(), (s0o) p28Var.N3.get()));
            case 55:
                return new pdf((pgf) p28Var.Q8.get());
            case SyslogConstants.LOG_NEWS /* 56 */:
                return new w200((cl00) tx7Var.m.get(), (uzz) l38Var.l0.get(), (xst) p28Var.tb.get(), (io6) p28Var.M2.get());
            case 57:
                return new uzz();
            case 58:
                return new s600((lmz) l38Var.F.get(), (xst) p28Var.tb.get(), (s0o) p28Var.N3.get());
            case 59:
                return new cm00((ti00) p28Var.r5.get(), l38Var.a, (jp20) l38Var.o0.get(), (km00) l38Var.p0.get(), (ol00) l38Var.q0.get(), (tfj) p28Var.D2.get(), (yif) p28Var.y7.get(), (kpe) p28Var.kc.get());
            case MapView.DEFAULT_FPS /* 60 */:
                return new jp20();
            case 61:
                return new km00(p28Var.c.b);
            case 62:
                return new ol00((hz0) p28Var.T2.get());
            case 63:
                fd30 fd30Var = (fd30) p28Var.eb.get();
                dor dorVar3 = l38Var.s0;
                p28 p28Var7 = l38Var.e;
                return new ge30(fd30Var, (le30) dorVar3.get(), (io6) p28Var.M2.get(), new qf4((hgc) p28Var7.r3.get(), (byte) 8), new gj((hz0) p28Var7.T2.get()));
            case 64:
                return new le30();
            case 65:
                return new d38(this);
            case 66:
                return new e38(this);
            case 67:
                return new f38(this);
            case 68:
                return new g38(this);
            case 69:
                return new h38(this);
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                return new i38(this);
            case 71:
                p28 p28Var8 = l38Var.e;
                l9w l9wVar = new l9w(new kvf(p28Var8.v2()), p28Var8.V0(), (f2h) l38Var.z0.get());
                p28 p28Var9 = l38Var.e;
                return new gye(l9wVar, new b9w(new ykg((Object) p28Var9.v2(), (byte) 24), p28Var9.V0(), (f2h) l38Var.z0.get()), (f9w) l38Var.B0.get(), (j6b) p28Var.r3.get(), (dte) p28Var.U9.get());
            case SyslogConstants.LOG_CRON /* 72 */:
                return new f2h((yn10) p28Var.F7.get());
            case 73:
                return new j9w((f3h) p28Var.L9.get(), (dte) p28Var.U9.get(), (h64) p28Var.ja.get(), (f2h) l38Var.z0.get(), (io6) p28Var.M2.get(), (aaw) l38Var.A0.get());
            case 74:
                return new aaw(p28Var.c.b, (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
            case 75:
                return kzw.f(l38Var.d, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.T(), new vi((hz0) l38Var.e.T2.get(), (byte) 2), (io6) p28Var.M2.get());
            case 76:
                return new j38(this);
            case 77:
                return new lre((tye) p28Var.vd.get(), (ti00) p28Var.r5.get(), (io6) p28Var.M2.get());
            case 78:
                return new k38(this);
            case 79:
                return new e89(p28Var.c.b);
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object n() {
        ry7 ry7Var = (ry7) this.e;
        p28 p28Var = (p28) ry7Var.c;
        p28 p28Var2 = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                o16 o16Var = (o16) p28Var2.Da.get();
                cdo cdoVar = (cdo) p28Var2.j6.get();
                uhg uhgVar = (uhg) p28Var2.Pa.get();
                zz5 zz5Var = (zz5) ((dor) ry7Var.d).get();
                tuc tucVar = new tuc((cdo) p28Var.j6.get(), (zz5) ((dor) ry7Var.d).get(), (i710) p28Var.k6.get());
                unm unmVar = new unm((cdo) p28Var.j6.get(), (i710) p28Var.k6.get());
                tb60 tb60Var = new tb60((uhg) p28Var.Pa.get(), (i710) p28Var.k6.get());
                vo5 vo5Var = new vo5((cdo) p28Var.j6.get(), (i710) p28Var.k6.get());
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new w56(o16Var, cdoVar, uhgVar, zz5Var, tucVar, unmVar, tb60Var, vo5Var, gifVar, (s0o) p28Var2.N3.get(), (knc) ((dor) ry7Var.e).get());
            case 1:
                return new zz5((hz0) p28Var2.T2.get(), (b01) p28Var2.Ea.get(), p28Var2.k(), (Gson) p28Var2.M0.get());
            case 2:
                return new knc();
            case 3:
                return new wuk((zz5) ((dor) ry7Var.d).get(), (wic) p28Var2.Ia.get(), (g0r) ((q18) this.d).L1.get(), new w520((io6) p28Var.M2.get(), new tab((haj) p28Var.V6.get(), (egd) p28Var.h9.get()), (p56) p28Var.h6.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get()), (i710) p28Var2.k6.get());
            case 4:
                return new lls((hm2) p28Var2.k3.get(), new vo5());
            case 5:
                return new b06();
            case 6:
                return new a4n();
            case 7:
                y parentFragmentManager = ((ConnectionsFragment) ry7Var.f).getParentFragmentManager();
                parentFragmentManager.getClass();
                return parentFragmentManager;
            case 8:
                j16 j16Var = new j16((y) ((dor) ry7Var.j).get());
                zz5 zz5Var2 = (zz5) ((dor) ry7Var.d).get();
                zz5Var2.getClass();
                return new yqh(j16Var, zz5Var2);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object o() {
        ry7 ry7Var = (ry7) this.e;
        p28 p28Var = (p28) ry7Var.c;
        p28 p28Var2 = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                o16 o16Var = (o16) p28Var2.Da.get();
                cdo cdoVar = (cdo) p28Var2.j6.get();
                uhg uhgVar = (uhg) p28Var2.Pa.get();
                zz5 zz5Var = (zz5) ((dor) ry7Var.d).get();
                tuc tucVar = new tuc((cdo) p28Var.j6.get(), (zz5) ((dor) ry7Var.d).get(), (i710) p28Var.k6.get());
                unm unmVar = new unm((cdo) p28Var.j6.get(), (i710) p28Var.k6.get());
                tb60 tb60Var = new tb60((uhg) p28Var.Pa.get(), (i710) p28Var.k6.get());
                vo5 vo5Var = new vo5((cdo) p28Var.j6.get(), (i710) p28Var.k6.get());
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new w56(o16Var, cdoVar, uhgVar, zz5Var, tucVar, unmVar, tb60Var, vo5Var, gifVar, (s0o) p28Var2.N3.get(), (knc) ((dor) ry7Var.e).get());
            case 1:
                return new zz5((hz0) p28Var2.T2.get(), (b01) p28Var2.Ea.get(), p28Var2.k(), (Gson) p28Var2.M0.get());
            case 2:
                return new knc();
            case 3:
                return new wuk((zz5) ((dor) ry7Var.d).get(), (wic) p28Var2.Ia.get(), (g0r) ((qy7) this.d).J1.get(), new w520((io6) p28Var.M2.get(), new tab((haj) p28Var.V6.get(), (egd) p28Var.h9.get()), (p56) p28Var.h6.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get()), (i710) p28Var2.k6.get());
            case 4:
                return new lls((hm2) p28Var2.k3.get(), new vo5());
            case 5:
                return new b06();
            case 6:
                return new a4n();
            case 7:
                y parentFragmentManager = ((ConnectionsFragment) ry7Var.f).getParentFragmentManager();
                parentFragmentManager.getClass();
                return parentFragmentManager;
            case 8:
                j16 j16Var = new j16((y) ((dor) ry7Var.j).get());
                zz5 zz5Var2 = (zz5) ((dor) ry7Var.d).get();
                zz5Var2.getClass();
                return new yqh(j16Var, zz5Var2);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object p() {
        q18 q18Var = (q18) this.d;
        o38 o38Var = (o38) this.e;
        nv5 nv5Var = (nv5) o38Var.j;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                cdo cdoVar = (cdo) p28Var.j6.get();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                w46 w46Var = (w46) ((dor) o38Var.d).get();
                zz5 zz5Var = (zz5) ((dor) o38Var.e).get();
                i710 i710Var = (i710) p28Var.k6.get();
                vo5 vo5Var = (vo5) o38Var.k;
                wvh wvhVarA = il9.a((kx7) o38Var.n);
                p28 p28Var2 = (p28) o38Var.c;
                return new b56(cdoVar, gifVar, q0bVar, w46Var, zz5Var, i710Var, new lng(e00.g(vo5Var, wvhVarA, (i710) p28Var2.k6.get(), (zz5) ((dor) o38Var.e).get()), e00.h(vo5Var, il9.a((kx7) o38Var.n), (i710) p28Var2.k6.get(), (zz5) ((dor) o38Var.e).get()), (byte) 28));
            case 1:
                return e00.w(nv5Var, (cdo) p28Var.j6.get(), (b0s) p28Var.Na.get(), (pil) q18Var.J1.get());
            case 2:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 3:
                return e00.e(nv5Var, (g46) ((dor) o38Var.f).get());
            case 4:
                return e00.i(nv5Var, (ConnectionsListFragment) o38Var.l);
            case 5:
                return e00.j(nv5Var, (l46) q18Var.K1.get(), p28Var.Z(), (z85) ((dor) o38Var.g).get());
            case 6:
                return e00.u(nv5Var, (hz0) p28Var.T2.get(), (yle) ((kx7) o38Var.p).get());
            case 7:
                return new yle((ki) p28Var.P2.get());
            case 8:
                return new b06();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object q() {
        q18 q18Var = (q18) this.d;
        sx7 sx7Var = (sx7) this.e;
        byte b = 8;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                return new o18((byte) 1);
            case 1:
                hy10 hy10Var = (hy10) q18Var.T1.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                wmi wmiVar = new wmi();
                ru4 ru4Var = (ru4) p28Var.gb.get();
                ypu ypuVar = (ypu) sx7Var.B;
                p28 p28Var2 = sx7Var.d;
                vge vgeVarA = kzw.a(ypuVar, (yza) p28Var2.y4.get(), (gy10) p28Var2.hb.get(), (ofy) p28Var2.c3.get());
                ofy ofyVar = (ofy) p28Var.c3.get();
                m0h m0hVar = (m0h) q18Var.U1.get();
                wvh wvhVarA = il9.a(q18Var.X1);
                hpk hpkVar = new hpk(p28Var2.w(), (byte) 20);
                hy10 hy10Var2 = (hy10) q18Var.T1.get();
                qx4 qx4Var = (qx4) q18Var.W1.get();
                mq50 mq50VarA = q18Var.a();
                v9 v9Var = new v9((hm2) p28Var2.k3.get(), (byte) 1);
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hm2 hm2Var2 = (hm2) p28Var2.k3.get();
                q18 q18Var2 = (q18) sx7Var.H;
                return new bw4(hy10Var, hm2Var, wmiVar, ru4Var, vgeVarA, ofyVar, m0hVar, wvhVarA, hpkVar, hy10Var2, qx4Var, mq50VarA, v9Var, hz0Var, new pr6(new lng(hm2Var2, (qx4) q18Var2.W1.get()), (qx4) q18Var2.W1.get(), (ofy) p28Var2.c3.get(), (hm2) p28Var2.k3.get()), new b(), (s0o) p28Var.N3.get());
            case 2:
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                dor dorVar = sx7Var.e;
                sx5 sx5Var = (sx5) sx7Var.C;
                q18 q18Var3 = (q18) sx7Var.H;
                p28 p28Var3 = sx7Var.d;
                j4i j4iVar = (j4i) dorVar.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                sg6 sg6VarL = e00.l(sx5Var, sx7Var.m(), (kx7) sx7Var.K, (kx7) sx7Var.L, (kx7) sx7Var.M, (kx7) sx7Var.N, (kx7) sx7Var.O, (kx7) sx7Var.Q, (kx7) sx7Var.q, (kx7) sx7Var.r);
                qzi qziVarM = sx7Var.m();
                jpi jpiVar = (jpi) p28Var.a6.get();
                n640 n640Var = new n640(sx7Var.g(), (baw) p28Var3.S8.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 4), (u8h) p28Var3.p4.get());
                com.bumptech.glide.a aVarA = com.bumptech.glide.a.a(p28Var3.c.b);
                aVarA.getClass();
                vyx vyxVar = (vyx) p28Var.W3.get();
                lsj lsjVar = (lsj) sx7Var.i.get();
                wku wkuVar = new wku((byte) 3);
                jw5 jw5Var = new jw5(p28Var3.c3, (byte) 1);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new re6(hz0Var2, g0rVar, j4iVar, s0oVar, sg6VarL, qziVarM, jpiVar, n640Var, aVarA, vyxVar, lsjVar, wkuVar, jw5Var, q0bVar, gifVar, (io6) p28Var.l3.get(), e00.g((vo5) sx7Var.E, il9.a((kx7) sx7Var.s), (i710) p28Var3.k6.get(), (zz5) sx7Var.j.get()), (ky10) p28Var.ka.get(), (hy10) q18Var.T1.get(), new j3h((qx4) q18Var3.W1.get()), kzw.d((igu) sx7Var.F, (ContentListFragment) sx7Var.D, (hz0) p28Var3.T2.get()), p28Var.k0(), (io6) p28Var.M2.get(), new qvy((rs00) q18Var3.b2.get()), (us00) q18Var.c2.get(), new com.qazaqtour.cmty.collab.lists.ui.a((hm2) p28Var3.k3.get(), (qx4) q18Var3.W1.get()), il9.a(q18Var.Z1), il9.a((kx7) sx7Var.t), new tuc(p28Var3.G(), (io6) p28Var3.M2.get(), (hz0) p28Var3.T2.get()), new a64((s9) p28Var3.V2.get()), (ybp) p28Var.E7.get(), (s9) p28Var.V2.get(), e00.n(sx5Var, (hz0) p28Var3.T2.get(), (io6) p28Var3.M2.get()), (g830) sx7Var.h.get(), (ene) p28Var.u4.get(), new bf6((hz0) p28Var3.T2.get(), sx7Var.m(), (yle) ((kx7) sx7Var.u).get()), (cd6) ((kx7) sx7Var.v).get(), (ydk) p28Var.Ka.get(), (ofy) p28Var.c3.get(), (tfj) p28Var.D2.get(), (bh10) sx7Var.k.get(), kzw.i((hm2) p28Var3.k3.get(), (yza) p28Var3.y4.get(), (l720) p28Var3.Za.get(), (v720) p28Var3.ab.get(), (ofy) p28Var3.c3.get(), (s9) p28Var3.V2.get(), p28Var3.D2()), new tab((g0r) p28Var3.A2.get(), p28Var3.c.b), p28Var.F1(), new zt9(new anc((oal) sx7Var.l.get(), (g4y) p28Var3.I3.get()), (ofy) p28Var3.c3.get(), (hz0) p28Var3.T2.get()), new pl40(p28Var3.u(), new qf4((hgc) p28Var3.r3.get(), (byte) 0)), new f2w((fd30) p28Var3.eb.get(), (nc30) sx7Var.m.get(), new qf4((hgc) p28Var3.r3.get(), (byte) 8), (io6) p28Var3.M2.get()));
            case 3:
                return new j4i((yif) p28Var.y7.get(), (kpe) p28Var.kc.get());
            case 4:
                return new iqi(p28Var.d1(), (jpi) p28Var.a6.get(), sx7Var.m(), (o220) p28Var.da.get());
            case 5:
                return new re((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), sx7Var.m());
            case 6:
                return new hf5((hm2) p28Var.U2.get(), (jpi) p28Var.a6.get(), sx7Var.m());
            case 7:
                return new pbc((jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
            case 8:
                sfk sfkVar = (sfk) p28Var.E5.get();
                lng lngVarD = sx7Var.d();
                p28 p28Var4 = sx7Var.d;
                skd skdVar = new skd((hm2) p28Var4.U2.get(), (sfk) p28Var4.E5.get(), (cgn) p28Var4.Y4.get(), (v1k) p28Var4.s5.get(), (j1k) p28Var4.f5.get(), p28Var4.f0());
                sfk sfkVar2 = (sfk) p28Var4.E5.get();
                ContentListFragment contentListFragment = (ContentListFragment) sx7Var.D;
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                return new e1o(sfkVar, lngVarD, new j3h(skdVar, sfkVar2, contentListFragment, q0bVar2), p28Var.k0(), (ti00) p28Var.r5.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
            case 9:
                qzi qziVarM2 = sx7Var.m();
                p28 p28Var5 = sx7Var.d;
                return new vji(qziVarM2, new ov9(p28Var5.k3, p28Var5.a6, p28Var5.O8, (kx7) sx7Var.P, (io6) p28Var5.M2.get(), (ofy) p28Var5.c3.get(), (o220) p28Var5.da.get()), (jpi) p28Var.a6.get());
            case 10:
                xpu xpuVar = q18Var.g;
                p28 p28Var6 = q18Var.h;
                v78 v78Var = (v78) p28Var6.h3.get();
                v78Var.getClass();
                ly10 ly10Var = v78Var.m;
                ly10Var.getClass();
                return new c0j(ly10Var, kzw.h(q18Var.g, (v78) p28Var6.h3.get()), (jpi) p28Var.a6.get(), (io6) p28Var.M2.get());
            case 11:
                return new qum(p28Var.p0(), (ti00) p28Var.r5.get());
            case 12:
                return new iqi((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), sx7Var.m(), sx7Var.d());
            case 13:
                return new g830((yif) p28Var.y7.get(), (d2h) sx7Var.f.get(), p28Var.W0(), (h2r) p28Var.s4.get(), sx7Var.k(), p28Var.h0(), (tf10) sx7Var.g.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 14:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), sx7Var.k());
            case 15:
                return new lsj((s9) p28Var.V2.get());
            case 16:
                return e00.f((sx5) sx7Var.C, sx7Var.m());
            case 17:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 18:
                return new s2i((o220) p28Var.da.get(), (pyx) p28Var.g4.get(), (v2i) q18Var.d2.get());
            case 19:
                return new yle((ki) p28Var.P2.get());
            case 20:
                return new cd6((hz0) p28Var.T2.get(), (yle) ((kx7) sx7Var.u).get());
            case 21:
                return kzw.g((dbu) sx7Var.G, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.C2(), new xcj((hz0) sx7Var.d.T2.get(), (byte) 4));
            case 22:
                return new oal((zk) p28Var.Ya.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
            case 23:
                return new nc30();
            case 24:
                return new lgi(sx7Var.m(), p28Var.n0(), (s0o) p28Var.N3.get(), (yif) p28Var.y7.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dwx dwxVar = p28Var.n;
                sfk sfkVar3 = (sfk) p28Var.E5.get();
                sfkVar3.getClass();
                return sfkVar3;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                pk5 pk5Var = (pk5) sx7Var.c;
                p28 p28Var7 = sx7Var.d;
                return gzs.f(pk5Var, sx7Var.a(), sx7Var.o(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var7.c3.get(), sx7Var.o(), (o220) p28Var7.da.get(), (ky10) p28Var7.ka.get(), sx7Var.b(), (hz0) p28Var7.T2.get()), new g1t((ofy) p28Var7.c3.get(), sx7Var.o(), (ky10) p28Var7.ka.get(), sx7Var.b(), (hz0) p28Var7.T2.get()));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ige igeVarJ = sx7Var.j();
                n nVarO = sh5.o(p28Var);
                ftg ftgVarE = sx7Var.e();
                yif yifVar = (yif) p28Var.y7.get();
                gw7 gw7VarY = p28Var.Y();
                p28 p28Var8 = sx7Var.d;
                return new da2(igeVarJ, nVarO, ftgVarE, yifVar, gw7VarY, new qhf((mlw) p28Var8.H5.get(), sx7Var.c(), (tfj) p28Var8.D2.get()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Object obj = sx7Var.C;
                p28 p28Var9 = sx7Var.d;
                l8i viewLifecycleOwner = ((ContentListFragment) sx7Var.D).getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                gv10 gv10VarV = e00.v((sx5) sx7Var.C, (hz0) p28Var9.T2.get(), (yle) ((kx7) sx7Var.u).get());
                io6 io6Var = (io6) p28Var9.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                l75 l75Var = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                ene eneVar = (ene) p28Var.u4.get();
                eneVar.getClass();
                return new lh6(viewLifecycleOwner, gv10VarV, l75Var, eneVar);
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                Object obj2 = sx7Var.C;
                z13 z13Var = (z13) ((q18) sx7Var.H).N1.get();
                z13Var.getClass();
                return new qvv(new ox50(z13Var), (rs00) q18Var.b2.get(), (us00) q18Var.c2.get());
            case 30:
                return new uvv(sx7Var.g(), (ene) p28Var.u4.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new fx7(this, b);
            case 32:
                return new eyv((ozq) p28Var.u3.get());
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object r() {
        zx7 zx7Var = (zx7) this.d;
        pz7 pz7Var = (pz7) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) pz7Var.c.y4.get(), (sca) pz7Var.d.get(), (tfa) pz7Var.e.get(), (lna) pz7Var.f.get(), (wca) pz7Var.g.get(), (nga) pz7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) pz7Var.c.r3.get(), (byte) 2));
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
                return new ihs((eit) pz7Var.i.get(), (shs) pz7Var.j.get());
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
                return new net((ucs) pz7Var.k.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = pz7Var.l;
                p28 p28Var2 = pz7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) pz7Var.m.get(), (u8y) pz7Var.n.get(), (r6y) pz7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) pz7Var.p.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                cdo cdoVar = (cdo) p28Var.j6.get();
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                w46 w46Var = (w46) pz7Var.q.get();
                zz5 zz5Var = (zz5) pz7Var.r.get();
                i710 i710Var = (i710) p28Var.k6.get();
                vo5 vo5Var2 = (vo5) pz7Var.A;
                wvh wvhVarA = il9.a((kx7) pz7Var.I);
                p28 p28Var3 = pz7Var.c;
                return new b56(cdoVar, gifVar3, q0bVar3, w46Var, zz5Var, i710Var, new lng(e00.g(vo5Var2, wvhVarA, (i710) p28Var3.k6.get(), (zz5) pz7Var.r.get()), e00.h(vo5Var2, il9.a((kx7) pz7Var.I), (i710) p28Var3.k6.get(), (zz5) pz7Var.r.get()), (byte) 28));
            case 22:
                return e00.w((nv5) pz7Var.z, (cdo) p28Var.j6.get(), (b0s) p28Var.Na.get(), (pil) zx7Var.r.get());
            case 23:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 24:
                return e00.e((nv5) pz7Var.z, (g46) pz7Var.s.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return e00.i((nv5) pz7Var.z, (ConnectionsListFragment) pz7Var.w);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return e00.j((nv5) pz7Var.z, (l46) zx7Var.t.get(), p28Var.Z(), (z85) pz7Var.t.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return e00.u((nv5) pz7Var.z, (hz0) p28Var.T2.get(), (yle) ((kx7) pz7Var.K).get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new yle((ki) p28Var.P2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                Object obj = pz7Var.z;
                return new b06();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object s() {
        e28 e28Var = (e28) this.d;
        p38 p38Var = (p38) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new o18((byte) 2);
            case 1:
                return new imi((o220) p28Var.da.get(), (s9) p28Var.V2.get(), p28Var.m1(), (hmu) e28Var.Y.get(), e28Var.o(), p28Var.V(), (jiu) ((kx7) p38Var.t).get(), e28Var.n(), (g830) e28Var.B1.get(), (z8w) e28Var.C1.get(), (s0o) p28Var.N3.get(), (ycd) e28Var.D1.get());
            case 2:
                pk5 pk5Var = e28Var.c;
                cu cuVarA = p38Var.a();
                p28 p28Var2 = p38Var.c;
                return gzs.f(pk5Var, cuVarA, p38Var.i(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var2.c3.get(), p38Var.i(), (o220) p28Var2.da.get(), (ky10) p28Var2.ka.get(), p38Var.b(), (hz0) p28Var2.T2.get()), new g1t((ofy) p28Var2.c3.get(), p38Var.i(), (ky10) p28Var2.ka.get(), p38Var.b(), (hz0) p28Var2.T2.get()));
            case 3:
                fmu fmuVarV1 = p28Var.V1();
                anc ancVarM0 = p28Var.m0();
                q2h q2hVar = (q2h) p28Var.i9.get();
                usu usuVar = new usu((byte) 0);
                p28 p28Var3 = p38Var.c;
                n030 n030VarL = p28Var3.L();
                o220 o220Var = (o220) p28Var3.da.get();
                s9 s9Var = (s9) p28Var3.V2.get();
                xyb xybVar = (xyb) p28Var3.ea.get();
                xybVar.getClass();
                xyb xybVar2 = (xyb) p28Var3.ea.get();
                xybVar2.getClass();
                voe voeVar = new voe(xybVar, xybVar2, (slw) p28Var3.K7.get());
                xyb xybVar3 = (xyb) p28Var3.ea.get();
                xybVar3.getClass();
                return new osu(fmuVarV1, ancVarM0, q2hVar, usuVar, new zn3(new vxe(n030VarL, o220Var, s9Var, voeVar, xybVar3, new sx5(), new hw5(), (slw) p28Var3.K7.get(), (tfj) p28Var3.D2.get(), (io6) p28Var3.l3.get()), p28Var3.p(), new kn3(((e28) p38Var.r).h.L())), new xib((hz0) e28Var.h.T2.get(), (byte) 4), e28Var.r(), e28Var.s(), (yif) p28Var.y7.get(), (ofy) p28Var.c3.get(), new unm((hz0) e28Var.h.T2.get()), (io6) p28Var.M2.get());
            case 4:
                hy10 hy10Var = (hy10) e28Var.T1.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                wmi wmiVar = new wmi();
                ru4 ru4Var = (ru4) p28Var.gb.get();
                e28 e28Var2 = (e28) p38Var.r;
                p28 p28Var4 = p38Var.c;
                vge vgeVarA = kzw.a(e28Var2.f, (yza) p28Var4.y4.get(), (gy10) p28Var4.hb.get(), (ofy) p28Var4.c3.get());
                ofy ofyVar = (ofy) p28Var.c3.get();
                m0h m0hVar = (m0h) e28Var.U1.get();
                wvh wvhVarA = il9.a(e28Var.X1);
                hpk hpkVar = new hpk(p28Var4.w(), (byte) 20);
                hy10 hy10Var2 = (hy10) e28Var.T1.get();
                qx4 qx4Var = (qx4) e28Var.W1.get();
                mq50 mq50VarE = e28Var.e();
                v9 v9Var = new v9((hm2) p28Var4.k3.get(), (byte) 1);
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hm2 hm2Var2 = (hm2) p28Var4.k3.get();
                e28 e28Var3 = (e28) p38Var.r;
                return new bw4(hy10Var, hm2Var, wmiVar, ru4Var, vgeVarA, ofyVar, m0hVar, wvhVarA, hpkVar, hy10Var2, qx4Var, mq50VarE, v9Var, hz0Var, new pr6(new lng(hm2Var2, (qx4) e28Var3.W1.get()), (qx4) e28Var3.W1.get(), (ofy) p28Var4.c3.get(), (hm2) p28Var4.k3.get()), new b(), (s0o) p28Var.N3.get());
            case 5:
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                dor dorVar = p38Var.d;
                sx5 sx5Var = (sx5) p38Var.l;
                e28 e28Var4 = (e28) p38Var.r;
                p28 p28Var5 = p38Var.c;
                j4i j4iVar = (j4i) dorVar.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                sg6 sg6VarL = e00.l(sx5Var, p38Var.h(), (kx7) p38Var.x, (kx7) p38Var.y, (kx7) p38Var.z, (kx7) p38Var.A, (kx7) p38Var.B, (kx7) p38Var.D, (kx7) p38Var.E, (kx7) p38Var.F);
                qzi qziVarH = p38Var.h();
                jpi jpiVar = (jpi) p28Var.a6.get();
                n640 n640Var = new n640(p38Var.f(), (baw) p28Var5.S8.get(), new ki8((hgc) p28Var5.r3.get(), (byte) 4), (u8h) p28Var5.p4.get());
                com.bumptech.glide.a aVarA = com.bumptech.glide.a.a(p28Var5.c.b);
                aVarA.getClass();
                vyx vyxVar = (vyx) p28Var.W3.get();
                lsj lsjVar = (lsj) p38Var.e.get();
                wku wkuVar = new wku((byte) 3);
                jw5 jw5Var = new jw5(p28Var5.c3, (byte) 1);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new re6(hz0Var2, g0rVar, j4iVar, s0oVar, sg6VarL, qziVarH, jpiVar, n640Var, aVarA, vyxVar, lsjVar, wkuVar, jw5Var, q0bVar, gifVar, (io6) p28Var.l3.get(), e00.g((vo5) p38Var.n, il9.a((kx7) p38Var.G), (i710) p28Var5.k6.get(), (zz5) p38Var.f.get()), (ky10) p28Var.ka.get(), (hy10) e28Var.T1.get(), new j3h((qx4) e28Var4.W1.get()), kzw.d((igu) p38Var.o, (ContentListFragment) p38Var.m, (hz0) p28Var5.T2.get()), p28Var.k0(), (io6) p28Var.M2.get(), new qvy((rs00) e28Var4.b2.get()), (us00) e28Var.c2.get(), new com.qazaqtour.cmty.collab.lists.ui.a((hm2) p28Var5.k3.get(), (qx4) e28Var4.W1.get()), il9.a(e28Var.Z1), il9.a((kx7) p38Var.H), new tuc(p28Var5.G(), (io6) p28Var5.M2.get(), (hz0) p28Var5.T2.get()), new a64((s9) p28Var5.V2.get()), (ybp) p28Var.E7.get(), (s9) p28Var.V2.get(), e00.n(sx5Var, (hz0) p28Var5.T2.get(), (io6) p28Var5.M2.get()), (g830) e28Var.B1.get(), (ene) p28Var.u4.get(), new bf6((hz0) p28Var5.T2.get(), p38Var.h(), (yle) ((kx7) p38Var.I).get()), (cd6) ((kx7) p38Var.J).get(), (ydk) p28Var.Ka.get(), (ofy) p28Var.c3.get(), (tfj) p28Var.D2.get(), (bh10) p38Var.g.get(), kzw.i((hm2) p28Var5.k3.get(), (yza) p28Var5.y4.get(), (l720) p28Var5.Za.get(), (v720) p28Var5.ab.get(), (ofy) p28Var5.c3.get(), (s9) p28Var5.V2.get(), p28Var5.D2()), new tab((g0r) p28Var5.A2.get(), p28Var5.c.b), p28Var.F1(), new zt9(new anc((oal) p38Var.h.get(), (g4y) p28Var5.I3.get()), (ofy) p28Var5.c3.get(), (hz0) p28Var5.T2.get()), new pl40(p28Var5.u(), new qf4((hgc) p28Var5.r3.get(), (byte) 0)), new f2w((fd30) p28Var5.eb.get(), (nc30) p38Var.i.get(), new qf4((hgc) p28Var5.r3.get(), (byte) 8), (io6) p28Var5.M2.get()));
            case 6:
                return new j4i((yif) p28Var.y7.get(), (kpe) p28Var.kc.get());
            case 7:
                return new iqi(p28Var.d1(), (jpi) p28Var.a6.get(), p38Var.h(), (o220) p28Var.da.get());
            case 8:
                return new re((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), p38Var.h());
            case 9:
                return new hf5((hm2) p28Var.U2.get(), (jpi) p28Var.a6.get(), p38Var.h());
            case 10:
                return new pbc((jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
            case 11:
                sfk sfkVar = (sfk) p28Var.E5.get();
                lng lngVarE = p38Var.e();
                p28 p28Var6 = p38Var.c;
                skd skdVar = new skd((hm2) p28Var6.U2.get(), (sfk) p28Var6.E5.get(), (cgn) p28Var6.Y4.get(), (v1k) p28Var6.s5.get(), (j1k) p28Var6.f5.get(), p28Var6.f0());
                sfk sfkVar2 = (sfk) p28Var6.E5.get();
                ContentListFragment contentListFragment = (ContentListFragment) p38Var.m;
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                return new e1o(sfkVar, lngVarE, new j3h(skdVar, sfkVar2, contentListFragment, q0bVar2), p28Var.k0(), (ti00) p28Var.r5.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
            case 12:
                qzi qziVarH2 = p38Var.h();
                p28 p28Var7 = p38Var.c;
                return new vji(qziVarH2, new ov9(p28Var7.k3, p28Var7.a6, p28Var7.O8, (kx7) p38Var.C, (io6) p28Var7.M2.get(), (ofy) p28Var7.c3.get(), (o220) p28Var7.da.get()), (jpi) p28Var.a6.get());
            case 13:
                xpu xpuVar = e28Var.g;
                p28 p28Var8 = e28Var.h;
                v78 v78Var = (v78) p28Var8.h3.get();
                v78Var.getClass();
                ly10 ly10Var = v78Var.m;
                ly10Var.getClass();
                return new c0j(ly10Var, kzw.h(e28Var.g, (v78) p28Var8.h3.get()), (jpi) p28Var.a6.get(), (io6) p28Var.M2.get());
            case 14:
                return new qum(p28Var.p0(), (ti00) p28Var.r5.get());
            case 15:
                return new iqi((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), p38Var.h(), p38Var.e());
            case 16:
                return new lsj((s9) p28Var.V2.get());
            case 17:
                return e00.f((sx5) p38Var.l, p38Var.h());
            case 18:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 19:
                return new s2i((o220) p28Var.da.get(), (pyx) p28Var.g4.get(), (v2i) e28Var.d2.get());
            case 20:
                return new yle((ki) p28Var.P2.get());
            case 21:
                return new cd6((hz0) p28Var.T2.get(), (yle) ((kx7) p38Var.I).get());
            case 22:
                return kzw.g((dbu) p38Var.p, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.C2(), new xcj((hz0) p38Var.c.T2.get(), (byte) 4));
            case 23:
                return new oal((zk) p28Var.Ya.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
            case 24:
                return new nc30();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new lgi(p38Var.h(), p28Var.n0(), (s0o) p28Var.N3.get(), (yif) p28Var.y7.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                dwx dwxVar = p28Var.n;
                sfk sfkVar3 = (sfk) p28Var.E5.get();
                sfkVar3.getClass();
                return sfkVar3;
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Object obj = p38Var.l;
                p28 p28Var9 = p38Var.c;
                l8i viewLifecycleOwner = ((ContentListFragment) p38Var.m).getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                gv10 gv10VarV = e00.v((sx5) p38Var.l, (hz0) p28Var9.T2.get(), (yle) ((kx7) p38Var.I).get());
                io6 io6Var = (io6) p28Var9.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                l75 l75Var = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                ene eneVar = (ene) p28Var.u4.get();
                eneVar.getClass();
                return new lh6(viewLifecycleOwner, gv10VarV, l75Var, eneVar);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Object obj2 = p38Var.l;
                z13 z13Var = (z13) ((e28) p38Var.r).S1.get();
                z13Var.getClass();
                return new qvv(new ox50(z13Var), (rs00) e28Var.b2.get(), (us00) e28Var.c2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new uvv(p38Var.f(), (ene) p28Var.u4.get());
            case 30:
                return new eyv((ozq) p28Var.u3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object t() {
        d28 d28Var = (d28) this.d;
        pz7 pz7Var = (pz7) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) pz7Var.c.y4.get(), (sca) pz7Var.d.get(), (tfa) pz7Var.e.get(), (lna) pz7Var.f.get(), (wca) pz7Var.g.get(), (nga) pz7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) pz7Var.c.r3.get(), (byte) 2));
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
                return new ihs((eit) pz7Var.i.get(), (shs) pz7Var.j.get());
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
                return new net((ucs) pz7Var.k.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = pz7Var.l;
                p28 p28Var2 = pz7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) pz7Var.m.get(), (u8y) pz7Var.n.get(), (r6y) pz7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) pz7Var.p.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                cdo cdoVar = (cdo) p28Var.j6.get();
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                w46 w46Var = (w46) pz7Var.q.get();
                zz5 zz5Var = (zz5) pz7Var.r.get();
                i710 i710Var = (i710) p28Var.k6.get();
                vo5 vo5Var2 = (vo5) pz7Var.A;
                wvh wvhVarA = il9.a((kx7) pz7Var.I);
                p28 p28Var3 = pz7Var.c;
                return new b56(cdoVar, gifVar3, q0bVar3, w46Var, zz5Var, i710Var, new lng(e00.g(vo5Var2, wvhVarA, (i710) p28Var3.k6.get(), (zz5) pz7Var.r.get()), e00.h(vo5Var2, il9.a((kx7) pz7Var.I), (i710) p28Var3.k6.get(), (zz5) pz7Var.r.get()), (byte) 28));
            case 22:
                return e00.w((nv5) pz7Var.z, (cdo) p28Var.j6.get(), (b0s) p28Var.Na.get(), (pil) d28Var.d.get());
            case 23:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 24:
                return e00.e((nv5) pz7Var.z, (g46) pz7Var.s.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return e00.i((nv5) pz7Var.z, (ConnectionsListFragment) pz7Var.B);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return e00.j((nv5) pz7Var.z, (l46) d28Var.f.get(), p28Var.Z(), (z85) pz7Var.t.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return e00.u((nv5) pz7Var.z, (hz0) p28Var.T2.get(), (yle) ((kx7) pz7Var.K).get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new yle((ki) p28Var.P2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                Object obj = pz7Var.z;
                return new b06();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object u() {
        d28 d28Var = (d28) this.d;
        q38 q38Var = (q38) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new o18((byte) 3);
            case 1:
                return new g5q(new sb60((yza) q38Var.i.y4.get(), (sca) q38Var.l.get(), (tfa) q38Var.m.get(), (lna) q38Var.n.get(), (wca) q38Var.o.get(), (nga) q38Var.p.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) q38Var.i.r3.get(), (byte) 2));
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
                return new ihs((eit) q38Var.r.get(), (shs) q38Var.s.get());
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
                return new net((ucs) q38Var.x.get(), (hz0) p28Var.T2.get());
            case 14:
                return new ucs();
            case 15:
                return new xcp((ybp) p28Var.E7.get());
            case 16:
                dor dorVar = q38Var.A;
                p28 p28Var2 = q38Var.i;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) q38Var.B.get(), (u8y) q38Var.C.get(), (r6y) q38Var.D.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) q38Var.E.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                hy10 hy10Var = (hy10) d28Var.g.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                wmi wmiVar = new wmi();
                ru4 ru4Var = (ru4) p28Var.gb.get();
                ypu ypuVar = q38Var.b;
                p28 p28Var3 = q38Var.i;
                vge vgeVarA = kzw.a(ypuVar, (yza) p28Var3.y4.get(), (gy10) p28Var3.hb.get(), (ofy) p28Var3.c3.get());
                ofy ofyVar = (ofy) p28Var.c3.get();
                m0h m0hVar = (m0h) d28Var.h.get();
                wvh wvhVarA = il9.a(d28Var.k);
                hpk hpkVar = new hpk(p28Var3.w(), (byte) 20);
                hy10 hy10Var2 = (hy10) d28Var.g.get();
                qx4 qx4Var = (qx4) d28Var.j.get();
                mq50 mq50VarA = d28Var.a();
                v9 v9Var = new v9((hm2) p28Var3.k3.get(), (byte) 1);
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hm2 hm2Var2 = (hm2) p28Var3.k3.get();
                d28 d28Var2 = q38Var.j;
                return new bw4(hy10Var, hm2Var, wmiVar, ru4Var, vgeVarA, ofyVar, m0hVar, wvhVarA, hpkVar, hy10Var2, qx4Var, mq50VarA, v9Var, hz0Var, new pr6(new lng(hm2Var2, (qx4) d28Var2.j.get()), (qx4) d28Var2.j.get(), (ofy) p28Var3.c3.get(), (hm2) p28Var3.k3.get()), new b(), (s0o) p28Var.N3.get());
            case 23:
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                dor dorVar2 = q38Var.H;
                sx5 sx5Var = q38Var.c;
                d28 d28Var3 = q38Var.j;
                p28 p28Var4 = q38Var.i;
                j4i j4iVar = (j4i) dorVar2.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                sg6 sg6VarL = e00.l(sx5Var, q38Var.i(), q38Var.I, q38Var.J, q38Var.K, q38Var.L, q38Var.M, q38Var.O, q38Var.P, q38Var.Q);
                qzi qziVarI = q38Var.i();
                jpi jpiVar = (jpi) p28Var.a6.get();
                n640 n640Var = new n640(q38Var.f(), (baw) p28Var4.S8.get(), new ki8((hgc) p28Var4.r3.get(), (byte) 4), (u8h) p28Var4.p4.get());
                com.bumptech.glide.a aVarA = com.bumptech.glide.a.a(p28Var4.c.b);
                aVarA.getClass();
                vyx vyxVar = (vyx) p28Var.W3.get();
                lsj lsjVar = (lsj) q38Var.U.get();
                wku wkuVar = new wku((byte) 3);
                jw5 jw5Var = new jw5(p28Var4.c3, (byte) 1);
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                return new re6(hz0Var2, g0rVar, j4iVar, s0oVar, sg6VarL, qziVarI, jpiVar, n640Var, aVarA, vyxVar, lsjVar, wkuVar, jw5Var, q0bVar3, gifVar3, (io6) p28Var.l3.get(), e00.g(q38Var.e, il9.a(q38Var.V), (i710) p28Var4.k6.get(), (zz5) q38Var.W.get()), (ky10) p28Var.ka.get(), (hy10) d28Var.g.get(), new j3h((qx4) d28Var3.j.get()), kzw.d(q38Var.f, q38Var.d, (hz0) p28Var4.T2.get()), p28Var.k0(), (io6) p28Var.M2.get(), new qvy((rs00) d28Var3.o.get()), (us00) d28Var.p.get(), new com.qazaqtour.cmty.collab.lists.ui.a((hm2) p28Var4.k3.get(), (qx4) d28Var3.j.get()), il9.a(d28Var.m), il9.a(q38Var.X), new tuc(p28Var4.G(), (io6) p28Var4.M2.get(), (hz0) p28Var4.T2.get()), new a64((s9) p28Var4.V2.get()), (ybp) p28Var.E7.get(), (s9) p28Var.V2.get(), e00.n(sx5Var, (hz0) p28Var4.T2.get(), (io6) p28Var4.M2.get()), (g830) q38Var.T.get(), (ene) p28Var.u4.get(), new bf6((hz0) p28Var4.T2.get(), q38Var.i(), (yle) q38Var.Y.get()), (cd6) q38Var.Z.get(), (ydk) p28Var.Ka.get(), (ofy) p28Var.c3.get(), (tfj) p28Var.D2.get(), (bh10) q38Var.i1.get(), kzw.i((hm2) p28Var4.k3.get(), (yza) p28Var4.y4.get(), (l720) p28Var4.Za.get(), (v720) p28Var4.ab.get(), (ofy) p28Var4.c3.get(), (s9) p28Var4.V2.get(), p28Var4.D2()), new tab((g0r) p28Var4.A2.get(), p28Var4.c.b), p28Var.F1(), new zt9(new anc((oal) q38Var.y1.get(), (g4y) p28Var4.I3.get()), (ofy) p28Var4.c3.get(), (hz0) p28Var4.T2.get()), new pl40(p28Var4.u(), new qf4((hgc) p28Var4.r3.get(), (byte) 0)), new f2w((fd30) p28Var4.eb.get(), (nc30) q38Var.z1.get(), new qf4((hgc) p28Var4.r3.get(), (byte) 8), (io6) p28Var4.M2.get()));
            case 24:
                return new j4i((yif) p28Var.y7.get(), (kpe) p28Var.kc.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new iqi(p28Var.d1(), (jpi) p28Var.a6.get(), q38Var.i(), (o220) p28Var.da.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new re((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), q38Var.i());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new hf5((hm2) p28Var.U2.get(), (jpi) p28Var.a6.get(), q38Var.i());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new pbc((jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                sfk sfkVar = (sfk) p28Var.E5.get();
                lng lngVarD = q38Var.d();
                p28 p28Var5 = q38Var.i;
                skd skdVar = new skd((hm2) p28Var5.U2.get(), (sfk) p28Var5.E5.get(), (cgn) p28Var5.Y4.get(), (v1k) p28Var5.s5.get(), (j1k) p28Var5.f5.get(), p28Var5.f0());
                sfk sfkVar2 = (sfk) p28Var5.E5.get();
                ContentListFragment contentListFragment = q38Var.d;
                q0b q0bVar4 = tvu.a;
                cn3.D(q0bVar4);
                return new e1o(sfkVar, lngVarD, new j3h(skdVar, sfkVar2, contentListFragment, q0bVar4), p28Var.k0(), (ti00) p28Var.r5.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
            case 30:
                qzi qziVarI2 = q38Var.i();
                p28 p28Var6 = q38Var.i;
                return new vji(qziVarI2, new ov9(p28Var6.k3, p28Var6.a6, p28Var6.O8, q38Var.N, (io6) p28Var6.M2.get(), (ofy) p28Var6.c3.get(), (o220) p28Var6.da.get()), (jpi) p28Var.a6.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                Object obj = d28Var.z;
                p28 p28Var7 = d28Var.c;
                v78 v78Var = (v78) p28Var7.h3.get();
                v78Var.getClass();
                ly10 ly10Var = v78Var.m;
                ly10Var.getClass();
                return new c0j(ly10Var, kzw.h((xpu) d28Var.z, (v78) p28Var7.h3.get()), (jpi) p28Var.a6.get(), (io6) p28Var.M2.get());
            case 32:
                return new qum(p28Var.p0(), (ti00) p28Var.r5.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new iqi((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), q38Var.i(), q38Var.d());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new g830((yif) p28Var.y7.get(), (d2h) q38Var.R.get(), p28Var.W0(), (h2r) p28Var.s4.get(), q38Var.h(), p28Var.h0(), (tf10) q38Var.S.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), q38Var.h());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new lsj((s9) p28Var.V2.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return e00.f(q38Var.c, q38Var.i());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new s2i((o220) p28Var.da.get(), (pyx) p28Var.g4.get(), (v2i) d28Var.q.get());
            case 40:
                return new yle((ki) p28Var.P2.get());
            case 41:
                return new cd6((hz0) p28Var.T2.get(), (yle) q38Var.Y.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return kzw.g(q38Var.g, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.C2(), new xcj((hz0) q38Var.i.T2.get(), (byte) 4));
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new oal((zk) p28Var.Ya.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
            case 44:
                return new nc30();
            case 45:
                return new lgi(q38Var.i(), p28Var.n0(), (s0o) p28Var.N3.get(), (yif) p28Var.y7.get());
            case 46:
                dwx dwxVar = p28Var.n;
                sfk sfkVar3 = (sfk) p28Var.E5.get();
                sfkVar3.getClass();
                return sfkVar3;
            case 47:
                pk5 pk5Var = q38Var.h;
                p28 p28Var8 = q38Var.i;
                return gzs.f(pk5Var, q38Var.a(), q38Var.j(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var8.c3.get(), q38Var.j(), (o220) p28Var8.da.get(), (ky10) p28Var8.ka.get(), q38Var.b(), (hz0) p28Var8.T2.get()), new g1t((ofy) p28Var8.c3.get(), q38Var.j(), (ky10) p28Var8.ka.get(), q38Var.b(), (hz0) p28Var8.T2.get()));
            case 48:
                ige igeVarG = q38Var.g();
                n nVarO = sh5.o(p28Var);
                ftg ftgVarE = q38Var.e();
                yif yifVar = (yif) p28Var.y7.get();
                gw7 gw7VarY = p28Var.Y();
                p28 p28Var9 = q38Var.i;
                return new da2(igeVarG, nVarO, ftgVarE, yifVar, gw7VarY, new qhf((mlw) p28Var9.H5.get(), q38Var.c(), (tfj) p28Var9.D2.get()));
            case 49:
                sx5 sx5Var2 = q38Var.c;
                p28 p28Var10 = q38Var.i;
                l8i viewLifecycleOwner = q38Var.d.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                gv10 gv10VarV = e00.v(q38Var.c, (hz0) p28Var10.T2.get(), (yle) q38Var.Y.get());
                io6 io6Var = (io6) p28Var10.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                l75 l75Var = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                ene eneVar = (ene) p28Var.u4.get();
                eneVar.getClass();
                return new lh6(viewLifecycleOwner, gv10VarV, l75Var, eneVar);
            case 50:
                sx5 sx5Var3 = q38Var.c;
                z13 z13Var = (z13) q38Var.j.e.get();
                z13Var.getClass();
                return new qvv(new ox50(z13Var), (rs00) d28Var.o.get(), (us00) d28Var.p.get());
            case 51:
                return new uvv(q38Var.f(), (ene) p28Var.u4.get());
            case 52:
                return new fx7(this, (byte) 9);
            case 53:
                return new eyv((ozq) p28Var.u3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object v() {
        z28 z28Var = (z28) this.d;
        s38 s38Var = (s38) this.e;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new o18((byte) 4);
            case 1:
                dor dorVar = z28Var.B1;
                p28 p28Var2 = z28Var.g;
                hy10 hy10Var = (hy10) dorVar.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                wmi wmiVar = new wmi();
                ru4 ru4Var = (ru4) p28Var.gb.get();
                ypu ypuVar = s38Var.j.f;
                p28 p28Var3 = s38Var.i;
                return new bw4(hy10Var, hm2Var, wmiVar, ru4Var, kzw.a(ypuVar, (yza) p28Var3.y4.get(), (gy10) p28Var3.hb.get(), (ofy) p28Var3.c3.get()), (ofy) p28Var.c3.get(), (m0h) z28Var.S.get(), il9.a(z28Var.F1), new hpk(p28Var2.w(), (byte) 20), (hy10) z28Var.B1.get(), (qx4) z28Var.E1.get(), z28Var.b(), new v9((hm2) p28Var2.k3.get(), (byte) 1), (hz0) p28Var.T2.get(), z28Var.c(), new b(), (s0o) p28Var.N3.get());
            case 2:
                hz0 hz0Var = (hz0) p28Var.T2.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                dor dorVar2 = s38Var.m;
                sx5 sx5Var = s38Var.b;
                z28 z28Var2 = s38Var.j;
                p28 p28Var4 = s38Var.i;
                j4i j4iVar = (j4i) dorVar2.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                sg6 sg6VarL = e00.l(sx5Var, s38Var.e(), s38Var.n, s38Var.o, s38Var.p, s38Var.q, s38Var.r, s38Var.s, s38Var.t, s38Var.u);
                qzi qziVarE = s38Var.e();
                jpi jpiVar = (jpi) p28Var.a6.get();
                n640 n640Var = new n640(s38Var.d(), (baw) p28Var4.S8.get(), new ki8((hgc) z28Var2.g.r3.get(), (byte) 4), (u8h) p28Var4.p4.get());
                com.bumptech.glide.a aVarA = com.bumptech.glide.a.a(p28Var4.c.b);
                aVarA.getClass();
                vyx vyxVar = (vyx) p28Var.W3.get();
                lsj lsjVar = (lsj) s38Var.v.get();
                wku wkuVar = new wku((byte) 3);
                jw5 jw5Var = new jw5(p28Var4.c3, (byte) 1);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new re6(hz0Var, g0rVar, j4iVar, s0oVar, sg6VarL, qziVarE, jpiVar, n640Var, aVarA, vyxVar, lsjVar, wkuVar, jw5Var, q0bVar, gifVar, (io6) p28Var.l3.get(), e00.g(s38Var.d, il9.a(s38Var.w), (i710) p28Var4.k6.get(), (zz5) s38Var.x.get()), (ky10) p28Var.ka.get(), (hy10) z28Var.B1.get(), new j3h((qx4) z28Var2.E1.get()), kzw.d(s38Var.e, s38Var.c, (hz0) p28Var4.T2.get()), p28Var.k0(), (io6) p28Var.M2.get(), new qvy((rs00) z28Var2.u.get()), (us00) z28Var.z1.get(), new com.qazaqtour.cmty.collab.lists.ui.a((hm2) z28Var.g.k3.get(), (qx4) z28Var.E1.get()), il9.a(z28Var.s), il9.a(z28Var.V), new tuc(p28Var4.G(), (io6) p28Var4.M2.get(), (hz0) p28Var4.T2.get()), new a64((s9) p28Var4.V2.get()), (ybp) p28Var.E7.get(), (s9) p28Var.V2.get(), e00.n(sx5Var, (hz0) p28Var4.T2.get(), (io6) p28Var4.M2.get()), (g830) z28Var.Y.get(), (ene) p28Var.u4.get(), new bf6((hz0) p28Var4.T2.get(), s38Var.e(), (yle) s38Var.y.get()), (cd6) s38Var.z.get(), (ydk) p28Var.Ka.get(), (ofy) p28Var.c3.get(), (tfj) p28Var.D2.get(), (bh10) s38Var.A.get(), kzw.i((hm2) p28Var4.k3.get(), (yza) p28Var4.y4.get(), (l720) p28Var4.Za.get(), (v720) p28Var4.ab.get(), (ofy) p28Var4.c3.get(), (s9) p28Var4.V2.get(), p28Var4.D2()), new tab((g0r) p28Var4.A2.get(), p28Var4.c.b), p28Var.F1(), new zt9(new anc((oal) s38Var.B.get(), (g4y) p28Var4.I3.get()), (ofy) p28Var4.c3.get(), (hz0) p28Var4.T2.get()), new pl40(p28Var4.u(), new qf4((hgc) p28Var4.r3.get(), (byte) 0)), new f2w((fd30) p28Var4.eb.get(), (nc30) s38Var.C.get(), new qf4((hgc) p28Var4.r3.get(), (byte) 8), (io6) p28Var4.M2.get()));
            case 3:
                return new j4i((yif) p28Var.y7.get(), (kpe) p28Var.kc.get());
            case 4:
                return new iqi(p28Var.d1(), (jpi) p28Var.a6.get(), s38Var.e(), (o220) p28Var.da.get());
            case 5:
                return new re((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), s38Var.e());
            case 6:
                return new hf5((hm2) p28Var.U2.get(), (jpi) p28Var.a6.get(), s38Var.e());
            case 7:
                return new pbc((jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
            case 8:
                sfk sfkVar = (sfk) p28Var.E5.get();
                lng lngVarC = s38Var.c();
                p28 p28Var5 = s38Var.i;
                skd skdVar = new skd((hm2) p28Var5.U2.get(), (sfk) p28Var5.E5.get(), (cgn) p28Var5.Y4.get(), (v1k) p28Var5.s5.get(), (j1k) p28Var5.f5.get(), p28Var5.f0());
                sfk sfkVar2 = (sfk) p28Var5.E5.get();
                ContentListFragment contentListFragment = s38Var.c;
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                return new e1o(sfkVar, lngVarC, new j3h(skdVar, sfkVar2, contentListFragment, q0bVar2), p28Var.k0(), (ti00) p28Var.r5.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
            case 9:
                return new vji(s38Var.e(), z28Var.i(), (jpi) p28Var.a6.get());
            case 10:
                return new qum(p28Var.p0(), (ti00) p28Var.r5.get());
            case 11:
                return new iqi((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), s38Var.e(), s38Var.c());
            case 12:
                return new lsj((s9) p28Var.V2.get());
            case 13:
                return e00.f(s38Var.b, s38Var.e());
            case 14:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 15:
                return new yle((ki) p28Var.P2.get());
            case 16:
                return new cd6((hz0) p28Var.T2.get(), (yle) s38Var.y.get());
            case 17:
                return kzw.g(s38Var.f, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.C2(), new xcj((hz0) s38Var.i.T2.get(), (byte) 4));
            case 18:
                return new oal((zk) p28Var.Ya.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
            case 19:
                return new nc30();
            case 20:
                return new lgi(s38Var.e(), p28Var.n0(), (s0o) p28Var.N3.get(), (yif) p28Var.y7.get());
            case 21:
                dwx dwxVar = p28Var.n;
                sfk sfkVar3 = (sfk) p28Var.E5.get();
                sfkVar3.getClass();
                return sfkVar3;
            case 22:
                pk5 pk5Var = s38Var.h;
                p28 p28Var6 = s38Var.i;
                return gzs.f(pk5Var, s38Var.a(), s38Var.f(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var6.c3.get(), s38Var.f(), (o220) p28Var6.da.get(), (ky10) p28Var6.ka.get(), s38Var.b(), (hz0) p28Var6.T2.get()), new g1t((ofy) p28Var6.c3.get(), s38Var.f(), (ky10) p28Var6.ka.get(), s38Var.b(), (hz0) p28Var6.T2.get()));
            case 23:
                sx5 sx5Var2 = s38Var.b;
                p28 p28Var7 = s38Var.i;
                l8i viewLifecycleOwner = s38Var.c.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                gv10 gv10VarV = e00.v(s38Var.b, (hz0) p28Var7.T2.get(), (yle) s38Var.y.get());
                io6 io6Var = (io6) p28Var7.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                l75 l75Var = new l75(io6Var, firebaseCrashlytics, (byte) 1);
                ene eneVar = (ene) p28Var.u4.get();
                eneVar.getClass();
                return new lh6(viewLifecycleOwner, gv10VarV, l75Var, eneVar);
            case 24:
                sx5 sx5Var3 = s38Var.b;
                z13 z13Var = (z13) s38Var.j.A1.get();
                z13Var.getClass();
                return new qvv(new ox50(z13Var), (rs00) z28Var.u.get(), (us00) z28Var.z1.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new uvv(s38Var.d(), (ene) p28Var.u4.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new fx7(this, (byte) 10);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new eyv((ozq) p28Var.u3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object w() {
        qy7 qy7Var = (qy7) this.d;
        xe7 xe7Var = (xe7) this.e;
        nv5 nv5Var = (nv5) xe7Var.c;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                cdo cdoVar = (cdo) p28Var.j6.get();
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                w46 w46Var = (w46) ((dor) xe7Var.h).get();
                zz5 zz5Var = (zz5) ((dor) xe7Var.i).get();
                i710 i710Var = (i710) p28Var.k6.get();
                vo5 vo5Var = (vo5) xe7Var.d;
                wvh wvhVarA = il9.a((kx7) xe7Var.k);
                p28 p28Var2 = (p28) xe7Var.f;
                return new b56(cdoVar, gifVar, q0bVar, w46Var, zz5Var, i710Var, new lng(e00.g(vo5Var, wvhVarA, (i710) p28Var2.k6.get(), (zz5) ((dor) xe7Var.i).get()), e00.h(vo5Var, il9.a((kx7) xe7Var.k), (i710) p28Var2.k6.get(), (zz5) ((dor) xe7Var.i).get()), (byte) 28));
            case 1:
                return e00.w(nv5Var, (cdo) p28Var.j6.get(), (b0s) p28Var.Na.get(), (pil) qy7Var.L1.get());
            case 2:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 3:
                return e00.e(nv5Var, (g46) ((dor) xe7Var.j).get());
            case 4:
                return e00.i(nv5Var, (ConnectionsListFragment) xe7Var.e);
            case 5:
                return e00.j(nv5Var, (l46) qy7Var.M1.get(), p28Var.Z(), (z85) ((dor) xe7Var.m).get());
            case 6:
                return e00.u(nv5Var, (hz0) p28Var.T2.get(), (yle) qy7Var.E1.get());
            case 7:
                return new b06();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object x() {
        qy7 qy7Var = (qy7) this.d;
        t38 t38Var = (t38) this.e;
        byte b = 3;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                return new o18((byte) 5);
            case 1:
                hy10 hy10Var = (hy10) qy7Var.N1.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                wmi wmiVar = new wmi();
                ru4 ru4Var = (ru4) p28Var.gb.get();
                ypu ypuVar = t38Var.b;
                p28 p28Var2 = t38Var.j;
                vge vgeVarA = kzw.a(ypuVar, (yza) p28Var2.y4.get(), (gy10) p28Var2.hb.get(), (ofy) p28Var2.c3.get());
                ofy ofyVar = (ofy) p28Var.c3.get();
                m0h m0hVar = (m0h) qy7Var.O1.get();
                wvh wvhVarA = il9.a(qy7Var.R1);
                hpk hpkVar = new hpk(p28Var2.w(), (byte) 20);
                hy10 hy10Var2 = (hy10) qy7Var.N1.get();
                qx4 qx4Var = (qx4) qy7Var.Q1.get();
                mq50 mq50VarA = qy7Var.a();
                v9 v9Var = new v9((hm2) p28Var2.k3.get(), (byte) 1);
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hm2 hm2Var2 = (hm2) p28Var2.k3.get();
                qy7 qy7Var2 = t38Var.k;
                return new bw4(hy10Var, hm2Var, wmiVar, ru4Var, vgeVarA, ofyVar, m0hVar, wvhVarA, hpkVar, hy10Var2, qx4Var, mq50VarA, v9Var, hz0Var, new pr6(new lng(hm2Var2, (qx4) qy7Var2.Q1.get()), (qx4) qy7Var2.Q1.get(), (ofy) p28Var2.c3.get(), (hm2) p28Var2.k3.get()), new b(), (s0o) p28Var.N3.get());
            case 2:
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                dor dorVar = t38Var.o;
                sx5 sx5Var = t38Var.c;
                qy7 qy7Var3 = t38Var.k;
                p28 p28Var3 = t38Var.j;
                j4i j4iVar = (j4i) dorVar.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                sg6 sg6VarL = e00.l(sx5Var, t38Var.j(), t38Var.p, t38Var.q, t38Var.r, t38Var.s, t38Var.t, t38Var.v, t38Var.w, t38Var.x);
                qzi qziVarJ = t38Var.j();
                jpi jpiVar = (jpi) p28Var.a6.get();
                n640 n640Var = new n640(t38Var.f(), (baw) p28Var3.S8.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 4), (u8h) p28Var3.p4.get());
                com.bumptech.glide.a aVarA = com.bumptech.glide.a.a(p28Var3.c.b);
                aVarA.getClass();
                vyx vyxVar = (vyx) p28Var.W3.get();
                lsj lsjVar = (lsj) t38Var.B.get();
                wku wkuVar = new wku((byte) 3);
                jw5 jw5Var = new jw5(p28Var3.c3, (byte) 1);
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new re6(hz0Var2, g0rVar, j4iVar, s0oVar, sg6VarL, qziVarJ, jpiVar, n640Var, aVarA, vyxVar, lsjVar, wkuVar, jw5Var, q0bVar, gifVar, (io6) p28Var.l3.get(), e00.g(t38Var.e, il9.a(t38Var.C), (i710) p28Var3.k6.get(), (zz5) t38Var.D.get()), (ky10) p28Var.ka.get(), (hy10) qy7Var.N1.get(), new j3h((qx4) qy7Var3.Q1.get()), kzw.d(t38Var.f, t38Var.d, (hz0) p28Var3.T2.get()), t38Var.h(), (io6) p28Var.M2.get(), new qvy((rs00) qy7Var3.V1.get()), (us00) qy7Var.W1.get(), new com.qazaqtour.cmty.collab.lists.ui.a((hm2) p28Var3.k3.get(), (qx4) qy7Var3.Q1.get()), il9.a(qy7Var.T1), il9.a(t38Var.E), new tuc(p28Var3.G(), (io6) p28Var3.M2.get(), (hz0) p28Var3.T2.get()), new a64((s9) p28Var3.V2.get()), (ybp) p28Var.E7.get(), (s9) p28Var.V2.get(), e00.n(sx5Var, (hz0) p28Var3.T2.get(), (io6) p28Var3.M2.get()), (g830) t38Var.A.get(), (ene) p28Var.u4.get(), new bf6((hz0) p28Var3.T2.get(), t38Var.j(), (yle) qy7Var3.E1.get()), (cd6) t38Var.F.get(), (ydk) p28Var.Ka.get(), (ofy) p28Var.c3.get(), (tfj) p28Var.D2.get(), (bh10) t38Var.G.get(), kzw.i((hm2) p28Var3.k3.get(), (yza) p28Var3.y4.get(), (l720) p28Var3.Za.get(), (v720) p28Var3.ab.get(), (ofy) p28Var3.c3.get(), (s9) p28Var3.V2.get(), p28Var3.D2()), new tab((g0r) p28Var3.A2.get(), p28Var3.c.b), p28Var.F1(), new zt9(new anc((oal) t38Var.H.get(), (g4y) p28Var3.I3.get()), (ofy) p28Var3.c3.get(), (hz0) p28Var3.T2.get()), new pl40(p28Var3.u(), new qf4((hgc) p28Var3.r3.get(), (byte) 0)), new f2w((fd30) p28Var3.eb.get(), (nc30) t38Var.I.get(), new qf4((hgc) p28Var3.r3.get(), (byte) 8), (io6) p28Var3.M2.get()));
            case 3:
                return new j4i((yif) p28Var.y7.get(), (kpe) t38Var.n.get());
            case 4:
                return new kpe((yif) p28Var.y7.get(), (bte) p28Var.v7.get());
            case 5:
                p28 p28Var4 = t38Var.j;
                jpi jpiVar2 = (jpi) p28Var4.a6.get();
                hm2 hm2Var3 = (hm2) p28Var4.U2.get();
                sfk sfkVar = (sfk) p28Var4.E5.get();
                pw5 pw5Var = new pw5((jpi) p28Var4.a6.get(), (ti00) p28Var4.r5.get(), (sfk) p28Var4.E5.get(), (v1k) p28Var4.s5.get(), (io6) p28Var4.M2.get(), (ofy) p28Var4.c3.get());
                Resources resources = (Resources) p28Var4.J2.get();
                io6 io6Var = (io6) p28Var4.M2.get();
                wv wvVarD2 = p28Var4.D2();
                ServiceUsersV4 serviceUsersV4 = (ServiceUsersV4) p28Var4.Z5.get();
                serviceUsersV4.getClass();
                return new iqi(new ov9(jpiVar2, hm2Var3, sfkVar, pw5Var, resources, io6Var, wvVarD2, new yuf(serviceUsersV4, b)), (jpi) p28Var.a6.get(), t38Var.j(), (o220) p28Var.da.get());
            case 6:
                return new re((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), t38Var.j());
            case 7:
                return new hf5((hm2) p28Var.U2.get(), (jpi) p28Var.a6.get(), t38Var.j());
            case 8:
                return new pbc((jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
            case 9:
                sfk sfkVar2 = (sfk) p28Var.E5.get();
                lng lngVarD = t38Var.d();
                p28 p28Var5 = t38Var.j;
                skd skdVar = new skd((hm2) p28Var5.U2.get(), (sfk) p28Var5.E5.get(), (cgn) p28Var5.Y4.get(), (v1k) p28Var5.s5.get(), (j1k) p28Var5.f5.get(), p28Var5.f0());
                sfk sfkVar3 = (sfk) p28Var5.E5.get();
                ContentListFragment contentListFragment = t38Var.d;
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                return new e1o(sfkVar2, lngVarD, new j3h(skdVar, sfkVar3, contentListFragment, q0bVar2), t38Var.h(), (ti00) p28Var.r5.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
            case 10:
                qzi qziVarJ2 = t38Var.j();
                p28 p28Var6 = t38Var.j;
                return new vji(qziVarJ2, new ov9(p28Var6.k3, p28Var6.a6, p28Var6.O8, t38Var.u, (io6) p28Var6.M2.get(), (ofy) p28Var6.c3.get(), (o220) p28Var6.da.get()), (jpi) p28Var.a6.get());
            case 11:
                xpu xpuVar = qy7Var.f;
                p28 p28Var7 = qy7Var.g;
                v78 v78Var = (v78) p28Var7.h3.get();
                v78Var.getClass();
                ly10 ly10Var = v78Var.m;
                ly10Var.getClass();
                return new c0j(ly10Var, kzw.h(qy7Var.f, (v78) p28Var7.h3.get()), (jpi) p28Var.a6.get(), (io6) p28Var.M2.get());
            case 12:
                return new qum(p28Var.p0(), (ti00) p28Var.r5.get());
            case 13:
                return new iqi((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), t38Var.j(), t38Var.d());
            case 14:
                return new g830((yif) p28Var.y7.get(), (d2h) t38Var.y.get(), p28Var.W0(), (h2r) p28Var.s4.get(), t38Var.i(), p28Var.h0(), (tf10) t38Var.z.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 15:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), t38Var.i());
            case 16:
                return new lsj((s9) p28Var.V2.get());
            case 17:
                return e00.f(t38Var.c, t38Var.j());
            case 18:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 19:
                return new s2i((o220) p28Var.da.get(), (pyx) p28Var.g4.get(), (v2i) qy7Var.X1.get());
            case 20:
                return new cd6((hz0) p28Var.T2.get(), (yle) qy7Var.E1.get());
            case 21:
                return kzw.g(t38Var.g, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.C2(), new xcj((hz0) t38Var.j.T2.get(), (byte) 4));
            case 22:
                return new oal((zk) p28Var.Ya.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
            case 23:
                return new nc30();
            case 24:
                return new lgi(t38Var.j(), p28Var.n0(), (s0o) p28Var.N3.get(), (yif) p28Var.y7.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dwx dwxVar = p28Var.n;
                sfk sfkVar4 = (sfk) p28Var.E5.get();
                sfkVar4.getClass();
                return sfkVar4;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                pk5 pk5Var = t38Var.i;
                p28 p28Var8 = t38Var.j;
                return gzs.f(pk5Var, t38Var.a(), t38Var.k(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var8.c3.get(), t38Var.k(), (o220) p28Var8.da.get(), (ky10) p28Var8.ka.get(), t38Var.b(), (hz0) p28Var8.T2.get()), new g1t((ofy) p28Var8.c3.get(), t38Var.k(), (ky10) p28Var8.ka.get(), t38Var.b(), (hz0) p28Var8.T2.get()));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                ige igeVarG = t38Var.g();
                n nVarO = sh5.o(p28Var);
                ftg ftgVarE = t38Var.e();
                yif yifVar = (yif) p28Var.y7.get();
                gw7 gw7VarY = p28Var.Y();
                p28 p28Var9 = t38Var.j;
                return new da2(igeVarG, nVarO, ftgVarE, yifVar, gw7VarY, new qhf((mlw) p28Var9.H5.get(), t38Var.c(), (tfj) p28Var9.D2.get()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                sx5 sx5Var2 = t38Var.c;
                p28 p28Var10 = t38Var.j;
                l8i viewLifecycleOwner = t38Var.d.getViewLifecycleOwner();
                viewLifecycleOwner.getClass();
                gv10 gv10VarV = e00.v(t38Var.c, (hz0) p28Var10.T2.get(), (yle) t38Var.k.E1.get());
                io6 io6Var2 = (io6) p28Var10.l3.get();
                FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                firebaseCrashlytics.getClass();
                l75 l75Var = new l75(io6Var2, firebaseCrashlytics, (byte) 1);
                ene eneVar = (ene) p28Var.u4.get();
                eneVar.getClass();
                return new lh6(viewLifecycleOwner, gv10VarV, l75Var, eneVar);
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                sx5 sx5Var3 = t38Var.c;
                z13 z13Var = (z13) t38Var.k.A.get();
                z13Var.getClass();
                return new qvv(new ox50(z13Var), (rs00) qy7Var.V1.get(), (us00) qy7Var.W1.get());
            case 30:
                return new uvv(t38Var.f(), (ene) p28Var.u4.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new fx7(this, (byte) 11);
            case 32:
                return new eyv((ozq) p28Var.u3.get());
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object y() {
        o38 o38Var = (o38) this.e;
        byte b = 0;
        byte b2 = 1;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                return new g0k((i0k) ((dor) o38Var.d).get());
            case 1:
                return new i0k();
            case 2:
                return new nx7(this, b2);
            case 3:
                return new ox7(this, b2);
            case 4:
                return new px7(this, b2);
            case 5:
                Object obj = o38Var.j;
                return new sum(oo3.r(cn1.c(0, 0, null, 7)), p28Var.X(), (xak) p28Var.la.get(), (ti00) p28Var.r5.get());
            case 6:
                o38Var.getClass();
                pl1 pl1VarA = xfg.a(13);
                m18 m18Var = (m18) o38Var.k;
                i3t i3tVar = (i3t) m18Var.j.get();
                lce lceVar = (lce) m18Var.k.get();
                i3tVar.getClass();
                lceVar.getClass();
                pl1VarA.g(b9e.class, new ds7(i3tVar, lceVar, b2));
                i3t i3tVar2 = (i3t) m18Var.j.get();
                lce lceVar2 = (lce) m18Var.k.get();
                i3tVar2.getClass();
                lceVar2.getClass();
                pl1VarA.g(ixx.class, new ds7(i3tVar2, lceVar2, (byte) 2));
                pl1VarA.g(j9z.class, m18Var.i());
                pl1VarA.g(vap.class, m18Var.h());
                pl1VarA.g(com.qazaqtour.qazaqtour.ui.parks.b.class, m18Var.y.get());
                pl1VarA.g(n1g.class, m18Var.z.get());
                pl1VarA.g(ty.class, m18Var.A.get());
                pl1VarA.g(b9.class, m18Var.B.get());
                pl1VarA.g(bqp.class, m18Var.C.get());
                pl1VarA.g(zdp.class, m18Var.N.get());
                pl1VarA.g(skp.class, m18Var.O.get());
                pl1VarA.g(tki.class, ((dor) o38Var.h).get());
                pl1VarA.g(uad.class, ((dor) o38Var.o).get());
                return new aqu(pl1VarA.d(true));
            case 7:
                return new v38(this, b);
            case 8:
                pk5 pk5Var = ((m18) this.d).f;
                cu cuVarA = o38Var.a();
                p28 p28Var2 = (p28) o38Var.c;
                return gzs.f(pk5Var, cuVarA, o38Var.k(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var2.c3.get(), o38Var.k(), (o220) p28Var2.da.get(), (ky10) p28Var2.ka.get(), o38Var.b(), (hz0) p28Var2.T2.get()), new g1t((ofy) p28Var2.c3.get(), o38Var.k(), (ky10) p28Var2.ka.get(), o38Var.b(), (hz0) p28Var2.T2.get()));
            case 9:
                return new v38(this, b2);
            case 10:
                return t58.a((vo5) o38Var.j);
            default:
                r82.g(b3);
                return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.eor
    public final Object get() {
        Object i75Var;
        Object g5qVar;
        byte b = this.a;
        tyr tyrVar = tyr.a;
        byte b2 = 26;
        Object obj = this.d;
        byte b3 = this.c;
        p28 p28Var = this.b;
        Object obj2 = this.e;
        byte b4 = 1;
        byte b5 = 2;
        byte b6 = 0;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        switch (b) {
            case 0:
                tx7 tx7Var = (tx7) obj;
                lx7 lx7Var = (lx7) obj2;
                switch (b3) {
                    case 0:
                        return new mz7(p28Var, tx7Var, lx7Var, b5);
                    case 1:
                        return new mz7(p28Var, tx7Var, lx7Var, b4);
                    case 2:
                        return new mz7(p28Var, tx7Var, lx7Var, objArr == true ? 1 : 0);
                    case 3:
                        return new mz7(p28Var, tx7Var, lx7Var, (byte) 3);
                    case 4:
                        return new g5q(new sb60((yza) lx7Var.c.y4.get(), (sca) lx7Var.j.get(), (tfa) lx7Var.k.get(), (lna) lx7Var.l.get(), (wca) lx7Var.m.get(), (nga) lx7Var.n.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) lx7Var.c.r3.get(), (byte) 2));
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
                        return new ihs((eit) lx7Var.p.get(), (shs) lx7Var.q.get());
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
                        return new net((ucs) lx7Var.v.get(), (hz0) p28Var.T2.get());
                    case 17:
                        return new ucs();
                    case 18:
                        return new xcp((ybp) p28Var.E7.get());
                    case 19:
                        dor dorVar = lx7Var.y;
                        p28 p28Var2 = lx7Var.c;
                        return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) lx7Var.z.get(), (u8y) lx7Var.A.get(), (r6y) lx7Var.B.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) lx7Var.C.get(), new kx50(p28Var2.h0(), b2));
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
                        auf aufVar = (auf) lx7Var.F.get();
                        p28 p28Var3 = tx7Var.c;
                        rp1 rp1Var = p28Var3.c;
                        dl dlVar = new dl(rp1Var.b, (ti00) p28Var3.r5.get(), (s9) p28Var3.V2.get(), new vu((s9) tx7Var.c.V2.get()), (sfk) p28Var3.E5.get(), (ov7) tx7Var.f.get(), p28Var3.L(), new pn3(rp1Var.b));
                        p28 p28Var4 = lx7Var.c;
                        return new fs6(aufVar, dlVar, new xme((hz0) p28Var4.T2.get(), (io6) p28Var4.M2.get()));
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        return new auf((zca) lx7Var.E.get(), (yza) p28Var.y4.get());
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        return t58.f((yct) p28Var.R4.get());
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        lx7Var.getClass();
                        p28 p28Var5 = lx7Var.c;
                        return new dms(new hjf((ozq) p28Var5.u3.get(), (s9) p28Var5.V2.get()), new jjf((ozq) p28Var5.u3.get(), (s9) p28Var5.V2.get()), (cms) lx7Var.H.get());
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        return new cms((hz0) p28Var.T2.get());
                    case 30:
                        return new hi8((hz0) p28Var.T2.get());
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        return new lmz((hz0) p28Var.T2.get());
                    case 32:
                        return new jht();
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        return new l9p(lx7Var.a);
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        return new sz1(lx7Var.a);
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        return new hbr(p28Var.d2(), (f9w) lx7Var.Q.get(), (baw) p28Var.S8.get());
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        return new j9w((f3h) p28Var.L9.get(), (dte) p28Var.U9.get(), (h64) p28Var.ja.get(), (f2h) lx7Var.O.get(), (io6) p28Var.M2.get(), (aaw) lx7Var.P.get());
                    case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                        return new f2h((yn10) p28Var.F7.get());
                    case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                        return new aaw(p28Var.c.b, (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
                    case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                        return new fx7(this, objArr2 == true ? 1 : 0);
                    case 40:
                        return new juo((uwl) tx7Var.i.get(), (jiu) lx7Var.T.get());
                    case 41:
                        pk5 pk5Var = lx7Var.b;
                        p28 p28Var6 = lx7Var.c;
                        return gzs.f(pk5Var, gzs.a(pk5Var, (hm2) p28Var6.k3.get(), (mk1) lx7Var.a, (u8h) p28Var6.p4.get()), lx7Var.f(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var6.c3.get(), lx7Var.f(), (o220) p28Var6.da.get(), (ky10) p28Var6.ka.get(), lx7Var.a(), (hz0) p28Var6.T2.get()), new g1t((ofy) p28Var6.c3.get(), lx7Var.f(), (ky10) p28Var6.ka.get(), lx7Var.a(), (hz0) p28Var6.T2.get()));
                    case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                        return new gx7(this);
                    case ct10.UUID_FIELD_NUMBER /* 43 */:
                        return new fwe((sma) lx7Var.V.get(), (yza) p28Var.y4.get(), p28Var.W0(), (ofy) p28Var.c3.get());
                    case 44:
                        return t58.g((yct) p28Var.R4.get());
                    case 45:
                        return new vvk();
                    case 46:
                        return new hx7(this);
                    case 47:
                        lpv lpvVar = (lpv) p28Var.md.get();
                        yza yzaVar = (yza) p28Var.y4.get();
                        lx7Var.getClass();
                        new us5((byte) 23, objArr3 == true ? 1 : 0);
                        return new uaq(lpvVar, yzaVar, new gaq());
                    case 48:
                        return new i3t((hz0) p28Var.T2.get());
                    case 49:
                        return new ix7(this, (byte) 0);
                    case 50:
                        return new jx7(this, (byte) 0);
                    case 51:
                        return new kt00((k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
                    case 52:
                        return new ft3(kf60.B(p28Var.c.b));
                    default:
                        r82.g(b3);
                        return null;
                }
            case 1:
                wx7 wx7Var = (wx7) obj2;
                switch (b3) {
                    case 0:
                        a0t a0tVar2 = new a0t();
                        dor dorVar2 = wx7Var.d;
                        p28 p28Var7 = wx7Var.c;
                        i75Var = new i75(a0tVar2, (k75) dorVar2.get(), (zz5) wx7Var.e.get(), new vi((hz0) p28Var7.T2.get(), (byte) 0), wx7Var.e(), (hne) wx7Var.g.get(), new owm((j6b) p28Var7.r3.get()), (aen) p28Var.Ra.get(), new kx50(((qy7) obj).g.h0(), b2), p28Var.h0(), (zct) p28Var.Sa.get(), new aa9((hz0) p28Var7.T2.get(), (byte) 1));
                        break;
                    case 1:
                        return new k75();
                    case 2:
                        return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
                    case 3:
                        Object obj3 = wx7Var.o;
                        ba20 ba20Var = (ba20) p28Var.U3.get();
                        ba20Var.getClass();
                        return ba20Var;
                    case 4:
                        return new hne(p28Var.m1(), (s9) p28Var.V2.get());
                    case 5:
                        dor dorVar3 = wx7Var.h;
                        p28 p28Var8 = wx7Var.c;
                        i75Var = new hrx(new zt9(new anc((oal) dorVar3.get(), (g4y) p28Var8.I3.get()), (ofy) p28Var8.c3.get(), (hz0) p28Var8.T2.get()), new pl40(p28Var8.u(), new qf4((hgc) p28Var8.r3.get(), (byte) 0)), new f2w(p28Var8.F1(), (ofy) p28Var8.c3.get()), new k3l((dsn) p28Var8.q7.get(), p28Var8.s(), (ofy) p28Var8.c3.get()), new f2w(kzw.i((hm2) p28Var8.k3.get(), (yza) p28Var8.y4.get(), (l720) p28Var8.Za.get(), (v720) p28Var8.ab.get(), (ofy) p28Var8.c3.get(), (s9) p28Var8.V2.get(), p28Var8.D2()), p28Var8.L(), (ofy) p28Var8.c3.get()), new f2w((fd30) p28Var8.eb.get(), (nc30) wx7Var.i.get(), new qf4((hgc) p28Var8.r3.get(), (byte) 8), (io6) p28Var8.M2.get()));
                        break;
                    case 6:
                        return new oal((zk) p28Var.Ya.get(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
                    case 7:
                        return new nc30();
                    case 8:
                        return new aqu(xfg.h(jm.class, (y62) wx7Var.j.get()));
                    case 9:
                        return new vx7(this, objArr4 == true ? 1 : 0);
                    case 10:
                        return new fx7(this, b4);
                    case 11:
                        return new kpe((yif) p28Var.y7.get(), (bte) p28Var.v7.get());
                    case 12:
                        return new rcn((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
                    case 13:
                        Object obj4 = wx7Var.o;
                        p28 p28Var9 = wx7Var.c;
                        ActivityTabsFragment activityTabsFragment = (ActivityTabsFragment) wx7Var.p;
                        g0r g0rVar = (g0r) p28Var.A2.get();
                        gwp gwpVar = new gwp((ozq) p28Var9.u3.get());
                        wvp wvpVar = new wvp((hz0) p28Var9.T2.get(), p28Var9.g1(), new gwp((ozq) p28Var9.u3.get()), new awp((ozq) p28Var9.u3.get()), new yvp((ozq) p28Var9.u3.get()));
                        io6 io6Var = (io6) p28Var9.M2.get();
                        io6Var.getClass();
                        g0rVar.getClass();
                        return new nhf(new swp(new pwp(activityTabsFragment), gwpVar, wvpVar, io6Var), tyrVar, new aq8("android.permission.POST_NOTIFICATIONS", wl6.d, g0rVar));
                    default:
                        r82.g(b3);
                        return null;
                }
                return i75Var;
            case 2:
                return a();
            case 3:
                xe7 xe7Var = (xe7) obj2;
                switch (b3) {
                    case 0:
                        return SubscriptionManagementActivity.d;
                    case 1:
                        return new ny7(this);
                    case 2:
                        return new orr((ssr) ((dor) xe7Var.h).get());
                    case 3:
                        return new ssr((jeu) p28Var.A9.get(), (z8t) ((dor) xe7Var.g).get(), (zrr) p28Var.E9.get());
                    case 4:
                        return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) ((dor) xe7Var.f).get(), (yza) ((p28) xe7Var.c).y4.get()));
                    case 5:
                        return t58.s((yct) p28Var.R4.get());
                    case 6:
                        ypu ypuVar = new ypu(b4);
                        xpu xpuVar = new xpu(b4);
                        fa faVar = (fa) p28Var.k7.get();
                        p28 p28Var10 = (p28) xe7Var.c;
                        return new crr(ypuVar, xpuVar, faVar, new zt9(p28Var10.B2(), (s9) p28Var10.V2.get(), (aqr) ((kx7) xe7Var.j).get()), (to6) p28Var.L2.get(), (io6) p28Var.x8.get(), (tfj) p28Var.D2.get(), (aqr) ((kx7) xe7Var.j).get());
                    case 7:
                        return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
                    case 8:
                        return new fwe((sma) ((dor) xe7Var.l).get(), (yza) p28Var.y4.get(), p28Var.W0(), (ofy) p28Var.c3.get());
                    case 9:
                        return t58.g((yct) p28Var.R4.get());
                    case 10:
                        return new oy7(this);
                    default:
                        r82.g(b3);
                        return null;
                }
            case 4:
                ry7 ry7Var = (ry7) obj2;
                p28 p28Var11 = (p28) ry7Var.c;
                switch (b3) {
                    case 0:
                        return new rcn((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
                    case 1:
                        CommunityFeedPagesFragment communityFeedPagesFragment = (CommunityFeedPagesFragment) ry7Var.f;
                        g0r g0rVar2 = (g0r) p28Var.A2.get();
                        gwp gwpVar2 = new gwp((ozq) p28Var11.u3.get());
                        wvp wvpVar2 = new wvp((hz0) p28Var11.T2.get(), p28Var11.g1(), new gwp((ozq) p28Var11.u3.get()), new awp((ozq) p28Var11.u3.get()), new yvp((ozq) p28Var11.u3.get()));
                        io6 io6Var2 = (io6) p28Var11.M2.get();
                        io6Var2.getClass();
                        g0rVar2.getClass();
                        return new nhf(new swp(new pwp(communityFeedPagesFragment), gwpVar2, wvpVar2, io6Var2), tyrVar, new aq8("android.permission.POST_NOTIFICATIONS", wl6.d, g0rVar2));
                    case 2:
                        return new i75(new a0t(), (k75) ((dor) ry7Var.h).get(), (zz5) ((dor) ry7Var.i).get(), new vi((hz0) p28Var11.T2.get(), (byte) 0), new tuc((s9) p28Var11.V2.get(), (g2h) ((dor) ry7Var.j).get(), (io6) p28Var11.M2.get()), (hne) ((dor) ry7Var.k).get(), new owm((j6b) p28Var11.r3.get()), (aen) p28Var.Ra.get(), new kx50(((qy7) obj).g.h0(), b2), p28Var.h0(), (zct) p28Var.Sa.get(), new aa9((hz0) p28Var11.T2.get(), (byte) 1));
                    case 3:
                        return new k75();
                    case 4:
                        return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
                    case 5:
                        ba20 ba20Var2 = (ba20) p28Var.U3.get();
                        ba20Var2.getClass();
                        return ba20Var2;
                    case 6:
                        return new hne(p28Var.m1(), (s9) p28Var.V2.get());
                    case 7:
                        return new fx7(this, b5);
                    case 8:
                        return new kpe((yif) p28Var.y7.get(), (bte) p28Var.v7.get());
                    default:
                        r82.g(b3);
                        return null;
                }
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
                return q();
            case 21:
                return r();
            case 22:
                return s();
            case 23:
                return t();
            case 24:
                return u();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return v();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return w();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return x();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return y();
            default:
                p38 p38Var = (p38) obj2;
                switch (b3) {
                    case 0:
                        p28 p28Var12 = p38Var.c;
                        p28 p28Var13 = p38Var.c;
                        g5qVar = new g5q(new sb60((yza) p28Var12.y4.get(), (sca) p38Var.d.get(), (tfa) p38Var.e.get(), (lna) p38Var.f.get(), (wca) p38Var.g.get(), (nga) p38Var.h.get()), new zdk((yza) p28Var13.y4.get(), (sda) p38Var.i.get(), (uma) p38Var.j.get(), (cna) p38Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var13.r3.get(), (byte) 2));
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
                        return hki.e((yct) p28Var.R4.get());
                    case 7:
                        return hki.h((yct) p28Var.R4.get());
                    case 8:
                        return hki.i((yct) p28Var.R4.get());
                    case 9:
                        return new ihs((eit) ((dor) p38Var.o).get(), (shs) ((dor) p38Var.p).get());
                    case 10:
                        return new eit((hz0) p28Var.T2.get());
                    case 11:
                        return new shs((hz0) p28Var.T2.get());
                    case 12:
                        ta2 ta2Var3 = (ta2) p28Var.w9.get();
                        a0t a0tVar3 = new a0t();
                        q0b q0bVar3 = tvu.a;
                        cn3.D(q0bVar3);
                        gif gifVar3 = tvu.e;
                        cn3.D(gifVar3);
                        return new iet(ta2Var3, a0tVar3, q0bVar3, gifVar3);
                    case 13:
                        ta2 ta2Var4 = (ta2) p28Var.w9.get();
                        vo5 vo5Var2 = new vo5();
                        q0b q0bVar4 = tvu.a;
                        cn3.D(q0bVar4);
                        gif gifVar4 = tvu.e;
                        cn3.D(gifVar4);
                        return new mgt(ta2Var4, vo5Var2, q0bVar4, gifVar4);
                    case 14:
                        return new art((hz0) p28Var.T2.get());
                    case 15:
                        return new net((ucs) p38Var.u.get(), (hz0) p28Var.T2.get());
                    case 16:
                        return new ucs();
                    case 17:
                        return new xcp((ybp) p28Var.E7.get());
                    case 18:
                        dor dorVar4 = p38Var.x;
                        p28 p28Var14 = p38Var.c;
                        return new b9y((ltc) dorVar4.get(), new tnt((s9) p28Var14.V2.get(), (ofy) p28Var14.c3.get(), kf60.B(p28Var14.c.b)), (ofy) p28Var.c3.get(), (htc) p38Var.y.get(), (u8y) p38Var.z.get(), (r6y) p38Var.A.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var14.T2.get(), (s9) p28Var14.V2.get(), (ofy) p28Var14.c3.get()), (m8y) p38Var.B.get(), new kx50(p28Var14.h0(), b2));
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
                        return new g0k((i0k) p38Var.D.get());
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        return new i0k();
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        return new nx7(this, b5);
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        return new ox7(this, b5);
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        return new px7(this, b5);
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        Object obj5 = p38Var.l;
                        g5qVar = new sum(oo3.r(cn1.c(0, 0, null, 7)), p28Var.X(), (xak) p28Var.la.get(), (ti00) p28Var.r5.get());
                        break;
                    case 30:
                        return new aqu(xfg.i(x8p.class, (y62) p38Var.J.get(), tki.class, (y62) p38Var.L.get(), uad.class, (y62) p38Var.N.get()));
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        return new x38(this, b6);
                    case 32:
                        return new x38(this, b4);
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        pk5 pk5Var2 = (pk5) ((xe7) obj).d;
                        cu cuVarA = p38Var.a();
                        p28 p28Var15 = p38Var.c;
                        return gzs.f(pk5Var2, cuVarA, p38Var.i(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var15.c3.get(), p38Var.i(), (o220) p28Var15.da.get(), (ky10) p28Var15.ka.get(), p38Var.b(), (hz0) p28Var15.T2.get()), new g1t((ofy) p28Var15.c3.get(), p38Var.i(), (ky10) p28Var15.ka.get(), p38Var.b(), (hz0) p28Var15.T2.get()));
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        return new x38(this, b5);
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        return t58.a((vo5) p38Var.l);
                    default:
                        r82.g(b3);
                        return null;
                }
                return g5qVar;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kx7(p28 p28Var, Object obj, Object obj2, int i, byte b) {
        this.a = b;
        this.b = p28Var;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }
}
