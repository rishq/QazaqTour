package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.res.Resources;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.apiclient.GlideResponseInterceptor;
import com.qazaqtour.qazaqtour.apiclient.IQazaqTourService;
import com.qazaqtour.qazaqtour.apiclient.ServiceUsersV4;
import com.qazaqtour.invalid.localmunity.connections.integrations.permission.a;
import com.qazaqtour.invalid.localmunity.connections.integrations.suggestions.ConnectSuggestionsFragment;
import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostActivity;
import com.qazaqtour.qazaqtour.ui.map.mapviewcontrols.bottomsheet.mapoptions.n;
import com.qazaqtour.qazaqtour.ui.user.contentlist.UserContentListActivity;
import com.qazaqtour.qazaqtour.ui.user.detail.UserDetailsFragment;
import com.qazaqtour.qazaqtour.ui.user.profile.photo.UserProfilePhotoFragment;
import com.qazaqtour.qazaqtour.ui.user.reviews.ThirdPartyReviewsFragment;
import com.qazaqtour.cmty.collab.lists.ui.b;
import com.qazaqtour.feature.subscription.mgmt.ui.SubscriptionManagementActivity;
import com.qazaqtour.feature.trip.assistant.ui.TripAssistantActivity;
import com.qazaqtour.infra.map.data.offline.DatabaseDownloadStatus;
import com.qazaqtour.shared.offline.ui.smartdownloads.SmartDownloadActivity;
import com.google.firebase.crashlytics.FirebaseCrashlytics;
import com.google.gson.Gson;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import okhttp3.OkHttpClient;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class k28 implements dor {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final byte c;
    public final p61 d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ k28(p28 p28Var, p61 p61Var, int i, byte b) {
        this.a = b;
        this.b = p28Var;
        this.d = p61Var;
        this.c = i;
    }

    private final Object a() {
        ry7 ry7Var = (ry7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new ah3((xo1) p28Var.J9.get());
            case 1:
                j6b j6bVar = (j6b) p28Var.r3.get();
                p28 p28Var2 = (p28) ry7Var.c;
                return new ka(j6bVar, new rk2((xga) rr4.e((yct) p28Var2.P3.get(), xga.class), p28Var2.t()), p28Var.o0(), (k28) ry7Var.g, (io6) p28Var.M2.get());
            case 2:
                return new u9((ozq) p28Var.u3.get(), (s9) p28Var.V2.get());
            case 3:
                return new ntv((thc) p28Var.p3.get(), (fuv) ((dor) ry7Var.d).get(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
            case 4:
                return fuv.a;
            case 5:
                return new m2q((ozq) p28Var.u3.get(), (ofy) p28Var.c3.get());
            case 6:
                return new d8w(p28Var.W0(), (s0o) p28Var.N3.get(), new dz2((j6b) ((p28) ry7Var.c).r3.get(), (byte) 4));
            case 7:
                return new e8w((m2q) ((k28) ry7Var.j).get(), new dz2((j6b) ((p28) ry7Var.c).r3.get(), (byte) 4), p28Var.W0());
            case 8:
                p28 p28Var3 = (p28) ry7Var.c;
                ofy ofyVar = (ofy) p28Var3.c3.get();
                pf4 pf4Var = new pf4((byte) 4);
                pf4 pf4Var2 = new pf4((byte) 3);
                pf4 pf4Var3 = new pf4((byte) 2);
                wmb wmbVar = new wmb((byte) 0);
                pf4 pf4Var4 = new pf4((byte) 1);
                vuf vufVar = new vuf(new p37(new bp1((ozq) p28Var3.u3.get()), (byte) 12));
                wmb wmbVar2 = new wmb((byte) 1);
                pf4 pf4Var5 = new pf4((byte) 7);
                pf4 pf4Var6 = new pf4((byte) 14);
                pf4 pf4Var7 = new pf4((byte) 9);
                mtd mtdVar = new mtd(new ecf((Object) p28Var3.B0(), (byte) 1), (byte) 0);
                mtd mtdVar2 = new mtd(new n030(p28Var3.a0()));
                ddr ddrVar = new ddr((s9) p28Var3.V2.get(), (byte) 4);
                ddr ddrVar2 = new ddr((s9) p28Var3.V2.get(), (byte) 1);
                pop popVar = (pop) p28Var3.H8.get();
                popVar.getClass();
                mtd mtdVar3 = new mtd(popVar);
                ddr ddrVar3 = new ddr((s9) p28Var3.V2.get(), (byte) 2);
                ddr ddrVar4 = new ddr((s9) p28Var3.V2.get(), (byte) 5);
                ddr ddrVar5 = new ddr((s9) p28Var3.V2.get(), (byte) 3);
                ddr ddrVar6 = new ddr((s9) p28Var3.V2.get(), (byte) 8);
                rvs rvsVarX = e00.x((s9) p28Var3.V2.get(), p28Var3.Z0(), (ote) p28Var3.N8.get());
                ddr ddrVar7 = new ddr((s9) p28Var3.V2.get(), (byte) 10);
                ddr ddrVar8 = new ddr((s9) p28Var3.V2.get(), (byte) 7);
                ddr ddrVar9 = new ddr((s9) p28Var3.V2.get(), (byte) 6);
                ddr ddrVar10 = new ddr((s9) p28Var3.V2.get(), (byte) 0);
                vuf vufVar2 = new vuf((s9) p28Var3.V2.get());
                u620 u620Var = (u620) p28Var3.U3.get();
                s9 s9Var = (s9) p28Var3.V2.get();
                u620Var.getClass();
                b520 b520Var = new b520(u620Var, s9Var);
                u620 u620Var2 = (u620) p28Var3.U3.get();
                u620Var2.getClass();
                vuf vufVar3 = new vuf(u620Var2);
                ddr ddrVar11 = new ddr((s9) p28Var3.V2.get(), (byte) 9);
                pf4 pf4Var8 = new pf4((byte) 6);
                deq deqVar = new deq((s9) p28Var3.V2.get(), (byte) 0);
                gb5 gb5Var = new gb5((s9) p28Var3.V2.get());
                u620 u620Var3 = (u620) p28Var3.U3.get();
                s9 s9Var2 = (s9) p28Var3.V2.get();
                u620Var3.getClass();
                b520 b520Var2 = new b520(u620Var3, s9Var2);
                ebk ebkVar = (ebk) p28Var3.E5.get();
                s9 s9Var3 = (s9) p28Var3.V2.get();
                ebkVar.getClass();
                kfi kfiVar = new kfi(ebkVar, s9Var3);
                sxu sxuVar = new sxu();
                kfi kfiVar2 = new kfi((s9) p28Var3.V2.get(), (jni) p28Var3.O8.get());
                deq deqVar2 = new deq((s9) p28Var3.V2.get(), (byte) 1);
                pf4 pf4Var9 = new pf4((byte) 8);
                String str = t7v.a;
                cn3.D(str);
                i3r i3rVarC = kzw.c(str, (gjr) p28Var3.P8.get(), (s9) p28Var3.V2.get());
                pf4 pf4Var10 = new pf4((byte) 10);
                pf4 pf4Var11 = new pf4(new us5((byte) 19, false));
                pf4 pf4Var12 = new pf4(HttpConstants.CR);
                nn3.Companion.getClass();
                nn3 nn3VarA = mn3.a();
                nn3 nn3Var = nn3.Prod;
                boolean z = nn3VarA == nn3Var;
                tb60 tb60VarF = p28Var3.F();
                to6 to6Var = (to6) p28Var3.L2.get();
                sr1 sr1VarF = p28Var3.f();
                to6Var.getClass();
                vaw vawVar = new vaw(z, tb60VarF, to6Var, sr1VarF);
                boolean z2 = mn3.a() == nn3Var;
                tb60 tb60VarF2 = p28Var3.F();
                to6 to6Var2 = (to6) p28Var3.L2.get();
                sr1 sr1VarF2 = p28Var3.f();
                to6Var2.getClass();
                mbw mbwVar = new mbw(z2, tb60VarF2, to6Var2, sr1VarF2);
                ebk ebkVar2 = (ebk) p28Var3.E5.get();
                s9 s9Var4 = (s9) p28Var3.V2.get();
                ebkVar2.getClass();
                vt7 vt7Var = new vt7(ebkVar2, s9Var4);
                u620 u620Var4 = (u620) p28Var3.U3.get();
                s9 s9Var5 = (s9) p28Var3.V2.get();
                u620Var4.getClass();
                return new ui8(new zk60(ofyVar, cgg.v(pf4Var, pf4Var2, pf4Var3, wmbVar, pf4Var4, vufVar, wmbVar2, pf4Var5, pf4Var6, pf4Var7, mtdVar, mtdVar2, ddrVar, ddrVar2, mtdVar3, ddrVar3, ddrVar4, ddrVar5, ddrVar6, rvsVarX, ddrVar7, ddrVar8, ddrVar9, ddrVar10, vufVar2, b520Var, vufVar3, ddrVar11, pf4Var8, deqVar, gb5Var, b520Var2, kfiVar, sxuVar, kfiVar2, deqVar2, pf4Var9, i3rVarC, pf4Var10, pf4Var11, pf4Var12, vawVar, mbwVar, vt7Var, new mtd(u620Var4, s9Var5), new mtd(p28Var3.z0()), new pf4((byte) 5), new mtd(new pxm(p28Var3.a0())), new pf4((byte) 12), new pf4((byte) 0), new pf4((byte) 15), new mtd(p28Var3.a1()))), (s9) p28Var.V2.get());
            case 9:
                return new jn3((ene) p28Var.u4.get(), (c9w) p28Var.V9.get(), (g0r) p28Var.W9.get());
            case 10:
                return new lk3((io6) p28Var.M2.get(), (OkHttpClient) p28Var.w4.get(), (tfj) p28Var.D2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object b() {
        pz7 pz7Var = (pz7) this.d;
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
                ov9 ov9VarB = p28Var.B();
                dor dorVar2 = pz7Var.s;
                p28 p28Var3 = pz7Var.c;
                ssr ssrVar = (ssr) dorVar2.get();
                ymx ymxVar = (ymx) p28Var.ia.get();
                dte dteVar = (dte) p28Var.U9.get();
                qmx qmxVar = new qmx((j1e) pz7Var.t.get());
                s0o s0oVar = (s0o) p28Var.N3.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                tfj tfjVar = (tfj) p28Var.D2.get();
                ozq ozqVar = (ozq) p28Var3.u3.get();
                ozqVar.getClass();
                return new nmx(ov9VarB, ssrVar, ymxVar, dteVar, qmxVar, s0oVar, hz0Var, tfjVar, new tb60(new acc(ozqVar), new wv((hgc) p28Var3.r3.get(), (byte) 4), false, HttpConstants.CR), new yuf((j6b) p28Var3.r3.get()), (xmx) p28Var.J8.get());
            case 22:
                return new ssr((jeu) p28Var.A9.get(), (z8t) pz7Var.r.get(), (zrr) p28Var.E9.get());
            case 23:
                return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) pz7Var.q.get(), (yza) pz7Var.c.y4.get()));
            case 24:
                return t58.s((yct) p28Var.R4.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new j1e((tfj) p28Var.D2.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new drs(new zk60((qca) p28Var.gd.get(), (yza) p28Var.y4.get()), (hz0) p28Var.T2.get(), (tf10) pz7Var.u.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new fvs((ote) p28Var.N8.get(), new chg((byte) 14), (xmx) p28Var.J8.get(), (ofy) p28Var.c3.get(), (sol) p28Var.T8.get(), (s9) p28Var.V2.get(), (v030) pz7Var.v.get(), (hz0) p28Var.T2.get(), (wo4) p28Var.s7.get(), new pl40((yca) p28Var.hd.get(), (yza) p28Var.y4.get(), (tf10) p28Var.id.get()));
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new v030((kfa) p28Var.y9.get(), (yza) p28Var.y4.get(), (s0o) p28Var.N3.get(), (ene) p28Var.u4.get(), p28Var.E2(), (s9) p28Var.V2.get(), p28Var.f(), (io6) p28Var.M2.get(), (tfj) p28Var.D2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new q28(this);
            case 30:
                return new fpe(new x66((hgc) pz7Var.c.r3.get(), (byte) 2), new ez6((hgc) p28Var.r3.get(), (byte) 5), (to6) p28Var.L2.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new b9t(new ca3((fpe) ((dor) pz7Var.w).get()), (q9t) pz7Var.x.get());
            case 32:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object c() {
        r28 r28Var = (r28) this.d;
        byte b = 26;
        byte b2 = 3;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                return new g5q(new sb60((yza) r28Var.c.y4.get(), (sca) r28Var.d.get(), (tfa) r28Var.e.get(), (lna) r28Var.f.get(), (wca) r28Var.g.get(), (nga) r28Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) r28Var.c.r3.get(), (byte) 2));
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
                return new ihs((eit) r28Var.j.get(), (shs) r28Var.k.get());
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
                return new net((ucs) r28Var.p.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = r28Var.s;
                p28 p28Var2 = r28Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) r28Var.t.get(), (u8y) r28Var.u.get(), (r6y) r28Var.v.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) r28Var.w.get(), new kx50(p28Var2.h0(), b));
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
                ep4 ep4Var = (ep4) r28Var.y.get();
                xmx xmxVar = (xmx) p28Var.J8.get();
                gjr gjrVar = (gjr) p28Var.P8.get();
                s9 s9Var = (s9) p28Var.V2.get();
                vwe vweVar = (vwe) p28Var.S9.get();
                fuv fuvVar = (fuv) r28Var.z.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                pv5 pv5Var = new pv5();
                v9 v9VarH0 = p28Var.h0();
                kx50 kx50Var = new kx50(r28Var.c.h0(), b);
                f3h f3hVar = (f3h) p28Var.L9.get();
                e8t e8tVar = (e8t) r28Var.B.get();
                dg10 dg10VarB2 = p28Var.B2();
                m2q m2qVar = (m2q) r28Var.C.get();
                bte bteVar = (bte) p28Var.v7.get();
                ozq ozqVar = (ozq) p28Var.u3.get();
                ozqVar.getClass();
                return new kp10(ep4Var, xmxVar, gjrVar, s9Var, vweVar, fuvVar, ofyVar, pv5Var, v9VarH0, kx50Var, f3hVar, e8tVar, dg10VarB2, m2qVar, bteVar, new acc(ozqVar), (s5a) r28Var.D.get());
            case 22:
                return new fp4((oj10) p28Var.G9.get());
            case 23:
                return fuv.a;
            case 24:
                h2r h2rVar = (h2r) p28Var.s4.get();
                yct yctVar = (yct) p28Var.R4.get();
                yctVar.getClass();
                xla xlaVar = (xla) yctVar.b(xla.class);
                cn3.D(xlaVar);
                return new e8t(h2rVar, xlaVar, (tf10) r28Var.A.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new m2q((ozq) p28Var.u3.get(), (ofy) p28Var.c3.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new krr((xmx) p28Var.J8.get(), p28Var.B(), (zrr) p28Var.E9.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new yss((cuv) r28Var.G.get(), (ote) p28Var.N8.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return cuv.a;
            case 30:
                s9 s9Var2 = (s9) p28Var.V2.get();
                v9 v9VarH1 = p28Var.h0();
                dor dorVar2 = r28Var.I;
                p28 p28Var3 = r28Var.c;
                hoe hoeVar = (hoe) dorVar2.get();
                j6b j6bVar = (j6b) p28Var.r3.get();
                q5l q5lVar = new q5l((k98) p28Var3.o3.get());
                thc thcVar = (thc) p28Var.p3.get();
                hm2 hm2Var = (hm2) p28Var.U2.get();
                hm2Var.getClass();
                pv5 pv5Var2 = new pv5();
                pl40 pl40VarG1 = p28Var.G1();
                fa faVar = (fa) p28Var.k7.get();
                hm2 hm2Var2 = (hm2) p28Var.U2.get();
                hm2Var2.getClass();
                return new f47(s9Var2, v9VarH1, hoeVar, j6bVar, q5lVar, thcVar, hm2Var, pv5Var2, pl40VarG1, faVar, hm2Var2, new xs4((fa) p28Var3.k7.get(), (yza) p28Var3.y4.get(), (vca) r28Var.J.get(), (ofy) p28Var3.c3.get(), (to6) p28Var3.L2.get()), p28Var.W0(), (bte) p28Var.v7.get(), (to6) p28Var.L2.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                j6b j6bVar2 = (j6b) p28Var.r3.get();
                bne bneVar = new bne((s9) p28Var.V2.get());
                v9 v9VarH2 = p28Var.h0();
                r28Var.getClass();
                return new hoe(j6bVar2, bneVar, v9VarH2, new q5l((k98) r28Var.c.o3.get()));
            case 32:
                egc egcVar = p28Var.v;
                return (vca) rr4.e((yct) p28Var.P3.get(), vca.class);
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                p28 p28Var4 = r28Var.c;
                yza yzaVar = (yza) p28Var4.y4.get();
                xda xdaVar = (xda) r28Var.L.get();
                ofy ofyVar2 = (ofy) p28Var4.c3.get();
                yzaVar.getClass();
                xdaVar.getClass();
                ofyVar2.getClass();
                xme xmeVar = new xme();
                xmeVar.b = yzaVar;
                xmeVar.c = xdaVar;
                xmeVar.d = ofyVar2;
                return new rtd(xmeVar);
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                us5 us5Var = p28Var.x;
                return (xda) rr4.e((yct) p28Var.R4.get(), xda.class);
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                p28 p28Var5 = r28Var.c;
                p28 p28Var6 = r28Var.c;
                return new myn(new kx50(p28Var5.h0(), b), new ynn((ozq) p28Var6.u3.get()), new pqn((ozq) p28Var6.u3.get()), p28Var.y1(), (dsn) p28Var.q7.get(), p28Var.z1(), new lqn((ozq) p28Var.u3.get()));
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new h5z((ozq) p28Var.u3.get(), p28Var.O(), new zk9((j6b) p28Var.r3.get(), (hgc) p28Var.r3.get()), (m8y) r28Var.w.get(), (k98) p28Var.o3.get(), p28Var.A());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                ozq ozqVar2 = (ozq) p28Var.u3.get();
                xf8 xf8Var = (xf8) p28Var.q4.get();
                p28 p28Var7 = r28Var.c;
                return new k0n(ozqVar2, xf8Var, new ftg((fa) p28Var7.k7.get(), (ofy) p28Var7.c3.get(), (n92) p28Var7.h3.get(), (s7s) p28Var7.d7.get(), (io6) p28Var7.M2.get(), (to6) p28Var7.L2.get()), (wz2) p28Var.b9.get(), (sg8) p28Var.a9.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                p28 p28Var8 = r28Var.c;
                p28 p28Var9 = r28Var.c;
                mgk mgkVar = new mgk((ofy) p28Var8.c3.get());
                jp8 jp8VarG = p28Var.G();
                k3l k3lVar = new k3l((io6) p28Var9.x8.get(), (io6) p28Var9.M2.get(), new j1o((m0k) p28Var9.Z4.get(), (dc8) p28Var9.D4.get(), (rle) p28Var9.E5.get(), (ti00) p28Var9.r5.get()), new nu50(p28Var9.c.b, (short) 0), (aty) p28Var9.n5.get());
                mr5 mr5Var = new mr5();
                dor dorVar3 = p28Var9.M2;
                Context context = p28Var9.c.b;
                io6 io6Var = (io6) dorVar3.get();
                io6 io6Var2 = (io6) p28Var9.x8.get();
                fn3 fn3Var = new fn3(context);
                ecf ecfVar = new ecf((Object) new ykg((byte) 8), (byte) 24);
                byte b4 = 5;
                hn3 hn3Var = new hn3(context, b4);
                new sju(b4);
                igu iguVar = new igu(b2);
                kx50 kx50Var2 = new kx50((t43) p28Var9.d5.get());
                io6Var.getClass();
                io6Var2.getClass();
                ov9 ov9Var = new ov9();
                ov9Var.b = io6Var;
                ov9Var.c = io6Var2;
                ov9Var.d = fn3Var;
                ov9Var.f = ecfVar;
                ov9Var.g = hn3Var;
                ov9Var.h = iguVar;
                ov9Var.e = kx50Var2;
                return new wdk(mgkVar, jp8VarG, k3lVar, mr5Var, ov9Var, new dbu(b2));
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                i60 i60VarL = p28Var.l();
                g4y g4yVar = (g4y) p28Var.I3.get();
                p28 p28Var10 = r28Var.c;
                p28 p28Var11 = r28Var.c;
                return new plm(i60VarL, g4yVar, new jad((xac) p28Var10.n9.get(), (qac) p28Var10.r9.get(), (lhg) p28Var10.pa.get(), (gmf) p28Var10.s9.get()), new ez6((hgc) p28Var11.r3.get(), (byte) 3), new t7k((g4y) p28Var11.I3.get()), p28Var.q1(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 40:
                return new g0k((i0k) r28Var.S.get());
            case 41:
                return new i0k();
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new xe20((yvx) p28Var.R2.get(), new vs00(), new ymg((wk3) r28Var.c.O2.get()));
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new drm((k98) p28Var.o3.get(), (ozq) p28Var.u3.get(), (ip2) p28Var.T7.get(), (a420) p28Var.S7.get(), (fzr) p28Var.Sc.get(), (dc8) p28Var.T4.get(), p28Var.z2());
            case 44:
                return new qy1(new ox50(il9.a(p28Var.h7)));
            case 45:
                return new j2y((fzx) p28Var.Lc.get(), (pyx) p28Var.g4.get());
            case 46:
                return new ezb((k3s) p28Var.Ab.get());
            case 47:
                return new k6p((to6) p28Var.L2.get(), (ybp) p28Var.D7.get(), (kv8) p28Var.B7.get(), (g4c) r28Var.Z.get(), (DatabaseDownloadStatus) p28Var.q5.get(), p28Var.H(), p28Var.C0(), (ofy) p28Var.c3.get(), (y830) p28Var.h7.get());
            case 48:
                return kzw.f(r28Var.b, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.T(), new vi((hz0) r28Var.c.T2.get(), (byte) 2), (io6) p28Var.M2.get());
            case 49:
                return new r93((thc) p28Var.p3.get());
            case 50:
                return new b7b((thc) p28Var.p3.get(), (bic) p28Var.n3.get(), (osp) p28Var.Uc.get(), (io6) p28Var.M2.get());
            case 51:
                r28Var.getClass();
                p28 p28Var12 = r28Var.c;
                return new al2(new hjf((ozq) p28Var12.u3.get(), (s9) p28Var12.V2.get()), new jjf((ozq) p28Var12.u3.get(), (s9) p28Var12.V2.get()));
            case 52:
                return new z4w((SharedPreferences) p28Var.z2.get(), (io6) p28Var.M2.get());
            case 53:
                return new fo9((slw) p28Var.K7.get(), (ti00) p28Var.r5.get());
            case 54:
                return new nip(p28Var.F1(), (ozq) p28Var.u3.get());
            case 55:
                jo4 jo4Var = (jo4) r28Var.E1.get();
                vm6 vm6Var = (vm6) p28Var.z8.get();
                p28 p28Var13 = r28Var.c;
                return new tsk(jo4Var, vm6Var, new lm6(kf60.B(p28Var13.c.b), (io6) p28Var13.M2.get()), (hze) r28Var.F1.get(), (bpe) r28Var.G1.get());
            case SyslogConstants.LOG_NEWS /* 56 */:
                return new jo4(p28Var.x(), (io6) p28Var.M2.get());
            case 57:
                return new hze(p28Var.c.b, p28Var.x(), (io6) p28Var.M2.get());
            case 58:
                return new bpe((ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 59:
                return new n01((uy0) p28Var.S2.get(), (sg8) p28Var.a9.get(), (io6) p28Var.l3.get());
            case MapView.DEFAULT_FPS /* 60 */:
                return new ix7(this, (byte) 1);
            case 61:
                return new jx7(this, (byte) 1);
            case 62:
                return new kt00((k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object d() {
        xz7 xz7Var = (xz7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = xz7Var.c;
                p28 p28Var3 = xz7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) xz7Var.d.get(), (tfa) xz7Var.e.get(), (lna) xz7Var.f.get(), (wca) xz7Var.g.get(), (nga) xz7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) xz7Var.i.get(), (uma) xz7Var.j.get(), (cna) xz7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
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
                return new ihs((eit) xz7Var.l.get(), (shs) xz7Var.m.get());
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
                return new net((ucs) xz7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = xz7Var.o;
                p28 p28Var4 = xz7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) xz7Var.p.get(), (u8y) xz7Var.q.get(), (r6y) xz7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) xz7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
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
                ti00 ti00Var = (ti00) p28Var.r5.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                oe00 oe00Var = (oe00) p28Var.A6.get();
                t8k t8kVar = (t8k) p28Var.Z3.get();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                return new ncq(ti00Var, hm2Var, oe00Var, t8kVar, q0bVar3, gifVar3, e00.g((vo5) xz7Var.w, il9.a(xz7Var.t), (i710) xz7Var.c.k6.get(), (zz5) xz7Var.u.get()), (i3t) xz7Var.v.get(), (lmz) xz7Var.H.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj = xz7Var.x;
                oe0 oe0Var = oe0.TrailPagePhoto;
                cn3.D(oe0Var);
                return oe0Var;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new i3t((hz0) p28Var.T2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new lmz((hz0) p28Var.T2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object e() {
        hy7 hy7Var = (hy7) this.d;
        byte b = 1;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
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
                return new v28(this);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new jht();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new r18(this, (byte) 2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new i3t((hz0) p28Var.T2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new z18(this, b);
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new t18(this, b);
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object f() {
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

    private final Object g() {
        d18 d18Var = (d18) this.d;
        byte b = 1;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                return new aqu(xfg.g(uw00.class, (y62) d18Var.l.get(), uad.class, (y62) d18Var.n.get()));
            case 1:
                return new x28(this, (byte) 0);
            case 2:
                dor dorVar = d18Var.e;
                p28 p28Var2 = d18Var.d;
                return new by00((aw00) dorVar.get(), (yza) p28Var.y4.get(), new rz00((ofy) p28Var2.c3.get()), new loe((ofy) p28Var2.c3.get(), (byte) 1), (g4y) p28Var.I3.get(), (ofy) p28Var.c3.get());
            case 3:
                return (aw00) rr4.e((yct) p28Var.R4.get(), aw00.class);
            case 4:
                return new kt00((k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 5:
                return new g830((yif) p28Var.y7.get(), (d2h) d18Var.h.get(), p28Var.W0(), (h2r) p28Var.s4.get(), d18Var.e(), p28Var.h0(), (tf10) d18Var.i.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 6:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), d18Var.e());
            case 7:
                return new y28(this);
            case 8:
                return new x28(this, b);
            case 9:
                Object obj = d18Var.E;
                Integer numValueOf = Integer.valueOf(R.dimen.mapbox_scalebar_top_padding_explore);
                Integer numValueOf2 = Integer.valueOf(R.dimen.space_24);
                v7k v7kVar = new v7k(numValueOf2, numValueOf, numValueOf2, Integer.valueOf(R.dimen.map_details_bottom_padding));
                Integer numValueOf3 = Integer.valueOf(R.dimen.space_16);
                return new l24(v7kVar, new v7k(numValueOf3, numValueOf3, Integer.valueOf(R.dimen.space_64), Integer.valueOf(R.dimen.mapbox_attribution_bottom_padding)), false, null, numValueOf, 177);
            case 10:
                Object obj2 = d18Var.F;
                return new bv00((TripAssistantActivity) d18Var.G, d18Var.a());
            case 11:
                Object obj3 = d18Var.F;
                return new uwl(zu00.a);
            case 12:
                pk5 pk5Var = d18Var.c;
                p28 p28Var3 = d18Var.d;
                return gzs.f(pk5Var, d18Var.a(), d18Var.g(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var3.c3.get(), d18Var.g(), (o220) p28Var3.da.get(), (ky10) p28Var3.ka.get(), d18Var.b(), (hz0) p28Var3.T2.get()), new g1t((ofy) p28Var3.c3.get(), d18Var.g(), (ky10) p28Var3.ka.get(), d18Var.b(), (hz0) p28Var3.T2.get()));
            case 13:
                return new g5q(new sb60((yza) d18Var.d.y4.get(), (sca) d18Var.r.get(), (tfa) d18Var.s.get(), (lna) d18Var.t.get(), (wca) d18Var.u.get(), (nga) d18Var.v.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) d18Var.d.r3.get(), (byte) 2));
            case 14:
                return hki.c((yct) p28Var.R4.get());
            case 15:
                return hki.f((yct) p28Var.R4.get());
            case 16:
                return hki.j((yct) p28Var.R4.get());
            case 17:
                return hki.d((yct) p28Var.R4.get());
            case 18:
                return hki.g((yct) p28Var.R4.get());
            case 19:
                return new ihs((eit) d18Var.w.get(), (shs) d18Var.x.get());
            case 20:
                return new eit((hz0) p28Var.T2.get());
            case 21:
                return new shs((hz0) p28Var.T2.get());
            case 22:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 23:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 24:
                return new art((hz0) p28Var.T2.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new net((ucs) d18Var.y.get(), (hz0) p28Var.T2.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ucs();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                dor dorVar2 = d18Var.z;
                p28 p28Var4 = d18Var.d;
                return new b9y((ltc) dorVar2.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) d18Var.A.get(), (u8y) d18Var.B.get(), (r6y) d18Var.C.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) d18Var.D.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 30:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 32:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new wy7(p28Var, d18Var, (byte) 12);
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object h() {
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

    private final Object i() {
        z28 z28Var = (z28) this.d;
        byte b = 1;
        byte b2 = 2;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                return new r38(p28Var, z28Var, (byte) 5);
            case 1:
                return new r38(p28Var, z28Var, (byte) 0);
            case 2:
                return new r38(p28Var, z28Var, (byte) 4);
            case 3:
                return new f48(p28Var, z28Var);
            case 4:
                return new r38(p28Var, z28Var, (byte) 6);
            case 5:
                return new r38(p28Var, z28Var, b);
            case 6:
                return new r38(p28Var, z28Var, b2);
            case 7:
                return new f48(p28Var, z28Var, b2);
            case 8:
                return new y18(p28Var, z28Var);
            case 9:
                return new r38(p28Var, z28Var, (byte) 3);
            case 10:
                return e00.A(z28Var.b, (to6) p28Var.L2.get(), (qt4) z28Var.r.get(), (qhx) z28Var.s.get(), (wcj) z28Var.t.get());
            case 11:
                return e00.c(z28Var.b, (ow4) p28Var.jb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 12:
                ss4 ss4Var = z28Var.b;
                Context context = p28Var.c.b;
                q810 q810Var = (q810) p28Var.M7.get();
                q810Var.getClass();
                return new qhx(context, q810Var);
            case 13:
                ss4 ss4Var2 = z28Var.b;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                return new wcj(hz0Var);
            case 14:
                wku wkuVar = z28Var.c;
                return new l9p(z28Var.d);
            case 15:
                wku wkuVar2 = z28Var.c;
                return new sz1(z28Var.d);
            case 16:
                return new g5q(new sb60((yza) z28Var.g.y4.get(), (sca) z28Var.x.get(), (tfa) z28Var.y.get(), (lna) z28Var.z.get(), (wca) z28Var.A.get(), (nga) z28Var.B.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) z28Var.g.r3.get(), (byte) 2));
            case 17:
                return hki.c((yct) p28Var.R4.get());
            case 18:
                return hki.f((yct) p28Var.R4.get());
            case 19:
                return hki.j((yct) p28Var.R4.get());
            case 20:
                return hki.d((yct) p28Var.R4.get());
            case 21:
                return hki.g((yct) p28Var.R4.get());
            case 22:
                return new ihs((eit) z28Var.D.get(), (shs) z28Var.E.get());
            case 23:
                return new eit((hz0) p28Var.T2.get());
            case 24:
                return new shs((hz0) p28Var.T2.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new art((hz0) p28Var.T2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new net((ucs) z28Var.J.get(), (hz0) p28Var.T2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new ucs();
            case 30:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                dor dorVar = z28Var.M;
                p28 p28Var2 = z28Var.g;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) z28Var.N.get(), (u8y) z28Var.O.get(), (r6y) z28Var.P.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) z28Var.Q.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
            case 32:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                m0h m0hVar = (m0h) z28Var.S.get();
                m0hVar.getClass();
                pxm pxmVar = new pxm();
                pxmVar.b = m0hVar;
                return new gw4(pxmVar);
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return e00.r(z28Var.b, (b0h) p28Var.ib.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                p28 p28Var3 = z28Var.g;
                p28 p28Var4 = z28Var.g;
                sqc sqcVar = new sqc((o220) p28Var3.da.get(), (ti00) p28Var3.r5.get(), p28Var3.m1(), (s9) p28Var3.V2.get());
                s9 s9Var = (s9) p28Var3.V2.get();
                Resources resources = (Resources) p28Var3.J2.get();
                UserContentListActivity userContentListActivity = z28Var.d;
                hm2 hm2Var = (hm2) p28Var3.U2.get();
                sfk sfkVar = (sfk) p28Var3.E5.get();
                cgn cgnVar = (cgn) p28Var3.Y4.get();
                v1k v1kVar = (v1k) p28Var3.s5.get();
                j1k j1kVar = (j1k) p28Var3.f5.get();
                xi50 xi50VarF0 = p28Var3.f0();
                hm2Var.getClass();
                sfkVar.getClass();
                cgnVar.getClass();
                v1kVar.getClass();
                j1kVar.getClass();
                al5 al5Var = new al5();
                zyj zyjVar = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50VarF0);
                userContentListActivity.getLifecycle().a(new gd6(zyjVar, al5Var, (byte) 12));
                jb6 jb6Var = new jb6(zyjVar.l);
                mlw mlwVar = (mlw) p28Var3.H5.get();
                mlwVar.getClass();
                skd skdVar = new skd(sqcVar, new zdk(s9Var, resources, new om9(jb6Var, mlwVar), p28Var3.L()), (io6) p28Var3.M2.get());
                s9 s9Var2 = (s9) p28Var.V2.get();
                o220 o220Var = (o220) p28Var.da.get();
                sx5 sx5Var = new sx5();
                hw5 hw5Var = new hw5();
                s2i s2iVar = (s2i) z28Var.V.get();
                dz2 dz2Var = new dz2((j6b) p28Var4.r3.get(), (byte) 2);
                xea xeaVar = (xea) p28Var4.Pc.get();
                yza yzaVar = (yza) p28Var4.y4.get();
                xeaVar.getClass();
                yzaVar.getClass();
                tab tabVar = new tab();
                tabVar.b = xeaVar;
                tabVar.c = yzaVar;
                vhi vhiVar = new vhi(dz2Var, tabVar, p28Var4.c1());
                vge vgeVar = new vge(new ijc((k98) p28Var4.o3.get(), (ofy) p28Var4.c3.get()));
                ijc ijcVar = new ijc((k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
                hys hysVar = new hys((o220) p28Var.da.get(), (pyx) p28Var.g4.get(), (ofy) p28Var.c3.get());
                g830 g830Var = (g830) z28Var.Y.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                ry10 ry10Var = new ry10((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get());
                ofy ofyVar2 = (ofy) p28Var4.c3.get();
                ofyVar2.getClass();
                return new b020(skdVar, s9Var2, o220Var, sx5Var, hw5Var, s2iVar, vhiVar, vgeVar, ijcVar, hysVar, g830Var, ofyVar, ry10Var, new rhi(ofyVar2), (io6) p28Var.M2.get());
            case 40:
                return new s2i((o220) p28Var.da.get(), (pyx) p28Var.g4.get(), (v2i) z28Var.U.get());
            case 41:
                ss4 ss4Var3 = z28Var.b;
                Context context2 = p28Var.c.b;
                q810 q810Var2 = (q810) p28Var.M7.get();
                q810Var2.getClass();
                return new v2i(context2, q810Var2);
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new g830((yif) p28Var.y7.get(), (d2h) z28Var.W.get(), p28Var.W0(), (h2r) p28Var.s4.get(), z28Var.g(), p28Var.h0(), (tf10) z28Var.X.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), z28Var.g());
            case 44:
                ige igeVarF = z28Var.f();
                n nVarO = sh5.o(p28Var);
                ftg ftgVarE = z28Var.e();
                yif yifVar = (yif) p28Var.y7.get();
                gw7 gw7VarY = p28Var.Y();
                p28 p28Var5 = z28Var.g;
                return new da2(igeVarF, nVarO, ftgVarE, yifVar, gw7VarY, new qhf((mlw) p28Var5.H5.get(), z28Var.a(), (tfj) p28Var5.D2.get()));
            case 45:
                return new har(p28Var.e2(), z28Var.h(), (baw) p28Var.S8.get());
            case 46:
                ss4 ss4Var4 = z28Var.b;
                Context context3 = p28Var.c.b;
                q810 q810Var3 = (q810) p28Var.M7.get();
                q810Var3.getClass();
                return new us00(context3, q810Var3);
            case 47:
                return e00.B(z28Var.b, (z13) z28Var.A1.get());
            case 48:
                wku wkuVar3 = z28Var.c;
                return z28Var.d;
            case 49:
                xpu xpuVar = z28Var.e;
                p28 p28Var6 = z28Var.g;
                v78 v78Var = (v78) p28Var6.h3.get();
                v78Var.getClass();
                ly10 ly10Var = v78Var.m;
                ly10Var.getClass();
                return new c0j(ly10Var, kzw.h(z28Var.e, (v78) p28Var6.h3.get()), (jpi) p28Var.a6.get(), (io6) p28Var.M2.get());
            case 50:
                dor dorVar2 = z28Var.B1;
                p28 p28Var7 = z28Var.g;
                return new bw4((hy10) dorVar2.get(), (hm2) p28Var.k3.get(), new wmi(), (ru4) p28Var.gb.get(), kzw.a(z28Var.f, (yza) p28Var7.y4.get(), (gy10) p28Var7.hb.get(), (ofy) p28Var7.c3.get()), (ofy) p28Var.c3.get(), (m0h) z28Var.S.get(), il9.a(z28Var.F1), new hpk(p28Var7.w(), (byte) 20), (hy10) z28Var.B1.get(), (qx4) z28Var.E1.get(), z28Var.b(), new v9((hm2) p28Var7.k3.get(), (byte) 1), (hz0) p28Var.T2.get(), z28Var.c(), new b(), (s0o) p28Var.N3.get());
            case 51:
                return e00.d(z28Var.b, (uu4) z28Var.D1.get(), (o220) p28Var.da.get(), (qx4) z28Var.E1.get(), (ofy) p28Var.c3.get());
            case 52:
                ss4 ss4Var5 = z28Var.b;
                pyx pyxVarO2 = p28Var.o2();
                z13 z13Var = (z13) z28Var.A1.get();
                z13Var.getClass();
                return new uu4(pyxVarO2, z13Var);
            case 53:
                ss4 ss4Var6 = z28Var.b;
                return new qx4(z28Var.b());
            case 54:
                wku wkuVar4 = z28Var.c;
                return z28Var.d;
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object j() {
        c38 c38Var = (c38) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                x320 x320Var = (x320) p28Var.i6.get();
                dor dorVar = c38Var.h;
                vo5 vo5Var = c38Var.d;
                p28 p28Var2 = c38Var.f;
                lx10 lx10Var = (lx10) dorVar.get();
                iv10 iv10Var = (iv10) c38Var.j.get();
                ba20 ba20Var = (ba20) p28Var.U3.get();
                cdo cdoVar = (cdo) p28Var.j6.get();
                s9 s9Var = (s9) p28Var.V2.get();
                z420 z420Var = (z420) p28Var.j4.get();
                k8r k8rVar = (k8r) p28Var.b6.get();
                long jLongValue = ((Long) c38Var.k.get()).longValue();
                zz5 zz5Var = (zz5) c38Var.l.get();
                GlideResponseInterceptor glideResponseInterceptor = (GlideResponseInterceptor) p28Var.l9.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                mhv mhvVarW1 = p28Var.W1();
                tuc tucVar = new tuc((hm2) p28Var2.k3.get(), new vge((zzi) p28Var2.h3.get(), (b7j) p28Var2.l6.get(), (io6) p28Var2.M2.get()), (ba20) p28Var2.U3.get());
                mj4 mj4Var = (mj4) p28Var2.h3.get();
                io6 io6Var = (io6) p28Var2.M2.get();
                vyx vyxVar = (vyx) p28Var2.W3.get();
                b7j b7jVar = (b7j) p28Var2.l6.get();
                ba20 ba20Var2 = (ba20) p28Var2.U3.get();
                s9 s9Var2 = (s9) p28Var2.V2.get();
                ofy ofyVar = (ofy) p28Var2.c3.get();
                mj4Var.getClass();
                io6Var.getClass();
                vyxVar.getClass();
                b7jVar.getClass();
                ba20Var2.getClass();
                s9Var2.getClass();
                ofyVar.getClass();
                ov9 ov9Var = new ov9();
                ov9Var.b = mj4Var;
                ov9Var.c = io6Var;
                ov9Var.d = vyxVar;
                ov9Var.f = b7jVar;
                ov9Var.g = ba20Var2;
                ov9Var.h = s9Var2;
                ov9Var.e = ofyVar;
                hm2 hm2Var = (hm2) p28Var2.U2.get();
                ov9 ov9VarI = kzw.i((hm2) p28Var2.k3.get(), (yza) p28Var2.y4.get(), (l720) p28Var2.Za.get(), (v720) p28Var2.ab.get(), (ofy) p28Var2.c3.get(), (s9) p28Var2.V2.get(), p28Var2.D2());
                tab tabVar = new tab((g0r) p28Var2.A2.get(), p28Var2.c.b);
                vs5 vs5Var = new vs5();
                yza yzaVar = (yza) p28Var2.y4.get();
                v720 v720Var = (v720) p28Var2.ab.get();
                yzaVar.getClass();
                v720Var.getClass();
                zt9 zt9Var = new zt9(hm2Var, ov9VarI, tabVar, vs5Var, new p9b(yzaVar, v720Var, (byte) 15));
                i710 i710Var = (i710) p28Var.k6.get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new jx10(x320Var, lx10Var, iv10Var, ba20Var, cdoVar, s9Var, z420Var, k8rVar, jLongValue, zz5Var, glideResponseInterceptor, g0rVar, mhvVarW1, tucVar, ov9Var, zt9Var, i710Var, q0bVar, gifVar, (io6) p28Var.M2.get(), (to6) p28Var.L2.get(), new lng(e00.g(vo5Var, il9.a(c38Var.m), (i710) p28Var2.k6.get(), (zz5) c38Var.l.get()), e00.h(vo5Var, il9.a(c38Var.m), (i710) p28Var2.k6.get(), (zz5) c38Var.l.get()), (byte) 28), e00.g(vo5Var, il9.a(c38Var.m), (i710) p28Var2.k6.get(), (zz5) c38Var.l.get()), e00.h(vo5Var, il9.a(c38Var.m), (i710) p28Var2.k6.get(), (zz5) c38Var.l.get()), (ofy) p28Var.c3.get(), c38Var.c(), (z85) c38Var.o.get(), (s0o) p28Var.N3.get(), new tuc((dsn) p28Var2.q7.get(), (kpe) p28Var2.kc.get(), (g830) c38Var.r.get()), p28Var.s(), (kpe) p28Var.kc.get(), new ecf((j6b) p28Var2.r3.get()), new grf((hgc) p28Var2.r3.get(), (byte) 3), (tfj) p28Var.D2.get(), (zct) p28Var.Sa.get());
            case 1:
                return new lx10(p28Var.c.b, (Resources) p28Var.J2.get(), (hm2) p28Var.U2.get());
            case 2:
                return new iv10((hm2) p28Var.U2.get(), (hz0) p28Var.T2.get(), c38Var.c());
            case 3:
                onu onuVar = c38Var.b;
                UserDetailsFragment userDetailsFragment = c38Var.c;
                return new nt10(userDetailsFragment.d0(), userDetailsFragment.a0());
            case 4:
                onu onuVar2 = c38Var.b;
                return Long.valueOf(c38Var.c.requireArguments().getLong("userRemoteId"));
            case 5:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 6:
                onu onuVar3 = c38Var.b;
                oe0 oe0Var = oe0.ThirdPartyProfile;
                cn3.D(oe0Var);
                return oe0Var;
            case 7:
                bkc bkcVar = c38Var.e;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                yle yleVar = (yle) c38Var.n.get();
                hz0Var.getClass();
                return new gv10(hz0Var, yleVar);
            case 8:
                return new yle((ki) p28Var.P2.get());
            case 9:
                return new g830((yif) p28Var.y7.get(), (d2h) c38Var.p.get(), p28Var.W0(), (h2r) p28Var.s4.get(), c38Var.b(), p28Var.h0(), (tf10) c38Var.q.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 10:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), c38Var.b());
            case 11:
                return new lls((hm2) p28Var.k3.get(), new vo5());
            case 12:
                return SubscriptionManagementActivity.d;
            case 13:
                return new a38(this);
            case 14:
                return new zoe((oom) c38Var.w.get(), (yvz) c38Var.z.get(), (u2m) c38Var.A.get(), (dte) p28Var.U9.get(), (ovk) c38Var.B.get(), (tmb) c38Var.E.get(), (vdb) c38Var.F.get(), (her) c38Var.H.get(), (bvv) c38Var.J.get(), (vmz) c38Var.K.get(), (szz) c38Var.L.get());
            case 15:
                return new oom((dte) p28Var.U9.get(), (kpe) p28Var.kc.get(), (e1e) c38Var.v.get(), (xmx) p28Var.J8.get());
            case 16:
                return new e1e((tfj) p28Var.D2.get());
            case 17:
                return new yvz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get(), (j6b) p28Var.r3.get(), (i1e) c38Var.y.get());
            case 18:
                return new i1e((tfj) p28Var.D2.get(), (k1e) c38Var.x.get());
            case 19:
                return new k1e((tfj) p28Var.D2.get());
            case 20:
                return new u2m((yif) p28Var.y7.get(), (bte) p28Var.v7.get(), (dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (xmx) p28Var.J8.get());
            case 21:
                return new ovk((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case 22:
                return new tmb((dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (s5a) c38Var.C.get(), (ctx) p28Var.Mb.get(), (q9t) c38Var.D.get());
            case 23:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case 24:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new vdb((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (s5a) c38Var.C.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new her((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (xmx) p28Var.J8.get(), (f1e) c38Var.G.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new f1e((tfj) p28Var.D2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new bvv((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (g1e) c38Var.I.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new g1e((tfj) p28Var.D2.get());
            case 30:
                return new vmz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new szz((dte) p28Var.U9.get(), (s0o) p28Var.N3.get());
            case 32:
                return new orr((ssr) c38Var.P.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new ssr((jeu) p28Var.A9.get(), (z8t) c38Var.O.get(), (zrr) p28Var.E9.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new z8t((ofy) p28Var.c3.get(), p28Var.e0(), new p9b((wla) c38Var.N.get(), (yza) c38Var.f.y4.get()));
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return t58.s((yct) p28Var.R4.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                byte b2 = 1;
                ypu ypuVar = new ypu(b2);
                xpu xpuVar = new xpu(b2);
                fa faVar = (fa) p28Var.k7.get();
                p28 p28Var3 = c38Var.f;
                return new crr(ypuVar, xpuVar, faVar, new zt9(p28Var3.B2(), (s9) p28Var3.V2.get(), (aqr) c38Var.R.get()), (to6) p28Var.L2.get(), (io6) p28Var.x8.get(), (tfj) p28Var.D2.get(), (aqr) c38Var.R.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new aqr((hz0) p28Var.T2.get(), (ype) p28Var.Y2.get(), (s9) p28Var.V2.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new fwe((sma) c38Var.T.get(), (yza) p28Var.y4.get(), p28Var.W0(), (ofy) p28Var.c3.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return t58.g((yct) p28Var.R4.get());
            case 40:
                return new b38(this);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object k() {
        xz7 xz7Var = (xz7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = xz7Var.c;
                p28 p28Var3 = xz7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) xz7Var.d.get(), (tfa) xz7Var.e.get(), (lna) xz7Var.f.get(), (wca) xz7Var.g.get(), (nga) xz7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) xz7Var.i.get(), (uma) xz7Var.j.get(), (cna) xz7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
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
                return new ihs((eit) xz7Var.l.get(), (shs) xz7Var.m.get());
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
                return new net((ucs) xz7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = xz7Var.o;
                p28 p28Var4 = xz7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) xz7Var.p.get(), (u8y) xz7Var.q.get(), (r6y) xz7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) xz7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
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
                ti00 ti00Var = (ti00) p28Var.r5.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                oe00 oe00Var = (oe00) p28Var.A6.get();
                t8k t8kVar = (t8k) p28Var.Z3.get();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                return new ncq(ti00Var, hm2Var, oe00Var, t8kVar, q0bVar3, gifVar3, e00.g((vo5) xz7Var.w, il9.a(xz7Var.t), (i710) xz7Var.c.k6.get(), (zz5) xz7Var.u.get()), (i3t) xz7Var.v.get(), (lmz) xz7Var.H.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj = xz7Var.x;
                oe0 oe0Var = oe0.TrailPagePhoto;
                cn3.D(oe0Var);
                return oe0Var;
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new i3t((hz0) p28Var.T2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new lmz((hz0) p28Var.T2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object l() {
        uy7 uy7Var = (uy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) uy7Var.c.y4.get(), (sca) uy7Var.d.get(), (tfa) uy7Var.e.get(), (lna) uy7Var.f.get(), (wca) uy7Var.g.get(), (nga) uy7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) uy7Var.c.r3.get(), (byte) 2));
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
                return new net((ucs) uy7Var.k.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = uy7Var.l;
                p28 p28Var2 = uy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) uy7Var.m.get(), (u8y) uy7Var.n.get(), (r6y) uy7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) uy7Var.p.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                kmu kmuVar = new kmu((byte) 9);
                p8b p8bVar = new p8b((hz0) uy7Var.c.T2.get(), (byte) 4);
                p28 p28Var3 = uy7Var.c;
                return new gt20(kmuVar, p8bVar, new tnt((nq00) p28Var3.Oa.get(), (s0o) p28Var3.N3.get(), (io6) p28Var3.M2.get()), (s0o) p28Var.N3.get(), (xk9) uy7Var.y.get());
            case 22:
                return new xk9((hm2) p28Var.k3.get(), (sfk) p28Var.E5.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object m() {
        xs4 xs4Var = (xs4) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        if (b == 0) {
            uhg uhgVar = (uhg) p28Var.Pa.get();
            zz5 zz5Var = (zz5) ((dor) xs4Var.f).get();
            q0b q0bVar = tvu.a;
            cn3.D(q0bVar);
            return new q26(uhgVar, zz5Var, q0bVar, (i710) p28Var.k6.get());
        }
        if (b == 1) {
            return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
        }
        if (b == 2) {
            return new b06();
        }
        r82.g(b);
        return null;
    }

    private final Object n() {
        xs4 xs4Var = (xs4) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        if (b == 0) {
            cdo cdoVar = (cdo) p28Var.j6.get();
            zz5 zz5Var = (zz5) ((dor) xs4Var.f).get();
            q0b q0bVar = tvu.a;
            cn3.D(q0bVar);
            return new n1e(cdoVar, zz5Var, q0bVar, (i710) p28Var.k6.get());
        }
        if (b == 1) {
            return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
        }
        if (b == 2) {
            return new b06();
        }
        r82.g(b);
        return null;
    }

    private final Object o() {
        xs4 xs4Var = (xs4) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        if (b == 0) {
            cdo cdoVar = (cdo) p28Var.j6.get();
            zz5 zz5Var = (zz5) ((dor) xs4Var.f).get();
            q0b q0bVar = tvu.a;
            cn3.D(q0bVar);
            return new n1e(cdoVar, zz5Var, q0bVar, (i710) p28Var.k6.get());
        }
        if (b == 1) {
            return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
        }
        if (b == 2) {
            return new b06();
        }
        r82.g(b);
        return null;
    }

    private final Object p() {
        m38 m38Var = (m38) this.d;
        byte b = this.c;
        if (b == 0) {
            Fragment fragment = (Fragment) m38Var.d.get();
            fragment.getClass();
            y parentFragmentManager = fragment.getParentFragmentManager();
            parentFragmentManager.getClass();
            return parentFragmentManager;
        }
        if (b == 1) {
            return m38Var.c;
        }
        if (b == 2) {
            return new aqu(xfg.h(a.class, (y62) m38Var.f.get()));
        }
        if (b == 3) {
            return new vx7(this, (byte) 15);
        }
        r82.g(b);
        return null;
    }

    private final Object q() {
        m38 m38Var = (m38) this.d;
        byte b = this.c;
        if (b == 0) {
            Fragment fragment = (Fragment) m38Var.d.get();
            fragment.getClass();
            y parentFragmentManager = fragment.getParentFragmentManager();
            parentFragmentManager.getClass();
            return parentFragmentManager;
        }
        if (b == 1) {
            return m38Var.c;
        }
        if (b == 2) {
            return new aqu(xfg.h(a.class, (y62) m38Var.f.get()));
        }
        if (b == 3) {
            return new vx7(this, (byte) 16);
        }
        r82.g(b);
        return null;
    }

    private final Object r() {
        dl dlVar = (dl) this.d;
        byte b = this.c;
        if (b == 0) {
            Fragment fragment = (Fragment) ((dor) dlVar.f).get();
            fragment.getClass();
            y parentFragmentManager = fragment.getParentFragmentManager();
            parentFragmentManager.getClass();
            return parentFragmentManager;
        }
        if (b == 1) {
            return (ConnectSuggestionsFragment) dlVar.c;
        }
        if (b == 2) {
            return new b06();
        }
        if (b == 3) {
            return new aqu(xfg.h(fy5.class, (y62) ((dor) dlVar.j).get()));
        }
        if (b == 4) {
            return new vx7(this, (byte) 17);
        }
        if (b != 5) {
            r82.g(b);
            return null;
        }
        p28 p28Var = this.b;
        return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
    }

    private final Object s() {
        dl dlVar = (dl) this.d;
        byte b = this.c;
        if (b == 0) {
            Fragment fragment = (Fragment) ((dor) dlVar.f).get();
            fragment.getClass();
            y parentFragmentManager = fragment.getParentFragmentManager();
            parentFragmentManager.getClass();
            return parentFragmentManager;
        }
        if (b == 1) {
            return (ConnectSuggestionsFragment) dlVar.c;
        }
        if (b == 2) {
            return new b06();
        }
        if (b == 3) {
            return new aqu(xfg.h(fy5.class, (y62) ((dor) dlVar.j).get()));
        }
        if (b == 4) {
            return new vx7(this, (byte) 18);
        }
        if (b != 5) {
            r82.g(b);
            return null;
        }
        p28 p28Var = this.b;
        return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
    }

    private final Object t() {
        n38 n38Var = (n38) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                nv5 nv5Var = new nv5();
                ti00 ti00Var = (ti00) p28Var.r5.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                io6 io6Var = (io6) p28Var.M2.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                dor dorVar = n38Var.f;
                p28 p28Var2 = n38Var.e;
                return new dfs(nv5Var, ti00Var, g0rVar, io6Var, hz0Var, (i3t) dorVar.get(), e00.g(n38Var.d, il9.a((k28) n38Var.t), (i710) p28Var2.k6.get(), (zz5) n38Var.g.get()), (nxe) p28Var.w9.get(), (sfk) p28Var.E5.get(), (k8r) p28Var.b6.get(), (ofy) p28Var.c3.get(), new e0t(), new a64((s9) p28Var2.V2.get()), (vyx) p28Var.W3.get(), (ete) n38Var.h.get(), (s0o) p28Var.N3.get(), (xte) n38Var.i.get(), new p9b((s9) p28Var2.V2.get(), p28Var2.c.b), new o84(new dz2((j6b) p28Var2.r3.get(), (byte) 6), (hze) n38Var.j.get(), new k3h(), (m3r) n38Var.k.get(), (qoa) n38Var.l.get(), (zqe) n38Var.m.get(), new ir5(), (u64) n38Var.n.get(), (i89) n38Var.o.get(), (xil) p28Var2.y8.get(), (mn) n38Var.p.get(), (ids) n38Var.q.get(), (ofy) p28Var2.c3.get()), new zt9(p28Var2.u(), new qd4((hz0) p28Var2.T2.get(), (byte) 0)), p28Var.z2(), new hys((yif) p28Var2.y7.get(), p28Var2.z2(), (s0o) p28Var2.N3.get()));
            case 1:
                return new i3t((hz0) p28Var.T2.get());
            case 2:
                elv elvVar = n38Var.c;
                oe0 oe0Var = oe0.Unknown;
                cn3.D(oe0Var);
                return oe0Var;
            case 3:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 4:
                return new ete(p28Var.c.b);
            case 5:
                return new zte((nxe) p28Var.w9.get());
            case 6:
                return new hze(p28Var.c.b, p28Var.x(), (io6) p28Var.M2.get());
            case 7:
                return new m3r((hze) n38Var.j.get(), new k3h(), (vm6) p28Var.z8.get());
            case 8:
                return new qoa(il9.a(p28Var.h7), (ofy) p28Var.c3.get());
            case 9:
                return new zqe((tpv) p28Var.u8.get(), (yza) p28Var.y4.get());
            case 10:
                return new u64(il9.a(p28Var.h7), (xil) p28Var.y8.get(), (vm6) p28Var.z8.get());
            case 11:
                return new i89((g89) p28Var.B8.get());
            case 12:
                return new mn();
            case 13:
                return new ids((hz0) p28Var.T2.get());
            case 14:
                return new r18(this, (byte) 3);
            case 15:
                return new g2q(p28Var.m1(), (io6) p28Var.M2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object u() {
        n38 n38Var = (n38) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                nv5 nv5Var = new nv5();
                ti00 ti00Var = (ti00) p28Var.r5.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                io6 io6Var = (io6) p28Var.M2.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                dor dorVar = n38Var.f;
                p28 p28Var2 = n38Var.e;
                return new dfs(nv5Var, ti00Var, g0rVar, io6Var, hz0Var, (i3t) dorVar.get(), e00.g(n38Var.d, il9.a((k28) n38Var.t), (i710) p28Var2.k6.get(), (zz5) n38Var.g.get()), (nxe) p28Var.w9.get(), (sfk) p28Var.E5.get(), (k8r) p28Var.b6.get(), (ofy) p28Var.c3.get(), new e0t(), new a64((s9) p28Var2.V2.get()), (vyx) p28Var.W3.get(), (ete) n38Var.h.get(), (s0o) p28Var.N3.get(), (xte) n38Var.i.get(), new p9b((s9) p28Var2.V2.get(), p28Var2.c.b), new o84(new dz2((j6b) p28Var2.r3.get(), (byte) 6), (hze) n38Var.j.get(), new k3h(), (m3r) n38Var.k.get(), (qoa) n38Var.l.get(), (zqe) n38Var.m.get(), new ir5(), (u64) n38Var.n.get(), (i89) n38Var.o.get(), (xil) p28Var2.y8.get(), (mn) n38Var.p.get(), (ids) n38Var.q.get(), (ofy) p28Var2.c3.get()), new zt9(p28Var2.u(), new qd4((hz0) p28Var2.T2.get(), (byte) 0)), p28Var.z2(), new hys((yif) p28Var2.y7.get(), p28Var2.z2(), (s0o) p28Var2.N3.get()));
            case 1:
                return new i3t((hz0) p28Var.T2.get());
            case 2:
                elv elvVar = n38Var.c;
                oe0 oe0Var = oe0.Unknown;
                cn3.D(oe0Var);
                return oe0Var;
            case 3:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 4:
                return new ete(p28Var.c.b);
            case 5:
                return new zte((nxe) p28Var.w9.get());
            case 6:
                return new hze(p28Var.c.b, p28Var.x(), (io6) p28Var.M2.get());
            case 7:
                return new m3r((hze) n38Var.j.get(), new k3h(), (vm6) p28Var.z8.get());
            case 8:
                return new qoa(il9.a(p28Var.h7), (ofy) p28Var.c3.get());
            case 9:
                return new zqe((tpv) p28Var.u8.get(), (yza) p28Var.y4.get());
            case 10:
                return new u64(il9.a(p28Var.h7), (xil) p28Var.y8.get(), (vm6) p28Var.z8.get());
            case 11:
                return new i89((g89) p28Var.B8.get());
            case 12:
                return new mn();
            case 13:
                return new ids((hz0) p28Var.T2.get());
            case 14:
                return new r18(this, (byte) 4);
            case 15:
                return new g2q(p28Var.m1(), (io6) p28Var.M2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object v() {
        uy7 uy7Var = (uy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) uy7Var.c.y4.get(), (sca) uy7Var.d.get(), (tfa) uy7Var.e.get(), (lna) uy7Var.f.get(), (wca) uy7Var.g.get(), (nga) uy7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) uy7Var.c.r3.get(), (byte) 2));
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
                return new net((ucs) uy7Var.k.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = uy7Var.l;
                p28 p28Var2 = uy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) uy7Var.m.get(), (u8y) uy7Var.n.get(), (r6y) uy7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) uy7Var.p.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                return new o46((wic) p28Var.Ia.get());
            default:
                r82.g(b);
                return null;
        }
    }

    @Override // defpackage.eor
    public final Object get() {
        Object b9yVar;
        byte b = this.a;
        byte b2 = 3;
        byte b3 = 26;
        byte b4 = 0;
        byte b5 = 2;
        byte b6 = 4;
        byte b7 = 1;
        byte b8 = this.c;
        p61 p61Var = this.d;
        p28 p28Var = this.b;
        switch (b) {
            case 0:
                d28 d28Var = (d28) p61Var;
                switch (b8) {
                    case 0:
                        return new ft3(kf60.B(p28Var.c.b));
                    case 1:
                        p28 p28Var2 = d28Var.c;
                        p28 p28Var3 = d28Var.c;
                        return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) d28Var.e.get(), (tfa) d28Var.f.get(), (lna) d28Var.g.get(), (wca) d28Var.h.get(), (nga) d28Var.i.get()), new zdk((yza) p28Var3.y4.get(), (sda) d28Var.j.get(), (uma) d28Var.k.get(), (cna) d28Var.l.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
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
                        return new ihs((eit) d28Var.m.get(), (shs) d28Var.n.get());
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
                        return new net((ucs) d28Var.o.get(), (hz0) p28Var.T2.get());
                    case 17:
                        return new ucs();
                    case 18:
                        return new xcp((ybp) p28Var.E7.get());
                    case 19:
                        dor dorVar = d28Var.p;
                        p28 p28Var4 = d28Var.c;
                        return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) d28Var.q.get(), (u8y) d28Var.r.get(), (r6y) d28Var.s.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) d28Var.t.get(), new kx50(p28Var4.h0(), b3));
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
                        return new h28(this);
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        return new e89(p28Var.c.b);
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        return new i28(this);
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        return new j28(this);
                    default:
                        r82.g(b8);
                        return null;
                }
            case 1:
                d28 d28Var2 = (d28) p61Var;
                switch (b8) {
                    case 0:
                        return new l28(p28Var, d28Var2, b5);
                    case 1:
                        return new l28(p28Var, d28Var2, b7);
                    case 2:
                        return new l28(p28Var, d28Var2, b2);
                    case 3:
                        return new l28(p28Var, d28Var2, b4);
                    case 4:
                        return new l28(p28Var, d28Var2, b6);
                    case 5:
                        Object obj = d28Var2.w;
                        cdo cdoVar = (cdo) p28Var.j6.get();
                        cdoVar.getClass();
                        return new pil(cdoVar);
                    case 6:
                        Object obj2 = d28Var2.v;
                        z13 z13Var = (z13) d28Var2.e.get();
                        z13Var.getClass();
                        y supportFragmentManager = z13Var.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new m46(supportFragmentManager);
                    case 7:
                        Object obj3 = d28Var2.w;
                        return (SingleCommunityFeedPostActivity) d28Var2.x;
                    case 8:
                        return e00.B((ss4) d28Var2.y, (z13) d28Var2.e.get());
                    case 9:
                        return e00.r((ss4) d28Var2.y, (b0h) p28Var.ib.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
                    case 10:
                        return e00.d((ss4) d28Var2.y, (uu4) d28Var2.i.get(), (o220) p28Var.da.get(), (qx4) d28Var2.j.get(), (ofy) p28Var.c3.get());
                    case 11:
                        Object obj4 = d28Var2.y;
                        pyx pyxVarO2 = p28Var.o2();
                        z13 z13Var2 = (z13) d28Var2.e.get();
                        z13Var2.getClass();
                        return new uu4(pyxVarO2, z13Var2);
                    case 12:
                        Object obj5 = d28Var2.y;
                        return new qx4(d28Var2.a());
                    case 13:
                        return e00.A((ss4) d28Var2.y, (to6) p28Var.L2.get(), (qt4) d28Var2.l.get(), (qhx) d28Var2.m.get(), (wcj) d28Var2.n.get());
                    case 14:
                        return e00.c((ss4) d28Var2.y, (ow4) p28Var.jb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
                    case 15:
                        Object obj6 = d28Var2.y;
                        Context context = p28Var.c.b;
                        q810 q810Var = (q810) p28Var.M7.get();
                        q810Var.getClass();
                        return new qhx(context, q810Var);
                    case 16:
                        Object obj7 = d28Var2.y;
                        hz0 hz0Var = (hz0) p28Var.T2.get();
                        hz0Var.getClass();
                        return new wcj(hz0Var);
                    case 17:
                        Object obj8 = d28Var2.y;
                        Context context2 = p28Var.c.b;
                        q810 q810Var2 = (q810) p28Var.M7.get();
                        q810Var2.getClass();
                        return new us00(context2, q810Var2);
                    case 18:
                        Object obj9 = d28Var2.y;
                        Context context3 = p28Var.c.b;
                        q810 q810Var3 = (q810) p28Var.M7.get();
                        q810Var3.getClass();
                        return new v2i(context3, q810Var3);
                    case 19:
                        Object obj10 = d28Var2.w;
                        return (SingleCommunityFeedPostActivity) d28Var2.x;
                    case 20:
                        Object obj11 = d28Var2.w;
                        b55 b55Var = (b55) d28Var2.s.get();
                        b55Var.getClass();
                        return b55Var;
                    case 21:
                        Object obj12 = d28Var2.v;
                        z13 z13Var3 = (z13) d28Var2.e.get();
                        hm2 hm2Var = (hm2) p28Var.k3.get();
                        a8e a8eVar = (a8e) p28Var.va.get();
                        u8h u8hVar = (u8h) p28Var.p4.get();
                        sl slVar = new sl((z13) d28Var2.e.get(), new w17((hgc) d28Var2.c.r3.get(), (byte) 4));
                        z13Var3.getClass();
                        a8eVar.getClass();
                        u8hVar.getClass();
                        return new b55(z13Var3, hm2Var, a8eVar, u8hVar, slVar);
                    case 22:
                        Object obj13 = d28Var2.v;
                        g0r g0rVar = (g0r) p28Var.A2.get();
                        hm2 hm2Var2 = (hm2) p28Var.U2.get();
                        z13 z13Var4 = (z13) d28Var2.e.get();
                        g0rVar.getClass();
                        hm2Var2.getClass();
                        z13Var4.getClass();
                        return new b95(g0rVar, hm2Var2, z13Var4);
                    default:
                        r82.g(b8);
                        return null;
                }
            case 2:
                p18 p18Var = (p18) p61Var;
                switch (b8) {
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
                        ta2 ta2Var3 = (ta2) p28Var.w9.get();
                        a0t a0tVar2 = new a0t();
                        q0b q0bVar3 = tvu.a;
                        cn3.D(q0bVar3);
                        gif gifVar3 = tvu.e;
                        cn3.D(gifVar3);
                        return new iet(ta2Var3, a0tVar2, q0bVar3, gifVar3);
                    case 10:
                        ta2 ta2Var4 = (ta2) p28Var.w9.get();
                        vo5 vo5Var2 = new vo5();
                        q0b q0bVar4 = tvu.a;
                        cn3.D(q0bVar4);
                        gif gifVar4 = tvu.e;
                        cn3.D(gifVar4);
                        return new mgt(ta2Var4, vo5Var2, q0bVar4, gifVar4);
                    case 11:
                        return new art((hz0) p28Var.T2.get());
                    case 12:
                        return new net((ucs) ((dor) p18Var.k).get(), (hz0) p28Var.T2.get());
                    case 13:
                        return new ucs();
                    case 14:
                        return new xcp((ybp) p28Var.E7.get());
                    case 15:
                        dor dorVar2 = (dor) p18Var.l;
                        p28 p28Var5 = (p28) p18Var.c;
                        b9yVar = new b9y((ltc) dorVar2.get(), new tnt((s9) p28Var5.V2.get(), (ofy) p28Var5.c3.get(), kf60.B(p28Var5.c.b)), (ofy) p28Var.c3.get(), (htc) ((dor) p18Var.m).get(), (u8y) ((dor) p18Var.n).get(), (r6y) ((dor) p18Var.o).get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var5.T2.get(), (s9) p28Var5.V2.get(), (ofy) p28Var5.c3.get()), (m8y) ((dor) p18Var.p).get(), new kx50(p28Var5.h0(), b3));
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
                        slw slwVar = (slw) p28Var.K7.get();
                        p18Var.getClass();
                        p28 p28Var6 = (p28) p18Var.c;
                        xs4 xs4Var = new xs4(new czj((ozq) p28Var6.u3.get()), new plw((ozq) p28Var6.u3.get()), p28Var6.h2(), (slw) p28Var6.K7.get(), (yif) p28Var6.y7.get());
                        ti00 ti00Var = (ti00) p28Var.r5.get();
                        n030 n030VarL = p28Var6.L();
                        o220 o220Var = (o220) p28Var6.da.get();
                        s9 s9Var = (s9) p28Var6.V2.get();
                        xyb xybVar = (xyb) p28Var6.ea.get();
                        xybVar.getClass();
                        xyb xybVar2 = (xyb) p28Var6.ea.get();
                        xybVar2.getClass();
                        b9yVar = new tmw(slwVar, xs4Var, ti00Var, new vxe(n030VarL, o220Var, s9Var, new voe(xybVar, xybVar2, (slw) p28Var6.K7.get()), p28Var6.u0(), new sx5(), new hw5(), (slw) p28Var6.K7.get(), (tfj) p28Var6.D2.get(), (io6) p28Var6.l3.get()), (io6) p28Var.l3.get(), p28Var.m0());
                        break;
                    case 22:
                        Object obj14 = p18Var.r;
                        SmartDownloadActivity smartDownloadActivity = (SmartDownloadActivity) p18Var.s;
                        bwp bwpVarG1 = p28Var.g1();
                        p28 p28Var7 = (p28) p18Var.c;
                        wvp wvpVar = new wvp((hz0) p28Var7.T2.get(), p28Var7.g1(), new gwp((ozq) p28Var7.u3.get()), new awp((ozq) p28Var7.u3.get()), p28Var7.a());
                        io6 io6Var = (io6) p28Var7.M2.get();
                        io6Var.getClass();
                        return new swp(new owp(smartDownloadActivity), bwpVarG1, wvpVar, io6Var);
                    default:
                        r82.g(b8);
                        return null;
                }
                return b9yVar;
            case 3:
                f08 f08Var = (f08) p61Var;
                switch (b8) {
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
                        return new net((ucs) f08Var.k.get(), (hz0) p28Var.T2.get());
                    case 13:
                        return new ucs();
                    case 14:
                        return new xcp((ybp) p28Var.E7.get());
                    case 15:
                        dor dorVar3 = f08Var.l;
                        p28 p28Var8 = f08Var.c;
                        return new b9y((ltc) dorVar3.get(), new tnt((s9) p28Var8.V2.get(), (ofy) p28Var8.c3.get(), kf60.B(p28Var8.c.b)), (ofy) p28Var.c3.get(), (htc) f08Var.m.get(), (u8y) f08Var.n.get(), (r6y) f08Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var8.T2.get(), (s9) p28Var8.V2.get(), (ofy) p28Var8.c3.get()), (m8y) f08Var.p.get(), new kx50(p28Var8.h0(), b3));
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
                        return new y0x(p28Var.F1(), new xib((hz0) f08Var.c.T2.get(), (byte) 3));
                    default:
                        r82.g(b8);
                        return null;
                }
            case 4:
                return a();
            case 5:
                return b();
            case 6:
                xe7 xe7Var = (xe7) p61Var;
                p28 p28Var9 = (p28) xe7Var.e;
                switch (b8) {
                    case 0:
                        return new fgt(((Long) ((dor) xe7Var.g).get()).longValue(), (s0o) p28Var.N3.get(), (ast) p28Var.n6.get(), (hgt) ((dor) xe7Var.h).get());
                    case 1:
                        return Long.valueOf(((ThirdPartyReviewsFragment) xe7Var.c).requireArguments().getLong("user remote id key"));
                    case 2:
                        return new hgt();
                    case 3:
                        return new tmt((tco) ((dor) xe7Var.j).get(), new uqt(), new vs5(), (tr10) p28Var.Fa.get(), new hys((nq00) p28Var9.Oa.get(), (s0o) p28Var9.N3.get(), (io6) p28Var9.M2.get()), (s0o) p28Var.N3.get(), (hm2) p28Var.k3.get(), (ast) p28Var.n6.get(), (tgt) p28Var.qb.get(), (vyx) p28Var.W3.get(), (hz0) p28Var.T2.get(), e00.g((vo5) xe7Var.d, il9.a((k28) xe7Var.k), (i710) p28Var9.k6.get(), (zz5) ((dor) xe7Var.l).get()), (ta2) p28Var.w9.get(), (io6) p28Var.M2.get());
                    case 4:
                        long jLongValue = ((Long) ((dor) xe7Var.g).get()).longValue();
                        ast astVar = (ast) p28Var.n6.get();
                        astVar.getClass();
                        return new tco(jLongValue, astVar, (byte) 1);
                    case 5:
                        oe0 oe0Var = oe0.ThirdPartyProfile;
                        cn3.D(oe0Var);
                        return oe0Var;
                    case 6:
                        return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
                    case 7:
                        hz0 hz0Var2 = (hz0) p28Var.T2.get();
                        yle yleVar = (yle) ((k28) xe7Var.n).get();
                        hz0Var2.getClass();
                        return new gv10(hz0Var2, yleVar);
                    case 8:
                        return new yle((ki) p28Var.P2.get());
                    default:
                        r82.g(b8);
                        return null;
                }
            case 7:
                return c();
            case 8:
                return d();
            case 9:
                return e();
            case 10:
                return f();
            case 11:
                return g();
            case 12:
                return h();
            case 13:
                return i();
            case 14:
                return j();
            case 15:
                return k();
            case 16:
                vhi vhiVar = (vhi) p61Var;
                p28 p28Var10 = (p28) vhiVar.d;
                UserProfilePhotoFragment userProfilePhotoFragment = (UserProfilePhotoFragment) vhiVar.c;
                switch (b8) {
                    case 0:
                        return new s420((u9q) ((dor) vhiVar.f).get(), new h9q((n9q) ((dor) vhiVar.g).get()));
                    case 1:
                        return new u9q();
                    case 2:
                        z420 z420Var = (z420) p28Var.j4.get();
                        IQazaqTourService iQazaqTourService = (IQazaqTourService) p28Var10.T3.get();
                        iQazaqTourService.getClass();
                        ServiceUsersV4 serviceUsersV4 = (ServiceUsersV4) p28Var10.Z5.get();
                        serviceUsersV4.getClass();
                        return new n9q(z420Var, new vyi(iQazaqTourService, serviceUsersV4, p28Var10.D2(), p28Var10.f1(), (byte) 1), (hm2) p28Var.U2.get());
                    case 3:
                        dor dorVar4 = (dor) vhiVar.i;
                        z85 z85Var = (z85) ((dor) vhiVar.k).get();
                        io6 io6Var2 = (io6) p28Var10.l3.get();
                        FirebaseCrashlytics firebaseCrashlytics = FirebaseCrashlytics.getInstance();
                        firebaseCrashlytics.getClass();
                        l75 l75Var = new l75(io6Var2, firebaseCrashlytics, (byte) 1);
                        dorVar4.getClass();
                        z85Var.getClass();
                        return new c8q(userProfilePhotoFragment.b0().c, new q420(userProfilePhotoFragment, (byte) 0), dorVar4, new q420(userProfilePhotoFragment, (byte) 1), z85Var, l75Var);
                    case 4:
                        return new w9q(new x5q((b55) ((q18) vhiVar.e).P1.get(), (u9q) ((dor) vhiVar.f).get(), userProfilePhotoFragment));
                    case 5:
                        hz0 hz0Var3 = (hz0) p28Var.T2.get();
                        yle yleVar2 = (yle) ((k28) vhiVar.j).get();
                        hz0Var3.getClass();
                        return new gv10(hz0Var3, yleVar2);
                    case 6:
                        return new yle((ki) p28Var.P2.get());
                    default:
                        r82.g(b8);
                        return null;
                }
            case 17:
                return l();
            case 18:
                xs4 xs4Var2 = (xs4) p61Var;
                if (b8 == 0) {
                    uhg uhgVar = (uhg) p28Var.Pa.get();
                    zz5 zz5Var = (zz5) ((dor) xs4Var2.f).get();
                    q0b q0bVar7 = tvu.a;
                    cn3.D(q0bVar7);
                    return new q26(uhgVar, zz5Var, q0bVar7, (i710) p28Var.k6.get());
                }
                if (b8 == 1) {
                    return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
                }
                if (b8 == 2) {
                    return new b06();
                }
                r82.g(b8);
                return null;
            case 19:
                return m();
            case 20:
                return n();
            case 21:
                return o();
            case 22:
                return p();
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
                e18 e18Var = (e18) p61Var;
                switch (b8) {
                    case 0:
                        return new g0k((i0k) ((dor) e18Var.d).get());
                    case 1:
                        return new i0k();
                    case 2:
                        return new nx7(this, (byte) 4);
                    case 3:
                        return new ox7(this, (byte) 4);
                    case 4:
                        return new px7(this, (byte) 4);
                    case 5:
                        Object obj15 = e18Var.l;
                        return new sum(oo3.r(cn1.c(0, 0, null, 7)), p28Var.X(), (xak) p28Var.la.get(), (ti00) p28Var.r5.get());
                    case 6:
                        return new aqu(xfg.g(tki.class, (y62) ((dor) e18Var.h).get(), uad.class, (y62) ((dor) e18Var.j).get()));
                    case 7:
                        return new a48(this, b4);
                    case 8:
                        pk5 pk5Var = (pk5) e18Var.m;
                        p28 p28Var11 = (p28) e18Var.c;
                        return gzs.f(pk5Var, e18Var.a(), e18Var.d(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var11.c3.get(), e18Var.d(), (o220) p28Var11.da.get(), (ky10) p28Var11.ka.get(), e18Var.b(), (hz0) p28Var11.T2.get()), new g1t((ofy) p28Var11.c3.get(), e18Var.d(), (ky10) p28Var11.ka.get(), e18Var.b(), (hz0) p28Var11.T2.get()));
                    case 9:
                        return new a48(this, b7);
                    case 10:
                        return t58.a((vo5) e18Var.l);
                    default:
                        r82.g(b8);
                        return null;
                }
        }
    }
}
