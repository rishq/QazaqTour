package com.qazaqtour.qazaqtour.ui.navigator;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.View;
import androidx.compose.runtime.b;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.core.app.NotificationManagerCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.ui.map.MapPageContext;
import com.qazaqtour.qazaqtour.ui.map.util.MapDisplayFragment;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorComposeFragment;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.infra.ui.compose.fragment.ComposeFragment;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.shared.poi.ui.page.PoiPageType;
import defpackage.a4u;
import defpackage.a930;
import defpackage.a9m;
import defpackage.aqu;
import defpackage.aum;
import defpackage.b3j;
import defpackage.b40;
import defpackage.b6m;
import defpackage.b9d;
import defpackage.b9k;
import defpackage.baw;
import defpackage.bci;
import defpackage.bgg;
import defpackage.blv;
import defpackage.boq;
import defpackage.bti;
import defpackage.bum;
import defpackage.bwp;
import defpackage.bzl;
import defpackage.c0s;
import defpackage.c18;
import defpackage.c6a;
import defpackage.c6x;
import defpackage.c8m;
import defpackage.ccy;
import defpackage.ceh;
import defpackage.chj;
import defpackage.chm;
import defpackage.cuq;
import defpackage.cv9;
import defpackage.cvt;
import defpackage.d0f;
import defpackage.d0m;
import defpackage.da2;
import defpackage.daj;
import defpackage.dfh;
import defpackage.dol;
import defpackage.dqm;
import defpackage.dsm;
import defpackage.duy;
import defpackage.dyi;
import defpackage.e1s;
import defpackage.e6m;
import defpackage.ec5;
import defpackage.eej;
import defpackage.ehn;
import defpackage.ene;
import defpackage.eo1;
import defpackage.erq;
import defpackage.et9;
import defpackage.ewj;
import defpackage.eyl;
import defpackage.ez6;
import defpackage.f0k;
import defpackage.f2i;
import defpackage.f40;
import defpackage.f6j;
import defpackage.f6s;
import defpackage.f7k;
import defpackage.fko;
import defpackage.fx7;
import defpackage.g0k;
import defpackage.g0r;
import defpackage.g1s;
import defpackage.g7;
import defpackage.g8m;
import defpackage.gf00;
import defpackage.gg8;
import defpackage.gh5;
import defpackage.ghj;
import defpackage.gif;
import defpackage.gyi;
import defpackage.h50;
import defpackage.h8d;
import defpackage.hcy;
import defpackage.hsk;
import defpackage.hvo;
import defpackage.hz0;
import defpackage.i1m;
import defpackage.i3u;
import defpackage.iam;
import defpackage.icy;
import defpackage.ii3;
import defpackage.ilq;
import defpackage.io6;
import defpackage.ipl;
import defpackage.ipo;
import defpackage.isg;
import defpackage.isi;
import defpackage.it20;
import defpackage.itj;
import defpackage.j740;
import defpackage.j7m;
import defpackage.jp2;
import defpackage.jtq;
import defpackage.jz4;
import defpackage.k7i;
import defpackage.k7m;
import defpackage.ke;
import defpackage.kzq;
import defpackage.l24;
import defpackage.l7m;
import defpackage.l8i;
import defpackage.la0;
import defpackage.lg4;
import defpackage.lgk;
import defpackage.ln1;
import defpackage.lxm;
import defpackage.m7i;
import defpackage.mbj;
import defpackage.mn3;
import defpackage.mth;
import defpackage.myh;
import defpackage.n4l;
import defpackage.n7m;
import defpackage.n9g;
import defpackage.nd10;
import defpackage.nfd;
import defpackage.nhf;
import defpackage.nhn;
import defpackage.nn1;
import defpackage.nn3;
import defpackage.npm;
import defpackage.nz5;
import defpackage.o7f;
import defpackage.ofm;
import defpackage.olo;
import defpackage.oo3;
import defpackage.ouq;
import defpackage.oz4;
import defpackage.ozq;
import defpackage.ozv;
import defpackage.p11;
import defpackage.p2j;
import defpackage.p45;
import defpackage.p7m;
import defpackage.phm;
import defpackage.pk5;
import defpackage.pv5;
import defpackage.pxn;
import defpackage.q06;
import defpackage.q1d;
import defpackage.q2j;
import defpackage.q5i;
import defpackage.q5z;
import defpackage.q7m;
import defpackage.q8m;
import defpackage.qac;
import defpackage.qcm;
import defpackage.qfm;
import defpackage.qgm;
import defpackage.qim;
import defpackage.qk5;
import defpackage.qlo;
import defpackage.qoi;
import defpackage.qv20;
import defpackage.qzl;
import defpackage.r30;
import defpackage.r7m;
import defpackage.r7s;
import defpackage.rie;
import defpackage.rjk;
import defpackage.rk5;
import defpackage.rno;
import defpackage.rwm;
import defpackage.ryl;
import defpackage.s2j;
import defpackage.s5j;
import defpackage.s6m;
import defpackage.s7f;
import defpackage.s7j;
import defpackage.s7m;
import defpackage.s8m;
import defpackage.sez;
import defpackage.shj;
import defpackage.swi;
import defpackage.swp;
import defpackage.szi;
import defpackage.szr;
import defpackage.t2h;
import defpackage.t3m;
import defpackage.t4x;
import defpackage.t5a;
import defpackage.t60;
import defpackage.t8m;
import defpackage.ta9;
import defpackage.tab;
import defpackage.tev;
import defpackage.tfg;
import defpackage.tim;
import defpackage.tos;
import defpackage.tum;
import defpackage.tvu;
import defpackage.u;
import defpackage.u8h;
import defpackage.ua9;
import defpackage.uad;
import defpackage.ubk;
import defpackage.ug8;
import defpackage.ugm;
import defpackage.ugy;
import defpackage.uhl;
import defpackage.ulq;
import defpackage.un8;
import defpackage.unf;
import defpackage.unm;
import defpackage.uos;
import defpackage.ut3;
import defpackage.uvj;
import defpackage.uwm;
import defpackage.v2y;
import defpackage.v30;
import defpackage.v4m;
import defpackage.v5k;
import defpackage.v7m;
import defpackage.va9;
import defpackage.vbh;
import defpackage.vg8;
import defpackage.vjv;
import defpackage.vlf;
import defpackage.vnh;
import defpackage.vrm;
import defpackage.vtq;
import defpackage.vwh;
import defpackage.vwl;
import defpackage.vxi;
import defpackage.w4u;
import defpackage.w52;
import defpackage.w5m;
import defpackage.w7i;
import defpackage.w8b;
import defpackage.w8l;
import defpackage.wa9;
import defpackage.wce;
import defpackage.wcq;
import defpackage.wim;
import defpackage.wq60;
import defpackage.wu9;
import defpackage.wv;
import defpackage.wvh;
import defpackage.xa9;
import defpackage.xac;
import defpackage.xak;
import defpackage.xgy;
import defpackage.xty;
import defpackage.xvh;
import defpackage.xwt;
import defpackage.y1x;
import defpackage.y3e;
import defpackage.y3u;
import defpackage.y6m;
import defpackage.y7m;
import defpackage.y9a;
import defpackage.ycd;
import defpackage.ygy;
import defpackage.yj;
import defpackage.ykg;
import defpackage.yti;
import defpackage.yz0;
import defpackage.z6f;
import defpackage.z90;
import defpackage.za9;
import defpackage.zd8;
import defpackage.zel;
import defpackage.zum;
import defpackage.zvp;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0092\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0006B\u0007¢\u0006\u0004\b\u0004\u0010\u0005¨\u00063²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\n\u001a\u00020\t8\nX\u008a\u0084\u0002²\u0006\f\u0010\f\u001a\u00020\u000b8\nX\u008a\u0084\u0002²\u0006\f\u0010\u000e\u001a\u00020\r8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0010\u001a\u00020\u000f8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0017\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u000e\u0010\u001a\u001a\u0004\u0018\u00010\u00198\nX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u00020\u001b8\nX\u008a\u0084\u0002²\u0006\f\u0010\b\u001a\u00020\u00078\nX\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u00020\u001d8\nX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u00020\u001f8\nX\u008a\u0084\u0002²\u0006\f\u0010!\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\f\u0010#\u001a\u00020\"8\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010\u0012\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010%\u001a\u00020$8\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020&8\nX\u008a\u0084\u0002²\u0006\f\u0010)\u001a\u00020(8\nX\u008a\u0084\u0002²\u0006\u000e\u0010+\u001a\u0004\u0018\u00010*8\nX\u008a\u0084\u0002²\u0006\f\u0010)\u001a\u00020(8\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\f\u0010-\u001a\u00020\u00168\nX\u008a\u0084\u0002²\u0006\u0014\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00138\nX\u008a\u0084\u0002²\u0006\f\u0010,\u001a\u00020\u00118\nX\u008a\u0084\u0002²\u0006\u000e\u0010.\u001a\u0004\u0018\u00010*8\nX\u008a\u0084\u0002²\u0006\f\u00100\u001a\u00020/8\nX\u008a\u0084\u0002²\u0006\f\u00102\u001a\u0002018\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/navigator/NavigatorComposeFragment;", "Lcom/qazaqtour/infra/ui/compose/fragment/ComposeFragment;", "Lf0k;", "Lii3;", "<init>", "()V", "rzi", "Lbum;", "navigatorViewState", "Ldu20;", "waypointPageViewState", "Lwr20;", "waypointsEditorViewState", "Lqv20;", "waypointsViewState", "Lfoq;", "viewState", "Lwim;", "offlineBaseModeViewState", "", "Lqlo;", "overlayTypes", "", "isGroundReportsFeatureEnabled", "isNearbyTrailsEnabled", "Liam;", "debugState", "Licy;", "tapAnywhereState", "Lla0;", "amenitySearchViewState", "Lzel;", "segmentPolylines", "isRouteLineHidden", "Ly6m;", "cameraFrame", "Lygy;", "terrainState", "Ljtq;", "poiState", "Lo7f;", "groundReportsState", "Lrie;", "mapBounds", "isMapInOfflineBaseMode", "isWaypointCommunityEnabled", "visibleMapBounds", "Ltum;", "nearbyTrailsState", "La4u;", "routePreview", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class NavigatorComposeFragment extends ComposeFragment implements f0k, ii3 {
    public chm A;
    public final xvh A1;
    public wvh B;
    public fx7 B1;
    public pv5 C;
    public final g7 C1;
    public zd8 D;
    public final g7 D1;
    public baw E;
    public final g7 E1;
    public t5a F;
    public final g7 F1;
    public ene G;
    public final g7 G1;
    public ez6 H;
    public final g7 H1;
    public wv I;
    public final g7 I1;
    public wv J;
    public final g7 J1;
    public String K;
    public final g7 K1;
    public xac L;
    public final g7 L1;
    public qac M;
    public final xvh M1;
    public u8h N;
    public q06 N1;
    public io6 O;
    public dol O1;
    public io6 P;
    public v4m P1;
    public final g7 Q;
    public ozv Q1;
    public final g7 R;
    public w4u R1;
    public final g7 S;
    public final v2y S1;
    public c18 T;
    public final v2y T1;
    public pxn U;
    public final v2y U1;
    public tab V;
    public final yj V1;
    public ipl W;
    public final yj W1;
    public ykg X;
    public final yj X1;
    public MapDisplayFragment Y;
    public final yj Y1;
    public final g7 Z;
    public final LinkedHashMap Z1;
    public final MapPageContext a2;
    public final uhl b = b.d(null, vlf.t);
    public aqu c;
    public xak d;
    public itj e;
    public qgm f;
    public ugm g;
    public ofm h;
    public qfm i;
    public final g7 i1;
    public ozq j;
    public g0r k;
    public wvh l;
    public l24 m;
    public r7s n;
    public hz0 o;
    public t2h p;
    public qim q;
    public phm r;
    public daj s;
    public nhf t;
    public vwh u;
    public yti v;
    public bwp w;
    public zvp x;
    public nd10 y;
    public final g7 y1;
    public da2 z;
    public final xvh z1;

    public NavigatorComposeFragment() {
        uos uosVar = tos.a;
        byte b = 4;
        byte b2 = 5;
        this.Q = p45.z(this, uosVar.b(a.class), new c8m(this, b), new c8m(this, b2));
        byte b3 = 8;
        byte b4 = 7;
        byte b5 = 15;
        this.R = new g7(uosVar.b(aum.class), new q8m(this, b4), new n7m(this, b3), new q8m(this, b5));
        byte b6 = 16;
        byte b7 = 17;
        this.S = new g7(uosVar.b(f7k.class), new q8m(this, b6), new n7m(this, b5), new q8m(this, b7));
        byte b8 = 2;
        byte b9 = 0;
        this.Z = p45.z(this, uosVar.b(ipo.class), new c8m(this, b8), new s8m(this, this, b9));
        n7m n7mVar = new n7m(this, b7);
        byte b10 = 18;
        byte b11 = 19;
        this.i1 = new g7(uosVar.b(gyi.class), new q8m(this, b10), n7mVar, new q8m(this, b11));
        n7m n7mVar2 = new n7m(this, b10);
        ceh cehVarB = uosVar.b(g0k.class);
        q8m q8mVar = new q8m(this, b9);
        byte b12 = 1;
        this.y1 = new g7(cehVarB, q8mVar, n7mVar2, new q8m(this, b12));
        n7m n7mVar3 = new n7m(this, b11);
        f2i f2iVar = f2i.NONE;
        this.z1 = myh.a(f2iVar, n7mVar3);
        this.A1 = myh.a(f2iVar, new n7m(this, (byte) 20));
        byte b13 = 3;
        this.C1 = p45.z(this, uosVar.b(q5z.class), new c8m(this, b13), new s8m(this, this, b12));
        byte b14 = 6;
        this.D1 = p45.z(this, uosVar.b(erq.class), new c8m(this, b14), new c8m(this, b4));
        byte b15 = 9;
        this.E1 = p45.z(this, uosVar.b(boq.class), new c8m(this, b3), new c8m(this, b15));
        byte b16 = 10;
        byte b17 = 11;
        this.F1 = p45.z(this, uosVar.b(uad.class), new c8m(this, b16), new c8m(this, b17));
        this.G1 = new g7(uosVar.b(lg4.class), new q8m(this, b8), new n7m(this, (byte) 21), new q8m(this, b13));
        this.H1 = new g7(uosVar.b(zum.class), new q8m(this, b), new n7m(this, (byte) 22), new q8m(this, b2));
        this.I1 = new g7(uosVar.b(s7f.class), new q8m(this, b14), new n7m(this, (byte) 23), new q8m(this, b3));
        this.J1 = new g7(uosVar.b(blv.class), new q8m(this, b15), new n7m(this, (byte) 24), new q8m(this, b16));
        byte b18 = 12;
        this.K1 = new g7(uosVar.b(vjv.class), new q8m(this, b17), new n7m(this, b15), new q8m(this, b18));
        n7m n7mVar4 = new n7m(this, b16);
        ceh cehVarB2 = uosVar.b(nz5.class);
        byte b19 = HttpConstants.CR;
        byte b20 = 14;
        this.L1 = new g7(cehVarB2, new q8m(this, b19), n7mVar4, new q8m(this, b20));
        this.M1 = myh.a(f2iVar, new n7m(this, b17));
        this.S1 = myh.b(new n7m(this, b18));
        this.T1 = myh.b(new n7m(this, b19));
        this.U1 = myh.b(new n7m(this, b20));
        this.V1 = q2j.U(this, new j7m(this, b3));
        this.W1 = q2j.U(this, new j7m(this, b15));
        this.X1 = q2j.U(this, new j7m(this, b16));
        this.Y1 = q2j.U(this, new j7m(this, b17));
        qlo.Companion.getClass();
        List list = qlo.f;
        int iA = rjk.a(jz4.q(10, list));
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA < 16 ? 16 : iA);
        for (Object obj : list) {
            linkedHashMap.put(obj, q2j.U(this, new v5k((Object) this, obj, (byte) 27)));
        }
        this.Z1 = linkedHashMap;
        myh.b(new n7m(this, b6));
        this.a2 = MapPageContext.Navigator;
    }

    public final void A0(c6x c6xVar) {
        ipo ipoVarV0 = v0();
        ycd ycdVarC = s0().C();
        c6xVar.getClass();
        ycdVarC.getClass();
        y1x y1xVar = ipoVarV0.D1;
        Continuation continuation = null;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        ipoVarV0.D1 = ln1.f0(a930.G(ipoVarV0), null, null, new qcm((Object) c6xVar, (Object) ycdVarC, (Object) ipoVarV0, continuation, (byte) 18), 3);
        ln1.f0(nn1.H(this), null, null, new y7m((byte) 0, this, continuation), 3);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new w8l((Object) this, (Object) c6xVar, continuation, (byte) 11), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new r7m((byte) 1, this, continuation), 3);
    }

    public final uhl B0(rk5 rk5Var) {
        uhl uhlVarT;
        wce wceVar;
        ycd ycdVarW = s0().w();
        if (ycdVarW == null) {
            wce wceVar2 = (wce) rk5Var;
            wceVar2.F0(-1315103444);
            wceVar2.w(false);
            uhlVarT = null;
        } else {
            wce wceVar3 = (wce) rk5Var;
            wceVar3.F0(788861301);
            uhlVarT = hvo.t(ycdVarW, null, null, null, null, wceVar3, 48, 14);
            wceVar3.w(false);
        }
        if (uhlVarT == null) {
            wceVar = (wce) rk5Var;
            wceVar.F0(-1315044016);
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = b.d(null, vlf.t);
                wceVar.R0(objO0);
            }
            uhlVarT = (uhl) objO0;
        } else {
            wceVar = (wce) rk5Var;
            wceVar.F0(788860149);
        }
        wceVar.w(false);
        return uhlVarT;
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment
    public final void Content(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(625507375);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            t5a t5aVar = this.F;
            if (t5aVar == null) {
                Intrinsics.l("embeddedUpsellDependencies");
                throw null;
            }
            c6a.a(t5aVar, null, szr.K(847367398, wceVar, new k7m(this, (byte) 19)), wceVar, 384, 2);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 20);
        }
    }

    @Override // defpackage.f0k
    /* JADX INFO: renamed from: J, reason: from getter */
    public final MapPageContext getA2() {
        return this.a2;
    }

    public final void T(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1289217163);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarU = hvo.u(n0().r, wceVar, 0);
            cvt.d(((o7f) uhlVarU.getValue()).a, ((o7f) uhlVarU.getValue()).b, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 11);
        }
    }

    public final void U(rk5 rk5Var, final int i) {
        int i2;
        f6s f6sVarE;
        Function2 function2;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-985145363);
        final byte b = 2;
        if ((i & 6) == 0) {
            i2 = (wceVar.j(this) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        final byte b2 = 0;
        final byte b3 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarU = hvo.u(t0().z.l, wceVar, 0);
            if (!((Boolean) hvo.t(r0().J1, Boolean.FALSE, null, null, null, wceVar, 48, 14).getValue()).booleanValue() || ((wim) uhlVarU.getValue()).a) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    function2 = new Function2(this) { // from class: m7m
                        public final /* synthetic */ NavigatorComposeFragment c;

                        {
                            this.c = this;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            byte b4 = b2;
                            int i3 = i;
                            NavigatorComposeFragment navigatorComposeFragment = this.c;
                            rk5 rk5Var2 = (rk5) obj;
                            ((Integer) obj2).getClass();
                            switch (b4) {
                                case 0:
                                    navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                                    break;
                                case 1:
                                    navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                                    break;
                                default:
                                    navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                                    break;
                            }
                            return Unit.a;
                        }
                    };
                }
            } else {
                List list = (List) hvo.u(s0().d(), wceVar, 0).getValue();
                if (list == null) {
                    list = y9a.b;
                }
                if (list.contains(qlo.CommunityWaypointsOverlay)) {
                    uhl uhlVarU2 = hvo.u(r0().h.e, wceVar, 0);
                    boolean zH = wceVar.h(((qv20) uhlVarU2.getValue()).e);
                    Object objO0 = wceVar.o0();
                    pk5 pk5Var = qk5.a;
                    if (zH || objO0 == pk5Var) {
                        tfg tfgVar = ((qv20) uhlVarU2.getValue()).e;
                        ArrayList arrayList = new ArrayList(jz4.q(10, tfgVar));
                        Iterator it = tfgVar.b.iterator();
                        while (it.hasNext()) {
                            arrayList.add(Long.valueOf(((h50) it.next()).b));
                        }
                        objO0 = isg.d0(arrayList);
                        wceVar.R0(objO0);
                    }
                    bgg bggVar = (bgg) objO0;
                    boolean zH2 = wceVar.h(list);
                    Object objO1 = wceVar.o0();
                    if (zH2 || objO1 == pk5Var) {
                        objO1 = ec5.c(list);
                        wceVar.R0(objO1);
                    }
                    bgg bggVar2 = (bgg) objO1;
                    String str = this.K;
                    if (str == null) {
                        Intrinsics.l("overlayBaseUrl");
                        throw null;
                    }
                    a aVarR0 = r0();
                    boolean zH3 = wceVar.h(aVarR0);
                    Object objO2 = wceVar.o0();
                    if (zH3 || objO2 == pk5Var) {
                        hsk hskVar = new hsk(1, aVarR0, a.class, "onCommunityWaypointClick", "onCommunityWaypointClick(Lcom/qazaqtour/flexmap/ui/providers/mapbox/waypoints/CommunityWaypointFeatureData;)V", 0, (byte) 6);
                        wceVar.R0(hskVar);
                        objO2 = hskVar;
                    }
                    ec5.a(str, false, bggVar, bggVar2, (Function1) ((dfh) objO2), wceVar, 48);
                } else {
                    f6sVarE = wceVar.E();
                    if (f6sVarE == null) {
                        return;
                    } else {
                        function2 = new Function2(this) { // from class: m7m
                            public final /* synthetic */ NavigatorComposeFragment c;

                            {
                                this.c = this;
                            }

                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                byte b4 = b3;
                                int i3 = i;
                                NavigatorComposeFragment navigatorComposeFragment = this.c;
                                rk5 rk5Var2 = (rk5) obj;
                                ((Integer) obj2).getClass();
                                switch (b4) {
                                    case 0:
                                        navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                                        break;
                                    case 1:
                                        navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                                        break;
                                    default:
                                        navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                                        break;
                                }
                                return Unit.a;
                            }
                        };
                    }
                }
            }
            f6sVarE.d = function2;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            function2 = new Function2(this) { // from class: m7m
                public final /* synthetic */ NavigatorComposeFragment c;

                {
                    this.c = this;
                }

                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    byte b4 = b;
                    int i3 = i;
                    NavigatorComposeFragment navigatorComposeFragment = this.c;
                    rk5 rk5Var2 = (rk5) obj;
                    ((Integer) obj2).getClass();
                    switch (b4) {
                        case 0:
                            navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                            break;
                        case 1:
                            navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                            break;
                        default:
                            navigatorComposeFragment.U(rk5Var2, p45.i0(i3 | 1));
                            break;
                    }
                    return Unit.a;
                }
            };
            f6sVarE.d = function2;
        }
    }

    public final void V(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1154651862);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        boolean z = true;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarU = hvo.u(w0().n, wceVar, 0);
            ilq ilqVar = ((jtq) uhlVarU.getValue()).l;
            if (ilqVar == null) {
                wceVar.F0(-159296767);
                wceVar.w(false);
            } else {
                long j = ilqVar.a;
                wceVar.F0(-159296766);
                List list = ((jtq) uhlVarU.getValue()).a;
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    do {
                        if (!it.hasNext()) {
                            z = false;
                            break;
                        }
                    } while (((ilq) it.next()).a != j);
                } else {
                    z = false;
                    break;
                }
                PoiPageType.Navigator navigator = new PoiPageType.Navigator(z, ((jtq) uhlVarU.getValue()).g);
                ulq ulqVar = new ulq(j);
                boolean zJ = wceVar.j(this) | wceVar.j(ilqVar) | wceVar.j(navigator);
                Object objO0 = wceVar.o0();
                if (zJ || objO0 == qk5.a) {
                    objO0 = new p7m(this, ilqVar, navigator, null);
                    wceVar.R0(objO0);
                }
                isg.m(ulqVar, navigator, (Function2) objO0, wceVar);
                wceVar.w(false);
            }
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 22);
        }
    }

    public final void W(rk5 rk5Var, int i) {
        f6s f6sVarE;
        k7m k7mVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1430296724);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if (((wim) hvo.u(t0().z.l, wceVar, 0).getValue()).a) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    k7mVar = new k7m(this, i, (byte) 6);
                }
            } else {
                List list = (List) hvo.u(s0().d(), wceVar, 0).getValue();
                if (list == null || !list.contains(qlo.FallFoliageOverlay)) {
                    f6sVarE = wceVar.E();
                    if (f6sVarE == null) {
                        return;
                    } else {
                        k7mVar = new k7m(this, i, (byte) 7);
                    }
                } else {
                    String str = this.K;
                    if (str == null) {
                        Intrinsics.l("overlayBaseUrl");
                        throw null;
                    }
                    xac xacVar = this.L;
                    if (xacVar == null) {
                        Intrinsics.l("fallFoliageWeekProvider");
                        throw null;
                    }
                    qac qacVar = this.M;
                    if (qacVar == null) {
                        Intrinsics.l("fallFoliageStyleProvider");
                        throw null;
                    }
                    ugm ugmVarS0 = s0();
                    boolean zH = wceVar.h(ugmVarS0);
                    Object objO0 = wceVar.o0();
                    if (zH || objO0 == qk5.a) {
                        mth mthVar = new mth(2, ugmVarS0, ugm.class, "setOverlaySourceLoading", "setOverlaySourceLoading(Ljava/lang/String;Z)V", 0, (byte) 2);
                        wceVar.R0(mthVar);
                        objO0 = mthVar;
                    }
                    cvt.h(str, xacVar, qacVar, (Function2) ((dfh) objO0), wceVar, 0);
                }
            }
            f6sVarE.d = k7mVar;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            k7mVar = new k7m(this, i, (byte) 8);
            f6sVarE.d = k7mVar;
        }
    }

    public final void X(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1599032230);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(n0().r, wceVar, 0);
            uhl uhlVarB0 = B0(wceVar);
            rie rieVar = (rie) uhlVarB0.getValue();
            boolean zH = wceVar.h(uhlVarB0) | wceVar.j(this);
            Object objO0 = wceVar.o0();
            pk5 pk5Var = qk5.a;
            if (zH || objO0 == pk5Var) {
                objO0 = new q7m(uhlVarB0, this, (Continuation) null);
                wceVar.R0(objO0);
            }
            isg.k(wceVar, rieVar, (Function2) objO0);
            Unit unit = Unit.a;
            boolean zJ = wceVar.j(this);
            Object objO1 = wceVar.o0();
            if (zJ || objO1 == pk5Var) {
                objO1 = new j7m(this, (byte) 3);
                wceVar.R0(objO1);
            }
            d0f.i(unit, null, (Function1) objO1, wceVar, 6);
            z6f.a(((o7f) uhlVarD0.getValue()).a, ((o7f) uhlVarD0.getValue()).b, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 10);
        }
    }

    public final void Y(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-925624630);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            this.O1 = ghj.P(new vwl[0], wceVar);
            ene eneVar = this.G;
            if (eneVar == null) {
                Intrinsics.l("getCurrentNetworkConstraintTierUseCase");
                throw null;
            }
            lxm lxmVarA = eneVar.a();
            Object objO0 = wceVar.o0();
            if (objO0 == qk5.a) {
                objO0 = r0();
                wceVar.R0(objO0);
            }
            V(wceVar, i2 & 14);
            rwm.a(lxmVarA, szr.K(7889648, wceVar, new l7m(this, (a) objO0, (byte) 3)), wceVar, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 21);
        }
    }

    public final void Z(a9m a9mVar, rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1786514099);
        int i2 = (wceVar.h(a9mVar) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            U(wceVar, (i2 >> 3) & 14);
            i0(a9mVar, wceVar, i2 & 126);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new l7m(this, a9mVar, i, (byte) 5);
        }
    }

    public final void a0(rk5 rk5Var, int i) {
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1638917751);
        byte b = 2;
        int i2 = i | (wceVar2.j(this) ? 4 : 2);
        byte b2 = 1;
        byte b3 = 0;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            boolean z = ((wim) hvo.u(t0().z.l, wceVar2, 0).getValue()).a;
            if (z) {
                wceVar2.F0(189787577);
            } else {
                wceVar2.F0(1253047456);
                g0(wceVar2, i2 & 14);
            }
            wceVar2.w(false);
            uhl uhlVarU = hvo.u(s0().d(), wceVar2, 0);
            List list = (List) uhlVarU.getValue();
            pk5 pk5Var = qk5.a;
            if (list == null || !list.contains(qlo.ActiveWildfireOverlay)) {
                wceVar2.F0(190337145);
                wceVar2.w(false);
            } else {
                wceVar2.F0(189962355);
                String str = this.K;
                if (str == null) {
                    Intrinsics.l("overlayBaseUrl");
                    throw null;
                }
                boolean zJ = wceVar2.j(this);
                Object objO0 = wceVar2.o0();
                if (zJ || objO0 == pk5Var) {
                    objO0 = new j7m(this, b2);
                    wceVar2.R0(objO0);
                }
                Function1 function1 = (Function1) objO0;
                boolean zJ2 = wceVar2.j(this);
                Object objO1 = wceVar2.o0();
                if (zJ2 || objO1 == pk5Var) {
                    objO1 = new k7m(this, b3);
                    wceVar2.R0(objO1);
                }
                ke.a(str, function1, (Function2) objO1, wceVar2, 0);
                wceVar2.w(false);
            }
            uhl uhlVarU2 = hvo.u(n0().k, wceVar2, 0);
            List list2 = (List) uhlVarU.getValue();
            boolean z2 = ((Boolean) uhlVarU2.getValue()).booleanValue() && (list2 != null ? list2.contains(qlo.GroundReportsOverlay) : false);
            if (z2) {
                wceVar2.F0(1253081103);
                T(wceVar2, i2 & 14);
            } else {
                wceVar2.F0(190845049);
            }
            wceVar2.w(false);
            if (!((Boolean) hvo.t(u0().r, Boolean.FALSE, null, null, null, wceVar2, 48, 14).getValue()).booleanValue() || z) {
                wceVar2.F0(191078169);
            } else {
                wceVar2.F0(1253088933);
                d0(wceVar2, i2 & 14);
            }
            wceVar2.w(false);
            if (z2) {
                wceVar2.F0(1253090950);
                X(wceVar2, i2 & 14);
            } else {
                wceVar2.F0(191141657);
            }
            wceVar2.w(false);
            List list3 = (List) uhlVarU.getValue();
            if (!(list3 != null ? list3.contains(qlo.PoiOverlay) : true) || z) {
                wceVar2.F0(191309305);
            } else {
                wceVar2.F0(1253096668);
                e0(wceVar2, i2 & 14);
            }
            wceVar2.w(false);
            iam iamVar = (iam) hvo.u(t0().c.J0(), wceVar2, 0).getValue();
            if (iamVar == null) {
                wceVar2.F0(191420563);
            } else {
                wceVar2.F0(191420564);
                s2j.j(iamVar, wceVar2, 0);
            }
            wceVar2.w(false);
            uhl uhlVarU3 = hvo.u(t0().y.p, wceVar2, 0);
            icy icyVar = (icy) uhlVarU3.getValue();
            icyVar.getClass();
            hcy hcyVar = icyVar instanceof hcy ? (hcy) icyVar : null;
            tev tevVar = hcyVar != null ? hcyVar.a : null;
            shj.C(tevVar != null ? tevVar.c() : null, wceVar2, 0);
            bti.p(((bum) hvo.u(t0().M, wceVar2, 0).getValue()).e, wceVar2, 0);
            Set set = ((la0) hvo.u(t0().A.f, wceVar2, 0).getValue()).e;
            boolean zJ3 = wceVar2.j(this);
            Object objO2 = wceVar2.o0();
            if (zJ3 || objO2 == pk5Var) {
                objO2 = new j7m(this, b);
                wceVar2.R0(objO2);
            }
            z90.a.c(set, (Function1) objO2, wceVar2, 384);
            boolean z3 = ((icy) uhlVarU3.getValue()) instanceof hcy;
            Boolean boolValueOf = Boolean.valueOf(z3);
            boolean zJ4 = wceVar2.j(this) | wceVar2.i(z3);
            Object objO3 = wceVar2.o0();
            if (zJ4 || objO3 == pk5Var) {
                objO3 = new r7m(this, z3, (Continuation) null);
                wceVar2.R0(objO3);
            }
            isg.k(wceVar2, boolValueOf, (Function2) objO3);
            if (z) {
                wceVar2.F0(192630649);
            } else {
                wceVar2.F0(1253139013);
                f0(wceVar2, i2 & 14);
            }
            wceVar2.w(false);
            uhl uhlVarU4 = hvo.u(t0().x.e, wceVar2, 0);
            qfm qfmVar = this.i;
            if (qfmVar == null) {
                Intrinsics.l("legacyMapControllers");
                throw null;
            }
            uhl uhlVarU5 = hvo.u(qfmVar.B(), wceVar2, 0);
            zel zelVar = (zel) uhlVarU4.getValue();
            boolean zBooleanValue = ((Boolean) uhlVarU5.getValue()).booleanValue();
            qfm qfmVar2 = this.i;
            if (qfmVar2 == null) {
                Intrinsics.l("legacyMapControllers");
                throw null;
            }
            boolean zJ5 = wceVar2.j(qfmVar2);
            Object objO4 = wceVar2.o0();
            if (zJ5 || objO4 == pk5Var) {
                objO4 = new hsk(1, qfmVar2, qfm.class, "setRouteLineVisible", "setRouteLineVisible(Z)V", 0, (byte) 9);
                wceVar2.R0(objO4);
            }
            mbj.j(zelVar, z, zBooleanValue, (Function1) ((dfh) objO4), wceVar2, 0);
            wceVar = wceVar2;
            uhl uhlVarU6 = hvo.u(t0().x.g, wceVar, 0);
            y6m y6mVar = (y6m) uhlVarU6.getValue();
            boolean zH = wceVar.h(uhlVarU6) | wceVar.j(this);
            Object objO5 = wceVar.o0();
            if (zH || objO5 == pk5Var) {
                objO5 = new q7m(this, uhlVarU6, (Continuation) null);
                wceVar.R0(objO5);
            }
            isg.k(wceVar, y6mVar, (Function2) objO5);
        } else {
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 1);
        }
    }

    public final void b0(rk5 rk5Var, int i) {
        NavigatorComposeFragment navigatorComposeFragment;
        wce wceVar;
        wce wceVar2 = (wce) rk5Var;
        wceVar2.H0(-1608088300);
        int i2 = (wceVar2.j(this) ? 4 : 2) | i;
        if (wceVar2.t0(i2 & 1, (i2 & 3) != 2)) {
            b9d b9dVarM0 = m0();
            pk5 pk5Var = qk5.a;
            if (b9dVarM0 != null) {
                wceVar2.F0(-493245207);
                uad uadVar = (uad) this.F1.getValue();
                boolean zJ = wceVar2.j(this);
                Object objO0 = wceVar2.o0();
                if (zJ || objO0 == pk5Var) {
                    eej eejVar = new eej(0, this, NavigatorComposeFragment.class, "onFlexMapReady", "onFlexMapReady()V", 0, (byte) 22);
                    wceVar2.R0(eejVar);
                    objO0 = eejVar;
                }
                gh5 gh5VarK = szr.K(762289311, wceVar2, new k7m(navigatorComposeFragment, (byte) 16));
                gh5 gh5VarK2 = szr.K(78059006, wceVar2, new k7m(navigatorComposeFragment, (byte) 17));
                gh5 gh5VarK3 = szr.K(-1290401604, wceVar2, new k7m(this, (byte) 18));
                int i3 = uad.t;
                b3j.e(uadVar, (Function0) ((dfh) objO0), null, null, gh5VarK, gh5VarK2, gh5VarK3, wceVar2, 8);
                wceVar = wceVar2;
                wceVar.w(false);
            } else {
                navigatorComposeFragment = this;
                wceVar = wceVar2;
                wceVar.F0(-492771682);
                Object objO1 = wceVar.o0();
                if (objO1 == pk5Var) {
                    objO1 = s7m.b;
                    wceVar.R0(objO1);
                }
                y3e y3eVar = (y3e) ((dfh) objO1);
                boolean zJ2 = wceVar.j(navigatorComposeFragment);
                Object objO2 = wceVar.o0();
                if (zJ2 || objO2 == pk5Var) {
                    objO2 = new j7m(navigatorComposeFragment, HttpConstants.CR);
                    wceVar.R0(objO2);
                }
                uwm.c(y3eVar, null, (Function1) objO2, wceVar, 6, 2);
                wceVar.w(false);
            }
        } else {
            navigatorComposeFragment = this;
            wceVar = wceVar2;
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(navigatorComposeFragment, i, (byte) 23);
        }
    }

    public final void c0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-467656312);
        byte b = 4;
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            int i3 = i2 & 14;
            W(wceVar, i3);
            h0(wceVar, i3);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, b);
        }
    }

    public final void d0(rk5 rk5Var, int i) {
        gf00 gf00VarA;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1391484010);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(u0().p, wceVar, 0);
            l8i l8iVar = (l8i) wceVar.n(s5j.a);
            tum tumVar = (tum) uhlVarD0.getValue();
            tfg tfgVar = tumVar.e;
            ArrayList arrayList = new ArrayList();
            Iterator it = tfgVar.b.iterator();
            while (true) {
                n9g n9gVar = null;
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                long jC = ((gf00) next).c();
                b9k b9kVar = tumVar.d;
                if (b9kVar != null && (gf00VarA = b9kVar.a()) != null) {
                    n9gVar = new n9g(gf00VarA.c());
                }
                if (n9gVar == null || jC != n9gVar.a) {
                    arrayList.add(next);
                }
            }
            tfg tfgVarC0 = isg.c0(arrayList);
            b9k b9kVar2 = ((tum) uhlVarD0.getValue()).d;
            gf00 gf00VarA2 = b9kVar2 != null ? b9kVar2.a() : null;
            wcq wcqVar = wcq.Default;
            g0r g0rVar = this.k;
            if (g0rVar == null) {
                Intrinsics.l("preferencesManager");
                throw null;
            }
            chj.y(tfgVarC0, getTelemetry(), gf00VarA2, false, wcqVar, g0rVar.e(), null, wceVar, 27648, 64);
            wceVar.F0(16280309);
            wceVar.w(false);
            DisplayMetrics displayMetrics = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics();
            e1s e1sVar = u0().t;
            boolean zJ = wceVar.j(this) | wceVar.j(displayMetrics) | wceVar.e(0.5f);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                objO0 = new v7m(this, displayMetrics, 0.5f, null);
                wceVar.R0(objO0);
            }
            f6j.c(e1sVar, l8iVar, (y3e) objO0, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 15);
        }
    }

    public final void e0(rk5 rk5Var, int i) {
        Object p11Var;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-489093368);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            uhl uhlVarD0 = ut3.d0(w0().n, wceVar, 0);
            List<ilq> list = ((jtq) uhlVarD0.getValue()).a;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            for (ilq ilqVar : list) {
                arrayList.add(wq60.Q(ilqVar, ulq.a(ilqVar.a, ((jtq) uhlVarD0.getValue()).c)));
            }
            List<ilq> list2 = ((jtq) uhlVarD0.getValue()).b;
            ArrayList arrayList2 = new ArrayList(jz4.q(10, list2));
            for (ilq ilqVar2 : list2) {
                arrayList2.add(wq60.Q(ilqVar2, ulq.a(ilqVar2.a, ((jtq) uhlVarD0.getValue()).c)));
            }
            ilq ilqVar3 = ((jtq) uhlVarD0.getValue()).l;
            Continuation continuation = null;
            bti.l(arrayList, arrayList2, ilqVar3 != null ? wq60.Q(ilqVar3, true) : null, false, false, null, wceVar, 0, 56);
            vg8 vg8Var = ((jtq) uhlVarD0.getValue()).f;
            ug8 ug8Var = vg8Var instanceof ug8 ? (ug8) vg8Var : null;
            if (ug8Var == null) {
                wceVar.F0(-2050901946);
                wceVar.w(false);
            } else {
                wceVar.F0(-2050901945);
                gg8.a(ug8Var.a, wceVar, 0);
                wceVar.w(false);
            }
            wceVar.F0(16280309);
            wceVar.w(false);
            DisplayMetrics displayMetrics = ((Resources) wceVar.n(AndroidCompositionLocals_androidKt.c)).getDisplayMetrics();
            e1s e1sVar = w0().p;
            float f = 0.5f;
            boolean zJ = wceVar.j(this) | wceVar.j(displayMetrics) | wceVar.e(0.5f);
            Object objO0 = wceVar.o0();
            if (zJ || objO0 == qk5.a) {
                p11Var = new p11((byte) 1, f, this, displayMetrics, continuation);
                wceVar.R0(p11Var);
            } else {
                p11Var = objO0;
            }
            f6j.b(e1sVar, (y3e) p11Var, wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 5);
        }
    }

    public final void f0(rk5 rk5Var, int i) {
        tfg tfgVarC0;
        List<xwt> routes;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1646900887);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            a4u a4uVar = (a4u) hvo.u(t0().r.k, wceVar, 0).getValue();
            y3u y3uVar = a4uVar instanceof y3u ? (y3u) a4uVar : null;
            b40 b40Var = y3uVar != null ? y3uVar.b : null;
            boolean zH = wceVar.h(b40Var);
            Object objO0 = wceVar.o0();
            if (zH || objO0 == qk5.a) {
                if (b40Var == null || (routes = b40Var.getRoutes()) == null) {
                    tfgVarC0 = isg.c0(y9a.b);
                } else {
                    ArrayList arrayList = new ArrayList();
                    Iterator<T> it = routes.iterator();
                    while (it.hasNext()) {
                        List<bci> lineSegments = ((xwt) it.next()).getLineSegments();
                        lineSegments.getClass();
                        oz4.w(arrayList, lineSegments);
                    }
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it2 = arrayList.iterator();
                    while (it2.hasNext()) {
                        vtq polyline = ((bci) it2.next()).getPolyline();
                        cuq polylineData = polyline != null ? polyline.toPolylineData() : null;
                        if (polylineData != null) {
                            arrayList2.add(polylineData);
                        }
                    }
                    tfgVarC0 = isg.c0(arrayList2);
                }
                objO0 = tfgVarC0;
                wceVar.R0(objO0);
            }
            s7j.q((tfg) objO0, ouq.ROUTE_LINE_CUSTOM_ROUTE_1, "preview-route-polyline", false, null, null, wceVar, 3504, 48);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 9);
        }
    }

    public final void g0(rk5 rk5Var, int i) {
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1720848643);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            ygy ygyVar = (ygy) ut3.d0(v0().U, wceVar, 0).getValue();
            xgy xgyVar = ygyVar instanceof xgy ? (xgy) ygyVar : null;
            p2j.x(xgyVar != null ? isg.c0(xgyVar.a) : isg.H(new ugy[0]), wceVar, 0);
        } else {
            wceVar.w0();
        }
        f6s f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            f6sVarE.d = new k7m(this, i, (byte) 12);
        }
    }

    public final void h0(rk5 rk5Var, int i) {
        f6s f6sVarE;
        k7m k7mVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(1062840986);
        int i2 = (wceVar.j(this) ? 4 : 2) | i;
        if (wceVar.t0(i2 & 1, (i2 & 3) != 2)) {
            if (((wim) hvo.u(t0().z.l, wceVar, 0).getValue()).a) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    k7mVar = new k7m(this, i, HttpConstants.CR);
                }
            } else {
                List list = (List) hvo.u(s0().d(), wceVar, 0).getValue();
                if (list == null) {
                    list = y9a.b;
                }
                String str = this.K;
                if (str == null) {
                    Intrinsics.l("overlayBaseUrl");
                    throw null;
                }
                ugm ugmVarS0 = s0();
                boolean zH = wceVar.h(ugmVarS0);
                Object objO0 = wceVar.o0();
                if (zH || objO0 == qk5.a) {
                    objO0 = new mth(2, ugmVarS0, ugm.class, "setOverlaySourceLoading", "setOverlaySourceLoading(Ljava/lang/String;Z)V", 0, (byte) 3);
                    wceVar.R0(objO0);
                }
                szi.s(list, str, (Function2) ((dfh) objO0), wceVar, 0);
            }
            f6sVarE.d = k7mVar;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            k7mVar = new k7m(this, i, (byte) 14);
            f6sVarE.d = k7mVar;
        }
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00c9  */
    public final void i0(a9m a9mVar, rk5 rk5Var, int i) {
        f6s f6sVarE;
        l7m l7mVar;
        wce wceVar = (wce) rk5Var;
        wceVar.H0(-1590071432);
        byte b = 2;
        int i2 = (wceVar.h(a9mVar) ? 4 : 2) | i | (wceVar.j(this) ? 32 : 16);
        byte b2 = 1;
        if (wceVar.t0(i2 & 1, (i2 & 19) != 18)) {
            if (((wim) hvo.u(t0().z.l, wceVar, 0).getValue()).a) {
                f6sVarE = wceVar.E();
                if (f6sVarE == null) {
                    return;
                } else {
                    l7mVar = new l7m(this, a9mVar, i, b2);
                }
            } else {
                uhl uhlVarU = hvo.u(r0().h.e, wceVar, 0);
                uhl uhlVarB0 = B0(wceVar);
                boolean zH = wceVar.h(((qv20) uhlVarU.getValue()).g) | wceVar.h((rie) uhlVarB0.getValue());
                Object objO0 = wceVar.o0();
                pk5 pk5Var = qk5.a;
                if (zH || objO0 == pk5Var) {
                    tfg tfgVar = ((qv20) uhlVarU.getValue()).g;
                    ArrayList arrayList = new ArrayList();
                    for (Object obj : tfgVar.b) {
                        it20 it20Var = (it20) obj;
                        if (it20Var.e) {
                            arrayList.add(obj);
                        } else {
                            rie rieVar = (rie) uhlVarB0.getValue();
                            if (rieVar != null ? rieVar.b(it20Var.b) : true) {
                                arrayList.add(obj);
                            }
                        }
                    }
                    ArrayList arrayList2 = new ArrayList(jz4.q(10, arrayList));
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        arrayList2.add(isi.X((it20) it.next()));
                    }
                    objO0 = isg.c0(arrayList2);
                    wceVar.R0(objO0);
                }
                tfg tfgVar2 = (tfg) objO0;
                boolean zH2 = wceVar.h(((qv20) uhlVarU.getValue()).h);
                Object objO1 = wceVar.o0();
                if (zH2 || objO1 == pk5Var) {
                    it20 it20Var2 = ((qv20) uhlVarU.getValue()).h;
                    objO1 = it20Var2 != null ? new n9g(isi.X(it20Var2).i) : null;
                    wceVar.R0(objO1);
                }
                n9g n9gVar = (n9g) objO1;
                b2 = (i2 & 14) != 4 ? (byte) 0 : (byte) 1;
                Object objO2 = wceVar.o0();
                if (b2 != 0 || objO2 == pk5Var) {
                    objO2 = new t8m(a9mVar, this);
                    wceVar.R0(objO2);
                }
                swi.r(tfgVar2, n9gVar, (t8m) objO2, wceVar, 3072);
            }
            f6sVarE.d = l7mVar;
        }
        wceVar.w0();
        f6sVarE = wceVar.E();
        if (f6sVarE != null) {
            l7mVar = new l7m(this, a9mVar, i, b);
            f6sVarE.d = l7mVar;
        }
    }

    public final void j0(List list) {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
        io6 io6Var = this.O;
        Continuation continuation = null;
        if (io6Var != null) {
            ln1.f0(w7iVarB, io6Var, null, new ewj(this, list, continuation, (byte) 27), 2);
        } else {
            Intrinsics.l("mainDispatcher");
            throw null;
        }
    }

    public final void k0(List list) {
        List listJ = s0().j();
        ArrayList arrayList = new ArrayList();
        for (Object obj : listJ) {
            if (!list.contains((qlo) obj)) {
                arrayList.add(obj);
            }
        }
        j0(arrayList);
    }

    public final s6m l0() {
        return (s6m) this.S1.getValue();
    }

    public final b9d m0() {
        ugm ugmVarS0 = s0();
        if (ugmVarS0 instanceof b9d) {
            return (b9d) ugmVarS0;
        }
        return null;
    }

    public final s7f n0() {
        return (s7f) this.I1.getValue();
    }

    public final ofm o0() {
        ofm ofmVar = this.h;
        if (ofmVar != null) {
            return ofmVar;
        }
        Intrinsics.l("legacyCameraEvents");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (getView() != null) {
            s6m s6mVarL0 = l0();
            l8i viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            w7i w7iVarB = vbh.B(viewLifecycleOwner.getLifecycle());
            s6mVarL0.getClass();
            if (i == 996 && i2 == -1) {
                w7iVarB.a(new q1d(s6mVarL0, null, (byte) 23));
            }
        }
        super.onActivityResult(i, i2, intent);
    }

    @Override // com.qazaqtour.infra.ui.compose.fragment.ComposeFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        m7i lifecycle = getLifecycle();
        wvh wvhVar = this.l;
        if (wvhVar == null) {
            Intrinsics.l("trackRecorderWatcher");
            throw null;
        }
        lifecycle.a(((sez) wvhVar.get()).K);
        getLifecycle().a(((f7k) this.S.getValue()).n);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        s0().K(null);
        b9d b9dVarM0 = m0();
        if (b9dVarM0 != null) {
            b9dVarM0.b.l(null);
            b9dVarM0.d.m(null, Boolean.FALSE);
        }
        ugm ugmVarS0 = s0();
        q5i q5iVar = ugmVarS0 instanceof q5i ? (q5i) ugmVarS0 : null;
        if (q5iVar != null) {
            q5iVar.b = null;
            q5iVar.c = null;
        }
        this.Y = null;
        Fragment fragmentF = getChildFragmentManager().F(MapDisplayFragment.TAG);
        if (fragmentF != null) {
            y childFragmentManager = getChildFragmentManager();
            childFragmentManager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(childFragmentManager);
            aVar.m(fragmentF);
            aVar.h(true, true);
        }
        super.onDestroyView();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        r0().B6(eyl.b);
        gyi gyiVarP0 = p0();
        y1x y1xVar = gyiVarP0.x;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        gyiVarP0.x = null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        s6m s6mVarL0 = l0();
        aum aumVar = s6mVarL0.f;
        swp swpVar = s6mVarL0.k;
        a aVar = s6mVarL0.e;
        swp swpVar2 = s6mVarL0.j;
        if (w52.t("android.permission.ACCESS_FINE_LOCATION", strArr)) {
            swpVar2.h(strArr, iArr);
            if (swpVar2.g) {
                aVar.B6(d0m.b);
                s6mVarL0.l.c();
            }
        }
        if (w52.t("android.permission.ACTIVITY_RECOGNITION", strArr)) {
            swpVar.h(strArr, iArr);
            if (swpVar.g) {
                v4m v4mVar = s6mVarL0.v;
                v4mVar.b.setValue(v4mVar, v4m.d[0], Boolean.TRUE);
                aVar.B6(new qzl(true));
                aumVar.R(new jp2(true));
                aumVar.R(new t3m(et9.AutoPause, (List) null, 6));
            }
        }
        s6mVarL0.m.a.h(strArr, iArr);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        s6m s6mVarL0 = l0();
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        s6mVarL0.getClass();
        viewLifecycleOwner.getLifecycle().a(s6mVarL0.i);
        final dsm dsmVar = (dsm) this.T1.getValue();
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        viewLifecycleOwner2.getClass();
        dsmVar.getClass();
        Continuation continuation = null;
        byte b = 3;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new tim(viewLifecycleOwner2, dsmVar, continuation, b), 3);
        final byte b2 = 1;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new vrm(dsmVar, continuation, b2), 3);
        g0k g0kVar = dsmVar.f;
        nhn nhnVar = g0kVar.e;
        gif gifVar = tvu.e;
        ut3.m0(ln1.D0(nhnVar.w(gifVar), "MapHostUIEvent", null, null, new Function1() { // from class: rrm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b3 = b2;
                dsm dsmVar2 = dsmVar;
                h0k h0kVar = (h0k) obj;
                switch (b3) {
                    case 0:
                        opv opvVar = dsmVar2.x;
                        if (opvVar != null) {
                            mi3 mi3VarC = uf30.C((List) opvVar.c, qh3.i);
                            ki3 ki3Var = mi3VarC instanceof ki3 ? (ki3) mi3VarC : null;
                            if (ki3Var != null) {
                                ki3Var.d.y();
                            }
                        }
                        return Unit.a;
                    default:
                        h0kVar.getClass();
                        if (h0kVar instanceof h0k) {
                            dsmVar2.c.W(h0kVar.a);
                            return Unit.a;
                        }
                        k530.a();
                        return null;
                }
            }
        }, 6), viewLifecycleOwner2);
        byte b3 = 10;
        ehn ehnVarW = g0kVar.e.q(new lgk(new i1m((byte) 18), b3)).w(gifVar);
        final byte b4 = 0;
        ut3.m0(ln1.D0(ehnVarW, "MapHostUIEvent", null, null, new Function1() { // from class: rrm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b4;
                dsm dsmVar2 = dsmVar;
                h0k h0kVar = (h0k) obj;
                switch (b5) {
                    case 0:
                        opv opvVar = dsmVar2.x;
                        if (opvVar != null) {
                            mi3 mi3VarC = uf30.C((List) opvVar.c, qh3.i);
                            ki3 ki3Var = mi3VarC instanceof ki3 ? (ki3) mi3VarC : null;
                            if (ki3Var != null) {
                                ki3Var.d.y();
                            }
                        }
                        return Unit.a;
                    default:
                        h0kVar.getClass();
                        if (h0kVar instanceof h0k) {
                            dsmVar2.c.W(h0kVar.a);
                            return Unit.a;
                        }
                        k530.a();
                        return null;
                }
            }
        }, 6), viewLifecycleOwner2);
        vnh vnhVarD0 = ln1.D0(((g0k) this.y1.getValue()).e.w(gifVar), "MapHostUIEvent", null, null, new j7m(this, (byte) 12), 6);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        viewLifecycleOwner3.getClass();
        ut3.m0(vnhVarD0, viewLifecycleOwner3);
        r0().B6(ryl.b);
        if (((npm) l0().E.b.getValue()).a) {
            a aVarR0 = r0();
            l8i viewLifecycleOwner4 = getViewLifecycleOwner();
            viewLifecycleOwner4.getClass();
            aVarR0.H6(vbh.B(viewLifecycleOwner4.getLifecycle()));
        }
        p0().J6();
        Bundle arguments = getArguments();
        if (arguments == null || !arguments.getBoolean("arg:show_live_share_sheet")) {
            Bundle arguments2 = getArguments();
            if (arguments2 == null || !arguments2.getBoolean("arg:extend_live_share")) {
                Bundle arguments3 = getArguments();
                if (arguments3 == null || !arguments3.getBoolean("arg:auto_extend_live_share")) {
                    p0().B6();
                    gyi gyiVarP0 = p0();
                    ln1.f0(a930.G(gyiVarP0), null, null, new vxi(gyiVarP0, continuation, b4), 3);
                } else {
                    gyi gyiVarP1 = p0();
                    ln1.f0(a930.G(gyiVarP1), null, null, new dyi(gyiVarP1, null), 3);
                    Bundle arguments4 = getArguments();
                    if (arguments4 != null) {
                        arguments4.putBoolean("arg:auto_extend_live_share", false);
                    }
                    requireActivity().getIntent().putExtra("actionExtendLiveShare", false);
                    yti ytiVar = this.v;
                    if (ytiVar == null) {
                        Intrinsics.l("liveShareNotificationManager");
                        throw null;
                    }
                    NotificationManagerCompat notificationManagerCompat = ytiVar.e;
                    notificationManagerCompat.cancel(11);
                    notificationManagerCompat.cancel(12);
                }
            } else {
                gyi gyiVarP2 = p0();
                ln1.f0(a930.G(gyiVarP2), null, null, new yz0(gyiVarP2, continuation, b3), 3);
                Bundle arguments5 = getArguments();
                if (arguments5 != null) {
                    arguments5.putBoolean("arg:extend_live_share", false);
                }
                requireActivity().getIntent().putExtra("actionExtendLiveShareDialog", false).getClass();
            }
        } else {
            l8i viewLifecycleOwner5 = getViewLifecycleOwner();
            viewLifecycleOwner5.getClass();
            ln1.f0(vbh.B(viewLifecycleOwner5.getLifecycle()), null, null, new r7m(b, this, continuation), 3);
            Bundle arguments6 = getArguments();
            if (arguments6 != null) {
                arguments6.putBoolean("arg:show_live_share_sheet", false);
            }
            requireActivity().getIntent().putExtra("actionShowLiveShareSheet", false).getClass();
        }
        ipo ipoVarV0 = v0();
        fko fkoVar = (fko) ipoVarV0.h;
        olo oloVar = (olo) fkoVar.d.b.getValue();
        if (oloVar != null) {
            long j = oloVar.a;
            long jA = ((duy) ipoVarV0.s).a();
            int i = xty.b;
            if (wu9.q(wu9.m(j, jA), cv9.SECONDS) < 0) {
                fkoVar.c.l(null);
                ln1.f0(a930.G(ipoVarV0), null, null, new rno((byte) 5, ipoVarV0, continuation), 3);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:19:0x0136  */
    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        boolean z;
        view.getClass();
        super.onViewCreated(view, bundle);
        byte b = 0;
        Continuation continuation = null;
        if (bundle != null) {
            wvh wvhVar = this.l;
            if (wvhVar == null) {
                Intrinsics.l("trackRecorderWatcher");
                throw null;
            }
            sez sezVar = (sez) wvhVar.get();
            sezVar.getClass();
            sezVar.w = bundle.getBoolean("ignoreContentBoundsOnUpdate", false);
            r0().B6(new bzl(bundle));
        }
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        s6m s6mVarL0 = l0();
        s6mVarL0.getClass();
        byte b2 = 1;
        w8b w8bVar = new w8b(new ubk(s6mVarL0.d, (byte) 8), (byte) 1);
        k7i k7iVar = k7i.STARTED;
        Continuation continuation2 = null;
        byte b3 = 3;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf(un8VarC, k7iVar, (ycd) w8bVar, continuation2, (Object) s6mVarL0, (byte) 15), 3);
        ugm ugmVar = s6mVarL0.b;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new w5m(un8VarC, k7iVar, ugmVar.V(), continuation2, s6mVarL0, (byte) 0), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new w5m(un8VarC, k7iVar, s6mVarL0.g.X, continuation2, s6mVarL0, (byte) 1), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new w5m(un8VarC, k7iVar, j740.v(new nfd(j740.v(new b6m(c0s.a(s6mVarL0.n.j()), (byte) 0)), j740.v(new ubk(s6mVarL0.e.E6(), (byte) 9)), new e6m(b3, continuation, b))), continuation2, s6mVarL0, (byte) 2), 3);
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new unf(un8VarC, k7iVar, (ycd) eo1.q(ugmVar.q(), 1), continuation2, (Object) s6mVarL0, (byte) 16), 3);
        b9d b9dVarM0 = m0();
        if (b9dVarM0 != null) {
            g7 g7Var = this.F1;
            b9dVarM0.b.m(null, (uad) g7Var.getValue());
            uad uadVar = (uad) g7Var.getValue();
            nn3.Companion.getClass();
            if (mn3.a() != nn3.Prod) {
                ozq ozqVar = this.j;
                if (ozqVar == null) {
                    Intrinsics.l("preferenceDelegate");
                    throw null;
                }
                if (((Boolean) ozqVar.a(uvj.IsMapboxDebugModeEnabled, Boolean.FALSE, kzq.Apply)).booleanValue()) {
                    z = true;
                } else {
                    z = false;
                }
            } else {
                z = false;
            }
            uadVar.J4(new h8d(z));
            ubk ubkVar = new ubk(s0().d(), (byte) 15);
            l8i viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            A0(oo3.U(ubkVar, vbh.B(viewLifecycleOwner2.getLifecycle()), new t4x(5000L, Long.MAX_VALUE), y9a.b));
        }
        byte b4 = 5;
        ln1.f0(vbh.B(getLifecycle()), null, null, new r7m(b4, this, continuation), 3);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        Continuation continuation3 = null;
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new g8m(u.c(viewLifecycleOwner3, viewLifecycleOwner3), k7iVar, ((f7k) this.S.getValue()).g, continuation3, this, (byte) 6), 3);
        l8i viewLifecycleOwner4 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner4.getLifecycle()), null, null, new g8m(u.c(viewLifecycleOwner4, viewLifecycleOwner4), k7iVar, v0().F, continuation3, this, (byte) 7), 3);
        l8i viewLifecycleOwner5 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner5.getLifecycle()), null, null, new g8m(u.c(viewLifecycleOwner5, viewLifecycleOwner5), k7iVar, p0().u, continuation3, this, (byte) 1), 3);
        l8i viewLifecycleOwner6 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner6.getLifecycle()), null, null, new g8m(u.c(viewLifecycleOwner6, viewLifecycleOwner6), k7iVar, s0().y(), continuation3, this, (byte) 2), 3);
        l8i viewLifecycleOwner7 = getViewLifecycleOwner();
        un8 un8VarC2 = u.c(viewLifecycleOwner7, viewLifecycleOwner7);
        g1s g1sVar = u0().p;
        byte b5 = HttpConstants.CR;
        Continuation continuation4 = null;
        ln1.f0(vbh.B(viewLifecycleOwner7.getLifecycle()), null, null, new g8m(un8VarC2, k7iVar, j740.v(new ubk(g1sVar, HttpConstants.CR)), continuation4, this, (byte) 3), 3);
        l8i viewLifecycleOwner8 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner8.getLifecycle()), null, null, new g8m(u.c(viewLifecycleOwner8, viewLifecycleOwner8), k7iVar, s0().t(), continuation4, this, (byte) 5), 3);
        l8i viewLifecycleOwner9 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner9.getLifecycle()), null, null, new unf(u.c(viewLifecycleOwner9, viewLifecycleOwner9), k7iVar, (ycd) t0().p.k, continuation4, (Object) this, (byte) 17), 3);
        l8i viewLifecycleOwner10 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner10.getLifecycle()), null, null, new g8m(u.c(viewLifecycleOwner10, viewLifecycleOwner10), k7iVar, t0().y.t, continuation4, this, (byte) 4), 3);
        unm unmVar = new unm(new n7m(this, b2), new j7m(this, b4), b);
        byte b6 = 2;
        s0().K(new qoi(unmVar, new dqm(new n7m(this, b6), new n7m(this, b3), new n7m(this, (byte) 4), new n7m(this, b4), new j7m(this, (byte) 6)), b5));
        l8i viewLifecycleOwner11 = getViewLifecycleOwner();
        viewLifecycleOwner11.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner11.getLifecycle()), null, null, new g8m(new un8(viewLifecycleOwner11), k7iVar, s0().t(), null, this, (byte) 0), 3);
        l8i viewLifecycleOwner12 = getViewLifecycleOwner();
        viewLifecycleOwner12.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner12.getLifecycle()), null, null, new r7m(b6, this, continuation), 3);
        l8i viewLifecycleOwner13 = getViewLifecycleOwner();
        viewLifecycleOwner13.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner13.getLifecycle()), null, null, new y7m(b2, this, continuation), 3);
        y childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        this.N1 = new q06(contextRequireContext, childFragmentManager);
        t0().R(ccy.b);
    }

    public final gyi p0() {
        return (gyi) this.i1.getValue();
    }

    public final ycd q0() {
        if (m0() != null) {
            return s0().o();
        }
        qfm qfmVar = this.i;
        if (qfmVar != null) {
            return qfmVar.n();
        }
        Intrinsics.l("legacyMapControllers");
        throw null;
    }

    public final a r0() {
        return (a) this.Q.getValue();
    }

    public final ugm s0() {
        ugm ugmVar = this.g;
        if (ugmVar != null) {
            return ugmVar;
        }
        Intrinsics.l("navigatorMap");
        throw null;
    }

    public final aum t0() {
        return (aum) this.R.getValue();
    }

    public final zum u0() {
        return (zum) this.H1.getValue();
    }

    public final ipo v0() {
        return (ipo) this.Z.getValue();
    }

    public final erq w0() {
        return (erq) this.D1.getValue();
    }

    public final baw x0() {
        baw bawVar = this.E;
        if (bawVar != null) {
            return bawVar;
        }
        Intrinsics.l("showUpsellUseCase");
        throw null;
    }

    public final void y0(za9 za9Var) {
        boolean z = za9Var instanceof ua9;
        ta9 ta9Var = ta9.b;
        if (z) {
            t0().R(ta9Var);
            vjv vjvVar = (vjv) this.K1.getValue();
            r30 r30VarN6 = r0().N6();
            t60 t60Var = (t60) r0().Q1.b.getValue();
            vjv.E6(vjvVar, r30VarN6, t60Var != null ? new v30(t60Var.f.b) : null, 4);
            return;
        }
        if (!(za9Var instanceof va9)) {
            if (za9Var.equals(wa9.b) || za9Var.equals(xa9.b)) {
                t0().R(za9Var);
                return;
            }
            return;
        }
        t0().R(ta9Var);
        blv blvVar = (blv) this.J1.getValue();
        r30 r30VarN7 = r0().N6();
        t60 t60Var2 = (t60) r0().Q1.b.getValue();
        blvVar.B6(r30VarN7, t60Var2 != null ? new v30(t60Var2.f.b) : null);
    }

    public final void z0(MapIdentifier mapIdentifier, UpsellTrigger.Feature feature) {
        mapIdentifier.getClass();
        feature.getClass();
        Long mapLocalId = mapIdentifier.getMapLocalId();
        if (mapLocalId != null) {
            t0().R(new i3u(new f40(mapLocalId.longValue())));
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new n4l(this, mapIdentifier, feature, null, (byte) 2), 3);
    }
}
