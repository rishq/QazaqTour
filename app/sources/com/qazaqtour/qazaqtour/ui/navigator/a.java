package com.qazaqtour.qazaqtour.ui.navigator;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.track.util.MapVerifier;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.observations.ui.workerscheduler.ObservationOnTrailNotificationWorker;
import defpackage.a0a;
import defpackage.a0m;
import defpackage.a2m;
import defpackage.a5i;
import defpackage.a8e;
import defpackage.a90;
import defpackage.a930;
import defpackage.a9m;
import defpackage.aa;
import defpackage.aa9;
import defpackage.adm;
import defpackage.aem;
import defpackage.afz;
import defpackage.age;
import defpackage.al5;
import defpackage.al6;
import defpackage.an1;
import defpackage.anc;
import defpackage.axl;
import defpackage.ayl;
import defpackage.azl;
import defpackage.b0m;
import defpackage.b2m;
import defpackage.b3j;
import defpackage.b40;
import defpackage.b9m;
import defpackage.bb20;
import defpackage.bdm;
import defpackage.bem;
import defpackage.bf20;
import defpackage.btm;
import defpackage.byl;
import defpackage.bz0;
import defpackage.bzl;
import defpackage.c0m;
import defpackage.c2m;
import defpackage.c56;
import defpackage.c6x;
import defpackage.c9k;
import defpackage.cb9;
import defpackage.ced;
import defpackage.cem;
import defpackage.cg0;
import defpackage.chm;
import defpackage.cm0;
import defpackage.cn1;
import defpackage.cn3;
import defpackage.ctm;
import defpackage.cv9;
import defpackage.cxl;
import defpackage.cyl;
import defpackage.czl;
import defpackage.d0m;
import defpackage.d50;
import defpackage.d6r;
import defpackage.d7s;
import defpackage.ddm;
import defpackage.dem;
import defpackage.dez;
import defpackage.dgh;
import defpackage.dio;
import defpackage.dl6;
import defpackage.dm;
import defpackage.dpu;
import defpackage.dxl;
import defpackage.dyl;
import defpackage.dzl;
import defpackage.e0m;
import defpackage.e1s;
import defpackage.e2k;
import defpackage.e2m;
import defpackage.e6m;
import defpackage.e6x;
import defpackage.e9w;
import defpackage.ea;
import defpackage.edm;
import defpackage.eez;
import defpackage.efb;
import defpackage.eh4;
import defpackage.eio;
import defpackage.ej3;
import defpackage.eo1;
import defpackage.eso;
import defpackage.etm;
import defpackage.eu20;
import defpackage.ev20;
import defpackage.exl;
import defpackage.eyl;
import defpackage.ezl;
import defpackage.f0m;
import defpackage.f7w;
import defpackage.f9d;
import defpackage.fdm;
import defpackage.ffv;
import defpackage.fl1;
import defpackage.fsm;
import defpackage.ftm;
import defpackage.fxl;
import defpackage.fyl;
import defpackage.fzl;
import defpackage.g0r;
import defpackage.g1s;
import defpackage.g2k;
import defpackage.g50;
import defpackage.g830;
import defpackage.g9d;
import defpackage.gdm;
import defpackage.gfm;
import defpackage.gfv;
import defpackage.ggc;
import defpackage.ggg;
import defpackage.gif;
import defpackage.gsm;
import defpackage.gtm;
import defpackage.gvi;
import defpackage.gxl;
import defpackage.gy0;
import defpackage.gyl;
import defpackage.gzl;
import defpackage.h40;
import defpackage.h50;
import defpackage.h9d;
import defpackage.hdm;
import defpackage.hfv;
import defpackage.hm2;
import defpackage.hsm;
import defpackage.hu20;
import defpackage.hx1;
import defpackage.hxl;
import defpackage.hyl;
import defpackage.hz0;
import defpackage.hzg;
import defpackage.hzl;
import defpackage.i3m;
import defpackage.i57;
import defpackage.i5w;
import defpackage.i9d;
import defpackage.ibd;
import defpackage.idm;
import defpackage.ifv;
import defpackage.im0;
import defpackage.io6;
import defpackage.ism;
import defpackage.itj;
import defpackage.itm;
import defpackage.ixl;
import defpackage.iyl;
import defpackage.izl;
import defpackage.j740;
import defpackage.j9d;
import defpackage.ja0;
import defpackage.jdm;
import defpackage.jfm;
import defpackage.jj9;
import defpackage.jsm;
import defpackage.jtj;
import defpackage.jv20;
import defpackage.jxl;
import defpackage.jyl;
import defpackage.jzl;
import defpackage.k530;
import defpackage.k8c;
import defpackage.kdm;
import defpackage.khl;
import defpackage.ko40;
import defpackage.ksm;
import defpackage.ktj;
import defpackage.ktm;
import defpackage.kvf;
import defpackage.kxi;
import defpackage.kxl;
import defpackage.kyl;
import defpackage.kzl;
import defpackage.l6k;
import defpackage.ldm;
import defpackage.lfe;
import defpackage.ljo;
import defpackage.ln1;
import defpackage.lp3;
import defpackage.lsm;
import defpackage.ltj;
import defpackage.lu;
import defpackage.luv;
import defpackage.lv20;
import defpackage.lwx;
import defpackage.lxl;
import defpackage.lyl;
import defpackage.lzl;
import defpackage.m8w;
import defpackage.mak;
import defpackage.mfm;
import defpackage.mm0;
import defpackage.mq50;
import defpackage.mqn;
import defpackage.mr4;
import defpackage.msm;
import defpackage.mtj;
import defpackage.mum;
import defpackage.mxl;
import defpackage.my0;
import defpackage.myl;
import defpackage.mzl;
import defpackage.n2f;
import defpackage.n4l;
import defpackage.n640;
import defpackage.n73;
import defpackage.ndm;
import defpackage.nf;
import defpackage.nfd;
import defpackage.nsm;
import defpackage.ntj;
import defpackage.ntm;
import defpackage.nuv;
import defpackage.nxl;
import defpackage.nyl;
import defpackage.nzl;
import defpackage.o3l;
import defpackage.odm;
import defpackage.odz;
import defpackage.of8;
import defpackage.ofy;
import defpackage.oh9;
import defpackage.ojd;
import defpackage.oo3;
import defpackage.or20;
import defpackage.otj;
import defpackage.otm;
import defpackage.oxl;
import defpackage.oyl;
import defpackage.ozl;
import defpackage.ozq;
import defpackage.p28;
import defpackage.p9b;
import defpackage.pa1;
import defpackage.pbk;
import defpackage.pcz;
import defpackage.pd4;
import defpackage.pdm;
import defpackage.pdz;
import defpackage.pfj;
import defpackage.pom;
import defpackage.ptj;
import defpackage.pxl;
import defpackage.pyl;
import defpackage.pzl;
import defpackage.q0b;
import defpackage.q3l;
import defpackage.qcm;
import defpackage.qd0;
import defpackage.qdm;
import defpackage.qdz;
import defpackage.qgn;
import defpackage.qlo;
import defpackage.qm;
import defpackage.qom;
import defpackage.qrm;
import defpackage.qsm;
import defpackage.qtm;
import defpackage.qv20;
import defpackage.qxl;
import defpackage.qyj;
import defpackage.qyl;
import defpackage.qzl;
import defpackage.r08;
import defpackage.r110;
import defpackage.r30;
import defpackage.r7s;
import defpackage.rak;
import defpackage.rdm;
import defpackage.ree;
import defpackage.rjl;
import defpackage.rsm;
import defpackage.rt20;
import defpackage.rtm;
import defpackage.rwj;
import defpackage.rxl;
import defpackage.ryl;
import defpackage.rzl;
import defpackage.s0o;
import defpackage.s63;
import defpackage.s9;
import defpackage.sdm;
import defpackage.sez;
import defpackage.sfk;
import defpackage.sgm;
import defpackage.sjm;
import defpackage.sm3;
import defpackage.spu;
import defpackage.sqe;
import defpackage.st20;
import defpackage.sxl;
import defpackage.syl;
import defpackage.szl;
import defpackage.t0a;
import defpackage.t4x;
import defpackage.t60;
import defpackage.t6u;
import defpackage.t930;
import defpackage.tab;
import defpackage.tck;
import defpackage.tcz;
import defpackage.tee;
import defpackage.tfg;
import defpackage.tfj;
import defpackage.tnt;
import defpackage.toe;
import defpackage.ttm;
import defpackage.txl;
import defpackage.tyl;
import defpackage.tzl;
import defpackage.u4m;
import defpackage.u6m;
import defpackage.u6u;
import defpackage.uak;
import defpackage.ubk;
import defpackage.ued;
import defpackage.ul0;
import defpackage.und;
import defpackage.unm;
import defpackage.uq50;
import defpackage.ut3;
import defpackage.utm;
import defpackage.uxl;
import defpackage.uyl;
import defpackage.uzl;
import defpackage.v13;
import defpackage.v1b;
import defpackage.v2m;
import defpackage.v2y;
import defpackage.v4m;
import defpackage.v61;
import defpackage.vak;
import defpackage.vie;
import defpackage.vnh;
import defpackage.vo5;
import defpackage.vo6;
import defpackage.vsm;
import defpackage.vtm;
import defpackage.vxl;
import defpackage.vyl;
import defpackage.vzl;
import defpackage.w;
import defpackage.w4l;
import defpackage.w7i;
import defpackage.w8b;
import defpackage.w8l;
import defpackage.w8m;
import defpackage.wpq;
import defpackage.wq10;
import defpackage.ws10;
import defpackage.wsm;
import defpackage.wu8;
import defpackage.wu9;
import defpackage.wvh;
import defpackage.wwl;
import defpackage.wxl;
import defpackage.wyl;
import defpackage.wzl;
import defpackage.x2h;
import defpackage.x64;
import defpackage.x8k;
import defpackage.xim;
import defpackage.xsm;
import defpackage.xtm;
import defpackage.xu6;
import defpackage.xwl;
import defpackage.xxl;
import defpackage.xyl;
import defpackage.xzl;
import defpackage.y1x;
import defpackage.y44;
import defpackage.y61;
import defpackage.y830;
import defpackage.y8d;
import defpackage.ybz;
import defpackage.ycd;
import defpackage.yd5;
import defpackage.ydm;
import defpackage.yg0;
import defpackage.yif;
import defpackage.yk6;
import defpackage.ym7;
import defpackage.ypm;
import defpackage.yre;
import defpackage.yuf;
import defpackage.ywl;
import defpackage.yxl;
import defpackage.yy3;
import defpackage.yyl;
import defpackage.yzl;
import defpackage.zcm;
import defpackage.zdm;
import defpackage.zfk;
import defpackage.zif;
import defpackage.zq20;
import defpackage.zsm;
import defpackage.zt9;
import defpackage.zwl;
import defpackage.zxl;
import defpackage.zyl;
import defpackage.zzl;
import io.netty.handler.codec.http.HttpConstants;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends rjl implements st20, hu20, lv20, dio, a9m {
    public static final /* synthetic */ dgh[] q2 = {new khl(a.class, "registerForScreenshotDection", "getRegisterForScreenshotDection()Z", 0)};
    public final vo5 A;
    public final anc A1;
    public final spu B;
    public final xu6 B1;
    public final wvh C;
    public final ko40 C1;
    public final l6k D;
    public final lu D1;
    public final tcz E;
    public final zt9 E1;
    public final itj F;
    public final yy3 F1;
    public final toe G;
    public final g2k G1;
    public final MapVerifier H;
    public final zfk H1;
    public final aa9 I;
    public final und I1;
    public final gvi J;
    public final g1s J1;
    public final chm K;
    public final al5 K1;
    public final mfm L;
    public vnh L1;
    public final v4m M;
    public boolean M1;
    public final kvf N;
    public final sm3 N1;
    public final r110 O;
    public final eh4 O1;
    public final mum P;
    public final e6x P1;
    public final of8 Q;
    public final g1s Q1;
    public final mq50 R;
    public final e6x R1;
    public final e9w S;
    public final ycd S1;
    public final g830 T;
    public final g1s T1;
    public final eio U;
    public bf20 U1;
    public final ljo V;
    public long V1;
    public final ofy W;
    public b40.c W1;
    public final qom X;
    public boolean X1;
    public final mqn Y;
    public boolean Y1;
    public final tnt Z;
    public final e6x Z1;
    public final g1s a2;
    public final i3m b2;
    public final e6x c2;
    public final nfd d2;
    public ej3 e2;
    public Long f2;
    public final /* synthetic */ rt20 g;
    public final e6x g2;
    public final /* synthetic */ jv20 h;
    public Function0 h2;
    public final /* synthetic */ lp3 i;
    public final odz i1;
    public final e6x i2;
    public final /* synthetic */ d6r j;
    public final g1s j2;
    public final pcz k;
    public final boolean k2;
    public final edm l;
    public final pd4 l2;
    public final sfk m;
    public qlo m2;
    public final g0r n;
    public final dm n2;
    public final r7s o;
    public Long o2;
    public final a8e p;
    public y1x p2;
    public final kxi q;
    public final hm2 r;
    public final s9 s;
    public final yif t;
    public final hz0 u;
    public final anc v;
    public final q0b w;
    public final gif x;
    public final io6 y;
    public final x2h y1;
    public final p9b z;
    public final unm z1;

    public a(pcz pczVar, edm edmVar, sfk sfkVar, g0r g0rVar, r7s r7sVar, a8e a8eVar, kxi kxiVar, hm2 hm2Var, s9 s9Var, yif yifVar, hz0 hz0Var, r08 r08Var, anc ancVar, q0b q0bVar, gif gifVar, io6 io6Var, p9b p9bVar, vo5 vo5Var, spu spuVar, wvh wvhVar, l6k l6kVar, tcz tczVar, itj itjVar, tab tabVar, toe toeVar, MapVerifier mapVerifier, aa9 aa9Var, gvi gviVar, chm chmVar, mfm mfmVar, v4m v4mVar, kvf kvfVar, r110 r110Var, mum mumVar, of8 of8Var, mq50 mq50Var, e9w e9wVar, aa aaVar, g830 g830Var, eio eioVar, ljo ljoVar, ofy ofyVar, qom qomVar, mqn mqnVar, tnt tntVar, n640 n640Var, odz odzVar, x2h x2hVar, unm unmVar, xim ximVar, anc ancVar2, xu6 xu6Var, ko40 ko40Var, lu luVar, zt9 zt9Var, yy3 yy3Var, g2k g2kVar, zfk zfkVar, und undVar, lp3 lp3Var, rt20 rt20Var, jv20 jv20Var, d6r d6rVar) {
        m8w m8wVar;
        pczVar.getClass();
        edmVar.getClass();
        sfkVar.getClass();
        g0rVar.getClass();
        r7sVar.getClass();
        a8eVar.getClass();
        kxiVar.getClass();
        hm2Var.getClass();
        s9Var.getClass();
        yifVar.getClass();
        hz0Var.getClass();
        r08Var.getClass();
        io6Var.getClass();
        wvhVar.getClass();
        l6kVar.getClass();
        itjVar.getClass();
        toeVar.getClass();
        mapVerifier.getClass();
        gviVar.getClass();
        r110Var.getClass();
        g830Var.getClass();
        eioVar.getClass();
        ofyVar.getClass();
        qomVar.getClass();
        odzVar.getClass();
        undVar.getClass();
        this.g = rt20Var;
        this.h = jv20Var;
        this.i = lp3Var;
        this.j = d6rVar;
        this.k = pczVar;
        this.l = edmVar;
        this.m = sfkVar;
        this.n = g0rVar;
        this.o = r7sVar;
        this.p = a8eVar;
        this.q = kxiVar;
        this.r = hm2Var;
        this.s = s9Var;
        this.t = yifVar;
        this.u = hz0Var;
        this.v = ancVar;
        this.w = q0bVar;
        this.x = gifVar;
        this.y = io6Var;
        this.z = p9bVar;
        this.A = vo5Var;
        this.B = spuVar;
        this.C = wvhVar;
        this.D = l6kVar;
        this.E = tczVar;
        this.F = itjVar;
        this.G = toeVar;
        this.H = mapVerifier;
        this.I = aa9Var;
        this.J = gviVar;
        this.K = chmVar;
        this.L = mfmVar;
        this.M = v4mVar;
        this.N = kvfVar;
        this.O = r110Var;
        this.P = mumVar;
        this.Q = of8Var;
        this.R = mq50Var;
        this.S = e9wVar;
        this.T = g830Var;
        this.U = eioVar;
        this.V = ljoVar;
        this.W = ofyVar;
        this.X = qomVar;
        this.Y = mqnVar;
        this.Z = tntVar;
        this.i1 = odzVar;
        this.y1 = x2hVar;
        this.z1 = unmVar;
        this.A1 = ancVar2;
        this.B1 = xu6Var;
        this.C1 = ko40Var;
        this.D1 = luVar;
        this.E1 = zt9Var;
        this.F1 = yy3Var;
        this.G1 = g2kVar;
        this.H1 = zfkVar;
        this.I1 = undVar;
        ycd ycdVarA = ximVar.a(ggc.WaypointCommunity);
        mr4 mr4VarG = a930.G(this);
        Boolean bool = Boolean.FALSE;
        c56 c56Var = i5w.a;
        this.J1 = oo3.U(ycdVarA, mr4VarG, c56Var, bool);
        this.K1 = new al5();
        sm3 sm3VarI = ut3.I(-2, null, null, 6);
        this.N1 = sm3VarI;
        this.O1 = j740.S(sm3VarI);
        new LinkedHashMap();
        e6x e6xVarO = al6.O(null);
        this.P1 = e6xVarO;
        g1s g1sVarS = oo3.s(e6xVarO);
        this.Q1 = g1sVarS;
        e6x e6xVarO2 = al6.O(bool);
        this.R1 = e6xVarO2;
        ycd ycdVarV = j740.v(new nfd(e6xVarO, e6xVarO2, new v61(3, (Continuation) null, (byte) 11)));
        this.S1 = ycdVarV;
        byte b = 19;
        Continuation continuation = null;
        this.T1 = oo3.U(ued.a(ut3.g0(j740.v(new rwj(g1sVarS, (byte) 7)), j740.v(new ubk((ycd) ((v2y) zt9Var.g).getValue(), b)), j740.v(new ced(new a90(((pom) qomVar).e, HttpConstants.CR), new cb9(2, continuation, b))), idm.b), new w8l(this, continuation, (byte) 20)), a930.G(this), c56Var, bool);
        e6x e6xVarO3 = al6.O(null);
        this.Z1 = e6xVarO3;
        byte b2 = 5;
        g1s g1sVarU = oo3.U(ut3.g0(cn1.i(((jtj) itjVar).a()), new efb(cn1.i(tabVar.t()), (byte) 7), undVar.e, new hx1(this, null, b2)), this.c, new t4x(5000L, Long.MAX_VALUE), null);
        this.a2 = g1sVarU;
        p28 p28Var = r08Var.a.a;
        this.b2 = new i3m(e6xVarO3, g1sVarU, (hz0) p28Var.T2.get(), (yre) p28Var.bc.get(), (wpq) p28Var.Q4.get(), (pcz) p28Var.Q7.get(), (s9) p28Var.V2.get(), (s0o) p28Var.N3.get(), (sqe) p28Var.P7.get());
        byte b3 = 0;
        e6x e6xVarO4 = al6.O(0);
        this.c2 = e6xVarO4;
        byte b4 = 4;
        int i = 3;
        Continuation continuation2 = null;
        this.d2 = new nfd(new nf(new qm(new Pair(E6().getValue(), bool), E6(), new e6m(i, continuation2, b4), b2), b2), e6xVarO4, new u4m(i, continuation2, (byte) 2));
        this.g2 = al6.O(bool);
        e6x e6xVarO5 = al6.O(bool);
        this.i2 = e6xVarO5;
        this.j2 = oo3.U(ut3.e0(new ubk(E6(), (byte) 20), e6xVarO5, ycdVarV, j740.v(new ubk(zt9Var.u(), (byte) 21)), j740.v(((zif) yifVar).a(tee.b)), new ldm(this, null)), a930.G(this), new t4x(0L, Long.MAX_VALUE), null);
        this.l2 = new pd4(this);
        byte b5 = 1;
        this.n2 = new dm(new y8d(eo1.q(j740.v(new ubk(zt9Var.u(), (byte) 22)), 1), b5), (byte) 28);
        tfj tfjVar = pczVar.t;
        tfj.c(tfjVar, "TrackRecorder", "initializeBatteryMonitoring", null, 12);
        pczVar.x.f = false;
        if (!pczVar.e0) {
            pczVar.e0 = true;
            tfj.c(tfjVar, "TrackRecorder", "initializeBatteryMonitoring: Registering context receiver for low battery", null, 12);
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.BATTERY_LOW");
            pczVar.b.registerReceiver(new fl1(pczVar, (byte) 9), intentFilter, 4);
        }
        ln1.f0(a930.G(this), null, null, new ddm(this, null, b3), 3);
        if (Build.VERSION.SDK_INT >= 34) {
            ws10 ws10Var = aaVar.a.a.k;
            ws10Var.getClass();
            m8wVar = ws10Var.t() && ws10Var.s() ? m8w.Register : m8w.DontRegister;
        } else {
            m8wVar = m8w.IneligibleVersion;
        }
        this.k2 = (m8wVar == m8w.IneligibleVersion ? null : m8wVar) == m8w.Register;
        Continuation continuation3 = null;
        ln1.f0(a930.G(this), null, null, new ddm(this, continuation3, (byte) 25), 3);
        byte b6 = 26;
        ln1.f0(a930.G(this), null, null, new ddm(this, continuation3, b6), 3);
        uq50.O(new ced(e6xVarO2, new sdm(this, null), (byte) 2), a930.G(this));
        for (qlo qloVar : nuv.f(g2k.c, g2k.e)) {
            g2k g2kVar2 = this.G1;
            g2kVar2.getClass();
            qloVar.getClass();
            uq50.O(new ced(j740.v(new e2k(g2kVar2.a.getData(), g2kVar2, qloVar, continuation3, (byte) 0)), new w8l(this, qloVar, continuation3, b6), (byte) 2), a930.G(this));
        }
        uq50.O(new ced(this.n2, new ddm(this, continuation3, (byte) 23), (byte) 2), a930.G(this));
        uq50.O(new ced(j740.v(new rwj((g1s) this.i.e, (byte) 6)), new y61(2, this, a.class, "setYourWaypointsOverlay", "setYourWaypointsOverlay(Z)V", 4, (byte) 11), (byte) 2), a930.G(this));
        uq50.O(new ced(j740.v(ut3.g0(((ozq) this.N.b).b(qrm.b, Boolean.TRUE), ((zif) this.t).a(lfe.b), this.O.o, new ja0(b4, continuation3, b4))), new ddm(this, continuation3, (byte) 14), (byte) 2), a930.G(this));
        byte b7 = 2;
        uq50.O(new ced(j740.v(ut3.g0(this.P.b, ((zif) this.t).a(age.b), this.O.o, new ja0(b4, continuation3, b2))), new ddm(this, continuation3, (byte) 15), b7), a930.G(this));
        uq50.O(new ced(this.R.p(), new ddm(this, continuation3, HttpConstants.CR), b7), a930.G(this));
        ln1.f0(a930.G(this), this.y, null, new ddm(this, continuation3, b5), 2);
        ln1.f0(a930.G(this), null, null, new ddm(this, continuation3, b7), 3);
        if (this.L.a()) {
            L6(new itm(true, false));
        }
    }

    @Override // defpackage.nr20
    public final void A3(boolean z) {
        p6(z);
    }

    @Override // defpackage.lv20
    public final void A5(h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        this.h.A5(h50Var, gy0Var, my0Var);
    }

    @Override // defpackage.bl20
    public final void A6() {
        this.K1.d();
        vnh vnhVar = this.L1;
        if (vnhVar != null) {
            jj9.dispose(vnhVar);
        }
        this.L1 = null;
        this.h2 = null;
    }

    @Override // defpackage.lv20
    public final void B0(String str) {
        this.h.B0(str);
    }

    @Override // defpackage.lv20
    public final c6x C3() {
        return this.h.g;
    }

    @Override // defpackage.lv20
    public final void C4(h50 h50Var, or20 or20Var) {
        h50Var.getClass();
        or20Var.getClass();
        this.h.C4(h50Var, or20Var);
    }

    @Override // defpackage.rjl
    public final s63 D6() {
        y44 y44Var;
        pcz pczVar = this.k;
        int i = gfm.a[pczVar.W.ordinal()];
        if (i == 1) {
            y44Var = y44.CLASSIC;
        } else {
            if (i != 2 && i != 3) {
                k530.a();
                return null;
            }
            y44Var = y44.TILT_AND_PERSPECTIVE;
        }
        boolean zE = this.n.e();
        eez eezVar = pczVar.W;
        boolean z = eezVar == eez.OFF;
        eez eezVar2 = eez.RECORDING;
        boolean z2 = eezVar == eezVar2;
        boolean z3 = eezVar == eez.PAUSED;
        boolean z4 = eezVar == eezVar2;
        long j = dl6.r;
        dl6 dl6Var = new dl6(j, 0.0d, 0L, 0L, j, 0.0d, "⸺", null, zE, z, false, z2, R.string.photo_added, false, null, z3, z4);
        y44 y44Var2 = y44Var;
        t0a t0aVar = new t0a(0.0d, 0.0d);
        n2f n2fVar = n2f.NO_STATUS;
        boolean zA = this.L.a();
        v4m v4mVar = this.M;
        return new ypm(y44Var2, dl6Var, t0aVar, n2fVar, false, ktj.b, false, false, false, zA, null, false, false, c2m.a, false, null, false, false, false, ((Boolean) v4mVar.b.getValue(v4mVar, v4m.d[0])).booleanValue());
    }

    @Override // defpackage.qt20
    public final void F0() {
        O4(true);
    }

    @Override // defpackage.qt20
    public final void F1() {
        O4(false);
    }

    @Override // defpackage.lv20
    public final tfg F3() {
        return this.h.F3();
    }

    @Override // defpackage.lv20
    public final void F5(boolean z) {
        this.h.F5(z);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:326:0x0988  */
    /* JADX WARN: Code duplicated, block: B:331:0x099e  */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.rjl
    public final void F6(v13 v13Var) {
        boolean z;
        Long l;
        boolean z2;
        ypm ypmVar;
        a aVar = this;
        v13Var.getClass();
        boolean z3 = v13Var instanceof hyl;
        byte b = 12;
        e6x e6xVar = aVar.Z1;
        ofy ofyVar = aVar.W;
        pcz pczVar = aVar.k;
        boolean z4 = false;
        Object[] objArr = 0;
        Object[] objArr2 = 0;
        Object[] objArr3 = 0;
        Object[] objArr4 = 0;
        Object[] objArr5 = 0;
        if (z3) {
            tfj.i(ofyVar.a(), "NavigatorEvent", "firing onShowControls", null, 12);
            e6xVar.getClass();
            e6xVar.m(null, t6u.d);
            aVar.B6(new zzl(pczVar.W == eez.OFF));
            aVar.B6(rzl.b);
            if (pczVar.W == eez.PAUSED) {
                aVar.B6(gxl.b);
            }
            aVar.B6(new NavigatorAction$RequestSheetAtState(f7w.Collapsed));
        } else if (v13Var instanceof kxl) {
            aVar.U6();
        } else {
            boolean z5 = v13Var instanceof gzl;
            byte b2 = 24;
            rsm rsmVar = rsm.a;
            if (z5) {
                ln1.f0(a930.G(aVar), null, null, new w8l((Object) aVar, (Object) ((gzl) v13Var).b, (Continuation) (objArr5 == true ? 1 : 0), b2), 3);
                aVar.X1 = true;
                pdz pdzVar = qdz.a;
                pczVar.w(b9m.NavigatorScreen);
                aVar.L6(rsmVar);
            } else if (v13Var instanceof kyl) {
                kyl kylVar = (kyl) v13Var;
                boolean z6 = kylVar.b;
                if (kylVar.c || aVar.X1 || z6) {
                    aVar.L6(ksm.a);
                    aVar.L6(zsm.a);
                    aVar.X1 = false;
                }
            } else {
                boolean z7 = v13Var instanceof qyl;
                btm btmVar = btm.a;
                gsm gsmVar = gsm.a;
                if (z7) {
                    boolean z8 = ((qyl) v13Var).b;
                    if (aVar.Y1 || z8) {
                        aVar.L6(gsmVar);
                        aVar.L6(ctm.a);
                        aVar.L6(btmVar);
                        aVar.Y1 = false;
                    }
                } else if (v13Var instanceof myl) {
                    ln1.f0(a930.G(aVar), null, null, new rdm(aVar, ((myl) v13Var).b, null), 3);
                    aVar.R6(cg0.StartNavigation);
                    aVar.L6(ttm.a);
                    aVar.L6(rsmVar);
                    aVar.L6(new lsm(true));
                } else {
                    byte b3 = 10;
                    if (v13Var instanceof lyl) {
                        aVar.L6(new lsm(false));
                        odz odzVar = aVar.i1;
                        ln1.f0(odzVar.b, null, null, new dpu((Object) odzVar, z4, (Continuation) (objArr4 == true ? 1 : 0), b3), 3);
                    } else if (v13Var instanceof mzl) {
                        ln1.f0(a930.G(aVar), null, null, new w8l((Object) aVar, (Object) ((mzl) v13Var).b, (Continuation) (objArr3 == true ? 1 : 0), (byte) 25), 3);
                    } else {
                        boolean z9 = v13Var instanceof nzl;
                        mqn mqnVar = aVar.Y;
                        r7s r7sVar = aVar.o;
                        if (z9) {
                            aVar.L6(gsmVar);
                            aVar.B6(new vzl(y44.TILT_AND_PERSPECTIVE));
                            r7sVar.e();
                            pczVar.E(b9m.NavigatorScreen);
                            mqnVar.getClass();
                            oh9 oh9Var = new oh9(ObservationOnTrailNotificationWorker.class);
                            oh9Var.k(mqn.b);
                            Pair[] pairArr = {new Pair("WORKER_CLASS_KEY", "ObservationOnTrailNotificationWorker")};
                            an1 an1Var = new an1((byte) 1);
                            Pair pair = pairArr[0];
                            an1Var.e(pair.c, (String) pair.b);
                            ((t930) oh9Var.b).e = an1Var.b();
                            ((y830) mqnVar.a.get()).c("ObservationOnTrailNotificationWorker", v1b.KEEP, oh9Var.b());
                            aVar.L6(btmVar);
                            ln1.f0(a930.G(aVar), null, null, new ibd(aVar, objArr2 == true ? 1 : 0, b), 3);
                            ln1.f0(a930.G(aVar), null, null, new ddm(aVar, objArr == true ? 1 : 0, (byte) 22), 3);
                        } else {
                            boolean z10 = v13Var instanceof a0m;
                            yy3 yy3Var = aVar.F1;
                            if (z10) {
                                a0a a0aVar = ((a0m) v13Var).b;
                                long totalAccumulatedMs = a0aVar.getTotalAccumulatedMs();
                                long segmentStartMs = a0aVar.getSegmentStartMs();
                                yy3Var.b = totalAccumulatedMs;
                                yy3Var.c = segmentStartMs;
                                aVar.B6(new ozl(bb20.H0(yy3Var.a(), cv9.MILLISECONDS)));
                            } else if (v13Var instanceof uxl) {
                                ln1.f0(a930.G(aVar), null, null, new aem(aVar, ((uxl) v13Var).b, null), 3);
                            } else {
                                boolean z11 = v13Var instanceof txl;
                                g1s g1sVar = aVar.Q1;
                                hz0 hz0Var = aVar.u;
                                if (!z11) {
                                    byte b4 = 15;
                                    if (v13Var instanceof pyl) {
                                        pczVar.E(b9m.NavigatorScreen);
                                        aVar.L6(rsmVar);
                                        aVar.Y1 = true;
                                        hz0Var.b(new sjm(null, 15));
                                    } else {
                                        boolean z12 = v13Var instanceof lzl;
                                        gif gifVar = aVar.x;
                                        if (z12) {
                                            aVar.L1 = cn1.k0(qgn.G(4L, TimeUnit.SECONDS).w(gifVar), null, new tck(aVar, b4), null, 5);
                                        } else if (v13Var instanceof yxl) {
                                            aVar.S4();
                                        } else if (v13Var instanceof byl) {
                                            rak rakVar = ((byl) v13Var).b;
                                            if (rakVar instanceof vak) {
                                                aVar.B6(new NavigatorAction$RequestSheetAtState(f7w.MidExpanded));
                                                zq20 zq20Var = ((vak) rakVar).c;
                                                h50 h50VarB = a5i.b(zq20Var, zq20Var.getOrder());
                                                if (h50VarB != null) {
                                                    aVar.P(h50VarB, aVar.Q6(h50VarB), false);
                                                }
                                            }
                                            aVar.L6(new vsm(rakVar));
                                        } else {
                                            if (v13Var instanceof wxl) {
                                                i9d i9dVar = ((wxl) v13Var).b;
                                                if (i9dVar != null) {
                                                    if ((i9dVar instanceof f9d) || (i9dVar instanceof g9d)) {
                                                        aVar.B6(yxl.b);
                                                    } else if (i9dVar instanceof h9d) {
                                                        x8k x8kVar = ((h9d) i9dVar).a;
                                                        if (x8kVar.g() != c9k.WaypointPin) {
                                                            aVar.S4();
                                                        }
                                                        switch (fdm.a[x8kVar.g().ordinal()]) {
                                                            case 1:
                                                                aVar.B6(new NavigatorAction$RequestSheetAtState(f7w.MidExpanded));
                                                                break;
                                                            case 2:
                                                                aVar.B6(new NavigatorAction$RequestSheetAtState(f7w.MidExpanded));
                                                                break;
                                                            case 3:
                                                            case 4:
                                                            case 5:
                                                            case 6:
                                                            case 7:
                                                            case 8:
                                                            case 9:
                                                                break;
                                                            default:
                                                                k530.a();
                                                                break;
                                                        }
                                                        return;
                                                    }
                                                }
                                                k530.a();
                                                return;
                                            }
                                            if (v13Var instanceof vxl) {
                                                ln1.f0(a930.G(aVar), null, null, new hdm(aVar, ((vxl) v13Var).b, my0.Map, null), 3);
                                            } else {
                                                boolean z13 = v13Var instanceof e0m;
                                                q0b q0bVar = aVar.w;
                                                if (z13) {
                                                    y1x y1xVar = (y1x) yy3Var.d;
                                                    Continuation continuation = null;
                                                    if (y1xVar != null) {
                                                        y1xVar.a(null);
                                                    }
                                                    yy3Var.d = null;
                                                    yy3Var.b = 0L;
                                                    yy3Var.c = 0L;
                                                    wu9.c.getClass();
                                                    pdz pdzVar2 = qdz.a;
                                                    b9m b9mVar = b9m.NavigatorScreen;
                                                    pczVar.getClass();
                                                    b9mVar.getClass();
                                                    ln1.f0(pczVar.k, null, null, new ybz(pczVar, b9mVar, continuation, (byte) 1), 3);
                                                    pczVar.getClass();
                                                    yd5 yd5VarB0 = ln1.B0(r7sVar.c().l(q0bVar).g(gifVar), "NavigatorFragmentViewModel", "Clearing map to follow", null, 4);
                                                    al5 al5Var = aVar.K1;
                                                    al5Var.getClass();
                                                    al5Var.a(yd5VarB0);
                                                    chm chmVar = aVar.K;
                                                    chmVar.b.setValue(chmVar, chm.c[0], "");
                                                    y830 y830Var = (y830) mqnVar.a.get();
                                                    y830Var.getClass();
                                                    y830Var.d.a(new x64(y830Var, "ObservationOnTrailNotificationWorker", true));
                                                    ln1.f0(a930.G(aVar), null, null, new ddm(aVar, null, (byte) 19), 3);
                                                    aVar.L6(msm.a);
                                                } else {
                                                    boolean z14 = v13Var instanceof ryl;
                                                    io6 io6Var = aVar.y;
                                                    if (z14) {
                                                        aVar.M1 = false;
                                                        pczVar.f0 = true;
                                                        if (!pczVar.g().isRecording()) {
                                                            afz afzVar = aVar.y1.a;
                                                            long jLongValue = ((Number) afzVar.a.getValue(afzVar, afz.b[0])).longValue();
                                                            if (jLongValue > 0 && System.currentTimeMillis() - jLongValue >= CoreConstants.MILLIS_IN_ONE_DAY) {
                                                                ln1.f0(a930.G(aVar), io6Var, null, new ea(aVar, null, (byte) 15), 2);
                                                            } else if (aVar.M6() == mm0.BottomNav) {
                                                                r7sVar.e();
                                                            }
                                                        }
                                                    } else if (v13Var instanceof eyl) {
                                                        pczVar.f0 = false;
                                                    } else if (v13Var instanceof d0m) {
                                                        aVar.O6(true);
                                                        z = true;
                                                    } else if (v13Var instanceof NavigatorAction$PauseOnLanding) {
                                                        pdz pdzVar3 = qdz.a;
                                                        pczVar.w(b9m.NavigatorScreen);
                                                    } else {
                                                        boolean z15 = v13Var instanceof NavigatorAction$StartOnLanding;
                                                        s9 s9Var = aVar.s;
                                                        if (z15) {
                                                            s9Var.getClass();
                                                            ws10 ws10Var = s9Var.a.k;
                                                            ws10Var.getClass();
                                                            if (ws10Var.t()) {
                                                                tfj.b(ofyVar.a(), "NavigatorFragmentViewModel", "handleLandingAction: start. trackRecorderStatus: " + pczVar.W, null, 12);
                                                                if (pczVar.g() == eez.OFF) {
                                                                    aVar.B6(new myl(fdm.c[aVar.M6().ordinal()] == 1 ? cm0.TrailDetails : cm0.NavigatorScreen));
                                                                }
                                                            }
                                                            aVar.J6();
                                                        } else {
                                                            Continuation continuation2 = null;
                                                            if (v13Var instanceof NavigatorAction$EnsureRecordingOnLanding) {
                                                                Long l2 = ((NavigatorAction$EnsureRecordingOnLanding) v13Var).b;
                                                                s9Var.getClass();
                                                                ws10 ws10Var2 = s9Var.a.k;
                                                                ws10Var2.getClass();
                                                                if (ws10Var2.t()) {
                                                                    cm0 cm0Var = fdm.c[aVar.M6().ordinal()] == 1 ? cm0.TrailDetails : cm0.NavigatorScreen;
                                                                    aVar = this;
                                                                    ln1.f0(a930.G(aVar), null, null, new qcm((Object) l2, (Object) this, (Object) cm0Var, continuation2, (byte) 2), 3);
                                                                } else {
                                                                    tfj.h(ofyVar.a(), "NavigatorFragmentViewModel", "ensureRecordingOnLanding: not logged in, cannot record", null, null, null, 28);
                                                                    aVar.J6();
                                                                }
                                                            } else if (v13Var instanceof zxl) {
                                                                zxl zxlVar = (zxl) v13Var;
                                                                aVar.L6(new nsm(zxlVar.b, zxlVar.c));
                                                            } else if (v13Var instanceof jyl) {
                                                                aVar.L6(xsm.a);
                                                            } else if (v13Var instanceof wwl) {
                                                                hz0Var.b(new a2m(cm0.NavigatorScreen));
                                                                aVar.L6(ntm.a);
                                                            } else if (v13Var instanceof zyl) {
                                                                zyl zylVar = (zyl) v13Var;
                                                                t60 t60Var = zylVar.b;
                                                                b40.c cVar = zylVar.c;
                                                                Context context = zylVar.d;
                                                                tfj.i(ofyVar.a(), "NavigatorFragmentViewModel", "onTrailSelected", null, 12);
                                                                u6u u6uVar = new u6u(t60Var.f.b, cVar);
                                                                e6xVar.getClass();
                                                                e6xVar.m(null, u6uVar);
                                                                ln1.D0(aVar.m.f0(t60Var.f.d).E(q0bVar).w(gifVar), "NavigatorFragmentViewModel", null, null, new qyj((Object) aVar, (byte) 20), 6);
                                                                if (context != null) {
                                                                    aVar.B6(new zzl(false));
                                                                    vie vieVar = t60Var.g.b;
                                                                    aVar.h2 = new bdm(aVar, vieVar.b, vieVar.c, (byte) 0);
                                                                    aVar.c7();
                                                                }
                                                                if (zylVar.f) {
                                                                    aVar.B6(new NavigatorAction$RequestSheetAtState((zylVar.e && pczVar.W == eez.RECORDING) ? f7w.Collapsed : f7w.MidExpanded));
                                                                }
                                                            } else {
                                                                byte b5 = 7;
                                                                if (v13Var instanceof ayl) {
                                                                    ayl aylVar = (ayl) v13Var;
                                                                    long j = aylVar.b;
                                                                    Context context2 = aylVar.c;
                                                                    tfj.i(ofyVar.a(), "NavigatorFragmentViewModel", "onMapSelected", null, 12);
                                                                    if (context2 != null) {
                                                                        anc ancVar = aVar.v;
                                                                        ln1.D0(((sfk) ancVar.c).c0(j).E((q0b) ancVar.d).s(new k8c(new ojd(ancVar, b5), (byte) 29), Integer.MAX_VALUE).E(q0bVar).w(gifVar), "NavigatorFragmentViewModel", null, null, new bz0(aVar, j, HttpConstants.CR), 6);
                                                                        aVar.c7();
                                                                    }
                                                                    if (aylVar.e) {
                                                                        aVar.B6(new NavigatorAction$RequestSheetAtState((aylVar.d && pczVar.W == eez.RECORDING) ? f7w.Collapsed : f7w.MidExpanded));
                                                                    }
                                                                } else if (v13Var instanceof bzl) {
                                                                    aVar.b7(((bzl) v13Var).b.getLong("recordingMapLocalId", 0L));
                                                                } else if (v13Var instanceof wzl) {
                                                                    aVar.b7(((wzl) v13Var).b);
                                                                } else if (v13Var instanceof xxl) {
                                                                    aVar.L6(ftm.a);
                                                                } else if (v13Var instanceof ixl) {
                                                                    ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, (byte) 5), 3);
                                                                } else if (v13Var instanceof vyl) {
                                                                    aVar.L6(gtm.a);
                                                                } else if (v13Var instanceof azl) {
                                                                    ln1.f0(a930.G(aVar), null, null, new bem(aVar, null), 3);
                                                                } else if (v13Var instanceof ezl) {
                                                                    ln1.f0(a930.G(aVar), null, null, new cem(aVar, null), 3);
                                                                } else if (v13Var instanceof jxl) {
                                                                    ln1.f0(a930.G(aVar), null, null, new ydm(aVar, null), 3);
                                                                } else if (v13Var instanceof yyl) {
                                                                    aVar.R6(cg0.TrailOverview);
                                                                    aVar.T6(((yyl) v13Var).b, qd0.NavigatorOverviewList);
                                                                } else if (v13Var instanceof syl) {
                                                                    aVar.T6(((syl) v13Var).b, qd0.NavigatorTitle);
                                                                } else if (v13Var instanceof fzl) {
                                                                    if (((fzl) v13Var).b.getLogsLegacyAnalytics()) {
                                                                        aVar.R6(cg0.DrivingDirections);
                                                                        ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, (byte) 6), 3);
                                                                    }
                                                                    Function0 function0 = aVar.h2;
                                                                    if (function0 != null) {
                                                                        function0.invoke();
                                                                    } else {
                                                                        tfj.h(ofyVar.a(), "NavigatorFragmentViewModel", "Action OpenDirectionsToTrail with null direction handler.", null, null, luv.b(pfj.a), 12);
                                                                    }
                                                                } else if (v13Var instanceof jzl) {
                                                                    ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, b5), 3);
                                                                    jzl jzlVar = (jzl) v13Var;
                                                                    aVar.L6(new etm(jzlVar.b, jzlVar.c, jzlVar.d));
                                                                } else if (v13Var instanceof tyl) {
                                                                    aVar.R6(cg0.Share);
                                                                    ln1.f0(a930.G(aVar), io6Var, null, new ddm(aVar, continuation2, (byte) 8), 2);
                                                                } else if (v13Var instanceof uyl) {
                                                                    ln1.f0(a930.G(aVar), io6Var, null, new ddm(aVar, continuation2, (byte) 9), 2);
                                                                } else if (v13Var instanceof nyl) {
                                                                    ln1.f0(a930.G(aVar), io6Var, null, new ndm(aVar, ((nyl) v13Var).b, null), 2);
                                                                } else if (v13Var instanceof cxl) {
                                                                    aVar.j.a();
                                                                } else {
                                                                    boolean z16 = v13Var instanceof xyl;
                                                                    qsm qsmVar = qsm.a;
                                                                    if (z16) {
                                                                        d7s d7sVar = (d7s) r7sVar.s.get();
                                                                        if (d7sVar == null || d7sVar.a == 0 || ((ypm) aVar.E6().getValue()).b.q) {
                                                                            hz0Var.b(new w((byte) 24));
                                                                            aVar.L6(qsmVar);
                                                                        } else {
                                                                            aVar.U6();
                                                                        }
                                                                    } else if (v13Var.equals(lxl.b)) {
                                                                        hz0Var.b(new w((byte) 24));
                                                                        aVar.L6(qsmVar);
                                                                    } else {
                                                                        byte b6 = 11;
                                                                        if (v13Var instanceof NavigatorAction$FromDeepLink) {
                                                                            NavigatorAction$FromDeepLink navigatorAction$FromDeepLink = (NavigatorAction$FromDeepLink) v13Var;
                                                                            boolean z17 = navigatorAction$FromDeepLink instanceof NavigatorAction$FromDeepLink.TrailLoaded;
                                                                            hm2 hm2Var = aVar.r;
                                                                            if (z17) {
                                                                                uq50.O(new qm(new w8b(j740.v(new a90((e1s) hm2Var.c.d, (byte) 12)), (byte) 1), aVar, (NavigatorAction$FromDeepLink.TrailLoaded) navigatorAction$FromDeepLink, (byte) 16), a930.G(aVar));
                                                                            } else {
                                                                                if (!(navigatorAction$FromDeepLink instanceof NavigatorAction$FromDeepLink.MapLoaded)) {
                                                                                    k530.a();
                                                                                    return;
                                                                                }
                                                                                uq50.O(new qm(new w8b(j740.v(new a90((e1s) hm2Var.c.d, b6)), (byte) 1), aVar, (NavigatorAction$FromDeepLink.MapLoaded) navigatorAction$FromDeepLink, (byte) 15), a930.G(aVar));
                                                                            }
                                                                        } else if (v13Var instanceof hzl) {
                                                                            ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, (byte) 4), 3);
                                                                        } else if (v13Var instanceof exl) {
                                                                            aVar.R6(cg0.Download);
                                                                        } else if (v13Var instanceof nxl) {
                                                                            Boolean bool = Boolean.TRUE;
                                                                            e6x e6xVar2 = aVar.i2;
                                                                            e6xVar2.getClass();
                                                                            e6xVar2.m(null, bool);
                                                                        } else if ((v13Var instanceof oxl) || (v13Var instanceof mxl) || (v13Var instanceof pxl)) {
                                                                            z = true;
                                                                            ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, (byte) 18), 3);
                                                                            ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, (byte) 12), 3);
                                                                        } else if (v13Var instanceof uzl) {
                                                                            boolean z18 = ((uzl) v13Var).b;
                                                                            mfm mfmVar = aVar.L;
                                                                            mfmVar.a.setValue(mfmVar, mfm.c[0], Boolean.valueOf(z18));
                                                                            z = true;
                                                                            aVar.L6(new itm(z18, true));
                                                                            ln1.f0(a930.G(aVar), null, null, new w8l((Object) aVar, (Object) v13Var, continuation2, (byte) 23), 3);
                                                                        } else {
                                                                            z = true;
                                                                            if (v13Var instanceof xwl) {
                                                                                aVar.m2 = ((xwl) v13Var).b;
                                                                                aVar.L6(fsm.a);
                                                                            } else if (v13Var instanceof ywl) {
                                                                                aVar.m2 = null;
                                                                            } else if (v13Var instanceof iyl) {
                                                                                ln1.f0(a930.G(aVar), null, null, new pdm(aVar, continuation2, (byte) 0), 3);
                                                                                aVar.L6(wsm.a);
                                                                            } else if (v13Var instanceof zwl) {
                                                                                ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, (byte) 10), 3);
                                                                            } else if (v13Var instanceof axl) {
                                                                                ln1.f0(a930.G(aVar), null, null, new ddm(aVar, continuation2, b6), 3);
                                                                            } else if (v13Var instanceof oyl) {
                                                                                t60 t60Var2 = (t60) g1sVar.b.getValue();
                                                                                aVar.L6(new vtm(aVar.V1, t60Var2 != null ? Long.valueOf(t60Var2.f.b) : null));
                                                                            } else {
                                                                                if (v13Var instanceof gyl) {
                                                                                    ln1.f0(a930.G(aVar), null, null, new gdm(aVar, ((gyl) v13Var).b, sgm.NAVIGATOR_NEARBY_TRAILS_PIN, null, (byte) 1), 3);
                                                                                } else if (v13Var instanceof fyl) {
                                                                                    aVar = this;
                                                                                    ln1.f0(a930.G(this), null, null, new gdm(aVar, ((fyl) v13Var).b, sgm.NAVIGATOR_NEARBY_TRAILS_PIN, null, (byte) 0), 3);
                                                                                } else if ((v13Var instanceof wyl) && (l = (Long) CollectionsKt.firstOrNull(((wyl) v13Var).b)) != null) {
                                                                                    aVar = this;
                                                                                    ln1.f0(a930.G(this), null, null, new gdm(aVar, l.longValue(), sgm.NAVIGATOR_SUGGESTED_TRAIL_PILL, null, (byte) 1), 3);
                                                                                }
                                                                                aVar = this;
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        z = true;
                                    }
                                    if (aVar.k2) {
                                        ypmVar = (ypm) aVar.E6().getValue();
                                        if (ypmVar.b.q && ypmVar.e) {
                                            z2 = z;
                                        } else {
                                            z2 = false;
                                        }
                                    } else {
                                        z2 = false;
                                    }
                                    aVar.l2.setValue(aVar, q2[0], Boolean.valueOf(z2));
                                }
                                aVar.L6(rsmVar);
                                hz0Var.b(new u6m());
                                cm0 cm0Var2 = cm0.NavigatorScreen;
                                t60 t60Var3 = (t60) g1sVar.b.getValue();
                                hz0Var.b(new w8m(cm0Var2, t60Var3 != null ? String.valueOf(t60Var3.f.b) : null));
                            }
                        }
                    }
                }
            }
        }
        z = true;
        if (aVar.k2) {
            ypmVar = (ypm) aVar.E6().getValue();
            if (ypmVar.b.q) {
                z2 = false;
            } else {
                z2 = false;
            }
        } else {
            z2 = false;
        }
        aVar.l2.setValue(aVar, q2[0], Boolean.valueOf(z2));
    }

    @Override // defpackage.lv20
    public final void G0(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        gy0Var.getClass();
        my0Var.getClass();
        this.h.G0(qv20Var, h50Var, gy0Var, my0Var);
    }

    @Override // defpackage.st20
    public final void G2(h50 h50Var, boolean z, boolean z2) {
        this.g.G2(h50Var, z, z2);
    }

    @Override // defpackage.fu20
    public final boolean G4(eu20 eu20Var) {
        h50 h50VarN1;
        long j = eu20Var.i;
        jv20 jv20Var = this.h;
        if (d50.a(j, jv20Var.l5()) || (h50VarN1 = jv20Var.n1(j)) == null) {
            return true;
        }
        P(h50VarN1, Q6(h50VarN1), false);
        A5(h50VarN1, gy0.Navigator, my0.MapPin);
        B6(new wxl(new h9d(eu20Var, j9d.b)));
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:186:0x03ce  */
    /* JADX WARN: Code duplicated, block: B:187:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:189:0x03d5  */
    /* JADX WARN: Code duplicated, block: B:196:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ed  */
    /* JADX WARN: Code duplicated, block: B:201:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:202:0x0403  */
    /* JADX WARN: Code duplicated, block: B:204:0x0409  */
    /* JADX WARN: Code duplicated, block: B:205:0x040c  */
    /* JADX WARN: Code duplicated, block: B:208:0x0412  */
    /* JADX WARN: Code duplicated, block: B:209:0x0415  */
    /* JADX WARN: Code duplicated, block: B:211:0x0419  */
    /* JADX WARN: Code duplicated, block: B:218:0x0429  */
    /* JADX WARN: Code duplicated, block: B:220:0x0431  */
    /* JADX WARN: Code duplicated, block: B:223:0x0453  */
    /* JADX WARN: Code duplicated, block: B:225:0x045d  */
    /* JADX WARN: Code duplicated, block: B:227:0x0465  */
    /* JADX WARN: Code duplicated, block: B:228:0x0467  */
    /* JADX WARN: Code duplicated, block: B:230:0x046b  */
    /* JADX WARN: Code duplicated, block: B:231:0x046d  */
    /* JADX WARN: Code duplicated, block: B:234:0x0472  */
    /* JADX WARN: Code duplicated, block: B:236:0x0475  */
    /* JADX WARN: Code duplicated, block: B:237:0x0477  */
    /* JADX WARN: Code duplicated, block: B:239:0x0481 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:240:0x0483  */
    /* JADX WARN: Code duplicated, block: B:242:0x0486  */
    /* JADX WARN: Code duplicated, block: B:244:0x0489  */
    /* JADX WARN: Code duplicated, block: B:247:0x048d  */
    /* JADX WARN: Code duplicated, block: B:249:0x0491  */
    /* JADX WARN: Code duplicated, block: B:250:0x0494  */
    /* JADX WARN: Code duplicated, block: B:251:0x0497  */
    /* JADX WARN: Code duplicated, block: B:252:0x049a  */
    /* JADX WARN: Code duplicated, block: B:255:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:256:0x04a2  */
    /* JADX WARN: Code duplicated, block: B:260:0x04a9  */
    /* JADX WARN: Code duplicated, block: B:263:0x04b4  */
    /* JADX WARN: Code duplicated, block: B:265:0x04b8  */
    /* JADX WARN: Code duplicated, block: B:99:0x02e3  */
    @Override // defpackage.rjl
    public final s63 G6(v13 v13Var, s63 s63Var) {
        y44 y44Var;
        b40 map;
        long jE;
        boolean z;
        f7w f7wVar;
        f7w f7wVar2;
        boolean z2;
        boolean z3;
        b3j b3jVar;
        e2m b2mVar;
        boolean z4;
        Boolean bool;
        ypm ypmVar;
        boolean z5;
        f7w f7wVar3;
        v2m v2mVar;
        hz0 hz0Var;
        zcm zcmVar;
        f7w f7wVar4;
        boolean z6;
        boolean z7;
        int i;
        im0 im0Var;
        boolean z8;
        ypm ypmVar2 = (ypm) s63Var;
        v13Var.getClass();
        ypmVar2.getClass();
        dl6 dl6VarA = ypmVar2.b;
        if (v13Var instanceof vzl) {
            y44Var = ((vzl) v13Var).b;
        } else {
            y44Var = v13Var instanceof e0m ? y44.CLASSIC : ypmVar2.a;
        }
        y44 y44Var2 = y44Var;
        if (v13Var instanceof gxl) {
            dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, false, false, null, false, false, 519167);
        } else if (v13Var instanceof kyl) {
            dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, false, false, null, true, false, 451583);
        } else if (v13Var instanceof nzl) {
            dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, true, false, null, false, true, 322559);
        } else if (v13Var instanceof qyl) {
            dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, true, false, null, false, true, 323583);
        } else if (v13Var instanceof fxl) {
            dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, false, false, null, false, false, 507903);
        } else if (v13Var instanceof lzl) {
            dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, false, true, null, false, false, 499711);
        } else if (v13Var instanceof e0m) {
            wu9.c.getClass();
            dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, true, false, false, null, false, false, 322557);
        } else {
            boolean z9 = v13Var instanceof ryl;
            g0r g0rVar = this.n;
            if (z9) {
                dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, g0rVar.e(), false, false, false, null, false, false, 523775);
            } else if (v13Var instanceof NavigatorAction$PauseOnLanding) {
                dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, false, false, null, true, false, 451583);
            } else if (v13Var instanceof ozl) {
                dl6VarA = dl6.a(dl6VarA, ((ozl) v13Var).b, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, false, false, null, false, false, 524285);
            } else if (v13Var instanceof a0m) {
                a0m a0mVar = (a0m) v13Var;
                o3l o3lVar = a0mVar.f;
                Double d = a0mVar.c;
                double dDoubleValue = d != null ? d.doubleValue() : dl6VarA.b;
                Long l = a0mVar.d;
                long jLongValue = l != null ? l.longValue() : dl6VarA.c;
                Long l2 = a0mVar.e;
                long jLongValue2 = l2 != null ? l2.longValue() : dl6VarA.d;
                String str = a0mVar.g;
                wu9 wu9Var = a0mVar.h;
                if (o3lVar != null) {
                    jE = (g0rVar.e() ? q3l.a : ggg.a).e(o3lVar.a);
                } else {
                    jE = dl6VarA.e;
                }
                dl6VarA = dl6.a(dl6VarA, 0L, dDoubleValue, jLongValue, jLongValue2, jE, o3lVar != null ? o3lVar.a : dl6VarA.f, str, wu9Var, false, false, false, false, null, false, false, 523779);
            } else if (v13Var instanceof xzl) {
                bf20 bf20Var = this.U1;
                if (bf20Var != null && (map = bf20Var.getMap()) != null) {
                    map.setActivity(((xzl) v13Var).b);
                }
                dl6VarA = dl6.a(dl6VarA, 0L, 0.0d, 0L, 0L, 0L, 0.0d, null, null, false, false, false, false, ((xzl) v13Var).b, false, false, 491519);
            }
        }
        dl6 dl6Var = dl6VarA;
        f7w f7wVar5 = ypmVar2.k;
        t0a t0aVar = ypmVar2.c;
        b3j b3jVar2 = ypmVar2.f;
        boolean z10 = v13Var instanceof e0m;
        if (z10) {
            t0aVar = new t0a(0.0d, 0.0d);
        } else if (v13Var instanceof dyl) {
            pbk pbkVar = ((dyl) v13Var).b;
            t0aVar = new t0a(pbkVar.b, pbkVar.c);
        }
        t0a t0aVar2 = t0aVar;
        n2f n2fVar = v13Var instanceof szl ? ((szl) v13Var).b : ypmVar2.d;
        boolean z11 = v13Var instanceof hyl;
        if (z11) {
            z = false;
        } else {
            z = ((v13Var instanceof zyl) || (v13Var instanceof ayl)) ? true : ypmVar2.e;
        }
        boolean z12 = v13Var instanceof cyl;
        ktj ktjVar = ktj.b;
        if (z12) {
            b3jVar2 = ktjVar;
        } else if (!z10) {
            if (!(v13Var instanceof nzl) && !z11) {
                boolean z13 = v13Var instanceof wxl;
                ptj ptjVar = ptj.b;
                if (z13) {
                    i9d i9dVar = ((wxl) v13Var).b;
                    if (i9dVar instanceof h9d) {
                        switch (fdm.a[((h9d) i9dVar).a.g().ordinal()]) {
                            case 1:
                                b3jVar2 = mtj.b;
                                break;
                            case 2:
                                b3jVar2 = ptjVar;
                                break;
                            case 3:
                            case 4:
                            case 5:
                            case 6:
                            case 9:
                                break;
                            case 7:
                            case 8:
                                break;
                            default:
                                k530.a();
                                return null;
                        }
                    }
                } else if (v13Var instanceof byl) {
                    rak rakVar = ((byl) v13Var).b;
                    if ((rakVar instanceof mak) || (rakVar instanceof uak)) {
                        b3jVar2 = ltj.b;
                    } else if (rakVar instanceof vak) {
                        b3jVar2 = ptjVar;
                    }
                } else if (v13Var instanceof dzl) {
                    b3jVar2 = ptjVar;
                } else {
                    boolean z14 = v13Var instanceof hxl;
                    otj otjVar = otj.b;
                    if (z14) {
                        b3jVar2 = otjVar;
                    } else if (v13Var instanceof sxl) {
                        b3jVar2 = ntj.b;
                    } else if (v13Var instanceof czl) {
                        b3jVar2 = otjVar;
                    } else if (v13Var instanceof yxl) {
                    }
                }
            }
            b3jVar2 = ktjVar;
        } else if (ypmVar2.h) {
            b3jVar2 = ktjVar;
        }
        boolean z15 = ypmVar2.h;
        boolean z16 = ypmVar2.i;
        boolean z17 = v13Var instanceof uzl ? ((uzl) v13Var).b : ypmVar2.j;
        boolean z18 = v13Var instanceof qzl ? ((qzl) v13Var).b : ypmVar2.t;
        boolean z19 = v13Var instanceof b0m ? ((b0m) v13Var).b : ypmVar2.q;
        boolean z20 = v13Var instanceof c0m ? ((c0m) v13Var).b : ypmVar2.r;
        boolean z21 = v13Var instanceof pzl ? ((pzl) v13Var).b : ypmVar2.s;
        if (!(v13Var instanceof NavigatorAction$RequestSheetAtState)) {
            if (v13Var instanceof izl) {
                f7wVar = null;
            } else if ((v13Var instanceof nzl) || z10) {
                f7wVar2 = f7w.Collapsed;
            } else {
                f7wVar = f7wVar5;
            }
            if (v13Var instanceof txl) {
                z2 = true;
            } else if ((v13Var instanceof uxl) && !(v13Var instanceof pyl)) {
                z2 = ypmVar2.l;
            } else {
                z2 = false;
            }
            if (v13Var instanceof yzl) {
                z3 = ((yzl) v13Var).b;
            } else {
                z3 = ypmVar2.m;
            }
            boolean z22 = z3;
            if (v13Var instanceof qxl) {
                qxl qxlVar = (qxl) v13Var;
                b3jVar = b3jVar2;
                b2mVar = new b2m(qxlVar.b, qxlVar.c);
            } else {
                b3jVar = b3jVar2;
                if (v13Var instanceof rxl) {
                    b2mVar = c2m.a;
                } else {
                    b2mVar = ypmVar2.n;
                }
            }
            if (v13Var instanceof kzl) {
                z4 = true;
            } else if ((v13Var instanceof dxl) && !(v13Var instanceof nyl)) {
                z4 = ypmVar2.o;
            } else {
                z4 = false;
            }
            if (v13Var instanceof tzl) {
                bool = ((tzl) v13Var).b;
            } else {
                bool = ypmVar2.p;
            }
            Boolean bool2 = bool;
            boolean z23 = ypmVar2.g;
            y44Var2.getClass();
            n2fVar.getClass();
            b2mVar.getClass();
            z5 = true;
            ypmVar = new ypm(y44Var2, dl6Var, t0aVar2, n2fVar, z, b3jVar, z23, z15, z16, z17, f7wVar, z2, z22, b2mVar, z4, bool2, z19, z20, z21, z18);
            f7wVar3 = f7wVar;
            if (v13Var instanceof v2m) {
                v2mVar = (v2m) v13Var;
                hz0Var = this.I.a;
                if (v2mVar instanceof NavigatorAction$RequestSheetAtState) {
                    zcmVar = ((NavigatorAction$RequestSheetAtState) v2mVar).c;
                    f7wVar4 = f7w.Expanded;
                    if (f7wVar5 == f7wVar4) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    if (f7wVar3 == f7wVar4) {
                        z7 = true;
                    } else {
                        z7 = false;
                    }
                    if (z6 != z7) {
                        if (f7wVar3 == null) {
                            i = -1;
                        } else {
                            i = adm.a[f7wVar3.ordinal()];
                        }
                        if (i == -1) {
                            im0Var = im0.Unknown;
                        } else if (i != 1) {
                            im0Var = im0.OneStatLevel;
                        } else if (i != 2) {
                            im0Var = im0.ButtonAndOneStatLevel;
                        } else if (i != 3) {
                            if (i != 4) {
                                k530.a();
                                return null;
                            }
                            im0Var = im0.Unknown;
                        } else {
                            im0Var = im0.ButtonAndTwoStatLevels;
                        }
                        if (zcmVar == zcm.MiniCardSwipe) {
                            z8 = true;
                        } else {
                            z8 = false;
                        }
                        if (zcmVar != zcm.ScreenTap) {
                            z5 = false;
                        }
                        hz0Var.b(new jfm(im0Var, z15, z8, z5));
                        return ypmVar;
                    }
                } else if (v2mVar instanceof hzl) {
                    hz0Var.b(new w4l(ul0.Navigator, null, null, 13));
                }
            }
            return ypmVar;
        }
        f7wVar2 = ((NavigatorAction$RequestSheetAtState) v13Var).b;
        f7wVar = f7wVar2;
        if (v13Var instanceof txl) {
            z2 = true;
        } else if (v13Var instanceof uxl) {
            z2 = false;
        } else {
            z2 = ypmVar2.l;
        }
        if (v13Var instanceof yzl) {
            z3 = ((yzl) v13Var).b;
        } else {
            z3 = ypmVar2.m;
        }
        boolean z24 = z3;
        if (v13Var instanceof qxl) {
            qxl qxlVar2 = (qxl) v13Var;
            b3jVar = b3jVar2;
            b2mVar = new b2m(qxlVar2.b, qxlVar2.c);
        } else {
            b3jVar = b3jVar2;
            if (v13Var instanceof rxl) {
                b2mVar = c2m.a;
            } else {
                b2mVar = ypmVar2.n;
            }
        }
        if (v13Var instanceof kzl) {
            z4 = true;
        } else if (v13Var instanceof dxl) {
            z4 = false;
        } else {
            z4 = ypmVar2.o;
        }
        if (v13Var instanceof tzl) {
            bool = ((tzl) v13Var).b;
        } else {
            bool = ypmVar2.p;
        }
        Boolean bool3 = bool;
        boolean z25 = ypmVar2.g;
        y44Var2.getClass();
        n2fVar.getClass();
        b2mVar.getClass();
        z5 = true;
        ypmVar = new ypm(y44Var2, dl6Var, t0aVar2, n2fVar, z, b3jVar, z25, z15, z16, z17, f7wVar, z2, z24, b2mVar, z4, bool3, z19, z20, z21, z18);
        f7wVar3 = f7wVar;
        if (v13Var instanceof v2m) {
            v2mVar = (v2m) v13Var;
            hz0Var = this.I.a;
            if (v2mVar instanceof NavigatorAction$RequestSheetAtState) {
                zcmVar = ((NavigatorAction$RequestSheetAtState) v2mVar).c;
                f7wVar4 = f7w.Expanded;
                if (f7wVar5 == f7wVar4) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                if (f7wVar3 == f7wVar4) {
                    z7 = true;
                } else {
                    z7 = false;
                }
                if (z6 != z7) {
                    if (f7wVar3 == null) {
                        i = -1;
                    } else {
                        i = adm.a[f7wVar3.ordinal()];
                    }
                    if (i == -1) {
                        im0Var = im0.Unknown;
                    } else if (i != 1) {
                        im0Var = im0.OneStatLevel;
                    } else if (i != 2) {
                        im0Var = im0.ButtonAndOneStatLevel;
                    } else if (i != 3) {
                        if (i != 4) {
                            k530.a();
                            return null;
                        }
                        im0Var = im0.Unknown;
                    } else {
                        im0Var = im0.ButtonAndTwoStatLevels;
                    }
                    if (zcmVar == zcm.MiniCardSwipe) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (zcmVar != zcm.ScreenTap) {
                        z5 = false;
                    }
                    hz0Var.b(new jfm(im0Var, z15, z8, z5));
                    return ypmVar;
                }
            } else if (v2mVar instanceof hzl) {
                hz0Var.b(new w4l(ul0.Navigator, null, null, 13));
            }
        }
        return ypmVar;
    }

    @Override // defpackage.nr20
    public final void H(ev20 ev20Var, or20 or20Var) {
        or20Var.getClass();
        B6(yxl.b);
        jv20 jv20Var = this.h;
        qv20 qv20Var = (qv20) jv20Var.e.b.getValue();
        h50 h50VarT3 = jv20Var.T3(ev20Var);
        if (h50VarT3 != null) {
            int i = fdm.d[or20Var.ordinal()];
            byte b = 1;
            if (i == 1) {
                boolean z = ev20Var.i;
                lu luVar = this.D1;
                luVar.getClass();
                gy0 gy0Var = gy0.Navigator;
                my0 my0Var = (my0) luVar.a.remove(new d50(h50VarT3.b));
                if (my0Var == null) {
                    my0Var = my0.Map;
                }
                gy0Var.getClass();
                my0Var.getClass();
                jv20Var.h(h50VarT3, gy0Var, my0Var, z);
            } else {
                if (i != 2) {
                    k530.a();
                    return;
                }
                W1(qv20Var, h50VarT3, gy0.Navigator, my0.EditForm);
            }
            ln1.f0(a930.G(this), this.y, null, new zdm(this, h50VarT3, null, b), 2);
        }
    }

    @Override // defpackage.hu20
    public final void H2(long j, or20 or20Var) {
        or20Var.getClass();
        this.D1.a.remove(new d50(j));
        this.h.y1(j, or20Var);
        B6(yxl.b);
    }

    public final void H6(w7i w7iVar) {
        yuf yufVar = new yuf(this, (byte) 8);
        yy3 yy3Var = this.F1;
        yy3Var.getClass();
        y1x y1xVar = (y1x) yy3Var.d;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        yy3Var.d = ln1.f0(w7iVar, null, null, new ym7((Object) yy3Var, (Object) yufVar, continuation, (byte) 25), 3);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object I6(Continuation continuation) {
        jdm jdmVar;
        if (continuation instanceof jdm) {
            jdmVar = (jdm) continuation;
            int i = jdmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jdmVar.j = i - Level.ALL_INT;
            } else {
                jdmVar = new jdm(this, continuation);
            }
        } else {
            jdmVar = new jdm(this, continuation);
        }
        Object objY6 = jdmVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = jdmVar.j;
        if (i2 == 0) {
            hzg.W(objY6);
            jdmVar.j = 1;
            objY6 = Y6(jdmVar);
            if (objY6 == obj) {
                return obj;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objY6);
        }
        return Boolean.valueOf(objY6 != null);
    }

    public final void J6() {
        this.M1 = true;
        this.B.b("RECORDER_ACTION");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object K6(yk6 yk6Var) {
        kdm kdmVar;
        b40 map;
        h40 h40Var;
        if (yk6Var instanceof kdm) {
            kdmVar = (kdm) yk6Var;
            int i = kdmVar.k;
            if ((i & Level.ALL_INT) != 0) {
                kdmVar.k = i - Level.ALL_INT;
            } else {
                kdmVar = new kdm(this, yk6Var);
            }
        } else {
            kdmVar = new kdm(this, yk6Var);
        }
        Object objM = kdmVar.i;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = kdmVar.k;
        if (i2 == 0) {
            hzg.W(objM);
            bf20 bf20Var = this.U1;
            if (bf20Var == null || (map = bf20Var.getMap()) == null) {
                return null;
            }
            h40 h40VarD = a5i.d(map);
            ycd ycdVarB = this.H1.b(map.getLocalId());
            kdmVar.h = h40VarD;
            kdmVar.k = 1;
            objM = cn3.M(ycdVarB, kdmVar);
            if (objM == vo6Var) {
                return vo6Var;
            }
            h40Var = h40VarD;
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            h40Var = kdmVar.h;
            hzg.W(objM);
        }
        b40.a aVar = (b40.a) objM;
        return aVar != null ? h40.a(h40Var, aVar.m28unboximpl()) : h40Var;
    }

    public final void L6(n73 n73Var) {
        tfj.i(this.W.a(), "NavigatorFragmentViewModel", "Emit UiEffect: " + n73Var, null, 12);
        ln1.f0(a930.G(this), null, null, new w8l((Object) this, (Object) n73Var, (Continuation) null, (byte) 22), 3);
    }

    @Override // defpackage.lv20
    public final void M4(boolean z) {
        this.h.M4(z);
    }

    public final mm0 M6() {
        mm0 mm0Var;
        spu spuVar = this.B;
        spuVar.getClass();
        Integer num = (Integer) spuVar.b.h("entryPoint");
        if (num != null) {
            mm0Var = mm0.values()[num.intValue()];
        } else {
            mm0Var = null;
        }
        return mm0Var == null ? mm0.Unknown : mm0Var;
    }

    @Override // defpackage.lv20
    public final void N() {
        this.h.N();
    }

    @Override // defpackage.nr20
    public final void N3(String str) {
        this.h.X1(str);
    }

    public final r30 N6() {
        b40 map;
        bf20 bf20Var = this.U1;
        if (bf20Var == null || (map = bf20Var.getMap()) == null) {
            return null;
        }
        return new r30(map.getRemoteId());
    }

    @Override // defpackage.st20
    public final void O4(boolean z) {
        this.g.O4(z);
    }

    @Override // defpackage.st20
    public final void O5(mr4 mr4Var) {
        this.g.O5(mr4Var);
    }

    public final void O6(boolean z) {
        if (this.M1) {
            return;
        }
        spu spuVar = this.B;
        spuVar.getClass();
        f0m f0mVar = (f0m) spuVar.b.h("RECORDER_ACTION");
        Continuation continuation = null;
        if (f0mVar != null) {
            if (f0mVar instanceof NavigatorAction$StartOnLanding) {
                if (z) {
                    L6(qtm.a);
                    return;
                } else {
                    B6(f0mVar);
                    J6();
                    return;
                }
            }
            if (f0mVar instanceof NavigatorAction$FromDeepLink) {
                B6(f0mVar);
                J6();
                return;
            }
            if (f0mVar instanceof NavigatorAction$EnsureRecordingOnLanding) {
                B6(f0mVar);
                J6();
                return;
            }
            if (f0mVar instanceof NavigatorAction$ShowRouteDirectionsUpsellOnLanding) {
                ln1.f0(a930.G(this), null, null, new odm(this, UpsellTrigger.Feature.Paywall.RouteDirectionsNavigatorMenuCta, null), 3);
                J6();
                return;
            } else if (f0mVar instanceof NavigatorAction$ShowAudioAlertsUpsellOnLanding) {
                ln1.f0(a930.G(this), null, null, new odm(this, UpsellTrigger.Feature.Paywall.AudioAlertsDeeplink, null), 3);
                J6();
                return;
            } else if (f0mVar instanceof NavigatorAction$ShowWaypointContent) {
                ln1.f0(a930.G(this), null, null, new w8l((Object) this, f0mVar, continuation, (byte) 21), 3);
                return;
            } else if (f0mVar instanceof NavigatorAction$ShowCueSheetOnLanding) {
                L6(otm.a);
                J6();
                return;
            }
        }
        if (f0mVar != null) {
            tfj.b(this.W.a(), "NavigatorFragmentViewModel", "handleLandingAction: " + f0mVar + ". trackRecorderStatus: " + this.k.W, null, 12);
            B6(f0mVar);
            J6();
        }
    }

    @Override // defpackage.st20
    public final void P(h50 h50Var, boolean z, boolean z2) {
        this.g.P(h50Var, z, z2);
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object P6(yk6 yk6Var) {
        qdm qdmVar;
        boolean z;
        if (yk6Var instanceof qdm) {
            qdmVar = (qdm) yk6Var;
            int i = qdmVar.j;
            if ((i & Level.ALL_INT) != 0) {
                qdmVar.j = i - Level.ALL_INT;
            } else {
                qdmVar = new qdm(this, yk6Var);
            }
        } else {
            qdmVar = new qdm(this, yk6Var);
        }
        Object objB = qdmVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = qdmVar.j;
        if (i2 == 0) {
            hzg.W(objB);
            ree reeVar = ree.b;
            qdmVar.j = 1;
            objB = ((zif) this.t).b(reeVar, qdmVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objB);
        }
        if (((Boolean) objB).booleanValue()) {
            ljo ljoVar = this.V;
            z = ((Boolean) ljoVar.e.getValue(ljoVar, ljo.f[0])).booleanValue();
        }
        return Boolean.valueOf(z);
    }

    @Override // defpackage.qt20
    public final void Q2(long j) {
        Continuation continuation;
        Object next;
        Iterator it = this.h.F3().b.iterator();
        do {
            continuation = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var != null) {
            or20 or20Var = or20.Editing;
            B6(new sxl(h50Var, or20Var));
            ln1.f0(a930.G(this), null, null, new n4l(this, h50Var, or20Var, continuation, (byte) 3), 3);
        }
    }

    public final boolean Q6(h50 h50Var) {
        b40 map;
        wq10 user;
        ws10 ws10Var = this.s.a.k;
        ws10Var.getClass();
        bf20 bf20Var = this.U1;
        if ((bf20Var != null && (map = bf20Var.getMap()) != null && (user = map.getUser()) != null && ws10Var.p() == user.getRemoteId()) || this.k.W.isRecording()) {
            return true;
        }
        List list = ((qv20) this.h.e.b.getValue()).b.b;
        if (list.isEmpty()) {
            return false;
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (d50.b(((h50) it.next()).b, h50Var.b)) {
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.lv20
    public final Object R0(Long l, vie vieVar, yk6 yk6Var) {
        return this.h.R0(l, vieVar, yk6Var);
    }

    @Override // defpackage.dio
    public final List R3() {
        return this.i.R3();
    }

    /* JADX WARN: Code duplicated, block: B:11:0x001c  */
    public final void R6(cg0 cg0Var) {
        b40 map;
        boolean z;
        bf20 bf20Var = this.U1;
        if (bf20Var == null || (map = bf20Var.getMap()) == null) {
            return;
        }
        if (map.isCustomRoute()) {
            z = map.getRoutes().size() <= 1;
        }
        long remoteId = map.getRemoteId();
        ws10 ws10Var = this.s.a.k;
        ws10Var.getClass();
        wq10 user = map.getUser();
        Boolean boolValueOf = Boolean.valueOf(ws10Var.r(user != null ? user.getRemoteId() : 0L));
        i3m i3mVar = this.b2;
        i3mVar.getClass();
        cg0Var.getClass();
        if (z) {
            i3mVar.c.b(new i57(cg0Var, Long.valueOf(remoteId), boolValueOf));
        }
    }

    @Override // defpackage.lv20
    public final void S4() {
        this.h.S4();
    }

    public final Unit S6() {
        bf20 bf20Var = this.U1;
        b40 map = bf20Var != null ? bf20Var.getMap() : null;
        if (map != null) {
            map.getRoutes();
        }
        Long l = map != null ? new Long(map.getTrailId()) : null;
        if (map == null) {
            L6(hsm.a);
        } else if (l == null || l.longValue() <= 0) {
            L6(new jsm(map.getLocalId(), new Long(map.getRemoteId()), map.isRecording()));
        } else {
            L6(new ism(l.longValue()));
        }
        return Unit.a;
    }

    @Override // defpackage.lv20
    public final h50 T3(ev20 ev20Var) {
        return this.h.T3(ev20Var);
    }

    public final void T6(ifv ifvVar, qd0 qd0Var) {
        if (ifvVar != null) {
            if (ifvVar instanceof ffv) {
                L6(new utm(((ffv) ifvVar).d));
                return;
            }
            if (ifvVar instanceof gfv) {
                MapIdentifier mapIdentifier = ((gfv) ifvVar).d;
                if (hzg.J(mapIdentifier.getMapRemoteId()) || hzg.J(mapIdentifier.getMapLocalId())) {
                    Long mapRemoteId = mapIdentifier.getMapRemoteId();
                    Long mapLocalId = mapIdentifier.getMapLocalId();
                    if (mapRemoteId == null || mapLocalId == null) {
                        return;
                    }
                    L6(new rtm(mapRemoteId.longValue(), mapLocalId.longValue(), qd0Var));
                    return;
                }
                return;
            }
            if (ifvVar instanceof hfv) {
                L6(new xtm(((hfv) ifvVar).e));
                return;
            }
        }
        k530.a();
    }

    @Override // defpackage.qt20
    public final void U3() {
        b6();
        S4();
        B6(cyl.b);
    }

    public final void U6() {
        Continuation continuation = null;
        ln1.f0(a930.G(this), null, null, new ddm(this, continuation, (byte) 16), 3);
        this.o.c().l(this.w).i();
        ln1.f0(a930.G(this), null, null, new pdm(this, continuation, (byte) 1), 3);
    }

    @Override // defpackage.nr20
    public final void V3(boolean z) {
        F5(z);
    }

    public final void V6(yg0 yg0Var) {
        b40 map;
        yg0Var.getClass();
        bf20 bf20Var = this.U1;
        long trailId = (bf20Var == null || (map = bf20Var.getMap()) == null) ? 0L : map.getTrailId();
        i3m i3mVar = this.b2;
        i3mVar.getClass();
        i3mVar.c.b(new wu8(yg0Var, trailId));
    }

    @Override // defpackage.lv20
    public final void W1(qv20 qv20Var, h50 h50Var, gy0 gy0Var, my0 my0Var) {
        qv20Var.getClass();
        gy0Var.getClass();
        my0Var.getClass();
        this.h.W1(qv20Var, h50Var, gy0Var, my0Var);
    }

    @Override // defpackage.fu20
    public final void W2(eu20 eu20Var, vie vieVar) {
        long j = eu20Var.i;
        jv20 jv20Var = this.h;
        qv20 qv20Var = (qv20) jv20Var.e.b.getValue();
        h50 h50VarU5 = jv20Var.u5(j, vieVar);
        if (h50VarU5 != null) {
            f1(qv20Var, h50VarU5, gy0.Navigator);
            G2(h50VarU5, Q6(h50VarU5), false);
            ln1.f0(a930.G(this), this.y, null, new zdm(this, h50VarU5, null, (byte) 2), 2);
        }
    }

    public final void W6(f0m f0mVar) {
        tfj.b(this.W.a(), "NavigatorFragmentViewModel", "onNewLandingAction: " + f0mVar, null, 12);
        this.B.c(f0mVar, "RECORDER_ACTION");
        this.M1 = false;
        O6(false);
    }

    @Override // defpackage.lv20
    public final void X1(String str) {
        this.h.X1(str);
    }

    @Override // defpackage.nr20
    public final void X4(long j) {
        B6(new qxl(j, my0.EditForm));
    }

    public final void X6() {
        Long lA0;
        b40 map;
        bf20 bf20Var = this.U1;
        long jM30constructorimpl = b40.c.m30constructorimpl(((bf20Var == null || (map = bf20Var.getMap()) == null || (lA0 = hzg.a0(map.getLocalId())) == null) && (lA0 = hzg.a0(this.V1)) == null) ? 0L : lA0.longValue());
        if (b40.c.m31equalsimpl(jM30constructorimpl, this.W1)) {
            return;
        }
        this.W1 = b40.c.m29boximpl(jM30constructorimpl);
        ((pom) this.X).c.a(b40.c.m29boximpl(jM30constructorimpl));
    }

    /* JADX WARN: Code duplicated, block: B:22:0x005e  */
    /* JADX WARN: Code duplicated, block: B:30:0x0072  */
    /* JADX WARN: Code duplicated, block: B:43:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object Y6(yk6 yk6Var) {
        dem demVar;
        Long l;
        bf20 bf20Var;
        b40 map;
        wq10 user;
        bf20 bf20Var2;
        b40 map2;
        if (yk6Var instanceof dem) {
            demVar = (dem) yk6Var;
            int i = demVar.j;
            if ((i & Level.ALL_INT) != 0) {
                demVar.j = i - Level.ALL_INT;
            } else {
                demVar = new dem(this, yk6Var);
            }
        } else {
            demVar = new dem(this, yk6Var);
        }
        Object objD = demVar.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = demVar.j;
        if (i2 == 0) {
            hzg.W(objD);
            demVar.j = 1;
            objD = this.E1.D(demVar);
            if (objD == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(objD);
        }
        dez dezVar = (dez) objD;
        boolean zIsRecording = dezVar.getTrackRecorderStatus().isRecording();
        h40 h40Var = dezVar.getB40.PRESENTATION_TYPE_MAP java.lang.String();
        if (h40Var != null) {
            l = new Long(h40Var.b);
            if (l.longValue() <= 0) {
                l = null;
            }
        } else {
            l = null;
        }
        if (!zIsRecording || l == null) {
            if (zIsRecording) {
                long j = this.V1;
                if (j > 0) {
                    l = new Long(j);
                } else {
                    ws10 ws10Var = this.s.a.k;
                    ws10Var.getClass();
                    bf20Var = this.U1;
                    if (bf20Var != null || (map = bf20Var.getMap()) == null || (user = map.getUser()) == null || ws10Var.p() != user.getRemoteId() || (bf20Var2 = this.U1) == null || (map2 = bf20Var2.getMap()) == null) {
                        l = null;
                    } else {
                        l = new Long(map2.getLocalId());
                    }
                }
            } else {
                ws10 ws10Var2 = this.s.a.k;
                ws10Var2.getClass();
                bf20Var = this.U1;
                if (bf20Var != null) {
                    l = null;
                } else {
                    l = null;
                }
            }
        }
        if (l != null) {
            return b40.c.m29boximpl(b40.c.m30constructorimpl(l.longValue()));
        }
        return null;
    }

    @Override // defpackage.lv20
    public final void Z3(g50 g50Var) {
        this.h.Z3(g50Var);
    }

    public final void Z6(Bundle bundle) {
        bundle.getClass();
        sez sezVar = (sez) this.C.get();
        sezVar.getClass();
        b40 b40Var = (b40) sezVar.e.K();
        bundle.putBoolean("ignoreContentBoundsOnUpdate", b40Var != null ? !b40Var.equals(b40.NONE) : false);
        bundle.putLong("recordingMapLocalId", this.V1);
    }

    public final void a7(bf20 bf20Var) {
        this.U1 = bf20Var;
        Boolean boolValueOf = Boolean.valueOf(bf20Var != null);
        e6x e6xVar = this.R1;
        e6xVar.getClass();
        b40.a aVarM22boximpl = null;
        e6xVar.m(null, boolValueOf);
        if (bf20Var != null) {
            ws10 ws10Var = this.s.a.k;
            ws10Var.getClass();
            wq10 user = bf20Var.getMap().getUser();
            boolean zR = ws10Var.r(user != null ? user.getRemoteId() : 0L);
            if (bf20Var.getMap().originalMapIdIsNotSet() && zR) {
                aVarM22boximpl = b40.a.m22boximpl(b40.a.m23constructorimpl(bf20Var.getMap().getRemoteId()));
            }
        }
        ((pom) this.X).b.a(aVarM22boximpl);
        X6();
        if (bf20Var != null) {
            d7(bf20Var.getMap().getLocalId());
        }
    }

    @Override // defpackage.lv20
    public final void b1(h50 h50Var, or20 or20Var, gy0 gy0Var) {
        or20Var.getClass();
        gy0Var.getClass();
        this.h.b1(h50Var, or20Var, gy0Var);
    }

    @Override // defpackage.st20
    public final void b6() {
        this.g.b6();
    }

    public final void b7(long j) {
        this.V1 = j;
        X6();
        Long lA0 = hzg.a0(j);
        if (lA0 != null) {
            d7(lA0.longValue());
        }
    }

    public final void c7() {
        tfj.i(this.W.a(), "NavigatorFragmentViewModel", "updateBottomsheetForTrailMapSelected", null, 12);
        if (this.k.W == eez.PAUSED) {
            B6(gxl.b);
        }
    }

    public final void d7(long j) {
        Long l = this.o2;
        if (l != null && j == l.longValue()) {
            return;
        }
        this.o2 = Long.valueOf(j);
        y1x y1xVar = this.p2;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        B6(new tzl(null));
        this.p2 = ln1.f0(a930.G(this), null, null, new pa1(this, j, continuation, (byte) 21), 3);
    }

    @Override // defpackage.hu20
    public final void e4(long j, g50 g50Var, or20 or20Var) {
        Object next;
        or20Var.getClass();
        jv20 jv20Var = this.h;
        jv20Var.Z3(g50Var);
        Iterator it = jv20Var.F3().b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        h50 h50Var = (h50) next;
        if (h50Var != null) {
            B6(new sxl(h50Var, or20Var));
        }
    }

    @Override // defpackage.lv20
    public final void e6(long j, long j2, h50 h50Var) {
        h50Var.getClass();
        this.h.e6(j, j2, h50Var);
    }

    @Override // defpackage.lv20
    public final void f1(qv20 qv20Var, h50 h50Var, gy0 gy0Var) {
        qv20Var.getClass();
        gy0Var.getClass();
        this.h.f1(qv20Var, h50Var, gy0Var);
    }

    @Override // defpackage.qt20
    public final void h2(eso esoVar) {
        h50 h50VarG;
        int i = fdm.b[esoVar.ordinal()];
        jv20 jv20Var = this.h;
        if (i == 1) {
            h50VarG = jv20Var.g(-1);
        } else if (i == 2) {
            h50VarG = jv20Var.g(1);
        } else if (i == 3) {
            h50VarG = jv20Var.c();
        } else {
            if (i != 4) {
                k530.a();
                return;
            }
            h50VarG = jv20Var.d();
        }
        if (h50VarG == null) {
            return;
        }
        P(h50VarG, Q6(h50VarG), false);
        n1(h50VarG.b);
        L6(new ktm(h50VarG.k.b));
    }

    @Override // defpackage.lv20
    public final Object i5(List list, lwx lwxVar) {
        return this.h.i5(list, lwxVar);
    }

    @Override // defpackage.lv20
    public final c6x j4() {
        return this.h.e;
    }

    @Override // defpackage.lv20
    public final d50 l5() {
        return this.h.l5();
    }

    @Override // defpackage.nr20
    public final void m(long j, or20 or20Var) {
        Object next;
        or20Var.getClass();
        Iterator it = this.h.F3().b.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!d50.b(((h50) next).b, j));
        if (((h50) next) == null) {
            return;
        }
        B6(new czl(j, or20Var));
    }

    @Override // defpackage.lv20
    public final h50 m0(long j) {
        return this.h.m0(j);
    }

    @Override // defpackage.nr20
    public final void m2(String str) {
        this.h.B0(str);
    }

    @Override // defpackage.lv20
    public final h50 n1(long j) {
        return this.h.n1(j);
    }

    @Override // defpackage.lv20
    public final void p6(boolean z) {
        this.h.p6(z);
    }

    @Override // defpackage.nr20
    public final void q0(long j, or20 or20Var) {
        or20Var.getClass();
        this.D1.a.remove(new d50(j));
        this.h.y1(j, or20Var);
        B6(yxl.b);
    }

    @Override // defpackage.qt20
    public final void s1(long j) {
        B6(new qxl(j, my0.OverflowMenu));
    }

    @Override // defpackage.nr20
    public final void t5(long j, String str) {
        this.h.z6(j, str);
    }

    @Override // defpackage.lv20
    public final h50 u5(long j, vie vieVar) {
        return this.h.u5(j, vieVar);
    }

    @Override // defpackage.st20
    public final c6x x6() {
        return this.g.d;
    }

    @Override // defpackage.lv20
    public final void y1(long j, or20 or20Var) {
        or20Var.getClass();
        this.h.y1(j, or20Var);
    }

    @Override // defpackage.lv20
    public final void z6(long j, String str) {
        this.h.z6(j, str);
    }

    @Override // defpackage.qt20
    public final void G() {
    }

    @Override // defpackage.qt20
    public final void q6(long j) {
    }
}
