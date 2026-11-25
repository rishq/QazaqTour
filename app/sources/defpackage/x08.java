package defpackage;

import android.content.Context;
import android.content.res.Resources;
import androidx.core.app.NotificationManagerCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.net.SyslogConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.infra.db.database.content.DatabaseContent;
import com.qazaqtour.infra.db.database.usercontent.DatabaseUserContent;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.mapbox.common.logger.LogPriority;
import com.mapbox.maps.MapView;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class x08 implements dor {
    public final p28 a;
    public final y08 b;
    public final short c;

    /* JADX WARN: Multi-variable type inference failed */
    public x08(p28 p28Var, y08 y08Var, int i) {
        this.a = p28Var;
        this.b = y08Var;
        this.c = i;
    }

    public final Object a() {
        byte b = 5;
        byte b2 = 4;
        y08 y08Var = this.b;
        p28 p28Var = this.a;
        short s = this.c;
        switch (s) {
            case 0:
                return new my7(p28Var, y08Var, (byte) 4);
            case 1:
                return new my7(p28Var, y08Var, (byte) 1);
            case 2:
                return new my7(p28Var, y08Var, (byte) 2);
            case 3:
                return new my7(p28Var, y08Var, b);
            case 4:
                return new my7(p28Var, y08Var, (byte) 6);
            case 5:
                return new my7(p28Var, y08Var, (byte) 0);
            case 6:
                return new my7(p28Var, y08Var, (byte) 7);
            case 7:
                return new my7(p28Var, y08Var, (byte) 8);
            case 8:
                return new my7(p28Var, y08Var, (byte) 3);
            case 9:
                return new aqu((hqs) y08Var.C());
            case 10:
                return new q08(this, (byte) 0);
            case 11:
                return new r08(this);
            case 12:
                mr5 mr5Var = y08Var.b;
                xt8 xt8Var = p28Var.Q7;
                c66 c66Var = p28Var.B;
                return hki.t(mr5Var, (pcz) xt8Var.get(), (r7s) p28Var.d7.get(), (Context) y08Var.t.get(), (mm00) y08Var.u.get(), (x93) y08Var.v.get(), (qom) y08Var.w.get(), gzs.i(c66Var), gzs.g(c66Var), new s0f(y08Var.c, y08Var.Q()), il9.a(y08Var.O2), y08Var.K(), (to6) p28Var.L2.get(), (io6) p28Var.x8.get(), (xak) p28Var.la.get(), (sfk) p28Var.E5.get(), p28Var.P1(), (b27) y08Var.b2.get(), (und) p28Var.c7.get(), (ugm) y08Var.R2.get(), y08Var.E(), y08Var.F());
            case 13:
                mr5 mr5Var2 = y08Var.b;
                return y08Var.c;
            case 14:
                return new mm00((faj) p28Var.oa.get(), (xak) p28Var.la.get(), (Resources) p28Var.J2.get());
            case 15:
                return hki.p(y08Var.b);
            case 16:
                return hki.v(y08Var.b);
            case 17:
                return new g5q(y08Var.H(), y08Var.J(), (ofy) p28Var.c3.get(), kf60.B(p28Var.c.b), (hz0) p28Var.T2.get(), y08Var.I());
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
                return new ihs((eit) y08Var.G.get(), (shs) y08Var.H.get());
            case ct10.DISPLAYSPEED_FIELD_NUMBER /* 27 */:
                return new eit((hz0) p28Var.T2.get());
            case ct10.MARKETINGLANGUAGE_FIELD_NUMBER /* 28 */:
                return new shs((hz0) p28Var.T2.get());
            case ct10.FEATUREAUDIENCES_FIELD_NUMBER /* 29 */:
                dor dorVar = p28Var.w9;
                c66 c66Var2 = p28Var.B;
                return new iet((ta2) dorVar.get(), new a0t(), gzs.i(c66Var2), gzs.g(c66Var2));
            case 30:
                dor dorVar2 = p28Var.w9;
                c66 c66Var3 = p28Var.B;
                return new mgt((ta2) dorVar2.get(), new vo5(), gzs.i(c66Var3), gzs.g(c66Var3));
            case ct10.CREATEDDATE_FIELD_NUMBER /* 31 */:
                return new art((hz0) p28Var.T2.get());
            case 32:
                return new net((ucs) y08Var.M.get(), (hz0) p28Var.T2.get());
            case ct10.IDENTITYSERVICEREFRESHTOKEN_FIELD_NUMBER /* 33 */:
                return new ucs();
            case ct10.IDENTITYSERVICEAUTHTOKENEXPIRY_FIELD_NUMBER /* 34 */:
                return new xcp((ybp) p28Var.E7.get());
            case ct10.FEATUREENTITLEMENTS_FIELD_NUMBER /* 35 */:
                return new b9y((ltc) y08Var.P.get(), y08Var.P(), (ofy) p28Var.c3.get(), (htc) y08Var.Q.get(), (u8y) y08Var.R.get(), (r6y) y08Var.S.get(), (s0o) p28Var.N3.get(), (s9) p28Var.V2.get(), y08Var.O(), (m8y) y08Var.T.get(), y08Var.h());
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
                return hki.n(y08Var.d, (nre) y08Var.V.get(), (dti) p28Var.ub.get(), (s0o) p28Var.N3.get(), (ofy) p28Var.c3.get(), p28Var.e1(), (hq10) y08Var.W.get(), (gvi) p28Var.a7.get(), y08Var.x(), (s9) p28Var.V2.get(), (yif) p28Var.y7.get(), (hz0) p28Var.T2.get(), (NotificationManagerCompat) p28Var.g5.get(), (ene) p28Var.u4.get());
            case ct10.PHONENUMBER_FIELD_NUMBER /* 42 */:
                return new nre((gvi) p28Var.a7.get(), p28Var.P1());
            case ct10.UUID_FIELD_NUMBER /* 43 */:
                ug5 ug5Var = p28Var.O;
                return y08Var.k();
            case 44:
                return new ysi(il9.a(p28Var.h7));
            case 45:
                return new g0k((i0k) y08Var.Z.get());
            case 46:
                return new i0k();
            case 47:
                return new f7k((g830) y08Var.A1.get(), (g830) y08Var.A1.get(), (ofy) p28Var.c3.get());
            case 48:
                return new g830((yif) p28Var.y7.get(), (d2h) y08Var.y1.get(), p28Var.W0(), (h2r) p28Var.s4.get(), y08Var.i(), p28Var.h0(), (tf10) y08Var.z1.get(), (hz0) p28Var.T2.get(), p28Var.Q(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (g4y) p28Var.I3.get(), (vk2) p28Var.t4.get(), (j6b) p28Var.r3.get(), (io6) p28Var.M2.get());
            case 49:
                return new d2h((h2r) p28Var.s4.get(), (s9) p28Var.V2.get(), (j6b) p28Var.r3.get(), y08Var.i());
            case 50:
                return new zum(p28Var.R(), p28Var.i0(), new evg(), new ir5(), new c3h((jpi) p28Var.a6.get(), (hm2) p28Var.U2.get()), (o220) p28Var.da.get(), new sx5(), new hw5(), (s9) p28Var.V2.get(), (g0d) p28Var.cc.get(), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get());
            case 51:
                return new lg4(y08Var.a(), (yif) p28Var.y7.get(), y08Var.b(), (kg4) y08Var.W1.get(), (s7s) p28Var.d7.get(), (ydz) p28Var.Q7.get(), (s9) p28Var.V2.get(), (hz0) p28Var.T2.get(), (io6) p28Var.M2.get());
            case 52:
                return new zoe((oom) y08Var.F1.get(), (yvz) y08Var.I1.get(), (u2m) y08Var.J1.get(), (dte) p28Var.U9.get(), (ovk) y08Var.K1.get(), (tmb) y08Var.N1.get(), (vdb) y08Var.O1.get(), (her) y08Var.Q1.get(), (bvv) y08Var.S1.get(), (vmz) y08Var.T1.get(), (szz) y08Var.U1.get());
            case 53:
                return new oom((dte) p28Var.U9.get(), (kpe) y08Var.D1.get(), (e1e) y08Var.E1.get(), (xmx) p28Var.J8.get());
            case 54:
                return new kpe((yif) p28Var.y7.get(), (bte) p28Var.v7.get());
            case 55:
                return new e1e((tfj) p28Var.D2.get());
            case SyslogConstants.LOG_NEWS /* 56 */:
                return new yvz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get(), (j6b) p28Var.r3.get(), (i1e) y08Var.H1.get());
            case 57:
                return new i1e((tfj) p28Var.D2.get(), (k1e) y08Var.G1.get());
            case 58:
                return new k1e((tfj) p28Var.D2.get());
            case 59:
                return new u2m((yif) p28Var.y7.get(), (bte) p28Var.v7.get(), (dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (xmx) p28Var.J8.get());
            case MapView.DEFAULT_FPS /* 60 */:
                return new ovk((dte) p28Var.U9.get(), (xmx) p28Var.J8.get());
            case 61:
                return new tmb((dte) p28Var.U9.get(), (j6b) p28Var.r3.get(), (s5a) y08Var.L1.get(), (ctx) p28Var.Mb.get(), (q9t) y08Var.M1.get());
            case 62:
                return new s5a((ozq) p28Var.u3.get(), (k98) p28Var.o3.get(), (g4y) p28Var.I3.get());
            case 63:
                return new q9t((xmx) p28Var.J8.get(), p28Var.B(), (ioe) p28Var.L8.get());
            case 64:
                return new vdb((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (s5a) y08Var.L1.get());
            case 65:
                return new her((dte) p28Var.U9.get(), (hgc) p28Var.r3.get(), (xmx) p28Var.J8.get(), (f1e) y08Var.P1.get());
            case 66:
                return new f1e((tfj) p28Var.D2.get());
            case 67:
                return new bvv((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (g1e) y08Var.R1.get());
            case 68:
                return new g1e((tfj) p28Var.D2.get());
            case 69:
                return new vmz((dte) p28Var.U9.get(), (xmx) p28Var.J8.get(), (s0o) p28Var.N3.get());
            case CoreConstants.OOS_RESET_FREQUENCY /* 70 */:
                return new szz((dte) p28Var.U9.get(), (s0o) p28Var.N3.get());
            case 71:
                return new kg4((ng4) p28Var.dc.get());
            case SyslogConstants.LOG_CRON /* 72 */:
                return new s7f((z3t) y08Var.Z1.get(), (io6) p28Var.M2.get(), (io6) p28Var.l3.get(), (ofy) p28Var.c3.get(), y08Var.D(), (yif) p28Var.y7.get(), y08Var.B(), (s9) p28Var.V2.get());
            case 73:
                return new k4t((nxe) p28Var.w9.get(), p28Var.m0(), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get(), (rd8) y08Var.Y1.get(), new l3t(), (g4y) p28Var.I3.get(), (kgz) p28Var.h3.get(), y08Var.L(), (sga) p28Var.ec.get(), (yza) p28Var.y4.get(), y08Var.D(), (s9) p28Var.V2.get());
            case 74:
                DatabaseUserContent databaseUserContent = (DatabaseUserContent) p28Var.e3.get();
                databaseUserContent.getClass();
                rd8 rd8VarZ = databaseUserContent.z();
                cn3.D(rd8VarZ);
                return rd8VarZ;
            case 75:
                return new gxj(p28Var.L(), (hz0) p28Var.T2.get(), (daj) p28Var.U6.get(), p28Var.m0(), p28Var.l(), y08Var.j(), y08Var.z(), p28Var.j1(), y08Var.y(), new un8((pcz) p28Var.Q7.get()), (io6) p28Var.M2.get(), (ofy) p28Var.c3.get(), hki.a(y08Var.b), y08Var.l(), y08Var.A(), (g830) y08Var.A1.get(), y08Var.v(), (l6k) p28Var.Kb.get(), (itj) y08Var.d2.get(), (ozq) p28Var.u3.get(), (s0o) p28Var.N3.get(), y08Var.w(), new n030((yn10) p28Var.F7.get()), new ez6((hgc) y08Var.i.r3.get(), (byte) 3));
            case 76:
                return hki.o(y08Var.b, (x93) y08Var.v.get(), (b27) y08Var.b2.get(), (azj) y08Var.c2.get());
            case 77:
                mr5 mr5Var3 = y08Var.b;
                return new b27(y08Var.M());
            case 78:
                return hki.b(y08Var.b, y08Var.c, (hm2) p28Var.U2.get(), (sfk) p28Var.E5.get(), (cgn) p28Var.Y4.get(), (v1k) p28Var.s5.get(), (j1k) p28Var.f5.get(), p28Var.f0());
            case 79:
                return new vse();
            case SyslogConstants.LOG_AUTHPRIV /* 80 */:
                io6 io6Var = (io6) p28Var.M2.get();
                pw5 pw5Var = new pw5();
                p28 p28Var2 = y08Var.i;
                p28 p28Var3 = y08Var.i;
                ihm ihmVar = new ihm((ofy) p28Var2.c3.get(), (byte) 0);
                itj itjVar = (itj) y08Var.d2.get();
                w07 w07Var = new w07(new o9w(new na00((ozq) p28Var3.u3.get()), (g4y) p28Var3.I3.get(), (yif) p28Var3.y7.get()), (yif) p28Var3.y7.get(), new dz2((j6b) p28Var3.r3.get(), (byte) 3), new phm((kpv) p28Var3.fc.get(), (yza) p28Var3.y4.get()), new xib((hz0) p28Var3.T2.get(), (byte) 2), p28Var3.P1());
                dpl dplVar = new dpl((ozq) p28Var3.u3.get());
                s9 s9Var = (s9) p28Var3.V2.get();
                g4y g4yVar = (g4y) p28Var3.I3.get();
                s9Var.getClass();
                g4yVar.getClass();
                mxt mxtVar = new mxt();
                mxtVar.b = dplVar;
                mxtVar.c = s9Var;
                mxtVar.d = g4yVar;
                hpl hplVar = new hpl(mxtVar, (hz0) p28Var3.T2.get(), (itj) y08Var.d2.get());
                h3m h3mVar = new h3m((hz0) p28Var3.T2.get(), (qdz) p28Var3.R7.get(), (s9) p28Var3.V2.get(), (bzt) p28Var3.gc.get(), new aa9((hz0) p28Var3.T2.get(), (byte) 3));
                s08 s08Var = (s08) y08Var.j2.get();
                zam zamVar = new zam((io6) p28Var3.M2.get(), new skd(y08Var.N(), (wpq) p28Var3.Q4.get(), (tfj) p28Var3.D2.get(), (io6) p28Var3.M2.get()));
                mr5 mr5Var4 = new mr5();
                aam aamVar = new aam();
                io6 io6Var2 = (io6) p28Var3.l3.get();
                x7s x7sVar = (x7s) p28Var3.hc.get();
                pcz pczVar = (pcz) p28Var3.Q7.get();
                pczVar.getClass();
                z9m z9mVar = new z9m(io6Var2, x7sVar, pczVar, new j3h((ozq) p28Var3.u3.get()));
                nn3.Companion.getClass();
                bam bamVar = mn3.a() == nn3.Prod ? aamVar : z9mVar;
                t08 t08Var = (t08) y08Var.n2.get();
                u08 u08Var = (u08) y08Var.o2.get();
                w07 w07Var2 = new w07((x7s) p28Var3.hc.get(), p28Var3.P1(), new ko40(p28Var3.L(), (w2a) y08Var.p2.get(), p28Var3.C()), new kdw((byte) 6), (faj) p28Var3.oa.get(), (io6) p28Var3.l3.get());
                kn5 kn5Var = new kn5((ozq) p28Var3.u3.get());
                zyt zytVar = new zyt(new p9b((ozq) p28Var3.u3.get()), p28Var3.P1(), new x66((hgc) p28Var3.r3.get(), (byte) 4));
                b5t b5tVar = new b5t((ozq) p28Var3.u3.get());
                v08 v08Var = (v08) y08Var.r2.get();
                zgm zgmVar = new zgm(p28Var3.P1(), (io6) p28Var3.l3.get());
                byte b3 = 24;
                hpx hpxVar = new hpx(new anc((Object) p28Var3.v2(), (Object) p28Var3.t1(), (byte) 6), new swf((Object) p28Var3.t1(), (byte) 20), new zxm(new zdk((ti00) p28Var3.r5.get(), (eaj) p28Var3.G7.get(), (io6) p28Var3.M2.get()), new p9b(new c3h((jpi) p28Var3.a6.get(), (hm2) p28Var3.U2.get()), new p9b((ya30) p28Var3.Z4.get(), (io6) p28Var3.M2.get()), (byte) 28), b3), p28Var3.P1(), (hz0) p28Var3.T2.get());
                p5m p5mVar = new p5m((x7s) p28Var3.hc.get(), (ozq) p28Var3.u3.get(), new wv((hgc) p28Var3.r3.get(), (byte) 1), new ho3(p28Var3.c.b, (byte) 2), (ype) p28Var3.Y2.get(), (ofy) p28Var3.c3.get(), (io6) p28Var3.l3.get(), (hz0) p28Var3.T2.get());
                yim yimVar = new yim(new xim((hgc) p28Var3.r3.get(), (byte) 0), p28Var3.P1(), (io6) p28Var3.l3.get());
                s2d s2dVar = new s2d(p28Var3.P1(), new ox50(p28Var3.L(), b3), p28Var3.c.b, (io6) p28Var3.l3.get(), (io6) p28Var3.M2.get(), (nxe) p28Var3.w9.get(), (qdz) p28Var3.R7.get(), (hz0) p28Var3.T2.get(), new l8w((ine) y08Var.s2.get(), new dpl((ozq) p28Var3.u3.get())), new ntd((hgc) p28Var3.r3.get(), (byte) 1), (s9) p28Var3.V2.get(), (ozq) p28Var3.u3.get(), (baw) p28Var3.S8.get(), (r110) p28Var3.lc.get(), (s0o) p28Var3.N3.get(), y08Var.w(), (f3h) p28Var3.L9.get());
                a5m a5mVar = new a5m((ip2) p28Var3.T7.get(), p28Var3.s1(), p28Var3.y2(), p28Var3.P1(), (io6) p28Var3.l3.get());
                pim pimVar = new pim((x7s) p28Var3.hc.get(), new lim((ozq) p28Var3.u3.get()), new mum((ozq) p28Var3.u3.get()), (yif) p28Var3.y7.get(), (r110) p28Var3.lc.get(), (io6) p28Var3.l3.get());
                bnm bnmVar = new bnm((r110) p28Var3.lc.get(), p28Var3.z2(), new hys((yif) p28Var3.y7.get(), p28Var3.z2(), (s0o) p28Var3.N3.get()));
                w07 w07Var3 = new w07((h07) y08Var.t2.get(), (yif) p28Var3.y7.get(), (r110) p28Var3.lc.get());
                uql uqlVarN = y08Var.n();
                eb9 eb9Var = new eb9(p28Var3.j0(), (s0o) p28Var3.N3.get());
                p28 p28Var4 = y08Var.i;
                i4u i4uVar = new i4u(p28Var4.m1(), (ti00) p28Var4.r5.get(), (enm) y08Var.i2.get(), (s7s) p28Var4.d7.get(), p28Var4.P1(), (und) p28Var4.c7.get(), (ofy) p28Var4.c3.get(), (io6) p28Var4.M2.get());
                vhi vhiVarO = y08Var.o();
                wkm wkmVar = new wkm(p28Var3.L(), p28Var3.c.b);
                kbm kbmVarP = y08Var.p();
                p28 p28Var5 = y08Var.i;
                return new aum(io6Var, pw5Var, ihmVar, itjVar, w07Var, hplVar, h3mVar, s08Var, zamVar, mr5Var4, bamVar, t08Var, u08Var, w07Var2, kn5Var, zytVar, b5tVar, v08Var, zgmVar, hpxVar, p5mVar, yimVar, s2dVar, a5mVar, pimVar, bnmVar, w07Var3, uqlVarN, eb9Var, i4uVar, vhiVarO, wkmVar, kbmVarP, new n1m(p28Var5.P1(), (nre) y08Var.V.get(), new kvf(new ykg((w4u) p28Var5.ga.get())), p28Var5.j0(), p28Var5.m1(), (io6) p28Var5.l3.get()), y08Var.q(), (hkm) y08Var.z2.get(), (w08) y08Var.A2.get(), (qnm) y08Var.B2.get(), y08Var.r(), y08Var.s(), y08Var.u(), y08Var.m());
            case 81:
                return new s08(this);
            case 82:
                gpv gpvVar = (gpv) y08Var.g2.get();
                yza yzaVar = (yza) p28Var.y4.get();
                p28 p28Var6 = y08Var.i;
                cv5 cv5Var = p28Var6.d0;
                return new enm(gpvVar, yzaVar, sh5.b((DatabaseContent) p28Var6.C4.get()), (ofy) p28Var.c3.get(), new ykg((p0a) y08Var.h2.get()), new vwh(y08Var.f(), b2));
            case 83:
                fv5 fv5Var = p28Var.c0;
                return (gpv) rr4.e((yct) p28Var.R4.get(), gpv.class);
            case 84:
                return new p0a((ofy) p28Var.c3.get());
            case 85:
                hw5 hw5Var = p28Var.I;
                return (cma) rr4.e((yct) p28Var.R4.get(), cma.class);
            case 86:
                pv5 pv5Var = p28Var.J;
                return sh5.b((DatabaseContent) p28Var.C4.get());
            case 87:
                return new t08(this);
            case SyslogConstants.LOG_FTP /* 88 */:
                return new fgr(p28Var.L());
            case 89:
                return new u08(this);
            case 90:
                return new w2a();
            case 91:
                return new v08(this);
            case 92:
                pk5 pk5Var = p28Var.S;
                r7s r7sVar = (r7s) p28Var.d7.get();
                r7sVar.getClass();
                return r7sVar;
            case 93:
                return new ine(p28Var.m1(), (s9) p28Var.V2.get(), (io6) p28Var.M2.get());
            case 94:
                return new h07(p28Var.L());
            case 95:
                return new p7o((ozq) p28Var.u3.get());
            case SyslogConstants.LOG_NTP /* 96 */:
                ir5 ir5Var = y08Var.e;
                jb6 jb6Var = (jb6) y08Var.w2.get();
                mlw mlwVar = (mlw) p28Var.H5.get();
                jb6Var.getClass();
                mlwVar.getClass();
                return new om9(jb6Var, mlwVar);
            case 97:
                ir5 ir5Var2 = y08Var.e;
                zyj zyjVar = (zyj) y08Var.v2.get();
                zyjVar.getClass();
                return new jb6(zyjVar.l);
            case 98:
                ir5 ir5Var3 = y08Var.e;
                NavigatorActivity navigatorActivity = y08Var.c;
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
                zyj zyjVar2 = new zyj(hm2Var, sfkVar, cgnVar, v1kVar, j1kVar, al5Var, null, xi50VarF0);
                navigatorActivity.getLifecycle().a(new gd6(zyjVar2, al5Var, b));
                return zyjVar2;
            case LogPriority.NONE /* 99 */:
                return new toe(new pxm((tfj) p28Var.D2.get()));
            default:
                r82.g(s);
                return null;
        }
    }

    @Override // defpackage.eor
    public final Object get() {
        short s = this.c;
        int i = s / 100;
        if (i == 0) {
            return a();
        }
        byte b = 1;
        if (i != 1) {
            r82.g(s);
            return null;
        }
        y08 y08Var = this.b;
        p28 p28Var = this.a;
        switch (s) {
            case 100:
                return new hkm((und) p28Var.c7.get(), p28Var.P1(), (io6) p28Var.l3.get());
            case 101:
                return new w08(this);
            case 102:
                return new qnm(new nv5(), new pv5(), (und) p28Var.c7.get(), (x7s) p28Var.hc.get(), (io6) p28Var.l3.get(), p28Var.C());
            case 103:
                return new may((wu7) y08Var.G2.get(), p28Var.m1(), (pyx) p28Var.g4.get(), (ofy) p28Var.c3.get());
            case SyslogConstants.LOG_AUDIT /* 104 */:
                return e00.y(y08Var.f, (s9) p28Var.V2.get(), (bov) p28Var.Sb.get(), (yza) p28Var.y4.get(), (ofy) p28Var.c3.get(), (xu7) p28Var.h3.get(), (pyx) p28Var.g4.get(), (hue) y08Var.D2.get(), (fue) y08Var.E2.get(), y08Var.c(), y08Var.d(), (doe) y08Var.F2.get(), new ga6());
            case 105:
                dwx dwxVar = p28Var.n;
                hue hueVar = (hue) y08Var.C2.get();
                hueVar.getClass();
                return hueVar;
            case 106:
                return new hue((ti00) p28Var.r5.get(), (rle) p28Var.E5.get());
            case 107:
                dwx dwxVar2 = p28Var.n;
                p28 p28Var2 = y08Var.i;
                return new fue((ti00) p28Var2.r5.get(), (rle) p28Var2.E5.get());
            case 108:
                fv5 fv5Var = y08Var.f;
                bov bovVar = (bov) p28Var.Sb.get();
                yza yzaVar = (yza) p28Var.y4.get();
                ofy ofyVar = (ofy) p28Var.c3.get();
                ga6 ga6Var = new ga6();
                bovVar.getClass();
                yzaVar.getClass();
                ofyVar.getClass();
                return new doe(bovVar, yzaVar, ofyVar, ga6Var);
            case 109:
                return new zd8();
            case 110:
                wde wdeVar = (wde) p28Var.Wa.get();
                zt9 zt9VarD0 = p28Var.d0();
                dor dorVar = y08Var.K2;
                p28 p28Var3 = y08Var.i;
                return new blv(wdeVar, zt9VarD0, (yde) dorVar.get(), new x66((hgc) p28Var3.r3.get(), (byte) 3), new xcj((hz0) p28Var3.T2.get(), (byte) 3), (yif) p28Var.y7.get(), p28Var.o2(), (ofy) p28Var.c3.get());
            case 111:
                return new yde(p28Var.c0(), (wde) p28Var.Wa.get(), (ofy) p28Var.c3.get(), p28Var.K());
            case SyslogConstants.LOG_ALERT /* 112 */:
                return new vjv((ao6) p28Var.ha.get(), p28Var.s2(), (tfj) p28Var.D2.get(), p28Var.y(), (yif) p28Var.y7.get(), new xcj((hz0) y08Var.i.T2.get(), (byte) 3), p28Var.o2());
            case 113:
                wde wdeVar2 = (wde) p28Var.Wa.get();
                zt9 zt9VarD1 = p28Var.d0();
                iee ieeVarG = y08Var.g();
                p28 p28Var4 = y08Var.i;
                return new nz5(wdeVar2, zt9VarD1, ieeVarG, p28Var.z(), (kpe) y08Var.D1.get(), (yif) p28Var.y7.get(), new vi((hz0) p28Var4.T2.get(), (byte) 1), new wv((hgc) p28Var4.r3.get(), (byte) 5), p28Var.b1(), p28Var.y(), (ao6) p28Var.ha.get(), (tfj) p28Var.D2.get(), (qlf) p28Var.z5.get(), p28Var.o2(), new x66((hgc) p28Var4.r3.get(), (byte) 3), (yde) y08Var.K2.get(), p28Var.K());
            case 114:
                return new cf20((Resources) p28Var.J2.get(), (xak) p28Var.la.get(), (io6) p28Var.M2.get(), (io6) p28Var.x8.get(), (ofy) p28Var.c3.get());
            case 115:
                mr5 mr5Var = y08Var.b;
                NavigatorActivity navigatorActivity = y08Var.c;
                wvh wvhVarA = il9.a(y08Var.P2);
                wvh wvhVarA2 = il9.a(y08Var.Q2);
                wvhVarA.getClass();
                wvhVarA2.getClass();
                if (navigatorActivity.I()) {
                    Object obj = wvhVarA2.get();
                    obj.getClass();
                    return (ugm) obj;
                }
                Object obj2 = wvhVarA.get();
                obj2.getClass();
                return (ugm) obj2;
            case 116:
                mr5 mr5Var2 = y08Var.b;
                NavigatorActivity navigatorActivity2 = y08Var.c;
                el20 el20VarQ = y08Var.Q();
                ll20 viewModelStore = navigatorActivity2.getViewModelStore();
                hw6 hw6VarS = baj.S(navigatorActivity2);
                viewModelStore.getClass();
                hw6VarS.getClass();
                return new q5i((gxj) euw.m(new euw(viewModelStore, el20VarQ, hw6VarS), tos.a.b(gxj.class)));
            case 117:
                mr5 mr5Var3 = y08Var.b;
                NavigatorActivity navigatorActivity3 = y08Var.c;
                return new b9d(vbh.B(navigatorActivity3.getLifecycle()), navigatorActivity3.getResources().getDimensionPixelSize(R.dimen.space_16));
            case 118:
                vo5 vo5Var = y08Var.g;
                return new eio();
            case 119:
                return new q08(this, b);
            case SyslogConstants.LOG_CLOCK /* 120 */:
                mr5 mr5Var4 = y08Var.b;
                m930 m930VarB1 = p28Var.B1();
                faj fajVar = (faj) p28Var.oa.get();
                io6 io6Var = (io6) p28Var.M2.get();
                fajVar.getClass();
                io6Var.getClass();
                return new jhk(m930VarB1, fajVar, io6Var);
            case 121:
                return new hbr(p28Var.d2(), (f9w) y08Var.a3.get(), (baw) p28Var.S8.get());
            case 122:
                return new j9w((f3h) p28Var.L9.get(), (dte) p28Var.U9.get(), (h64) p28Var.ja.get(), (f2h) y08Var.Y2.get(), (io6) p28Var.M2.get(), (aaw) y08Var.Z2.get());
            case 123:
                return new f2h((yn10) p28Var.F7.get());
            case 124:
                return new aaw(p28Var.c.b, (io6) p28Var.x8.get(), (to6) p28Var.L2.get(), (ozq) p28Var.u3.get());
            case 125:
                mr5 mr5Var5 = y08Var.b;
                qom qomVar = (qom) y08Var.w.get();
                qomVar.getClass();
                return qomVar;
            case 126:
                mr5 mr5Var6 = y08Var.b;
                return y08Var.c;
            case ModuleDescriptor.MODULE_VERSION /* 127 */:
                return new pgm((i7m) y08Var.e3.get(), y08Var.N(), (dc8) p28Var.D4.get(), (tfj) p28Var.D2.get(), (io6) p28Var.M2.get());
            case 128:
                gpv gpvVar = (gpv) y08Var.g2.get();
                yza yzaVar2 = (yza) p28Var.y4.get();
                p28 p28Var5 = y08Var.i;
                cv5 cv5Var = p28Var5.d0;
                return new i7m(gpvVar, yzaVar2, sh5.b((DatabaseContent) p28Var5.C4.get()), (ofy) p28Var.c3.get(), (io6) p28Var.M2.get());
            case 129:
                mr5 mr5Var7 = y08Var.b;
                return new iek();
            default:
                r82.g(s);
                return null;
        }
    }
}
