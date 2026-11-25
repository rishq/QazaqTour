package defpackage;

import android.app.Application;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import androidx.compose.runtime.snapshots.SnapshotStateList;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.apiclient.IAllTrailsMapCreationService;
import com.alltrails.alltrails.ui.activityMap.ActivityMapActivity;
import com.alltrails.alltrails.ui.ads.InterstitialAdActivity;
import com.alltrails.alltrails.ui.ads.InterstitialAdConfig;
import com.alltrails.alltrails.ui.areas.AreaTrailListActivity;
import com.alltrails.alltrails.ui.authentication.authbottomsheet.AuthBottomSheetFragment;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import com.alltrails.alltrails.ui.homepage.HomepageActivity;
import com.alltrails.alltrails.ui.navigator.listdetails.ListDetailsFragment;
import com.alltrails.alltrails.ui.settings.AllTrailsSettingsActivity;
import com.alltrails.alltrails.ui.settings.facebookconnection.FacebookConnectionFragment;
import com.alltrails.alltrails.ui.user.editprofile.EditProfileFragment;
import com.alltrails.alltrails.ui.user.reviews.FirstPartyReviewsFragment;
import com.alltrails.custom.route.details.ui.CustomRouteDetailsActivity;
import com.alltrails.inspiration.content.ui.InspirationalContentActivity;
import com.alltrails.shared.custom.route.gallery.ui.b;
import com.google.gson.Gson;
import com.mapbox.maps.MapView;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rx7 implements dor {
    public final /* synthetic */ byte a;
    public final p28 b;
    public final byte c;
    public final Object d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ rx7(p28 p28Var, Object obj, int i, byte b) {
        this.a = b;
        this.b = p28Var;
        this.d = obj;
        this.c = i;
    }

    private final Object a() {
        byte b = this.c;
        if (b == 0) {
            return new gy7(this);
        }
        byte b2 = 1;
        p28 p28Var = this.b;
        if (b == 1) {
            return new jn3((ene) p28Var.u4.get(), (c9w) p28Var.V9.get(), (g0r) p28Var.W9.get());
        }
        if (b != 2) {
            r82.g(b);
            return null;
        }
        p28 p28Var2 = (p28) ((gw7) this.d).c;
        ofy ofyVar = (ofy) p28Var2.c3.get();
        pf4 pf4Var = new pf4((byte) 4);
        pf4 pf4Var2 = new pf4((byte) 3);
        pf4 pf4Var3 = new pf4((byte) 2);
        wmb wmbVar = new wmb((byte) 0);
        pf4 pf4Var4 = new pf4((byte) 1);
        vuf vufVar = new vuf(new p37(new bp1((ozq) p28Var2.u3.get()), (byte) 12));
        wmb wmbVar2 = new wmb((byte) 1);
        pf4 pf4Var5 = new pf4((byte) 7);
        pf4 pf4Var6 = new pf4((byte) 14);
        pf4 pf4Var7 = new pf4((byte) 9);
        mtd mtdVar = new mtd(new ecf(p28Var2.B0(), b2), (byte) 0);
        mtd mtdVar2 = new mtd(new n030(p28Var2.a0()));
        ddr ddrVar = new ddr((s9) p28Var2.V2.get(), (byte) 4);
        ddr ddrVar2 = new ddr((s9) p28Var2.V2.get(), (byte) 1);
        pop popVar = (pop) p28Var2.H8.get();
        popVar.getClass();
        mtd mtdVar3 = new mtd(popVar);
        ddr ddrVar3 = new ddr((s9) p28Var2.V2.get(), (byte) 2);
        ddr ddrVar4 = new ddr((s9) p28Var2.V2.get(), (byte) 5);
        ddr ddrVar5 = new ddr((s9) p28Var2.V2.get(), (byte) 3);
        ddr ddrVar6 = new ddr((s9) p28Var2.V2.get(), (byte) 8);
        rvs rvsVarX = e00.x((s9) p28Var2.V2.get(), p28Var2.Z0(), (ote) p28Var2.N8.get());
        ddr ddrVar7 = new ddr((s9) p28Var2.V2.get(), (byte) 10);
        ddr ddrVar8 = new ddr((s9) p28Var2.V2.get(), (byte) 7);
        ddr ddrVar9 = new ddr((s9) p28Var2.V2.get(), (byte) 6);
        ddr ddrVar10 = new ddr((s9) p28Var2.V2.get(), (byte) 0);
        vuf vufVar2 = new vuf((s9) p28Var2.V2.get());
        u620 u620Var = (u620) p28Var2.U3.get();
        s9 s9Var = (s9) p28Var2.V2.get();
        u620Var.getClass();
        b520 b520Var = new b520(u620Var, s9Var);
        u620 u620Var2 = (u620) p28Var2.U3.get();
        u620Var2.getClass();
        vuf vufVar3 = new vuf(u620Var2);
        ddr ddrVar11 = new ddr((s9) p28Var2.V2.get(), (byte) 9);
        pf4 pf4Var8 = new pf4((byte) 6);
        deq deqVar = new deq((s9) p28Var2.V2.get(), (byte) 0);
        gb5 gb5Var = new gb5((s9) p28Var2.V2.get());
        u620 u620Var3 = (u620) p28Var2.U3.get();
        s9 s9Var2 = (s9) p28Var2.V2.get();
        u620Var3.getClass();
        b520 b520Var2 = new b520(u620Var3, s9Var2);
        ebk ebkVar = (ebk) p28Var2.E5.get();
        s9 s9Var3 = (s9) p28Var2.V2.get();
        ebkVar.getClass();
        kfi kfiVar = new kfi(ebkVar, s9Var3);
        sxu sxuVar = new sxu();
        kfi kfiVar2 = new kfi((s9) p28Var2.V2.get(), (jni) p28Var2.O8.get());
        deq deqVar2 = new deq((s9) p28Var2.V2.get(), (byte) 1);
        pf4 pf4Var9 = new pf4((byte) 8);
        String str = t7v.a;
        cn3.D(str);
        i3r i3rVarC = kzw.c(str, (gjr) p28Var2.P8.get(), (s9) p28Var2.V2.get());
        pf4 pf4Var10 = new pf4((byte) 10);
        pf4 pf4Var11 = new pf4(new us5((byte) 19, false));
        pf4 pf4Var12 = new pf4(HttpConstants.CR);
        nn3.Companion.getClass();
        nn3 nn3VarA = mn3.a();
        nn3 nn3Var = nn3.Prod;
        boolean z = nn3VarA == nn3Var;
        tb60 tb60VarF = p28Var2.F();
        to6 to6Var = (to6) p28Var2.L2.get();
        sr1 sr1VarF = p28Var2.f();
        to6Var.getClass();
        vaw vawVar = new vaw(z, tb60VarF, to6Var, sr1VarF);
        boolean z2 = mn3.a() == nn3Var;
        tb60 tb60VarF2 = p28Var2.F();
        to6 to6Var2 = (to6) p28Var2.L2.get();
        sr1 sr1VarF2 = p28Var2.f();
        to6Var2.getClass();
        mbw mbwVar = new mbw(z2, tb60VarF2, to6Var2, sr1VarF2);
        ebk ebkVar2 = (ebk) p28Var2.E5.get();
        s9 s9Var4 = (s9) p28Var2.V2.get();
        ebkVar2.getClass();
        vt7 vt7Var = new vt7(ebkVar2, s9Var4);
        u620 u620Var4 = (u620) p28Var2.U3.get();
        s9 s9Var5 = (s9) p28Var2.V2.get();
        u620Var4.getClass();
        return new ui8(new zk60(ofyVar, cgg.v(pf4Var, pf4Var2, pf4Var3, wmbVar, pf4Var4, vufVar, wmbVar2, pf4Var5, pf4Var6, pf4Var7, mtdVar, mtdVar2, ddrVar, ddrVar2, mtdVar3, ddrVar3, ddrVar4, ddrVar5, ddrVar6, rvsVarX, ddrVar7, ddrVar8, ddrVar9, ddrVar10, vufVar2, b520Var, vufVar3, ddrVar11, pf4Var8, deqVar, gb5Var, b520Var2, kfiVar, sxuVar, kfiVar2, deqVar2, pf4Var9, i3rVarC, pf4Var10, pf4Var11, pf4Var12, vawVar, mbwVar, vt7Var, new mtd(u620Var4, s9Var5), new mtd(p28Var2.z0()), new pf4((byte) 5), new mtd(new pxm(p28Var2.a0())), new pf4((byte) 12), new pf4((byte) 0), new pf4((byte) 15), new mtd(p28Var2.a1()))), (s9) p28Var.V2.get());
    }

    private final Object b() {
        hy7 hy7Var = (hy7) this.d;
        byte b = 2;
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
                j6b j6bVar = (j6b) p28Var.r3.get();
                sr1 sr1VarF = p28Var.f();
                en2 en2Var = (en2) p28Var.k4.get();
                ba20 ba20Var = (ba20) p28Var.U3.get();
                p28 p28Var5 = hy7Var.c;
                p28 p28Var6 = hy7Var.c;
                jy9 jy9Var = p28Var5.b;
                en2 en2Var2 = (en2) p28Var5.k4.get();
                en2Var2.getClass();
                xp30 xp30Var = new xp30(en2Var2);
                pl40 pl40VarG1 = p28Var.G1();
                jy9 jy9Var2 = p28Var6.b;
                en2 en2Var3 = (en2) p28Var6.k4.get();
                en2Var3.getClass();
                return new pk2(j6bVar, sr1VarF, en2Var, ba20Var, xp30Var, pl40VarG1, new z340(en2Var3, b), new ko40(new ij2(p28Var.X1(), p28Var.t(), p28Var.i()), p28Var.v()), (s0o) p28Var.N3.get(), p28Var.L(), new qj2((hz0) p28Var6.T2.get(), (byte) 0), (io6) p28Var.x8.get(), (io6) p28Var.M2.get(), p28Var.r0(), p28Var.m0());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                p28 p28Var7 = hy7Var.c;
                n6g n6gVar = (n6g) p28Var7.ra.get();
                iqh iqhVar = new iqh((ozq) p28Var7.u3.get(), p28Var7.r1());
                String[] stringArray = p28Var7.c.b.getResources().getStringArray(R.array.gdpr_country_codes);
                stringArray.getClass();
                return new zpk(new zt9(n6gVar, iqhVar, stringArray, (io6) p28Var7.M2.get(), (ofy) p28Var7.c3.get()), (s0o) p28Var.N3.get(), (hz0) p28Var.T2.get(), (ysk) hy7Var.t.get(), (io6) p28Var.l3.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ysk();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Object obj = hy7Var.v;
                p28 p28Var8 = hy7Var.c;
                AuthBottomSheetFragment authBottomSheetFragment = (AuthBottomSheetFragment) hy7Var.w;
                sr1 sr1VarF2 = p28Var.f();
                j6b j6bVar2 = (j6b) p28Var.r3.get();
                jy9 jy9Var3 = p28Var8.b;
                en2 en2Var4 = (en2) p28Var8.k4.get();
                en2Var4.getClass();
                n030 n030Var = new n030(en2Var4);
                mq50 mq50Var = new mq50(new fi2(p28Var8.X1(), p28Var8.t(), p28Var8.i()), p28Var8.v());
                jy9 jy9Var4 = p28Var8.b;
                en2 en2Var5 = (en2) p28Var8.k4.get();
                en2Var5.getClass();
                pxm pxmVar = new pxm(en2Var5);
                ko40 ko40Var = new ko40(new th2(p28Var8.X1(), p28Var8.t(), p28Var8.i()), p28Var8.v());
                kvf kvfVarR0 = p28Var.r0();
                g3i g3iVar = new g3i((ofy) p28Var8.c3.get(), (byte) 0);
                anc ancVarM0 = p28Var.m0();
                n030 n030VarL = p28Var.L();
                j6bVar2.getClass();
                return new gsk(authBottomSheetFragment, sr1VarF2, n030VarL, j6bVar2, n030Var, mq50Var, pxmVar, ko40Var, kvfVarR0, g3iVar, ancVarM0);
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object c() {
        qy7 qy7Var = (qy7) this.d;
        byte b = 4;
        byte b2 = 2;
        byte b3 = 0;
        p28 p28Var = this.b;
        byte b4 = this.c;
        switch (b4) {
            case 0:
                return new ux7(p28Var, qy7Var, b);
            case 1:
                return new ux7(p28Var, qy7Var, (byte) 6);
            case 2:
                return new ux7(p28Var, qy7Var, (byte) 1);
            case 3:
                return new ux7(p28Var, qy7Var, b3);
            case 4:
                return new ux7(p28Var, qy7Var, (byte) 7);
            case 5:
                return new ux7(p28Var, qy7Var, (byte) 5);
            case 6:
                return new ux7(p28Var, qy7Var, (byte) 11);
            case 7:
                return new ux7(p28Var, qy7Var, (byte) 12);
            case 8:
                return new ux7(p28Var, qy7Var, (byte) 3);
            case 9:
                return new ux7(p28Var, qy7Var, HttpConstants.CR);
            case 10:
                return new ux7(p28Var, qy7Var, (byte) 8);
            case 11:
                return new ux7(p28Var, qy7Var, (byte) 9);
            case 12:
                return new ux7(p28Var, qy7Var, b2);
            case 13:
                return new ux7(p28Var, qy7Var, (byte) 10);
            case 14:
                return new ux7(p28Var, qy7Var, (byte) 14);
            case 15:
                return new hbr(p28Var.d2(), (f9w) qy7Var.y.get(), (baw) p28Var.S8.get());
            case 16:
                return new j9w((f3h) p28Var.L9.get(), (dte) p28Var.U9.get(), (h64) p28Var.ja.get(), (f2h) qy7Var.w.get(), (io6) p28Var.M2.get(), (aaw) qy7Var.x.get());
            case 17:
                return new f2h((yn10) p28Var.F7.get());
            case 18:
                return new aaw(p28Var.c.b, (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
            case 19:
                e0t e0tVar = qy7Var.b;
                z13 z13Var = (z13) qy7Var.A.get();
                hm2 hm2Var = (hm2) p28Var.k3.get();
                a8e a8eVar = (a8e) p28Var.va.get();
                u8h u8hVar = (u8h) p28Var.p4.get();
                sl slVar = new sl((z13) qy7Var.A.get(), new w17((hgc) qy7Var.g.r3.get(), (byte) 4));
                z13Var.getClass();
                a8eVar.getClass();
                u8hVar.getClass();
                return new b55(z13Var, hm2Var, a8eVar, u8hVar, slVar);
            case 20:
                evg evgVar = qy7Var.c;
                return qy7Var.d;
            case 21:
                vo5 vo5Var = p28Var.g0;
                q9w q9wVar = (q9w) p28Var.m4.get();
                aa aaVarW0 = p28Var.W0();
                q9wVar.getClass();
                return new zup(q9wVar, aaVarW0);
            case 22:
                p28 p28Var2 = qy7Var.g;
                p28 p28Var3 = qy7Var.g;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) qy7Var.D.get(), (tfa) qy7Var.E.get(), (lna) qy7Var.F.get(), (wca) qy7Var.G.get(), (nga) qy7Var.H.get()), new zdk((yza) p28Var3.y4.get(), (sda) qy7Var.I.get(), (uma) qy7Var.J.get(), (cna) qy7Var.K.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 23:
                return hki.c((yct) p28Var.R4.get());
            case 24:
                return hki.f((yct) p28Var.R4.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return hki.j((yct) p28Var.R4.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return hki.d((yct) p28Var.R4.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return hki.g((yct) p28Var.R4.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return hki.e((yct) p28Var.R4.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return hki.h((yct) p28Var.R4.get());
            case 30:
                return hki.i((yct) p28Var.R4.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new ihs((eit) qy7Var.M.get(), (shs) qy7Var.N.get());
            case 32:
                return new eit((hz0) p28Var.T2.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new shs((hz0) p28Var.T2.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var2 = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var2, q0bVar2, gifVar2);
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new art((hz0) p28Var.T2.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new net((ucs) qy7Var.S.get(), (hz0) p28Var.T2.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new ucs();
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new xcp((ybp) p28Var.E7.get());
            case 40:
                dor dorVar = qy7Var.V;
                p28 p28Var4 = qy7Var.g;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) qy7Var.W.get(), (u8y) qy7Var.X.get(), (r6y) qy7Var.Y.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) qy7Var.Z.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case 41:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 44:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 45:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 46:
                qy7Var.getClass();
                p28 p28Var5 = qy7Var.g;
                return new dms(new hjf((ozq) p28Var5.u3.get(), (s9) p28Var5.V2.get()), new jjf((ozq) p28Var5.u3.get(), (s9) p28Var5.V2.get()), (cms) qy7Var.y1.get());
            case 47:
                return new cms((hz0) p28Var.T2.get());
            case 48:
                return new c55((fc5) p28Var.K9.get());
            case 49:
                gaj gajVar = (gaj) p28Var.wa.get();
                qy7Var.getClass();
                p28 p28Var6 = qy7Var.g;
                return new p5j(gajVar, new x1v((ofy) p28Var6.c3.get()), (e5j) qy7Var.B1.get(), new n4j(p28Var6.S(), (h4j) qy7Var.C1.get()), new kvf(new phm((z3s) p28Var6.za.get(), (io6) p28Var6.M2.get())), (y45) qy7Var.D1.get(), new t4j((hz0) p28Var6.T2.get(), (yle) qy7Var.E1.get()), (io6) p28Var.M2.get());
            case 50:
                evg evgVar2 = qy7Var.c;
                p28 p28Var7 = qy7Var.g;
                return new m3v((mpv) p28Var7.V7.get(), (ofy) p28Var7.c3.get(), (io6) p28Var7.M2.get());
            case 51:
                evg evgVar3 = qy7Var.c;
                return new rwb((Gson) qy7Var.g.M0.get());
            case 52:
                evg evgVar4 = qy7Var.c;
                return new y45(b3);
            case 53:
                return new yle((ki) p28Var.P2.get());
            case 54:
                e0t e0tVar2 = qy7Var.b;
                g0r g0rVar = (g0r) p28Var.A2.get();
                hm2 hm2Var2 = (hm2) p28Var.U2.get();
                z13 z13Var2 = (z13) qy7Var.A.get();
                g0rVar.getClass();
                hm2Var2.getClass();
                z13Var2.getClass();
                return new b95(g0rVar, hm2Var2, z13Var2);
            case 55:
                evg evgVar5 = qy7Var.c;
                b55 b55Var = (b55) qy7Var.B.get();
                b55Var.getClass();
                return b55Var;
            case SyslogConstants.LOG_NEWS /* 56 */:
                evg evgVar6 = qy7Var.c;
                return qy7Var.d;
            case 57:
                evg evgVar7 = qy7Var.c;
                g0r g0rVar2 = (g0r) p28Var.A2.get();
                g0rVar2.getClass();
                return g0rVar2;
            case 58:
                e0t e0tVar3 = qy7Var.b;
                b55 b55Var2 = (b55) qy7Var.B.get();
                b55Var2.getClass();
                return b55Var2;
            case 59:
                evg evgVar8 = qy7Var.c;
                cdo cdoVar = (cdo) p28Var.j6.get();
                cdoVar.getClass();
                return new pil(cdoVar);
            case MapView.DEFAULT_FPS /* 60 */:
                e0t e0tVar4 = qy7Var.b;
                z13 z13Var3 = (z13) qy7Var.A.get();
                z13Var3.getClass();
                y supportFragmentManager = z13Var3.getSupportFragmentManager();
                supportFragmentManager.getClass();
                return new m46(supportFragmentManager);
            case 61:
                return e00.B(qy7Var.e, (z13) qy7Var.A.get());
            case 62:
                return e00.r(qy7Var.e, (b0h) p28Var.ib.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 63:
                return e00.d(qy7Var.e, (uu4) qy7Var.P1.get(), (o220) p28Var.da.get(), (qx4) qy7Var.Q1.get(), (ofy) p28Var.c3.get());
            case 64:
                ss4 ss4Var = qy7Var.e;
                pyx pyxVarO2 = p28Var.o2();
                z13 z13Var4 = (z13) qy7Var.A.get();
                z13Var4.getClass();
                return new uu4(pyxVarO2, z13Var4);
            case 65:
                ss4 ss4Var2 = qy7Var.e;
                return new qx4(qy7Var.a());
            case 66:
                return e00.A(qy7Var.e, (to6) p28Var.L2.get(), (qt4) qy7Var.S1.get(), (qhx) qy7Var.T1.get(), (wcj) qy7Var.U1.get());
            case 67:
                return e00.c(qy7Var.e, (ow4) p28Var.jb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get());
            case 68:
                ss4 ss4Var3 = qy7Var.e;
                Context context = p28Var.c.b;
                q810 q810Var = (q810) p28Var.M7.get();
                q810Var.getClass();
                return new qhx(context, q810Var);
            case 69:
                ss4 ss4Var4 = qy7Var.e;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                return new wcj(hz0Var);
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                ss4 ss4Var5 = qy7Var.e;
                Context context2 = p28Var.c.b;
                q810 q810Var2 = (q810) p28Var.M7.get();
                q810Var2.getClass();
                return new us00(context2, q810Var2);
            case 71:
                ss4 ss4Var6 = qy7Var.e;
                Context context3 = p28Var.c.b;
                q810 q810Var3 = (q810) p28Var.M7.get();
                q810Var3.getClass();
                return new v2i(context3, q810Var3);
            case SyslogConstants.LOG_CRON /* 72 */:
                evg evgVar9 = qy7Var.c;
                return new z45(qy7Var.d, b3);
            default:
                r82.g(b4);
                return null;
        }
    }

    private final Object d() {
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
                wde wdeVar = (wde) p28Var.Wa.get();
                zt9 zt9VarD0 = p28Var.d0();
                ty7Var.getClass();
                p28 p28Var3 = ty7Var.c;
                return new nz5(wdeVar, zt9VarD0, new iee((ozq) p28Var3.u3.get()), p28Var.z(), (kpe) p28Var.kc.get(), (yif) p28Var.y7.get(), new vi((hz0) p28Var3.T2.get(), (byte) 1), new wv((hgc) p28Var3.r3.get(), (byte) 5), p28Var.b1(), p28Var.y(), (ao6) p28Var.ha.get(), (tfj) p28Var.D2.get(), (qlf) p28Var.z5.get(), p28Var.o2(), new x66((hgc) p28Var3.r3.get(), (byte) 3), (yde) ty7Var.q.get(), p28Var.K());
            case 22:
                return new yde(p28Var.c0(), (wde) p28Var.Wa.get(), (ofy) p28Var.c3.get(), p28Var.K());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object e() {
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
                return new ea6(new da6(), new ga6(), (s0o) p28Var.N3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object f() {
        xy7 xy7Var = (xy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = xy7Var.c;
                p28 p28Var3 = xy7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) xy7Var.d.get(), (tfa) xy7Var.e.get(), (lna) xy7Var.f.get(), (wca) xy7Var.g.get(), (nga) xy7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) xy7Var.i.get(), (uma) xy7Var.j.get(), (cna) xy7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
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
                return new ihs((eit) xy7Var.l.get(), (shs) xy7Var.m.get());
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
                return new net((ucs) xy7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = xy7Var.o;
                p28 p28Var4 = xy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) xy7Var.p.get(), (u8y) xy7Var.q.get(), (r6y) xy7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) xy7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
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
                hm2 hm2Var = (hm2) p28Var.U2.get();
                xy7Var.getClass();
                p28 p28Var5 = xy7Var.c;
                ss6 ss6Var = new ss6((ofy) p28Var5.c3.get(), (hm2) p28Var5.U2.get());
                jpi jpiVar = (jpi) p28Var.a6.get();
                o220 o220Var = (o220) p28Var.da.get();
                xt6 xt6Var = (xt6) ((dor) xy7Var.t).get();
                k8r k8rVar = (k8r) p28Var.b6.get();
                hu6 hu6Var = new hu6();
                vyx vyxVar = (vyx) p28Var.W3.get();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                return new du6(hm2Var, ss6Var, jpiVar, o220Var, xt6Var, k8rVar, hu6Var, vyxVar, q0bVar3, gifVar3);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new xt6();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object g() {
        hy7 hy7Var = (hy7) this.d;
        byte b = 2;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                return new g5q(new sb60((yza) hy7Var.c.y4.get(), (sca) hy7Var.d.get(), (tfa) hy7Var.e.get(), (lna) hy7Var.f.get(), (wca) hy7Var.g.get(), (nga) hy7Var.h.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) hy7Var.c.r3.get(), (byte) 2));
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
                return new ihs((eit) hy7Var.i.get(), (shs) hy7Var.j.get());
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
                return new net((ucs) hy7Var.k.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = hy7Var.l;
                p28 p28Var2 = hy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) hy7Var.m.get(), (u8y) hy7Var.n.get(), (r6y) hy7Var.o.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) hy7Var.p.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                return new uy6((nx6) hy7Var.r.get(), (ux6) p28Var.fd.get(), new nv5(), (px6) hy7Var.s.get(), (zx6) hy7Var.t.get(), p28Var.L(), (wse) hy7Var.q.get(), (s0o) p28Var.N3.get());
            case 22:
                return new nx6((hz0) p28Var.T2.get(), (wse) hy7Var.q.get());
            case 23:
                return new wse();
            case 24:
                return new px6();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new zx6();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new aqu(xfg.h(uad.class, (y62) hy7Var.F.get()));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new vx7(this, b);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Object obj = hy7Var.v;
                Integer numValueOf = Integer.valueOf(R.dimen.mapbox_scalebar_top_padding_explore);
                Integer numValueOf2 = Integer.valueOf(R.dimen.space_24);
                v7k v7kVar = new v7k(numValueOf2, numValueOf, numValueOf2, Integer.valueOf(R.dimen.map_details_bottom_padding));
                Integer numValueOf3 = Integer.valueOf(R.dimen.space_16);
                return new l24(v7kVar, new v7k(numValueOf3, numValueOf3, Integer.valueOf(R.dimen.space_64), Integer.valueOf(R.dimen.mapbox_attribution_bottom_padding)), true, null, numValueOf, 177);
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object h() {
        yy7 yy7Var = (yy7) this.d;
        byte b = 3;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                return new aqu(xfg.h(ka7.class, (y62) yy7Var.l.get()));
            case 1:
                return new vx7(this, b);
            case 2:
                Object obj = yy7Var.G;
                yza yzaVar = (yza) p28Var.y4.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                aov aovVar = (aov) p28Var.Vc.get();
                sx5 sx5Var = new sx5();
                fn3 fn3Var = new fn3(yy7Var.e.c.b);
                s0o s0oVar = (s0o) p28Var.N3.get();
                yzaVar.getClass();
                ofyVar.getClass();
                aovVar.getClass();
                s0oVar.getClass();
                return new xr7(fn3Var, yzaVar, ofyVar, s0oVar, sx5Var, aovVar);
            case 3:
                return new g830((yif) p28Var.y7.get(), (d2h) yy7Var.g.get(), p28Var.W0(), (h2r) p28Var.s4.get(), yy7Var.h(), p28Var.h0(), (tf10) yy7Var.h.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 4:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), yy7Var.h());
            case 5:
                pk5 pk5Var = yy7Var.c;
                p28 p28Var2 = yy7Var.e;
                return gzs.f(pk5Var, gzs.a(pk5Var, (hm2) p28Var2.k3.get(), (CustomRouteDetailsActivity) yy7Var.F, (u8h) p28Var2.p4.get()), yy7Var.i(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var2.c3.get(), yy7Var.i(), (o220) p28Var2.da.get(), (ky10) p28Var2.ka.get(), yy7Var.b(), (hz0) p28Var2.T2.get()), new g1t((ofy) p28Var2.c3.get(), yy7Var.i(), (ky10) p28Var2.ka.get(), yy7Var.b(), (hz0) p28Var2.T2.get()));
            case 6:
                return kzw.f((ypu) yy7Var.H, (Resources) p28Var.J2.get(), (q810) p28Var.M7.get(), p28Var.T(), new vi((hz0) yy7Var.e.T2.get(), (byte) 2), (io6) p28Var.M2.get());
            case 7:
                return new hs7();
            case 8:
                return new amg(il9.a(p28Var.h7), (u8h) p28Var.p4.get());
            case 9:
                return new g5q(new sb60((yza) yy7Var.e.y4.get(), (sca) yy7Var.n.get(), (tfa) yy7Var.o.get(), (lna) yy7Var.p.get(), (wca) yy7Var.q.get(), (nga) yy7Var.r.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) yy7Var.e.r3.get(), (byte) 2));
            case 10:
                return hki.c((yct) p28Var.R4.get());
            case 11:
                return hki.f((yct) p28Var.R4.get());
            case 12:
                return hki.j((yct) p28Var.R4.get());
            case 13:
                return hki.d((yct) p28Var.R4.get());
            case 14:
                return hki.g((yct) p28Var.R4.get());
            case 15:
                return new ihs((eit) yy7Var.s.get(), (shs) yy7Var.t.get());
            case 16:
                return new eit((hz0) p28Var.T2.get());
            case 17:
                return new shs((hz0) p28Var.T2.get());
            case 18:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 19:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 20:
                return new art((hz0) p28Var.T2.get());
            case 21:
                return new net((ucs) yy7Var.u.get(), (hz0) p28Var.T2.get());
            case 22:
                return new ucs();
            case 23:
                return new xcp((ybp) p28Var.E7.get());
            case 24:
                dor dorVar = yy7Var.v;
                p28 p28Var3 = yy7Var.e;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var3.V2.get(), (ofy) p28Var3.c3.get(), kf60.B(p28Var3.c.b)), (ofy) p28Var.c3.get(), (htc) yy7Var.w.get(), (u8y) yy7Var.x.get(), (r6y) yy7Var.y.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var3.T2.get(), (s9) p28Var3.V2.get(), (ofy) p28Var3.c3.get()), (m8y) yy7Var.z.get(), new kx50((Object) p28Var3.h0(), (byte) 26));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case 30:
                wde wdeVar = (wde) p28Var.Wa.get();
                zt9 zt9VarD0 = p28Var.d0();
                dor dorVar2 = yy7Var.A;
                p28 p28Var4 = yy7Var.e;
                return new blv(wdeVar, zt9VarD0, (yde) dorVar2.get(), new x66((hgc) p28Var4.r3.get(), (byte) 3), new xcj((hz0) p28Var4.T2.get(), (byte) 3), (yif) p28Var.y7.get(), p28Var.o2(), (ofy) p28Var.c3.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new yde(p28Var.c0(), (wde) p28Var.Wa.get(), (ofy) p28Var.c3.get(), p28Var.K());
            case 32:
                return new vjv((ao6) p28Var.ha.get(), p28Var.s2(), (tfj) p28Var.D2.get(), p28Var.y(), (yif) p28Var.y7.get(), new xcj((hz0) yy7Var.e.T2.get(), (byte) 3), p28Var.o2());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                wde wdeVar2 = (wde) p28Var.Wa.get();
                zt9 zt9VarD1 = p28Var.d0();
                yy7Var.getClass();
                p28 p28Var5 = yy7Var.e;
                return new nz5(wdeVar2, zt9VarD1, new iee((ozq) p28Var5.u3.get()), p28Var.z(), (kpe) p28Var.kc.get(), (yif) p28Var.y7.get(), new vi((hz0) p28Var5.T2.get(), (byte) 1), new wv((hgc) p28Var5.r3.get(), (byte) 5), p28Var.b1(), p28Var.y(), (ao6) p28Var.ha.get(), (tfj) p28Var.D2.get(), (qlf) p28Var.z5.get(), p28Var.o2(), new x66((hgc) p28Var5.r3.get(), (byte) 3), (yde) yy7Var.A.get(), p28Var.K());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                dor dorVar3 = yy7Var.C;
                p28 p28Var6 = yy7Var.e;
                return new fs6((auf) dorVar3.get(), new dl(p28Var6.c.b, (ti00) p28Var6.r5.get(), (s9) p28Var6.V2.get(), yy7Var.c(), (sfk) p28Var6.E5.get(), (ov7) yy7Var.D.get(), p28Var6.L(), new pn3(p28Var6.c.b)), new xme((hz0) p28Var6.T2.get(), (io6) p28Var6.M2.get()));
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new auf((zca) yy7Var.B.get(), (yza) p28Var.y4.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return t58.f((yct) p28Var.R4.get());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                fv5 fv5Var = (fv5) yy7Var.I;
                p28 p28Var7 = yy7Var.e;
                return e00.z(fv5Var, new zk60(new nu50(p28Var7.c.b, (byte) 2), (ofy) p28Var7.c3.get()), (yza) p28Var.y4.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), (bov) p28Var.Sb.get(), (gma) p28Var.Vb.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                yy7Var.getClass();
                p28 p28Var8 = yy7Var.e;
                return new da2(new ige(new czj((ozq) p28Var8.u3.get()), (g830) yy7Var.i.get(), (baw) p28Var8.S8.get(), (s0o) p28Var8.N3.get()), sh5.o(p28Var), yy7Var.e(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var8.H5.get(), yy7Var.d(), (tfj) p28Var8.D2.get()));
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new wy7(p28Var, yy7Var, (byte) 10);
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object i() {
        az7 az7Var = (az7) this.d;
        byte b = 1;
        byte b2 = 2;
        p28 p28Var = this.b;
        byte b3 = this.c;
        switch (b3) {
            case 0:
                return new aqu(xfg.g(yq7.class, (y62) az7Var.w.get(), uad.class, (y62) az7Var.y.get()));
            case 1:
                return new zy7(this, (byte) 0);
            case 2:
                fv5 fv5Var = az7Var.b;
                p28 p28Var2 = az7Var.d;
                return e00.y(fv5Var, (s9) p28Var.V2.get(), (bov) p28Var.Sb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (xu7) p28Var.h3.get(), (pyx) p28Var.g4.get(), (hue) az7Var.f.get(), (fue) az7Var.g.get(), new xu6((IAllTrailsMapCreationService) p28Var2.v5.get(), (s9) p28Var2.V2.get(), (su6) p28Var2.h3.get(), (sfk) p28Var2.E5.get(), (tfj) p28Var2.D2.get()), new ko40((IAllTrailsMapCreationService) p28Var2.v5.get(), (sfk) p28Var2.E5.get(), (tfj) p28Var2.D2.get()), (doe) az7Var.h.get(), new ga6());
            case 3:
                dwx dwxVar = p28Var.n;
                hue hueVar = (hue) az7Var.e.get();
                hueVar.getClass();
                return hueVar;
            case 4:
                return new hue((ti00) p28Var.r5.get(), (rle) p28Var.E5.get());
            case 5:
                dwx dwxVar2 = p28Var.n;
                p28 p28Var3 = az7Var.d;
                return new fue((ti00) p28Var3.r5.get(), (rle) p28Var3.E5.get());
            case 6:
                fv5 fv5Var2 = az7Var.b;
                bov bovVar = (bov) p28Var.Sb.get();
                yza yzaVar = (yza) p28Var.y4.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                ga6 ga6Var = new ga6();
                bovVar.getClass();
                yzaVar.getClass();
                ofyVar.getClass();
                return new doe(bovVar, yzaVar, ofyVar, ga6Var);
            case 7:
                cv5 cv5Var = az7Var.c;
                return new sa10();
            case 8:
                return new g830((yif) p28Var.y7.get(), (d2h) az7Var.k.get(), p28Var.W0(), (h2r) p28Var.s4.get(), az7Var.a(), p28Var.h0(), (tf10) az7Var.l.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 9:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), az7Var.a());
            case 10:
                fv5 fv5Var3 = az7Var.b;
                p28 p28Var4 = az7Var.d;
                return e00.z(fv5Var3, new zk60(new nu50(p28Var4.c.b, (byte) 2), (ofy) p28Var4.c3.get()), (yza) p28Var.y4.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), (bov) p28Var.Sb.get(), (gma) p28Var.Vb.get());
            case 11:
                fv5 fv5Var4 = az7Var.b;
                va7 va7Var = (va7) p28Var.Wc.get();
                va7Var.getClass();
                return new ya7(va7Var);
            case 12:
                cv5 cv5Var2 = az7Var.c;
                new kmu(new sju(b2));
                new wku(b2);
                return new u1b();
            case 13:
                return new obu();
            case 14:
                return new e4i((kpe) p28Var.kc.get());
            case 15:
                p28 p28Var5 = az7Var.d;
                anc ancVar = new anc((tfj) p28Var5.D2.get(), az7Var.b());
                zxm zxmVarB = az7Var.b();
                zxm zxmVarB2 = az7Var.b();
                io6 io6Var = (io6) p28Var5.M2.get();
                io6Var.getClass();
                ijc ijcVar = new ijc();
                ijcVar.b = zxmVarB2;
                ijcVar.c = io6Var;
                tab tabVar = new tab(zxmVarB, ijcVar);
                mpd mpdVar = new mpd((Object) az7Var.b(), (byte) 24);
                owm owmVar = new owm((Object) az7Var.c(), (byte) 25);
                n030 n030Var = new n030(az7Var.c());
                p9b p9bVar = new p9b(new tab((wu7) az7Var.i.get(), (pbu) az7Var.q.get()), (ofy) p28Var5.c3.get());
                vge vgeVar = new vge((wu7) az7Var.i.get(), new vo5(), (io6) p28Var5.l3.get(), (pbu) az7Var.q.get());
                new cv5(new wku(b2));
                ov9 ov9Var = new ov9();
                ov9Var.b = ancVar;
                ov9Var.c = tabVar;
                ov9Var.d = mpdVar;
                ov9Var.f = owmVar;
                ov9Var.g = n030Var;
                ov9Var.h = p9bVar;
                ov9Var.e = vgeVar;
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                xi50 xi50Var = new xi50((Object) az7Var.b(), (byte) 28);
                wu7 wu7Var = (wu7) az7Var.i.get();
                ecf ecfVar = new ecf((ofy) az7Var.d.c3.get());
                wu7Var.getClass();
                ijc ijcVar2 = new ijc();
                ijcVar2.b = wu7Var;
                ijcVar2.c = ecfVar;
                return new at7(ov9Var, ofyVar2, xi50Var, ijcVar2, new pxm(az7Var.c()), new pv5(), new dbu(new u4u((byte) 0), (byte) 1));
            case 16:
                return new zd8();
            case 17:
                fv5 fv5Var5 = az7Var.b;
                k2n k2nVar = (k2n) az7Var.u.get();
                io6 io6Var2 = (io6) p28Var.M2.get();
                ofy ofyVar3 = (ofy) p28Var.c3.get();
                k2nVar.getClass();
                io6Var2.getClass();
                ofyVar3.getClass();
                return new r2n(k2nVar, io6Var2, ofyVar3);
            case 18:
                fv5 fv5Var6 = az7Var.b;
                jha jhaVar = (jha) p28Var.Xc.get();
                yza yzaVar2 = (yza) p28Var.y4.get();
                ir5 ir5Var = new ir5();
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                jhaVar.getClass();
                yzaVar2.getClass();
                ofyVar4.getClass();
                return new k2n(jhaVar, yzaVar2, ir5Var, ofyVar4);
            case 19:
                return new zy7(this, b);
            case 20:
                cv5 cv5Var3 = az7Var.c;
                Integer numValueOf = Integer.valueOf(R.dimen.mapbox_scalebar_top_padding_explore);
                Integer numValueOf2 = Integer.valueOf(R.dimen.space_24);
                v7k v7kVar = new v7k(numValueOf2, numValueOf, numValueOf2, Integer.valueOf(R.dimen.map_details_bottom_padding));
                Integer numValueOf3 = Integer.valueOf(R.dimen.space_16);
                return new l24(v7kVar, new v7k(numValueOf3, numValueOf3, Integer.valueOf(R.dimen.space_64), Integer.valueOf(R.dimen.mapbox_attribution_bottom_padding)), true, null, numValueOf, 177);
            case 21:
                return new g5q(new sb60((yza) az7Var.d.y4.get(), (sca) az7Var.A.get(), (tfa) az7Var.B.get(), (lna) az7Var.C.get(), (wca) az7Var.D.get(), (nga) az7Var.E.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) az7Var.d.r3.get(), (byte) 2));
            case 22:
                return hki.c((yct) p28Var.R4.get());
            case 23:
                return hki.f((yct) p28Var.R4.get());
            case 24:
                return hki.j((yct) p28Var.R4.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return hki.d((yct) p28Var.R4.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return hki.g((yct) p28Var.R4.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ihs((eit) az7Var.G.get(), (shs) az7Var.H.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new eit((hz0) p28Var.T2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new shs((hz0) p28Var.T2.get());
            case 30:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 32:
                return new art((hz0) p28Var.T2.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new net((ucs) az7Var.M.get(), (hz0) p28Var.T2.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new ucs();
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                dor dorVar = az7Var.P;
                p28 p28Var6 = az7Var.d;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var6.V2.get(), (ofy) p28Var6.c3.get(), kf60.B(p28Var6.c.b)), (ofy) p28Var.c3.get(), (htc) az7Var.Q.get(), (u8y) az7Var.R.get(), (r6y) az7Var.S.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var6.T2.get(), (s9) p28Var6.V2.get(), (ofy) p28Var6.c3.get()), (m8y) az7Var.T.get(), new kx50((Object) p28Var6.h0(), (byte) 26));
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 40:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 41:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                cv5 cv5Var4 = az7Var.c;
                fs7 fs7Var = (fs7) az7Var.V.get();
                fs7Var.getClass();
                return new e2v(fs7Var);
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new fs7();
            case 44:
                cv5 cv5Var5 = az7Var.c;
                gs7 gs7Var = (gs7) az7Var.X.get();
                gs7Var.getClass();
                p28 p28Var7 = az7Var.d;
                return new o6v(gs7Var, new zxm((ctc) p28Var7.Yc.get(), (atc) p28Var7.Zc.get()), (ofy) p28Var.c3.get(), new x1v((ofy) p28Var.c3.get()), (io6) p28Var.M2.get());
            case 45:
                return new gs7();
            case 46:
                return new f7k((g830) az7Var.m.get(), (g830) az7Var.m.get(), (ofy) p28Var.c3.get());
            case 47:
                return new g0k((i0k) az7Var.i1.get());
            case 48:
                return new i0k();
            case 49:
                cv5 cv5Var6 = az7Var.c;
                return new ipl();
            default:
                r82.g(b3);
                return null;
        }
    }

    private final Object j() {
        cz7 cz7Var = (cz7) this.d;
        byte b = 0;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                return new g5q(new sb60((yza) ((p28) cz7Var.c).y4.get(), (sca) ((dor) cz7Var.d).get(), (tfa) ((dor) cz7Var.e).get(), (lna) ((dor) cz7Var.f).get(), (wca) ((dor) cz7Var.g).get(), (nga) ((dor) cz7Var.h).get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) ((p28) cz7Var.c).r3.get(), (byte) 2));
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
                return new ihs((eit) ((dor) cz7Var.i).get(), (shs) ((dor) cz7Var.j).get());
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
                return new net((ucs) ((dor) cz7Var.k).get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = (dor) cz7Var.l;
                p28 p28Var2 = (p28) cz7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) ((dor) cz7Var.m).get(), (u8y) ((dor) cz7Var.n).get(), (r6y) ((dor) cz7Var.o).get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) ((dor) cz7Var.p).get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                return new cs7((x8z) ((dor) cz7Var.u).get(), (a8z) ((dor) cz7Var.t).get(), (m8z) ((dor) cz7Var.w).get());
            case 22:
                Object obj = cz7Var.b;
                a8z a8zVar = (a8z) ((dor) cz7Var.t).get();
                to6 to6Var = (to6) p28Var.L2.get();
                a8zVar.getClass();
                to6Var.getClass();
                return new x8z(a8zVar, to6Var);
            case 23:
                Object obj2 = cz7Var.b;
                Application applicationB = kf60.B(p28Var.c.b);
                dce dceVar = (dce) ((dor) cz7Var.q).get();
                n030 n030VarL = p28Var.L();
                k6q k6qVar = (k6q) ((dor) cz7Var.s).get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                to6 to6Var2 = (to6) p28Var.L2.get();
                dceVar.getClass();
                k6qVar.getClass();
                ofyVar.getClass();
                to6Var2.getClass();
                return new a8z(applicationB, dceVar, n030VarL, k6qVar, ofyVar, to6Var2);
            case 24:
                Object obj3 = cz7Var.b;
                p28 p28Var3 = (p28) cz7Var.c;
                return new vu7((bov) p28Var3.Sb.get(), (yza) p28Var3.y4.get(), (ofy) p28Var3.c3.get(), new pw5());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new k6q((zd8) ((dor) cz7Var.r).get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new zd8();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Object obj4 = cz7Var.b;
                qbe qbeVar = (qbe) ((dor) cz7Var.v).get();
                to6 to6Var3 = (to6) p28Var.L2.get();
                qbeVar.getClass();
                to6Var3.getClass();
                return new m8z(qbeVar, to6Var3);
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Object obj5 = cz7Var.b;
                return new qbe();
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                i3t i3tVar = (i3t) ((dor) cz7Var.x).get();
                lce lceVar = (lce) ((dor) cz7Var.y).get();
                i3tVar.getClass();
                lceVar.getClass();
                return new aqu(xfg.i(b9e.class, new ds7(i3tVar, lceVar, b), b.class, (y62) ((dor) cz7Var.B).get(), j9z.class, (y62) ((dor) cz7Var.C).get()));
            case 30:
                return new i3t((hz0) p28Var.T2.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                Object obj6 = cz7Var.b;
                return new lce();
            case 32:
                return new bz7(this, b);
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new kr7((lr7) ((dor) cz7Var.z).get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                Object obj7 = cz7Var.b;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                hz0Var.getClass();
                return new lr7(hz0Var, (byte) 0);
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new bz7(this, (byte) 1);
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object k() {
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
                p28 p28Var5 = hy7Var.c;
                p28 p28Var6 = hy7Var.c;
                s9 s9Var = (s9) p28Var5.V2.get();
                ba20 ba20Var = (ba20) p28Var5.U3.get();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                tuc tucVar = new tuc(s9Var, ba20Var, q0bVar3);
                tcr tcrVar = new tcr((z420) p28Var6.j4.get(), (g0r) p28Var6.A2.get());
                z420 z420Var = (z420) p28Var6.j4.get();
                hm2 hm2Var = (hm2) p28Var6.U2.get();
                zi6 zi6Var = (zi6) hy7Var.t.get();
                cn3.D(q0bVar3);
                z420Var.getClass();
                hm2Var.getClass();
                zi6Var.getClass();
                xme xmeVar = new xme();
                xmeVar.b = z420Var;
                xmeVar.c = hm2Var;
                xmeVar.d = q0bVar3;
                iz9 iz9Var = (iz9) hy7Var.u.get();
                we weVar = (we) p28Var6.h3.get();
                cn3.D(q0bVar3);
                zk60 zk60Var = new zk60(weVar, q0bVar3);
                c66 c66Var = p28Var.B;
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                return new lz9(tucVar, tcrVar, xmeVar, iz9Var, zk60Var, gifVar3, (ofy) p28Var.c3.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                Object obj = hy7Var.v;
                Context contextRequireContext = ((EditProfileFragment) hy7Var.w).requireContext();
                contextRequireContext.getClass();
                return new zi6(contextRequireContext);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new iz9((hz0) p28Var.T2.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object l() {
        ey7 ey7Var = (ey7) this.d;
        byte b = 1;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                ey7Var.getClass();
                pl1 pl1VarA = xfg.a(6);
                pl1VarA.g(nrt.class, ((dor) ey7Var.e).get());
                pl1VarA.g(a8q.class, ((dor) ey7Var.g).get());
                pl1VarA.g(myr.class, ((dor) ey7Var.h).get());
                pl1VarA.g(hb30.class, ((dor) ey7Var.i).get());
                pl1VarA.g(s5t.class, ((dor) ey7Var.j).get());
                pl1VarA.g(com.alltrails.alltrails.ui.trail.flyovers.ui.b.class, ((dor) ey7Var.r).get());
                return new aqu(pl1VarA.d(true));
            case 1:
                return new nz7(this, (byte) 0);
            case 2:
                return new roe((xst) p28Var.tb.get(), p28Var.M());
            case 3:
                return new nz7(this, b);
            case 4:
                return new jo4(p28Var.x(), (io6) p28Var.M2.get());
            case 5:
                return new nz7(this, (byte) 2);
            case 6:
                return new nz7(this, (byte) 3);
            case 7:
                return new nz7(this, (byte) 4);
            case 8:
                return new nz7(this, (byte) 5);
            case 9:
                return new axt();
            case 10:
                return new s0u();
            case 11:
                return new rkd();
            case 12:
                return new g830((yif) p28Var.y7.get(), (d2h) ((dor) ey7Var.o).get(), p28Var.W0(), (h2r) p28Var.s4.get(), ey7Var.i(), p28Var.h0(), (tf10) ((dor) ey7Var.p).get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 13:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), ey7Var.i());
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object m() {
        oz7 oz7Var = (oz7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new aqu(xfg.h(com.alltrails.alltrails.ui.trail.flyovers.ui.b.class, (y62) oz7Var.j.get()));
            case 1:
                return new vx7(this, (byte) 4);
            case 2:
                return new axt();
            case 3:
                return new s0u();
            case 4:
                return new rkd();
            case 5:
                return new g830((yif) p28Var.y7.get(), (d2h) oz7Var.g.get(), p28Var.W0(), (h2r) p28Var.s4.get(), oz7Var.a(), p28Var.h0(), (tf10) oz7Var.h.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 6:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), oz7Var.a());
            case 7:
                p28 p28Var2 = oz7Var.b;
                p28 p28Var3 = oz7Var.b;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) oz7Var.l.get(), (tfa) oz7Var.m.get(), (lna) oz7Var.n.get(), (wca) oz7Var.o.get(), (nga) oz7Var.p.get()), new zdk((yza) p28Var3.y4.get(), (sda) oz7Var.q.get(), (uma) oz7Var.r.get(), (cna) oz7Var.s.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
            case 8:
                return hki.c((yct) p28Var.R4.get());
            case 9:
                return hki.f((yct) p28Var.R4.get());
            case 10:
                return hki.j((yct) p28Var.R4.get());
            case 11:
                return hki.d((yct) p28Var.R4.get());
            case 12:
                return hki.g((yct) p28Var.R4.get());
            case 13:
                return hki.e((yct) p28Var.R4.get());
            case 14:
                return hki.h((yct) p28Var.R4.get());
            case 15:
                return hki.i((yct) p28Var.R4.get());
            case 16:
                return new ihs((eit) oz7Var.u.get(), (shs) oz7Var.v.get());
            case 17:
                return new eit((hz0) p28Var.T2.get());
            case 18:
                return new shs((hz0) p28Var.T2.get());
            case 19:
                ta2 ta2Var = (ta2) p28Var.w9.get();
                a0t a0tVar = new a0t();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new iet(ta2Var, a0tVar, q0bVar, gifVar);
            case 20:
                ta2 ta2Var2 = (ta2) p28Var.w9.get();
                vo5 vo5Var = new vo5();
                q0b q0bVar2 = tvu.a;
                cn3.D(q0bVar2);
                gif gifVar2 = tvu.e;
                cn3.D(gifVar2);
                return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
            case 21:
                return new art((hz0) p28Var.T2.get());
            case 22:
                return new net((ucs) oz7Var.A.get(), (hz0) p28Var.T2.get());
            case 23:
                return new ucs();
            case 24:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                dor dorVar = oz7Var.D;
                p28 p28Var4 = oz7Var.b;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) oz7Var.E.get(), (u8y) oz7Var.F.get(), (r6y) oz7Var.G.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) oz7Var.H.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 30:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object n() {
        pz7 pz7Var = (pz7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                Object obj = pz7Var.z;
                w7c w7cVar = (w7c) pz7Var.f.get();
                w7cVar.getClass();
                return new v7c(w7cVar);
            case 1:
                Object obj2 = pz7Var.z;
                FacebookConnectionFragment facebookConnectionFragment = (FacebookConnectionFragment) pz7Var.A;
                o7c o7cVar = (o7c) pz7Var.e.get();
                o7cVar.getClass();
                return new w7c(facebookConnectionFragment, o7cVar);
            case 2:
                Object obj3 = pz7Var.z;
                FacebookConnectionFragment facebookConnectionFragment2 = (FacebookConnectionFragment) pz7Var.d.get();
                facebookConnectionFragment2.getClass();
                return new o7c(facebookConnectionFragment2);
            case 3:
                Object obj4 = pz7Var.z;
                return (FacebookConnectionFragment) pz7Var.A;
            case 4:
                return new g5q(new sb60((yza) pz7Var.c.y4.get(), (sca) pz7Var.h.get(), (tfa) pz7Var.i.get(), (lna) pz7Var.j.get(), (wca) pz7Var.k.get(), (nga) pz7Var.l.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) pz7Var.c.r3.get(), (byte) 2));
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
                return new ihs((eit) pz7Var.m.get(), (shs) pz7Var.n.get());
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
                return new net((ucs) pz7Var.o.get(), (hz0) p28Var.T2.get());
            case 17:
                return new ucs();
            case 18:
                return new xcp((ybp) p28Var.E7.get());
            case 19:
                dor dorVar = pz7Var.p;
                p28 p28Var2 = pz7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) pz7Var.q.get(), (u8y) pz7Var.r.get(), (r6y) pz7Var.s.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) pz7Var.t.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                cv5 cv5Var = new cv5();
                fv5 fv5Var = new fv5();
                zz5 zz5Var = (zz5) pz7Var.u.get();
                p7c p7cVar = (p7c) pz7Var.v.get();
                g0r g0rVar = (g0r) p28Var.A2.get();
                sr1 sr1VarF = p28Var.f();
                r7c r7cVar = (r7c) ((dor) pz7Var.w).get();
                p8c p8cVar = (p8c) pz7Var.x.get();
                c9c c9cVar = (c9c) pz7Var.y.get();
                ba20 ba20Var = (ba20) p28Var.U3.get();
                z420 z420Var = (z420) p28Var.j4.get();
                o16 o16Var = (o16) p28Var.Da.get();
                io6 io6Var = (io6) p28Var.l3.get();
                q0b q0bVar3 = tvu.a;
                cn3.D(q0bVar3);
                gif gifVar3 = tvu.e;
                cn3.D(gifVar3);
                return new n8c(cv5Var, fv5Var, zz5Var, p7cVar, g0rVar, sr1VarF, r7cVar, p8cVar, c9cVar, ba20Var, z420Var, o16Var, io6Var, q0bVar3, gifVar3, p28Var.m0());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                Object obj5 = pz7Var.z;
                return new p7c();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                Object obj6 = pz7Var.z;
                return new r7c();
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                Object obj7 = pz7Var.z;
                p7c p7cVar2 = (p7c) pz7Var.v.get();
                p7cVar2.getClass();
                return new p8c(p7cVar2);
            case 30:
                Object obj8 = pz7Var.z;
                return new c9c();
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object o() {
        b350 b350Var = (b350) this.d;
        byte b = 1;
        p28 p28Var = this.b;
        byte b2 = this.c;
        switch (b2) {
            case 0:
                long jLongValue = ((Long) ((dor) b350Var.h).get()).longValue();
                ast astVar = (ast) p28Var.n6.get();
                qgn qgnVar = (qgn) ((dor) b350Var.j).get();
                kqt kqtVar = (kqt) p28Var.p6.get();
                ia30 ia30Var = (ia30) ((dor) b350Var.l).get();
                q0b q0bVar = tvu.a;
                cn3.D(q0bVar);
                gif gifVar = tvu.e;
                cn3.D(gifVar);
                return new rhv(jLongValue, astVar, qgnVar, kqtVar, ia30Var, q0bVar, gifVar);
            case 1:
                Object obj = b350Var.c;
                hm2 hm2Var = (hm2) p28Var.U2.get();
                hm2Var.getClass();
                return Long.valueOf(hm2Var.k.p());
            case 2:
                Object obj2 = b350Var.c;
                lhx lhxVar = (lhx) ((dor) b350Var.i).get();
                lhxVar.getClass();
                return new phn(new nhn(lhxVar, (byte) 1), new m00(new awc((byte) 16), (byte) 21), cn1.f, cn1.e);
            case 3:
                Object obj3 = b350Var.c;
                return new x93();
            case 4:
                Object obj4 = b350Var.c;
                long jLongValue2 = ((Long) ((dor) b350Var.h).get()).longValue();
                ast astVar2 = (ast) p28Var.n6.get();
                lhx lhxVar2 = (lhx) ((dor) b350Var.i).get();
                l8i l8iVar = (l8i) ((dor) b350Var.k).get();
                astVar2.getClass();
                lhxVar2.getClass();
                l8iVar.getClass();
                ia30 ia30Var2 = new ia30(astVar2, new ce2(jLongValue2, b), new c5d(lhxVar2, (byte) 0), null);
                l8iVar.getLifecycle().a(new t2h(ia30Var2, (byte) 2));
                return ia30Var2;
            case 5:
                Object obj5 = b350Var.c;
                return (FirstPartyReviewsFragment) b350Var.d;
            case 6:
                uqt uqtVar = new uqt();
                vs5 vs5Var = new vs5();
                tr10 tr10Var = (tr10) p28Var.Fa.get();
                p28 p28Var2 = (p28) b350Var.f;
                return new hnt(uqtVar, vs5Var, tr10Var, new hys((nq00) p28Var2.Oa.get(), (s0o) p28Var2.N3.get(), (io6) p28Var2.M2.get()), (s0o) p28Var.N3.get(), (hm2) p28Var.k3.get(), (ast) p28Var.n6.get(), (tgt) p28Var.qb.get(), (vyx) p28Var.W3.get(), (hz0) p28Var.T2.get(), e00.g((vo5) b350Var.e, il9.a((rx7) b350Var.n), (i710) ((p28) b350Var.f).k6.get(), (zz5) ((dor) b350Var.o).get()), (ta2) p28Var.w9.get(), (io6) p28Var.M2.get());
            case 7:
                Object obj6 = b350Var.c;
                oe0 oe0Var = oe0.Unknown;
                cn3.D(oe0Var);
                return oe0Var;
            case 8:
                return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
            case 9:
                Object obj7 = b350Var.c;
                hz0 hz0Var = (hz0) p28Var.T2.get();
                yle yleVar = (yle) ((rx7) b350Var.q).get();
                hz0Var.getClass();
                return new gv10(hz0Var, yleVar);
            case 10:
                return new yle((ki) p28Var.P2.get());
            default:
                r82.g(b2);
                return null;
        }
    }

    private final Object p() {
        sb60 sb60Var = (sb60) this.d;
        byte b = this.c;
        if (b == 0) {
            return new aqu(xfg.h(r2e.class, (y62) ((dor) sb60Var.g).get()));
        }
        if (b == 1) {
            return new vx7(this, (byte) 5);
        }
        if (b == 2) {
            oe0 oe0Var = oe0.ThirdPartyProfile;
            cn3.D(oe0Var);
            return oe0Var;
        }
        if (b != 3) {
            r82.g(b);
            return null;
        }
        p28 p28Var = this.b;
        return new zz5((hz0) p28Var.T2.get(), (b01) p28Var.Ea.get(), p28Var.k(), (Gson) p28Var.M0.get());
    }

    private final Object q() {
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
                return new ncq(ti00Var, hm2Var, oe00Var, t8kVar, q0bVar3, gifVar3, e00.g((vo5) xz7Var.w, il9.a((rx7) xz7Var.H), (i710) xz7Var.c.k6.get(), (zz5) xz7Var.t.get()), (i3t) xz7Var.u.get(), (lmz) xz7Var.v.get());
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

    private final Object r() {
        b350 b350Var = (b350) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new wy7(p28Var, b350Var, (byte) 15);
            case 1:
                return new aqu(xfg.h(idf.class, (y62) ((dor) b350Var.j).get()));
            case 2:
                return new vx7(this, (byte) 6);
            case 3:
                return new pdf((pgf) p28Var.Q8.get());
            case 4:
                pk5 pk5Var = (pk5) b350Var.f;
                p28 p28Var2 = (p28) b350Var.g;
                return gzs.f(pk5Var, b350Var.a(), b350Var.f(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var2.c3.get(), b350Var.f(), (o220) p28Var2.da.get(), (ky10) p28Var2.ka.get(), b350Var.b(), (hz0) p28Var2.T2.get()), new g1t((ofy) p28Var2.c3.get(), b350Var.f(), (ky10) p28Var2.ka.get(), b350Var.b(), (hz0) p28Var2.T2.get()));
            case 5:
                Object obj = b350Var.c;
                return (GuideActivity) b350Var.d;
            case 6:
                b350Var.getClass();
                p28 p28Var3 = (p28) b350Var.g;
                return new da2(new ige(new czj((ozq) p28Var3.u3.get()), (g830) ((dor) b350Var.p).get(), (baw) p28Var3.S8.get(), (s0o) p28Var3.N3.get()), sh5.o(p28Var), b350Var.d(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var3.H5.get(), b350Var.c(), (tfj) p28Var3.D2.get()));
            case 7:
                return new g830((yif) p28Var.y7.get(), (d2h) ((dor) b350Var.n).get(), p28Var.W0(), (h2r) p28Var.s4.get(), b350Var.e(), p28Var.h0(), (tf10) ((dor) b350Var.o).get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 8:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), b350Var.e());
            case 9:
                return new har(p28Var.e2(), new swf((ti00) ((p28) b350Var.g).r5.get()), (baw) p28Var.S8.get());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object s() {
        xy7 xy7Var = (xy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = xy7Var.c;
                p28 p28Var3 = xy7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) xy7Var.d.get(), (tfa) xy7Var.e.get(), (lna) xy7Var.f.get(), (wca) xy7Var.g.get(), (nga) xy7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) xy7Var.i.get(), (uma) xy7Var.j.get(), (cna) xy7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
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
                return new ihs((eit) xy7Var.l.get(), (shs) xy7Var.m.get());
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
                return new net((ucs) xy7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = xy7Var.o;
                p28 p28Var4 = xy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) xy7Var.p.get(), (u8y) xy7Var.q.get(), (r6y) xy7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) xy7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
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
                Object obj = xy7Var.u;
                p28 p28Var5 = xy7Var.c;
                yct yctVar = (yct) p28Var5.P3.get();
                yza yzaVar = (yza) p28Var5.y4.get();
                ofy ofyVar = (ofy) p28Var5.c3.get();
                yctVar.getClass();
                yzaVar.getClass();
                ofyVar.getClass();
                Object objB = yctVar.b(cff.class);
                objB.getClass();
                tuc tucVar = new tuc((cff) objB, yzaVar, ofyVar);
                kef kefVar = (kef) ((dor) xy7Var.t).get();
                Context context = p28Var5.c.b;
                ofy ofyVar2 = (ofy) p28Var5.c3.get();
                kefVar.getClass();
                ofyVar2.getClass();
                ri1.a.getClass();
                return new nff(tucVar, new skd(kefVar, ri1.a(context), ofyVar2), new qdf((hz0) p28Var5.T2.get(), (byte) 0));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new kef(p28Var.R());
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object t() {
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
                auf aufVar = (auf) hy7Var.u.get();
                s9 s9Var = (s9) p28Var.V2.get();
                dl dlVarC = hy7Var.c();
                p28 p28Var5 = hy7Var.c;
                return new hsf(aufVar, s9Var, dlVarC, new xme((hz0) p28Var5.T2.get(), (io6) p28Var5.M2.get()));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new auf((zca) hy7Var.t.get(), (yza) p28Var.y4.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return t58.f((yct) p28Var.R4.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                fv5 fv5Var = (fv5) hy7Var.v;
                p28 p28Var6 = hy7Var.c;
                return e00.z(fv5Var, new zk60(new nu50(p28Var6.c.b, (byte) 2), (ofy) p28Var6.c3.get()), (yza) p28Var.y4.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), (bov) p28Var.Sb.get(), (gma) p28Var.Vb.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                auf aufVar2 = (auf) hy7Var.u.get();
                dl dlVarC2 = hy7Var.c();
                p28 p28Var7 = hy7Var.c;
                return new fs6(aufVar2, dlVarC2, new xme((hz0) p28Var7.T2.get(), (io6) p28Var7.M2.get()));
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object u() {
        zz7 zz7Var = (zz7) this.d;
        byte b = HttpConstants.CR;
        byte b2 = 26;
        Continuation continuation = null;
        int i = 3;
        byte b3 = 2;
        p28 p28Var = this.b;
        byte b4 = this.c;
        switch (b4) {
            case 0:
                return new gz7(p28Var, zz7Var, (byte) 2);
            case 1:
                return new gz7(p28Var, zz7Var, (byte) 0);
            case 2:
                return new gz7(p28Var, zz7Var, (byte) 1);
            case 3:
                return new gz7(p28Var, zz7Var, (byte) 3);
            case 4:
                return new gz7(p28Var, zz7Var, (byte) 4);
            case 5:
                return new hbr(p28Var.d2(), (f9w) zz7Var.m.get(), (baw) p28Var.S8.get());
            case 6:
                return new j9w((f3h) p28Var.L9.get(), (dte) p28Var.U9.get(), (h64) p28Var.ja.get(), (f2h) zz7Var.k.get(), (io6) p28Var.M2.get(), (aaw) zz7Var.l.get());
            case 7:
                return new f2h((yn10) p28Var.F7.get());
            case 8:
                return new aaw(e00.m(p28Var.c), (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
            case 9:
                return new l9p(zz7Var.b);
            case 10:
                return new sz1(zz7Var.b);
            case 11:
                return new g5q(zz7Var.x(), zz7Var.z(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), zz7Var.y());
            case 12:
                return hki.c((yct) p28Var.R4.get());
            case 13:
                return hki.f((yct) p28Var.R4.get());
            case 14:
                return hki.j((yct) p28Var.R4.get());
            case 15:
                return hki.d((yct) p28Var.R4.get());
            case 16:
                return hki.g((yct) p28Var.R4.get());
            case 17:
                return hki.e((yct) p28Var.R4.get());
            case 18:
                return hki.h((yct) p28Var.R4.get());
            case 19:
                return hki.i((yct) p28Var.R4.get());
            case 20:
                return new ihs((eit) zz7Var.z.get(), (shs) zz7Var.A.get());
            case 21:
                return new eit((hz0) p28Var.T2.get());
            case 22:
                return new shs((hz0) p28Var.T2.get());
            case 23:
                dor dorVar = p28Var.w9;
                c66 c66Var = p28Var.B;
                return new iet((ta2) dorVar.get(), new a0t(), gzs.i(c66Var), gzs.g(c66Var));
            case 24:
                dor dorVar2 = p28Var.w9;
                c66 c66Var2 = p28Var.B;
                return new mgt((ta2) dorVar2.get(), new vo5(), gzs.i(c66Var2), gzs.g(c66Var2));
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return new art((hz0) p28Var.T2.get());
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return new net((ucs) zz7Var.F.get(), (hz0) p28Var.T2.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new ucs();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new b9y((ltc) zz7Var.I.get(), zz7Var.C(), (ofy) p28Var.c3.get(), (htc) zz7Var.J.get(), (u8y) zz7Var.K.get(), (r6y) zz7Var.L.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), zz7Var.B(), (m8y) zz7Var.M.get(), new kx50(zz7Var.e.h0(), b2));
            case 30:
                return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case 32:
                return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return hki.n(zz7Var.c, (nre) zz7Var.O.get(), (dti) p28Var.ub.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), p28Var.e1(), (hq10) zz7Var.P.get(), (gvi) p28Var.a7.get(), zz7Var.s(), (s9) p28Var.V2.get(), (yif) p28Var.y7.get(), (hz0) p28Var.T2.get(), (NotificationManagerCompat) p28Var.g5.get(), (ene) p28Var.u4.get());
            case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                return new nre((gvi) p28Var.a7.get(), p28Var.P1());
            case ct10.SUBSCRIPTIONTIER_FIELD_NUMBER /* 37 */:
                ug5 ug5Var = p28Var.O;
                return zz7Var.i();
            case ct10.ISPLUSTOPEAKDISCOUNTELIGIBLE_FIELD_NUMBER /* 38 */:
                return new ysi(il9.a(p28Var.h7));
            case ct10.CANPURCHASENEWSUBSCRIPTION_FIELD_NUMBER /* 39 */:
                return new g0k((i0k) zz7Var.S.get());
            case 40:
                return new i0k();
            case 41:
                return new dms(zz7Var.m(), zz7Var.n(), (cms) zz7Var.U.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new cms((hz0) p28Var.T2.get());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                return new hxf(zz7Var.r(), (g0r) p28Var.A2.get(), (hm2) p28Var.k3.get(), zz7Var.h(), (daj) p28Var.U6.get(), (io6) p28Var.M2.get());
            case 44:
                return new f7k((g830) zz7Var.Z.get(), (g830) zz7Var.Z.get(), (ofy) p28Var.c3.get());
            case 45:
                return new g830((yif) p28Var.y7.get(), (d2h) zz7Var.X.get(), p28Var.W0(), (h2r) p28Var.s4.get(), zz7Var.g(), p28Var.h0(), (tf10) zz7Var.Y.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 46:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), zz7Var.g());
            case 47:
                m3v m3vVarA = zz7Var.A();
                p28 p28Var2 = zz7Var.e;
                return new vzf(m3vVarA, (z3s) p28Var.za.get(), new x1v((ofy) p28Var2.c3.get()), zz7Var.l(), (z13) zz7Var.y1.get(), (y45) zz7Var.z1.get(), (i3v) zz7Var.A1.get(), (io6) p28Var.M2.get(), (v7b) p28Var.wb.get(), (ofy) p28Var.c3.get(), new vi((hz0) p28Var2.T2.get(), (byte) 6));
            case 48:
                return zz7Var.b;
            case 49:
                return new y45((byte) 1);
            case 50:
                ofy ofyVar = (ofy) p28Var.c3.get();
                ofyVar.getClass();
                return new i3v(ofyVar);
            case 51:
                Application applicationB = kf60.B(p28Var.c.b);
                jpi jpiVar = (jpi) p28Var.a6.get();
                hm2 hm2Var = (hm2) p28Var.U2.get();
                tbb tbbVar = (tbb) p28Var.aa.get();
                ug5 ug5Var2 = new ug5();
                xak xakVar = (xak) p28Var.la.get();
                hz0 hz0Var = (hz0) p28Var.T2.get();
                p28 p28Var3 = zz7Var.e;
                p28 p28Var4 = zz7Var.e;
                io6 io6Var = (io6) p28Var3.M2.get();
                tbb tbbVar2 = (tbb) p28Var3.aa.get();
                a4y a4yVarE = kzw.e(zz7Var.d, (jpi) p28Var3.a6.get(), (hm2) p28Var3.U2.get());
                dne dneVar = (dne) zz7Var.C1.get();
                iek iekVar = (iek) zz7Var.D1.get();
                iu iuVarE = zz7Var.e();
                tfj tfjVar = (tfj) p28Var3.D2.get();
                qsb qsbVar = (qsb) zz7Var.E1.get();
                nvb nvbVar = (nvb) zz7Var.F1.get();
                ko40 ko40VarV = p28Var3.V();
                yma ymaVar = (yma) p28Var3.zb.get();
                yza yzaVar = (yza) p28Var3.y4.get();
                tfj tfjVar2 = (tfj) p28Var3.D2.get();
                ymaVar.getClass();
                yzaVar.getClass();
                tfjVar2.getClass();
                tnt tntVar = new tnt();
                tntVar.b = ymaVar;
                tntVar.c = yzaVar;
                tntVar.d = tfjVar2;
                x930 x930Var = new x930(io6Var, tbbVar2, a4yVarE, dneVar, iekVar, iuVarE, tfjVar, qsbVar, nvbVar, ko40VarV, new tuc(tntVar, p28Var3.m0(), p28Var3.W0()), new w17((hgc) p28Var3.r3.get(), (byte) 2), (k3s) p28Var3.Ab.get(), (g4y) p28Var3.I3.get());
                nvb nvbVar2 = (nvb) zz7Var.F1.get();
                c66 c66Var3 = new c66((byte) 24);
                tbb tbbVar3 = (tbb) p28Var4.aa.get();
                new c56(HttpConstants.CR);
                tbbVar3.getClass();
                a3s a3sVar = new a3s();
                i3v i3vVar = (i3v) zz7Var.A1.get();
                s0o s0oVar = (s0o) p28Var.N3.get();
                aue aueVar = new aue((Resources) p28Var4.J2.get(), (byte) 0);
                v7b v7bVar = (v7b) p28Var.wb.get();
                mlq mlqVar = new mlq((hz0) p28Var4.T2.get());
                un8 un8VarJ = zz7Var.j();
                s39 s39Var = new s39((io6) p28Var4.l3.get());
                io6 io6Var2 = (io6) p28Var.l3.get();
                io6 io6Var3 = (io6) p28Var.M2.get();
                ybp ybpVar = (ybp) p28Var4.E7.get();
                ybpVar.getClass();
                tab tabVar = new tab();
                tabVar.b = ybpVar;
                tabVar.c = al6.O(jaa.b);
                dgn dgnVar = new dgn((ybp) p28Var4.E7.get(), (ofy) p28Var4.c3.get());
                zt9 zt9Var = new zt9((ybp) p28Var4.E7.get(), (ws00) p28Var4.h8.get(), (ofy) p28Var4.c3.get(), (io6) p28Var4.M2.get(), (io6) p28Var4.x8.get());
                ykg ykgVar = new ykg((ybp) p28Var4.E7.get());
                tfj tfjVar3 = (tfj) p28Var.D2.get();
                ecf ecfVar = new ecf((j6b) p28Var4.r3.get());
                xdb xdbVar = (xdb) zz7Var.H1.get();
                g830 g830Var = (g830) zz7Var.Z.get();
                g830 g830Var2 = (g830) zz7Var.Z.get();
                ptb ptbVar = (ptb) p28Var.Bb.get();
                pw5 pw5Var = new pw5();
                euw euwVar = new euw((y830) p28Var4.h7.get(), p28Var4.C0(), (ofy) p28Var4.c3.get(), (io6) p28Var4.M2.get());
                fik fikVar = new fik();
                ene eneVar = (ene) p28Var.u4.get();
                z12 z12Var = new z12((ozq) p28Var4.u3.get(), (s9) p28Var4.V2.get());
                g0r g0rVar = (g0r) p28Var.W9.get();
                ljo ljoVar = new ljo((ozq) p28Var4.u3.get(), new grf((hgc) p28Var4.r3.get(), (byte) 1), (yif) p28Var4.y7.get(), (s0o) p28Var4.N3.get());
                es00 es00Var = (es00) p28Var.N7.get();
                yif yifVar = (yif) p28Var.y7.get();
                ofy ofyVar2 = (ofy) p28Var.c3.get();
                l1q l1qVar = new l1q((ozq) p28Var4.u3.get(), (byte) 1);
                anc ancVarQ = zz7Var.q();
                grf grfVar = new grf((hgc) p28Var4.r3.get(), (byte) 5);
                lp3 lp3Var = new lp3((s0o) p28Var4.N3.get());
                mo5 mo5Var = new mo5((Resources) p28Var4.J2.get(), p28Var4.C1(), p28Var4.L());
                n030 n030VarL = p28Var.L();
                z3s z3sVar = (z3s) p28Var.za.get();
                iib iibVarD = zz7Var.d();
                k1d k1dVar = (k1d) p28Var4.Gb.get();
                k1dVar.getClass();
                n030 n030Var = new n030();
                n030Var.b = k1dVar;
                p0c p0cVar = (p0c) p28Var.h3.get();
                xu6 xu6Var = new xu6((IAllTrailsMapCreationService) p28Var4.v5.get(), (s9) p28Var4.V2.get(), (su6) p28Var4.h3.get(), (sfk) p28Var4.E5.get(), (tfj) p28Var4.D2.get());
                ko40 ko40Var = new ko40((IAllTrailsMapCreationService) p28Var4.v5.get(), (sfk) p28Var4.E5.get(), (tfj) p28Var4.D2.get());
                g2k g2kVar = new g2k((k98) p28Var4.o3.get(), (tfj) p28Var4.D2.get());
                xim ximVar = new xim((hgc) p28Var4.r3.get(), (byte) 4);
                k3l k3lVar = new k3l(p28Var4.F1(), p28Var4.m0(), (ofy) p28Var4.c3.get(), (g4y) p28Var4.I3.get(), new l9y((ozq) p28Var4.u3.get(), (byte) 1), (io6) p28Var4.l3.get());
                vwh vwhVar = new vwh((ozq) p28Var4.u3.get());
                l1q l1qVar2 = new l1q((ozq) p28Var4.u3.get(), (byte) 2);
                f000 f000VarD = zz7Var.D();
                vi viVar = new vi((hz0) p28Var4.T2.get(), (byte) 6);
                st20 st20Var = (st20) zz7Var.J1.get();
                lv20 lv20Var = (lv20) zz7Var.K1.get();
                d9b d9bVarO = zz7Var.o();
                znh znhVar = new znh((dpr) zz7Var.e.Jb.get());
                nub nubVar = (nub) zz7Var.L1.get();
                lgb lgbVar = (lgb) zz7Var.O1.get();
                kx50 kx50Var = new kx50((ofy) zz7Var.e.c3.get());
                ktb ktbVar = (ktb) zz7Var.M1.get();
                cwb cwbVar = (cwb) zz7Var.P1.get();
                izb izbVar = (izb) zz7Var.N1.get();
                hj3 hj3Var = (hj3) zz7Var.Q1.get();
                hz0 hz0Var2 = (hz0) p28Var.T2.get();
                hz0Var2.getClass();
                return new q3c(applicationB, jpiVar, hm2Var, tbbVar, ug5Var2, xakVar, hz0Var, x930Var, nvbVar2, c66Var3, a3sVar, i3vVar, s0oVar, aueVar, v7bVar, mlqVar, un8VarJ, s39Var, io6Var2, io6Var3, tabVar, dgnVar, zt9Var, ykgVar, tfjVar3, ecfVar, xdbVar, g830Var, g830Var2, ptbVar, pw5Var, euwVar, fikVar, eneVar, z12Var, g0rVar, ljoVar, es00Var, yifVar, ofyVar2, l1qVar, ancVarQ, grfVar, lp3Var, mo5Var, n030VarL, z3sVar, iibVarD, n030Var, p0cVar, xu6Var, ko40Var, g2kVar, ximVar, k3lVar, vwhVar, l1qVar2, f000VarD, viVar, st20Var, lv20Var, d9bVarO, znhVar, nubVar, lgbVar, kx50Var, ktbVar, cwbVar, izbVar, hj3Var, new yq1(new xcj(hz0Var2, 0), p28Var.p1(), (yif) p28Var.y7.get()));
            case 52:
                return new mqo(zz7Var.b);
            case 53:
                return new iek();
            case 54:
                return new qsb((ofy) p28Var.c3.get());
            case 55:
                return new nvb();
            case SyslogConstants.LOG_NEWS /* 56 */:
                return new vse();
            case 57:
                ydb ydbVar = new ydb();
                al6.O(zdb.a);
                return ydbVar;
            case 58:
                return new rt20((zd8) zz7Var.I1.get());
            case 59:
                return new zd8();
            case MapView.DEFAULT_FPS /* 60 */:
                zz7Var.getClass();
                return new jv20(new xr20(new eje()), new dr20((hz0) zz7Var.e.T2.get()), (qle) p28Var.b6.get());
            case 61:
                return new nub((st20) zz7Var.J1.get(), (lv20) zz7Var.K1.get());
            case 62:
                izb izbVar2 = (izb) zz7Var.N1.get();
                p28 p28Var5 = zz7Var.e;
                ti00 ti00Var = (ti00) p28Var5.r5.get();
                zfk zfkVarM1 = p28Var5.m1();
                ofy ofyVar3 = (ofy) p28Var5.c3.get();
                ti00Var.getClass();
                ofyVar3.getClass();
                xme xmeVar = new xme();
                xmeVar.b = ti00Var;
                xmeVar.c = zfkVarM1;
                xmeVar.d = ofyVar3;
                return new lgb(izbVar2, xmeVar, (ofy) p28Var.c3.get());
            case 63:
                return new izb((ktb) zz7Var.M1.get());
            case 64:
                return new ktb();
            case 65:
                return new cwb(new cv5(), (izb) zz7Var.N1.get());
            case 66:
                return new hj3((ofy) zz7Var.e.c3.get());
            case 67:
                n030 n030VarL2 = p28Var.L();
                hz0 hz0Var3 = (hz0) p28Var.T2.get();
                daj dajVar = (daj) p28Var.U6.get();
                anc ancVarM0 = p28Var.m0();
                i60 i60VarL = p28Var.l();
                dor dorVar3 = zz7Var.V1;
                p28 p28Var6 = zz7Var.e;
                return new gxj(n030VarL2, hz0Var3, dajVar, ancVarM0, i60VarL, new opv((itj) dorVar3.get(), (xse) zz7Var.W1.get(), (ya30) p28Var6.Z4.get(), new xi50((ybp) p28Var6.E7.get())), zz7Var.u(), p28Var.j1(), new c66((hz0) p28Var6.T2.get()), new un8((pcz) p28Var.Q7.get()), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), (l24) zz7Var.X1.get(), zz7Var.j(), new qdf((hz0) p28Var6.T2.get(), (byte) 4), (g830) zz7Var.Z.get(), zz7Var.q(), (l6k) p28Var.Kb.get(), (itj) zz7Var.V1.get(), (ozq) p28Var.u3.get(), (s0o) p28Var.N3.get(), new skd((yif) p28Var6.y7.get(), (s0o) p28Var6.N3.get(), p28Var6.m(), p28Var6.U0()), new n030((yn10) p28Var.F7.get()), new ez6((hgc) p28Var6.r3.get(), (byte) 3));
            case 68:
                x93 x93Var = (x93) zz7Var.S1.get();
                b27 b27Var = (b27) zz7Var.T1.get();
                azj azjVar = (azj) zz7Var.U1.get();
                x93Var.getClass();
                b27Var.getClass();
                azjVar.getClass();
                return new jtj(x93Var, b27Var, azjVar);
            case 69:
                return new x93();
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                p28 p28Var7 = zz7Var.e;
                dc8 dc8Var = (dc8) p28Var7.D4.get();
                p28 p28Var8 = zz7Var.e;
                vo5 vo5Var = p28Var8.k0;
                xyb xybVar = (xyb) p28Var8.ea.get();
                xybVar.getClass();
                return new b27(new u8t(dc8Var, xybVar, (io6) p28Var7.M2.get()));
            case 71:
                HomepageActivity homepageActivity = zz7Var.b;
                hm2 hm2Var2 = (hm2) p28Var.U2.get();
                sfk sfkVar = (sfk) p28Var.E5.get();
                cgn cgnVar = (cgn) p28Var.Y4.get();
                v1k v1kVar = (v1k) p28Var.s5.get();
                j1k j1kVar = (j1k) p28Var.f5.get();
                xi50 xi50VarF0 = p28Var.f0();
                hm2Var2.getClass();
                sfkVar.getClass();
                cgnVar.getClass();
                v1kVar.getClass();
                j1kVar.getClass();
                return new n7i(homepageActivity, hm2Var2, sfkVar, cgnVar, v1kVar, j1kVar, xi50VarF0);
            case SyslogConstants.LOG_CRON /* 72 */:
                jp8 jp8VarG = p28Var.G();
                io6 io6Var4 = (io6) p28Var.M2.get();
                io6Var4.getClass();
                return new zse(jp8VarG, io6Var4);
            case 73:
                Integer numValueOf = Integer.valueOf(R.dimen.mapbox_scalebar_top_padding_explore);
                Integer numValueOf2 = Integer.valueOf(R.dimen.mapbox_attribution_bottom_padding);
                Integer numValueOf3 = Integer.valueOf(R.dimen.space_24);
                v7k v7kVar = new v7k(numValueOf3, numValueOf, numValueOf3, numValueOf2);
                Integer numValueOf4 = Integer.valueOf(R.dimen.space_16);
                return new l24(v7kVar, new v7k(numValueOf4, numValueOf4, Integer.valueOf(R.dimen.space_64), numValueOf2), true, null, numValueOf, 177);
            case 74:
                j6b j6bVar = (j6b) zz7Var.e.r3.get();
                j6bVar.getClass();
                xdo xdoVar = new xdo();
                oo3.U(new nfd(j6bVar.g(ddo.h), new gv6(Boolean.TRUE, (byte) 2), new v61(i, continuation, b)), a930.G(xdoVar), new t4x(0L, Long.MAX_VALUE), null);
                return xdoVar;
            case 75:
                pw5 pw5Var2 = new pw5();
                p28 p28Var9 = zz7Var.e;
                p28 p28Var10 = zz7Var.e;
                ya30 ya30Var = (ya30) p28Var9.Z4.get();
                rle rleVar = (rle) p28Var9.E5.get();
                ti00 ti00Var2 = (ti00) p28Var9.r5.get();
                ybp ybpVar2 = (ybp) p28Var9.E7.get();
                vhi vhiVarG = p28Var9.g();
                slw slwVar = (slw) p28Var9.K7.get();
                tq1 tq1VarH2 = p28Var9.h2();
                io6 io6Var5 = (io6) p28Var9.M2.get();
                ya30Var.getClass();
                rleVar.getClass();
                ti00Var2.getClass();
                ybpVar2.getClass();
                slwVar.getClass();
                io6Var5.getClass();
                m45 m45Var = new m45();
                m45Var.b = ya30Var;
                m45Var.c = rleVar;
                m45Var.d = ti00Var2;
                m45Var.e = ybpVar2;
                m45Var.f = vhiVarG;
                m45Var.g = slwVar;
                m45Var.h = tq1VarH2;
                m45Var.i = io6Var5;
                return new ekb(pw5Var2, m45Var, p28Var.m0(), (yif) p28Var.y7.get(), (hz0) p28Var.T2.get(), p28Var.B2(), (s9) p28Var.V2.get(), (ype) p28Var.Y2.get(), new kx50(p28Var10.h0(), b2), new anc((Object) zz7Var.k(), (Object) p28Var10.p(), (byte) 25), (zd8) zz7Var.I1.get(), (ofy) p28Var.c3.get(), (zct) p28Var.Sa.get(), new aa9((hz0) p28Var10.T2.get(), (byte) 1));
            case 76:
                slw slwVar2 = (slw) p28Var.K7.get();
                czj czjVarV = zz7Var.v();
                p28 p28Var11 = zz7Var.e;
                return new tmw(slwVar2, new xs4(czjVarV, new plw((ozq) p28Var11.u3.get()), p28Var11.h2(), (slw) p28Var11.K7.get(), (yif) p28Var11.y7.get()), (ti00) p28Var.r5.get(), zz7Var.k(), (io6) p28Var.l3.get(), p28Var.m0());
            case 77:
                return new m230(p28Var.F1(), (ybp) p28Var.E7.get(), new xib((hz0) zz7Var.e.T2.get(), (byte) 3));
            case 78:
                s9 s9Var = (s9) p28Var.V2.get();
                zrr zrrVar = (zrr) p28Var.E9.get();
                p28 p28Var12 = zz7Var.e;
                return new ea2(s9Var, zrrVar, new dgn((s9) p28Var12.V2.get(), (ofy) p28Var12.c3.get()), p28Var.A2());
            case 79:
                return new bfb((spv) p28Var.x4.get(), p28Var.z0(), (mpv) p28Var.V7.get(), (io6) p28Var.M2.get());
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                return new i8w((q2h) p28Var.i9.get());
            case 81:
                q2h q2hVar = (q2h) p28Var.I9.get();
                g0r g0rVar2 = (g0r) p28Var.W9.get();
                zz7Var.getClass();
                return new k8w(q2hVar, g0rVar2, new gwp((ozq) zz7Var.e.u3.get()));
            case 82:
                zz7Var.getClass();
                p28 p28Var13 = zz7Var.e;
                return new da2(new ige(zz7Var.v(), (g830) zz7Var.Z.get(), (baw) p28Var13.S8.get(), (s0o) p28Var13.N3.get()), sh5.o(p28Var), zz7Var.c(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var13.H5.get(), zz7Var.a(), (tfj) p28Var13.D2.get()));
            case 83:
                m930 m930VarB1 = p28Var.B1();
                faj fajVar = (faj) p28Var.oa.get();
                io6 io6Var6 = (io6) p28Var.M2.get();
                fajVar.getClass();
                io6Var6.getClass();
                return new jhk(m930VarB1, fajVar, io6Var6);
            case 84:
                return zz7Var.b;
            case 85:
                HomepageActivity homepageActivity2 = zz7Var.b;
                iop iopVar = (iop) zz7Var.k2.get();
                ofy ofyVar4 = (ofy) p28Var.c3.get();
                io6 io6Var7 = (io6) p28Var.l3.get();
                iopVar.getClass();
                ofyVar4.getClass();
                io6Var7.getClass();
                Context applicationContext = homepageActivity2.getApplicationContext();
                applicationContext.getClass();
                return new lse(applicationContext, iopVar, ofyVar4, io6Var7);
            case 86:
                p28 p28Var14 = zz7Var.e;
                p28 p28Var15 = zz7Var.e;
                return new iop(new zdk(new ijc((dc8) p28Var14.D4.get(), (io6) p28Var14.M2.get()), (kdp) p28Var14.Qb.get(), (ofy) p28Var14.c3.get(), (io6) p28Var14.M2.get()), p28Var.E1(), p28Var.q(), new ko40((yza) p28Var15.y4.get(), (mpv) p28Var15.V7.get(), (ofy) p28Var15.c3.get()), new src((yza) p28Var15.y4.get(), (mpv) p28Var15.V7.get(), (ofy) p28Var15.c3.get(), (byte) 1), new src((yza) p28Var15.y4.get(), (mpv) p28Var15.V7.get(), (ofy) p28Var15.c3.get(), (byte) 0), new tab(zz7Var.f(), p28Var15.q()), new p9b(zz7Var.f(), p28Var15.q(), b3), zz7Var.f(), (ofy) p28Var.c3.get());
            case 87:
                return zz7Var.b;
            case SyslogConstants.LOG_FTP /* 88 */:
                return new jje();
            default:
                r82.g(b4);
                return null;
        }
    }

    private final Object v() {
        c08 c08Var = (c08) this.d;
        boolean z = false;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                return new g5q(new sb60((yza) c08Var.e.y4.get(), (sca) c08Var.f.get(), (tfa) c08Var.g.get(), (lna) c08Var.h.get(), (wca) c08Var.i.get(), (nga) c08Var.j.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) c08Var.e.r3.get(), (byte) 2));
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
                return new ihs((eit) c08Var.l.get(), (shs) c08Var.m.get());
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
                return new net((ucs) c08Var.r.get(), (hz0) p28Var.T2.get());
            case 13:
                return new ucs();
            case 14:
                return new xcp((ybp) p28Var.E7.get());
            case 15:
                dor dorVar = c08Var.u;
                p28 p28Var2 = c08Var.e;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get(), kf60.B(p28Var2.c.b)), (ofy) p28Var.c3.get(), (htc) c08Var.v.get(), (u8y) c08Var.w.get(), (r6y) c08Var.x.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var2.T2.get(), (s9) p28Var2.V2.get(), (ofy) p28Var2.c3.get()), (m8y) c08Var.y.get(), new kx50((Object) p28Var2.h0(), (byte) 26));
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
                return new aqu(xfg.h(uqg.class, (y62) c08Var.I.get()));
            case 22:
                return new vx7(this, (byte) 7);
            case 23:
                return new opg((lpv) p28Var.md.get(), (yza) p28Var.y4.get(), new owm(new v12((u8h) c08Var.e.kd.get(), (byte) 1), new cv5(new us5((byte) 23, z))), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 24:
                vs5 vs5Var = c08Var.b;
                jpi jpiVar = (jpi) p28Var.a6.get();
                jpiVar.getClass();
                return new wct(jpiVar);
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                vs5 vs5Var2 = c08Var.b;
                InspirationalContentActivity inspirationalContentActivity = c08Var.c;
                jiu jiuVar = (jiu) c08Var.D.get();
                u8h u8hVar = (u8h) p28Var.p4.get();
                u8hVar.getClass();
                return new dpg(inspirationalContentActivity, u8hVar, jiuVar);
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                pk5 pk5Var = c08Var.d;
                p28 p28Var3 = c08Var.e;
                return gzs.f(pk5Var, c08Var.a(), c08Var.c(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var3.c3.get(), c08Var.c(), (o220) p28Var3.da.get(), (ky10) p28Var3.ka.get(), c08Var.b(), (hz0) p28Var3.T2.get()), new g1t((ofy) p28Var3.c3.get(), c08Var.c(), (ky10) p28Var3.ka.get(), c08Var.b(), (hz0) p28Var3.T2.get()));
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                vs5 vs5Var3 = c08Var.b;
                return c08Var.c;
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new b08(this);
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                return new ft3(kf60.B(p28Var.c.b));
            case 30:
                vs5 vs5Var4 = c08Var.b;
                o220 o220Var = (o220) p28Var.da.get();
                s9 s9Var = (s9) p28Var.V2.get();
                o220Var.getClass();
                ws10 ws10Var = s9Var.a.k;
                ws10Var.getClass();
                return j740.v(new vog(((p320) o220Var).d(ws10Var.p()), (byte) 0));
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new wy7(p28Var, c08Var, (byte) 14);
            default:
                r82.g(b);
                return null;
        }
    }

    private final Object w() {
        xy7 xy7Var = (xy7) this.d;
        p28 p28Var = this.b;
        byte b = this.c;
        switch (b) {
            case 0:
                p28 p28Var2 = xy7Var.c;
                p28 p28Var3 = xy7Var.c;
                return new g5q(new sb60((yza) p28Var2.y4.get(), (sca) xy7Var.d.get(), (tfa) xy7Var.e.get(), (lna) xy7Var.f.get(), (wca) xy7Var.g.get(), (nga) xy7Var.h.get()), new zdk((yza) p28Var3.y4.get(), (sda) xy7Var.i.get(), (uma) xy7Var.j.get(), (cna) xy7Var.k.get()), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) p28Var3.r3.get(), (byte) 2));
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
                return new ihs((eit) xy7Var.l.get(), (shs) xy7Var.m.get());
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
                return new net((ucs) xy7Var.n.get(), (hz0) p28Var.T2.get());
            case 16:
                return new ucs();
            case 17:
                return new xcp((ybp) p28Var.E7.get());
            case 18:
                dor dorVar = xy7Var.o;
                p28 p28Var4 = xy7Var.c;
                return new b9y((ltc) dorVar.get(), new tnt((s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get(), kf60.B(p28Var4.c.b)), (ofy) p28Var.c3.get(), (htc) xy7Var.p.get(), (u8y) xy7Var.q.get(), (r6y) xy7Var.r.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var4.T2.get(), (s9) p28Var4.V2.get(), (ofy) p28Var4.c3.get()), (m8y) xy7Var.s.get(), new kx50((Object) p28Var4.h0(), (byte) 26));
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
                Object obj = xy7Var.u;
                Parcelable parcelableExtra = ((InterstitialAdActivity) xy7Var.t).getIntent().getParcelableExtra("arg:interstitial_ad_config");
                InterstitialAdConfig interstitialAdConfig = parcelableExtra instanceof InterstitialAdConfig ? (InterstitialAdConfig) parcelableExtra : null;
                if (interstitialAdConfig == null) {
                    interstitialAdConfig = new InterstitialAdConfig(qyg.Default, pyg.Medium);
                }
                ss4 ss4Var = new ss4((byte) 27);
                p28 p28Var5 = xy7Var.c;
                return new vyg(interstitialAdConfig, ss4Var, new ftg((hz0) p28Var5.T2.get(), (dpe) p28Var5.L7.get(), (ya30) p28Var5.Z4.get(), p28Var5.G(), (to6) p28Var5.L2.get(), (io6) p28Var5.M2.get()));
            default:
                r82.g(b);
                return null;
        }
    }

    @Override // defpackage.eor
    public final Object get() {
        Object sumVar;
        Object b9yVar;
        Object objZ;
        Object da2Var;
        sg6 z9aVar;
        Object e1oVar;
        byte b = this.a;
        byte b2 = 7;
        byte b3 = 8;
        byte b4 = 3;
        byte b5 = 2;
        byte b6 = 1;
        byte b7 = this.c;
        p28 p28Var = this.b;
        Object obj = this.d;
        byte b8 = 0;
        switch (b) {
            case 0:
                sx7 sx7Var = (sx7) obj;
                switch (b7) {
                    case 0:
                        return new wy7(p28Var, sx7Var, HttpConstants.CR);
                    case 1:
                        return new nx7(this, (byte) 0);
                    case 2:
                        return new ox7(this, (byte) 0);
                    case 3:
                        return new px7(this, (byte) 0);
                    case 4:
                        Object obj2 = sx7Var.B;
                        sumVar = new sum(oo3.r(cn1.c(0, 0, null, 7)), p28Var.X(), (xak) p28Var.la.get(), (ti00) p28Var.r5.get());
                        return sumVar;
                    case 5:
                        return new aqu(xfg.g(tki.class, (y62) sx7Var.i.get(), uad.class, (y62) sx7Var.k.get()));
                    case 6:
                        return new qx7(this, b8);
                    case 7:
                        pk5 pk5Var = (pk5) sx7Var.c;
                        p28 p28Var2 = sx7Var.d;
                        return gzs.f(pk5Var, sx7Var.a(), sx7Var.o(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var2.c3.get(), sx7Var.o(), (o220) p28Var2.da.get(), (ky10) p28Var2.ka.get(), sx7Var.b(), (hz0) p28Var2.T2.get()), new g1t((ofy) p28Var2.c3.get(), sx7Var.o(), (ky10) p28Var2.ka.get(), sx7Var.b(), (hz0) p28Var2.T2.get()));
                    case 8:
                        Object obj3 = sx7Var.C;
                        return (ActivityMapActivity) sx7Var.D;
                    case 9:
                        return new qx7(this, b6);
                    case 10:
                        Object obj4 = sx7Var.B;
                        Integer numValueOf = Integer.valueOf(R.dimen.mapbox_scalebar_top_padding_explore);
                        Integer numValueOf2 = Integer.valueOf(R.dimen.space_24);
                        v7k v7kVar = new v7k(numValueOf2, numValueOf, numValueOf2, Integer.valueOf(R.dimen.map_details_bottom_padding));
                        Integer numValueOf3 = Integer.valueOf(R.dimen.space_16);
                        return new l24(v7kVar, new v7k(numValueOf3, numValueOf3, Integer.valueOf(R.dimen.space_64), Integer.valueOf(R.dimen.mapbox_attribution_bottom_padding)), true, null, numValueOf, 177);
                    case 11:
                        sumVar = new g5q(new sb60((yza) sx7Var.d.y4.get(), (sca) sx7Var.m.get(), (tfa) sx7Var.n.get(), (lna) sx7Var.o.get(), (wca) sx7Var.p.get(), (nga) sx7Var.q.get()), p28Var.I1(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), new ki8((hgc) sx7Var.d.r3.get(), (byte) 2));
                        return sumVar;
                    case 12:
                        return hki.c((yct) p28Var.R4.get());
                    case 13:
                        return hki.f((yct) p28Var.R4.get());
                    case 14:
                        return hki.j((yct) p28Var.R4.get());
                    case 15:
                        return hki.d((yct) p28Var.R4.get());
                    case 16:
                        return hki.g((yct) p28Var.R4.get());
                    case 17:
                        return new ihs((eit) sx7Var.r.get(), (shs) sx7Var.s.get());
                    case 18:
                        return new eit((hz0) p28Var.T2.get());
                    case 19:
                        return new shs((hz0) p28Var.T2.get());
                    case 20:
                        ta2 ta2Var = (ta2) p28Var.w9.get();
                        a0t a0tVar = new a0t();
                        q0b q0bVar = tvu.a;
                        cn3.D(q0bVar);
                        gif gifVar = tvu.e;
                        cn3.D(gifVar);
                        return new iet(ta2Var, a0tVar, q0bVar, gifVar);
                    case 21:
                        ta2 ta2Var2 = (ta2) p28Var.w9.get();
                        vo5 vo5Var = new vo5();
                        q0b q0bVar2 = tvu.a;
                        cn3.D(q0bVar2);
                        gif gifVar2 = tvu.e;
                        cn3.D(gifVar2);
                        return new mgt(ta2Var2, vo5Var, q0bVar2, gifVar2);
                    case 22:
                        return new art((hz0) p28Var.T2.get());
                    case 23:
                        return new net((ucs) sx7Var.t.get(), (hz0) p28Var.T2.get());
                    case 24:
                        return new ucs();
                    case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                        return new xcp((ybp) p28Var.E7.get());
                    case ct10.CITYID_FIELD_NUMBER /* 26 */:
                        dor dorVar = sx7Var.u;
                        p28 p28Var3 = sx7Var.d;
                        b9yVar = new b9y((ltc) dorVar.get(), new tnt((s9) p28Var3.V2.get(), (ofy) p28Var3.c3.get(), kf60.B(p28Var3.c.b)), (ofy) p28Var.c3.get(), (htc) sx7Var.v.get(), (u8y) sx7Var.w.get(), (r6y) sx7Var.x.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), new hys((hz0) p28Var3.T2.get(), (s9) p28Var3.V2.get(), (ofy) p28Var3.c3.get()), (m8y) sx7Var.y.get(), new kx50((Object) p28Var3.h0(), (byte) 26));
                        return b9yVar;
                    case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                        return new ltc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                        return new htc((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                        return new u8y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case 30:
                        return new r6y((yza) p28Var.y4.get(), (qpv) p28Var.x9.get(), (ofy) p28Var.c3.get());
                    case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                        return new m8y((io6) p28Var.M2.get(), (k98) p28Var.o3.get(), (ofy) p28Var.c3.get());
                    case 32:
                        return new g0k((i0k) sx7Var.z.get());
                    case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                        return new i0k();
                    case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                        sx7Var.getClass();
                        p28 p28Var4 = sx7Var.d;
                        sumVar = new da2(new ige(new czj((ozq) p28Var4.u3.get()), (g830) sx7Var.S.get(), (baw) p28Var4.S8.get(), (s0o) p28Var4.N3.get()), sh5.o(p28Var), sx7Var.e(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var4.H5.get(), sx7Var.c(), (tfj) p28Var4.D2.get()));
                        return sumVar;
                    case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                        b9yVar = new g830((yif) p28Var.y7.get(), (d2h) sx7Var.A.get(), p28Var.W0(), (h2r) p28Var.s4.get(), sx7Var.k(), p28Var.h0(), (tf10) sx7Var.R.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
                        return b9yVar;
                    case ct10.SERVERPREVIEWABLEFEATURES_FIELD_NUMBER /* 36 */:
                        return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), sx7Var.k());
                    default:
                        r82.g(b7);
                        return null;
                }
            case 1:
                tx7 tx7Var = (tx7) obj;
                switch (b7) {
                    case 0:
                        return new qct();
                    case 1:
                        fv5 fv5Var = tx7Var.a;
                        p28 p28Var5 = tx7Var.c;
                        return e00.z(fv5Var, new zk60(new nu50(p28Var5.c.b, (byte) 2), (ofy) p28Var5.c3.get()), (yza) p28Var.y4.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), (bov) p28Var.Sb.get(), (gma) p28Var.Vb.get());
                    case 2:
                        return new lce();
                    case 3:
                        spu spuVar = (spu) tx7Var.h.get();
                        owm owmVar = new owm((Object) tx7Var.c.n1(), (byte) 22);
                        spuVar.getClass();
                        s7c s7cVar = new s7c(owmVar, b3);
                        dgh[] dghVarArr = jmu.a;
                        whl whlVar = new whl(new lol());
                        lju ljuVar = new lju(s7cVar, b5);
                        opu opuVar = opu.b;
                        opuVar.getClass();
                        return new uwl((SnapshotStateList) new upu(spuVar, whlVar, opuVar, ljuVar).getValue(null, jmu.a[0]));
                    case 4:
                        wgw wgwVar = tx7Var.b;
                        if (gfj.b == null) {
                            gfj.b = Looper.getMainLooper().getThread();
                        }
                        if (Thread.currentThread() != gfj.b) {
                            k530.f("Must be called on the Main thread.");
                            return null;
                        }
                        qej.J(wgwVar.c, "Activity that does not extend ComponentActivity cannot use SavedStateHandle", new Object[0]);
                        objZ = (spu) wgwVar.e;
                        if (objZ == null) {
                            hw6 hw6Var = (hw6) wgwVar.d;
                            if (hw6Var == null) {
                                k530.j("The first access to SavedStateHandle should happen between super.onCreate() and super.onDestroy()");
                                return null;
                            }
                            fgl fglVar = new fgl(hw6Var);
                            fglVar.a.put(uq50.e, Bundle.EMPTY);
                            wgwVar.d = fglVar;
                            objZ = uq50.z(fglVar);
                            wgwVar.e = objZ;
                            wgwVar.d = null;
                        }
                        break;
                        break;
                    case 5:
                        return new l9e();
                    case 6:
                        return new nbe();
                    case 7:
                        sfk sfkVar = (sfk) p28Var.E5.get();
                        jpi jpiVar = (jpi) p28Var.a6.get();
                        ast astVar = (ast) p28Var.n6.get();
                        j6b j6bVar = (j6b) p28Var.r3.get();
                        sfkVar.getClass();
                        jpiVar.getClass();
                        astVar.getClass();
                        j6bVar.getClass();
                        return new kzz(sfkVar, jpiVar, astVar, j6bVar);
                    case 8:
                        objZ = new cl00((ti00) p28Var.r5.get(), (kzz) tx7Var.l.get(), (s9) p28Var.V2.get(), new z340((cgn) tx7Var.c.kb.get()), (io6) p28Var.M2.get());
                        break;
                    case 9:
                        return new dmt((s0o) p28Var.N3.get());
                    default:
                        r82.g(b7);
                        return null;
                }
                return objZ;
            case 2:
                gw7 gw7Var = (gw7) obj;
                if (b7 == 0) {
                    egc egcVar = p28Var.v;
                    return (vca) rr4.e((yct) p28Var.P3.get(), vca.class);
                }
                if (b7 == 1) {
                    j6b j6bVar2 = (j6b) p28Var.r3.get();
                    p28 p28Var6 = (p28) gw7Var.c;
                    return new ka(j6bVar2, new rk2((xga) rr4.e((yct) p28Var6.P3.get(), xga.class), p28Var6.t()), p28Var.o0(), (rx7) gw7Var.e, (io6) p28Var.M2.get());
                }
                if (b7 == 2) {
                    return new u9((ozq) p28Var.u3.get(), (s9) p28Var.V2.get());
                }
                r82.g(b7);
                return null;
            case 3:
                zx7 zx7Var = (zx7) obj;
                switch (b7) {
                    case 0:
                        return new xx7(p28Var, zx7Var, b6);
                    case 1:
                        return new xx7(p28Var, zx7Var, b2);
                    case 2:
                        return new xx7(p28Var, zx7Var, (byte) 6);
                    case 3:
                        return new xx7(p28Var, zx7Var, (byte) 5);
                    case 4:
                        return new xx7(p28Var, zx7Var, (byte) 9);
                    case 5:
                        return new xx7(p28Var, zx7Var, (byte) 4);
                    case 6:
                        return new xx7(p28Var, zx7Var, b4);
                    case 7:
                        return new xx7(p28Var, zx7Var, b3);
                    case 8:
                        return new xx7(p28Var, zx7Var, b8);
                    case 9:
                        return new xx7(p28Var, zx7Var, b5);
                    case 10:
                        e3o e3oVar = zx7Var.b;
                        AllTrailsSettingsActivity allTrailsSettingsActivity = zx7Var.c;
                        arh arhVar = (arh) zx7Var.o.get();
                        z340 z340Var = new z340(new op((ozq) zx7Var.d.u3.get()), b4);
                        arhVar.getClass();
                        y supportFragmentManager = allTrailsSettingsActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new mvv(allTrailsSettingsActivity, supportFragmentManager, arhVar, z340Var);
                    case 11:
                        e3o e3oVar2 = zx7Var.b;
                        p3a p3aVar = (p3a) p28Var.Kc.get();
                        p3aVar.getClass();
                        return new arh(p3aVar);
                    case 12:
                        vo5 vo5Var2 = p28Var.g0;
                        q9w q9wVar = (q9w) p28Var.m4.get();
                        aa aaVarW0 = p28Var.W0();
                        q9wVar.getClass();
                        return new zup(q9wVar, aaVarW0);
                    case 13:
                        e3o e3oVar3 = zx7Var.b;
                        cdo cdoVar = (cdo) p28Var.j6.get();
                        cdoVar.getClass();
                        return new pil(cdoVar);
                    case 14:
                        e3o e3oVar4 = zx7Var.b;
                        z13 z13Var = (z13) zx7Var.s.get();
                        z13Var.getClass();
                        y supportFragmentManager2 = z13Var.getSupportFragmentManager();
                        supportFragmentManager2.getClass();
                        return new m46(supportFragmentManager2);
                    case 15:
                        e3o e3oVar5 = zx7Var.b;
                        return zx7Var.c;
                    default:
                        r82.g(b7);
                        return null;
                }
            case 4:
                ey7 ey7Var = (ey7) obj;
                switch (b7) {
                    case 0:
                        return new b48(p28Var, ey7Var, b6);
                    case 1:
                        return new b48(p28Var, ey7Var, b8);
                    case 2:
                        return new aqu(xfg.h(a42.class, (y62) ((dor) ey7Var.d).get()));
                    case 3:
                        return new vx7(this, b6);
                    case 4:
                        ey7Var.getClass();
                        p28 p28Var7 = (p28) ey7Var.c;
                        da2Var = new da2(new ige(new czj((ozq) p28Var7.u3.get()), (g830) ((dor) ey7Var.h).get(), (baw) p28Var7.S8.get(), (s0o) p28Var7.N3.get()), sh5.o(p28Var), ey7Var.g(), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var7.H5.get(), ey7Var.d(), (tfj) p28Var7.D2.get()));
                        break;
                    case 5:
                        return new g830((yif) p28Var.y7.get(), (d2h) ((dor) ey7Var.f).get(), p28Var.W0(), (h2r) p28Var.s4.get(), ey7Var.i(), p28Var.h0(), (tf10) ((dor) ey7Var.g).get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
                    case 6:
                        return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), ey7Var.i());
                    case 7:
                        da2Var = new wde((io6) p28Var.M2.get(), (yza) p28Var.y4.get(), (s9) p28Var.V2.get(), p28Var.A0(), (ofy) p28Var.c3.get(), (yov) ((dor) ey7Var.i).get(), (zov) ((dor) ey7Var.j).get(), (w4u) ((dor) ey7Var.k).get(), (Gson) p28Var.F3.get());
                        break;
                    case 8:
                        return t58.q(p28Var.l0, (yct) p28Var.P3.get());
                    case 9:
                        return t58.r(p28Var.l0, (yct) p28Var.R4.get());
                    case 10:
                        return new w4u((g4y) p28Var.I3.get(), (k98) p28Var.o3.get(), (tfj) p28Var.D2.get());
                    case 11:
                        return new har(p28Var.e2(), new swf((ti00) ((p28) ey7Var.c).r5.get()), (baw) p28Var.S8.get());
                    case 12:
                        pk5 pk5Var2 = (pk5) ey7Var.n;
                        p28 p28Var8 = (p28) ey7Var.c;
                        return gzs.f(pk5Var2, gzs.a(pk5Var2, (hm2) p28Var8.k3.get(), (AreaTrailListActivity) ey7Var.o, (u8h) p28Var8.p4.get()), ey7Var.l(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var8.c3.get(), ey7Var.l(), (o220) p28Var8.da.get(), (ky10) p28Var8.ka.get(), ey7Var.b(), (hz0) p28Var8.T2.get()), new g1t((ofy) p28Var8.c3.get(), ey7Var.l(), (ky10) p28Var8.ka.get(), ey7Var.b(), (hz0) p28Var8.T2.get()));
                    default:
                        r82.g(b7);
                        return null;
                }
                return da2Var;
            case 5:
                return a();
            case 6:
                return b();
            case 7:
                vhi vhiVar = (vhi) obj;
                p28 p28Var9 = (p28) vhiVar.c;
                switch (b7) {
                    case 0:
                        return new dte(p28Var.h0(), (s9) p28Var.V2.get(), (gjr) p28Var.P8.get(), (vwe) ((dor) vhiVar.d).get(), (uye) ((dor) vhiVar.e).get(), (ioe) p28Var.L8.get());
                    case 1:
                        return vwe.a;
                    case 2:
                        return new uye(p28Var.T0());
                    case 3:
                        return new hbr(p28Var.d2(), (f9w) ((dor) vhiVar.k).get(), (baw) p28Var.S8.get());
                    case 4:
                        return new j9w((f3h) p28Var.L9.get(), (dte) ((dor) vhiVar.f).get(), (h64) ((dor) vhiVar.h).get(), (f2h) ((dor) vhiVar.i).get(), (io6) p28Var.M2.get(), (aaw) ((dor) vhiVar.j).get());
                    case 5:
                        return new h64((s0o) p28Var.N3.get(), (ymx) ((dor) vhiVar.g).get(), (xmx) p28Var.J8.get());
                    case 6:
                        return new hnx((xmx) p28Var.J8.get(), (dte) ((dor) vhiVar.f).get(), (bte) p28Var.v7.get(), (tfj) p28Var.D2.get(), new j9t((ote) p28Var9.N8.get()), new hys((dte) ((dor) vhiVar.f).get(), (ote) p28Var9.N8.get(), (s9) p28Var9.V2.get()));
                    case 7:
                        return new f2h((yn10) p28Var.F7.get());
                    case 8:
                        return new aaw(p28Var.c.b, (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
                    default:
                        r82.g(b7);
                        return null;
                }
            case 8:
                return c();
            case 9:
                return d();
            case 10:
                return e();
            case 11:
                return f();
            case 12:
                return g();
            case 13:
                return h();
            case 14:
                return i();
            case 15:
                return j();
            case 16:
                return k();
            case 17:
                return l();
            case 18:
                return m();
            case 19:
                return n();
            case 20:
                return o();
            case 21:
                return p();
            case 22:
                return q();
            case 23:
                return r();
            case 24:
                return s();
            case ct10.FAVORITES_FIELD_NUMBER /* 25 */:
                return t();
            case ct10.CITYID_FIELD_NUMBER /* 26 */:
                return u();
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return v();
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return w();
            default:
                d08 d08Var = (d08) obj;
                switch (b7) {
                    case 0:
                        sx5 sx5Var = d08Var.b;
                        qzi qziVarE = d08Var.e();
                        rx7 rx7Var = d08Var.g;
                        rx7 rx7Var2 = d08Var.h;
                        rx7 rx7Var3 = d08Var.j;
                        rx7 rx7Var4 = d08Var.k;
                        rx7 rx7Var5 = d08Var.l;
                        if (qziVarE instanceof hzi) {
                            z9aVar = (sg6) rx7Var.get();
                        } else if (qziVarE instanceof pzi) {
                            z9aVar = (sg6) rx7Var2.get();
                        } else if (qziVarE instanceof kzi) {
                            z9aVar = (sg6) rx7Var3.get();
                        } else if (qziVarE instanceof ozi) {
                            z9aVar = (sg6) rx7Var4.get();
                        } else {
                            z9aVar = qziVarE instanceof fzi ? (sg6) rx7Var5.get() : new z9a();
                        }
                        sg6 sg6Var = z9aVar;
                        g0r g0rVar = (g0r) p28Var.A2.get();
                        s9 s9Var = (s9) p28Var.V2.get();
                        ufi ufiVar = (ufi) d08Var.m.get();
                        r7s r7sVar = (r7s) p28Var.d7.get();
                        qzi qziVarE2 = d08Var.e();
                        hz0 hz0Var = (hz0) p28Var.T2.get();
                        q0b q0bVar3 = tvu.a;
                        cn3.D(q0bVar3);
                        gif gifVar3 = tvu.e;
                        cn3.D(gifVar3);
                        return new wfi(sg6Var, g0rVar, s9Var, ufiVar, r7sVar, qziVarE2, hz0Var, q0bVar3, gifVar3, new wku(b4), (lsj) d08Var.n.get(), new a64((s9) d08Var.e.V2.get()), (ene) p28Var.u4.get());
                    case 1:
                        return new pbc((jpi) p28Var.a6.get(), (hm2) p28Var.U2.get());
                    case 2:
                        sfk sfkVar2 = (sfk) p28Var.E5.get();
                        lng lngVarD = d08Var.d();
                        p28 p28Var10 = d08Var.e;
                        skd skdVar = new skd((hm2) p28Var10.U2.get(), (sfk) p28Var10.E5.get(), (cgn) p28Var10.Y4.get(), (v1k) p28Var10.s5.get(), (j1k) p28Var10.f5.get(), p28Var10.f0());
                        sfk sfkVar3 = (sfk) p28Var10.E5.get();
                        ListDetailsFragment listDetailsFragment = d08Var.c;
                        q0b q0bVar4 = tvu.a;
                        cn3.D(q0bVar4);
                        e1oVar = new e1o(sfkVar2, lngVarD, new j3h(skdVar, sfkVar3, listDetailsFragment, q0bVar4), p28Var.k0(), (ti00) p28Var.r5.get(), (io6) p28Var.M2.get(), (to6) p28Var.L2.get());
                        break;
                    case 3:
                        qzi qziVarE3 = d08Var.e();
                        p28 p28Var11 = d08Var.e;
                        return new vji(qziVarE3, new ov9(p28Var11.k3, p28Var11.a6, p28Var11.O8, d08Var.i, (io6) p28Var11.M2.get(), (ofy) p28Var11.c3.get(), (o220) p28Var11.da.get()), (jpi) p28Var.a6.get());
                    case 4:
                        sx5 sx5Var2 = d08Var.b;
                        p28 p28Var12 = d08Var.e;
                        v78 v78Var = (v78) p28Var12.h3.get();
                        v78Var.getClass();
                        ly10 ly10Var = v78Var.m;
                        ly10Var.getClass();
                        v78 v78Var2 = (v78) p28Var12.h3.get();
                        v78Var2.getClass();
                        u020 u020VarU = v78Var2.d.U();
                        u020VarU.getClass();
                        return new c0j(ly10Var, u020VarU, (jpi) p28Var.a6.get(), (io6) p28Var.M2.get());
                    case 5:
                        return new qum(p28Var.p0(), (ti00) p28Var.r5.get());
                    case 6:
                        return new iqi((sfk) p28Var.E5.get(), (hm2) p28Var.U2.get(), d08Var.e(), d08Var.d());
                    case 7:
                        return new ufi();
                    case 8:
                        return new lsj((s9) p28Var.V2.get());
                    case 9:
                        sx5 sx5Var3 = d08Var.b;
                        mk1 mk1Var = (mk1) d08Var.f.d3.get();
                        p28 p28Var13 = d08Var.e;
                        hn hnVar = (hn) p28Var13.P6.get();
                        Fragment fragment = (Fragment) d08Var.p.get();
                        b23 b23Var = (b23) d08Var.q.get();
                        hz0 hz0Var2 = (hz0) p28Var13.T2.get();
                        gif gifVar4 = tvu.e;
                        cn3.D(gifVar4);
                        q0b q0bVar5 = tvu.a;
                        cn3.D(q0bVar5);
                        e1oVar = new e23(mk1Var, hnVar, fragment, b23Var, hz0Var2, gifVar4, q0bVar5, (jiu) d08Var.r.get(), (s7s) p28Var13.d7.get(), (da2) d08Var.s.get(), (s9) p28Var13.V2.get());
                        break;
                    case 10:
                        sx5 sx5Var4 = d08Var.b;
                        return d08Var.c;
                    case 11:
                        dwx dwxVar = p28Var.n;
                        sfk sfkVar4 = (sfk) p28Var.E5.get();
                        sfkVar4.getClass();
                        return sfkVar4;
                    case 12:
                        pk5 pk5Var3 = d08Var.d;
                        p28 p28Var14 = d08Var.e;
                        return gzs.f(pk5Var3, d08Var.a(), d08Var.f(), (o220) p28Var.da.get(), (hm2) p28Var.k3.get(), (ky10) p28Var.ka.get(), (to6) p28Var.L2.get(), (ofy) p28Var.c3.get(), new ts((ofy) p28Var14.c3.get(), d08Var.f(), (o220) p28Var14.da.get(), (ky10) p28Var14.ka.get(), d08Var.b(), (hz0) p28Var14.T2.get()), new g1t((ofy) p28Var14.c3.get(), d08Var.f(), (ky10) p28Var14.ka.get(), d08Var.b(), (hz0) p28Var14.T2.get()));
                    case 13:
                        d08Var.getClass();
                        y08 y08Var = d08Var.f;
                        p28 p28Var15 = d08Var.e;
                        return new da2(new ige(new czj((ozq) p28Var15.u3.get()), (g830) y08Var.A1.get(), (baw) p28Var15.S8.get(), (s0o) p28Var15.N3.get()), sh5.o(p28Var), new ftg(p28Var15.i1(), (v1k) p28Var15.s5.get(), p28Var15.G(), p28Var15.P(), d08Var.c(), (mgm) y08Var.f3.get()), (yif) p28Var.y7.get(), p28Var.Y(), new qhf((mlw) p28Var15.H5.get(), d08Var.c(), (tfj) p28Var15.D2.get()));
                    case 14:
                        return new har(p28Var.e2(), new swf((ti00) d08Var.e.r5.get()), (baw) p28Var.S8.get());
                    case 15:
                        return new eyv((ozq) p28Var.u3.get());
                    default:
                        r82.g(b7);
                        return null;
                }
                return e1oVar;
        }
    }
}
