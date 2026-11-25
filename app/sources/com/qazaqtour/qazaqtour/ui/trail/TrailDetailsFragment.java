package com.qazaqtour.qazaqtour.ui.trail;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.activity.result.ActivityResult;
import androidx.compose.ui.platform.ComposeView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.q;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.FullscreenActivity;
import com.qazaqtour.qazaqtour.ui.dialog.ChoosePhotoTypeDialog;
import com.qazaqtour.qazaqtour.ui.guides.GuideActivity;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$RequestSheetAtState;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorAction$StartOnLanding;
import com.qazaqtour.qazaqtour.ui.report.issue.ReportIssueActivity;
import com.qazaqtour.qazaqtour.ui.settings.QazaqTourSettingsActivity;
import com.qazaqtour.qazaqtour.ui.trail.TrailDetailsFragment;
import com.qazaqtour.cmty.saving.ui.SaveToListItem;
import com.qazaqtour.infra.permissions.android.PermissionDialog;
import com.qazaqtour.infra.plus.upsell.domain.UpsellTrigger;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;
import com.qazaqtour.shared.tooltips.domain.Tooltip;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mapbox.common.MapboxServices;
import defpackage.a4y;
import defpackage.a930;
import defpackage.akz;
import defpackage.al5;
import defpackage.alt;
import defpackage.am00;
import defpackage.anj;
import defpackage.ao;
import defpackage.ao0;
import defpackage.aof;
import defpackage.aqu;
import defpackage.aqz;
import defpackage.ar0;
import defpackage.arz;
import defpackage.asz;
import defpackage.at0;
import defpackage.atz;
import defpackage.au1;
import defpackage.aw0;
import defpackage.b6x;
import defpackage.b6z;
import defpackage.baw;
import defpackage.blt;
import defpackage.blv;
import defpackage.bmz;
import defpackage.bpy;
import defpackage.bpz;
import defpackage.bqz;
import defpackage.brz;
import defpackage.bsz;
import defpackage.btf;
import defpackage.btz;
import defpackage.buz;
import defpackage.bv;
import defpackage.bwz;
import defpackage.c00;
import defpackage.c06;
import defpackage.c6z;
import defpackage.car;
import defpackage.ced;
import defpackage.ceh;
import defpackage.ch0;
import defpackage.cl00;
import defpackage.cl20;
import defpackage.clt;
import defpackage.cm00;
import defpackage.cmt;
import defpackage.cn1;
import defpackage.cpz;
import defpackage.cqz;
import defpackage.crz;
import defpackage.csz;
import defpackage.ctz;
import defpackage.cw0;
import defpackage.cxz;
import defpackage.cy20;
import defpackage.d200;
import defpackage.d6e;
import defpackage.d7x;
import defpackage.da2;
import defpackage.db00;
import defpackage.dcs;
import defpackage.dgh;
import defpackage.dl20;
import defpackage.dlt;
import defpackage.dm00;
import defpackage.dnj;
import defpackage.dof;
import defpackage.dol;
import defpackage.dp5;
import defpackage.dpe;
import defpackage.dpu;
import defpackage.dpz;
import defpackage.dqz;
import defpackage.drq;
import defpackage.drz;
import defpackage.dsz;
import defpackage.dtz;
import defpackage.dyz;
import defpackage.e3e;
import defpackage.e400;
import defpackage.e6x;
import defpackage.e78;
import defpackage.e99;
import defpackage.eaz;
import defpackage.egz;
import defpackage.eh0;
import defpackage.eh4;
import defpackage.el20;
import defpackage.elt;
import defpackage.em00;
import defpackage.emz;
import defpackage.ene;
import defpackage.eqz;
import defpackage.erz;
import defpackage.esz;
import defpackage.etz;
import defpackage.euz;
import defpackage.f0m;
import defpackage.f2i;
import defpackage.f400;
import defpackage.f7w;
import defpackage.fbu;
import defpackage.fen;
import defpackage.fet;
import defpackage.fhu;
import defpackage.fin;
import defpackage.flt;
import defpackage.fos;
import defpackage.fpz;
import defpackage.fqz;
import defpackage.frq;
import defpackage.frz;
import defpackage.fs6;
import defpackage.fsz;
import defpackage.ftg;
import defpackage.fuz;
import defpackage.fvz;
import defpackage.fx7;
import defpackage.g1s;
import defpackage.g5t;
import defpackage.g7;
import defpackage.gc2;
import defpackage.gd0;
import defpackage.gdt;
import defpackage.gh5;
import defpackage.glt;
import defpackage.gn;
import defpackage.gqz;
import defpackage.grq;
import defpackage.gsz;
import defpackage.guz;
import defpackage.gvv;
import defpackage.gvz;
import defpackage.gw0;
import defpackage.h000;
import defpackage.h4o;
import defpackage.h7x;
import defpackage.h7z;
import defpackage.har;
import defpackage.hbw;
import defpackage.hc4;
import defpackage.hi8;
import defpackage.hlt;
import defpackage.hm00;
import defpackage.hm2;
import defpackage.hpz;
import defpackage.hqz;
import defpackage.hsz;
import defpackage.huz;
import defpackage.hvw;
import defpackage.hz0;
import defpackage.i0t;
import defpackage.ice;
import defpackage.ier;
import defpackage.il0;
import defpackage.ilt;
import defpackage.im00;
import defpackage.imz;
import defpackage.io6;
import defpackage.ipz;
import defpackage.iqz;
import defpackage.irq;
import defpackage.irz;
import defpackage.ist;
import defpackage.isz;
import defpackage.iw0;
import defpackage.ixr;
import defpackage.iz4;
import defpackage.j3h;
import defpackage.j400;
import defpackage.j4r;
import defpackage.jc4;
import defpackage.jiu;
import defpackage.jkz;
import defpackage.jlt;
import defpackage.jlz;
import defpackage.jm00;
import defpackage.jmz;
import defpackage.jnu;
import defpackage.jp20;
import defpackage.jpz;
import defpackage.jqz;
import defpackage.jrq;
import defpackage.jrz;
import defpackage.jsz;
import defpackage.juz;
import defpackage.jxm;
import defpackage.jxw;
import defpackage.jz4;
import defpackage.jzd;
import defpackage.k400;
import defpackage.k530;
import defpackage.k7i;
import defpackage.ke8;
import defpackage.khl;
import defpackage.kj00;
import defpackage.kl0;
import defpackage.klt;
import defpackage.klz;
import defpackage.kmz;
import defpackage.kp0;
import defpackage.kpz;
import defpackage.kqz;
import defpackage.kro;
import defpackage.krz;
import defpackage.ksz;
import defpackage.kuz;
import defpackage.kyt;
import defpackage.kzz;
import defpackage.l400;
import defpackage.l8i;
import defpackage.laz;
import defpackage.lce;
import defpackage.le8;
import defpackage.lhy;
import defpackage.lit;
import defpackage.lj4;
import defpackage.llt;
import defpackage.llz;
import defpackage.lmz;
import defpackage.ln1;
import defpackage.lpz;
import defpackage.lqq;
import defpackage.lqz;
import defpackage.lrz;
import defpackage.lsz;
import defpackage.ltl;
import defpackage.ltt;
import defpackage.luz;
import defpackage.lvw;
import defpackage.lyt;
import defpackage.m200;
import defpackage.m4w;
import defpackage.m7i;
import defpackage.mjz;
import defpackage.ml6;
import defpackage.mlt;
import defpackage.mlw;
import defpackage.mlz;
import defpackage.mm0;
import defpackage.mmz;
import defpackage.mnw;
import defpackage.moz;
import defpackage.mpz;
import defpackage.mqz;
import defpackage.mrz;
import defpackage.msz;
import defpackage.mux;
import defpackage.muz;
import defpackage.myh;
import defpackage.myt;
import defpackage.n100;
import defpackage.n400;
import defpackage.n500;
import defpackage.n7x;
import defpackage.nc00;
import defpackage.ngr;
import defpackage.nhn;
import defpackage.nk3;
import defpackage.nlt;
import defpackage.nlz;
import defpackage.nn1;
import defpackage.np1;
import defpackage.npz;
import defpackage.nqz;
import defpackage.nrz;
import defpackage.nst;
import defpackage.nsz;
import defpackage.nuz;
import defpackage.nz5;
import defpackage.o1d;
import defpackage.o200;
import defpackage.o500;
import defpackage.oa1;
import defpackage.oc00;
import defpackage.ofy;
import defpackage.ojz;
import defpackage.okz;
import defpackage.ol0;
import defpackage.ol00;
import defpackage.olt;
import defpackage.olw;
import defpackage.olz;
import defpackage.oo9;
import defpackage.op0;
import defpackage.opz;
import defpackage.oqz;
import defpackage.orz;
import defpackage.osz;
import defpackage.ouz;
import defpackage.p28;
import defpackage.p2y;
import defpackage.p300;
import defpackage.p45;
import defpackage.p8b;
import defpackage.p9b;
import defpackage.phd;
import defpackage.pjz;
import defpackage.plt;
import defpackage.plz;
import defpackage.pn5;
import defpackage.po;
import defpackage.ppz;
import defpackage.pqz;
import defpackage.prz;
import defpackage.psz;
import defpackage.pw5;
import defpackage.q06;
import defpackage.q2j;
import defpackage.q400;
import defpackage.q5z;
import defpackage.q810;
import defpackage.qbz;
import defpackage.qc00;
import defpackage.qen;
import defpackage.qjz;
import defpackage.qkd;
import defpackage.qkz;
import defpackage.ql00;
import defpackage.qlo;
import defpackage.qlt;
import defpackage.qpz;
import defpackage.qqz;
import defpackage.qri;
import defpackage.qrz;
import defpackage.qs00;
import defpackage.qsz;
import defpackage.qtz;
import defpackage.quz;
import defpackage.qxa;
import defpackage.r01;
import defpackage.r2v;
import defpackage.r500;
import defpackage.r7s;
import defpackage.rjz;
import defpackage.rlt;
import defpackage.rm;
import defpackage.rpz;
import defpackage.rqz;
import defpackage.rrz;
import defpackage.rsz;
import defpackage.ruw;
import defpackage.s0o;
import defpackage.s130;
import defpackage.s2v;
import defpackage.s300;
import defpackage.s39;
import defpackage.s3x;
import defpackage.s4c;
import defpackage.s500;
import defpackage.s600;
import defpackage.s9;
import defpackage.s900;
import defpackage.s9j;
import defpackage.s9w;
import defpackage.sb60;
import defpackage.sc00;
import defpackage.sey;
import defpackage.sfs;
import defpackage.sgm;
import defpackage.shj;
import defpackage.si0;
import defpackage.sjz;
import defpackage.sno;
import defpackage.snz;
import defpackage.spz;
import defpackage.sqz;
import defpackage.srz;
import defpackage.ssz;
import defpackage.stt;
import defpackage.stz;
import defpackage.sv0;
import defpackage.sw0;
import defpackage.swz;
import defpackage.szi;
import defpackage.szr;
import defpackage.t2v;
import defpackage.t500;
import defpackage.t5a;
import defpackage.tfj;
import defpackage.tjz;
import defpackage.tnz;
import defpackage.tos;
import defpackage.tpz;
import defpackage.tqz;
import defpackage.trz;
import defpackage.tsz;
import defpackage.ttz;
import defpackage.tvu;
import defpackage.u;
import defpackage.u500;
import defpackage.u600;
import defpackage.u8h;
import defpackage.uj;
import defpackage.ujz;
import defpackage.ukf;
import defpackage.ult;
import defpackage.un5;
import defpackage.un8;
import defpackage.unz;
import defpackage.uo;
import defpackage.uos;
import defpackage.upz;
import defpackage.uq50;
import defpackage.uqz;
import defpackage.urz;
import defpackage.usz;
import defpackage.utz;
import defpackage.uv0;
import defpackage.ux0;
import defpackage.v2y;
import defpackage.v30;
import defpackage.v500;
import defpackage.v93;
import defpackage.vbh;
import defpackage.vf3;
import defpackage.vge;
import defpackage.vjv;
import defpackage.vjz;
import defpackage.vlf;
import defpackage.vlv;
import defpackage.vnz;
import defpackage.vof;
import defpackage.vpn;
import defpackage.vpz;
import defpackage.vqz;
import defpackage.vrz;
import defpackage.vsz;
import defpackage.vx20;
import defpackage.vyx;
import defpackage.vz7;
import defpackage.w200;
import defpackage.w500;
import defpackage.w7i;
import defpackage.w8b;
import defpackage.wbl;
import defpackage.wc1;
import defpackage.wj;
import defpackage.wjz;
import defpackage.wk3;
import defpackage.wlt;
import defpackage.wmj;
import defpackage.wn0;
import defpackage.woz;
import defpackage.wpz;
import defpackage.wqz;
import defpackage.wrz;
import defpackage.ws10;
import defpackage.wsz;
import defpackage.wtz;
import defpackage.wyz;
import defpackage.wzz;
import defpackage.x120;
import defpackage.x500;
import defpackage.xck;
import defpackage.xh6;
import defpackage.xib;
import defpackage.xj;
import defpackage.xk3;
import defpackage.xpz;
import defpackage.xqz;
import defpackage.xrz;
import defpackage.xsz;
import defpackage.xtz;
import defpackage.xvh;
import defpackage.xy9;
import defpackage.xyb;
import defpackage.xzz;
import defpackage.y100;
import defpackage.y1x;
import defpackage.y50;
import defpackage.y500;
import defpackage.y5z;
import defpackage.y92;
import defpackage.yd5;
import defpackage.yg8;
import defpackage.yg9;
import defpackage.yj;
import defpackage.ykg;
import defpackage.yll;
import defpackage.ylx;
import defpackage.yn0;
import defpackage.ypz;
import defpackage.yqz;
import defpackage.yrz;
import defpackage.ys00;
import defpackage.ysz;
import defpackage.ytz;
import defpackage.yuf;
import defpackage.ywz;
import defpackage.yz0;
import defpackage.z100;
import defpackage.z13;
import defpackage.z1c;
import defpackage.z32;
import defpackage.z500;
import defpackage.zd00;
import defpackage.zg3;
import defpackage.zlv;
import defpackage.zn2;
import defpackage.zpz;
import defpackage.zqz;
import defpackage.zrz;
import defpackage.zsz;
import defpackage.zti;
import io.netty.handler.codec.http.HttpConstants;
import java.time.DayOfWeek;
import java.time.Month;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\n²\u0006\f\u0010\u0007\u001a\u00020\u00068\nX\u008a\u0084\u0002²\u0006\f\u0010\t\u001a\u00020\b8\nX\u008a\u0084\u0002"}, d2 = {"Lcom/qazaqtour/qazaqtour/ui/trail/TrailDetailsFragment;", "Lcom/qazaqtour/qazaqtour/BaseTrailPhotoUploadFragment;", "Lkj00;", "<init>", "()V", "wtz", "Llxm;", "networkConstraintTier", "Lkit;", "state", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class TrailDetailsFragment extends Hilt_TrailDetailsFragment implements kj00 {
    public r7s A;
    public final g7 A1;
    public baw B;
    public final g7 B1;
    public t5a C;
    public final g7 C1;
    public el20 D;
    public final g7 D1;
    public vyx E;
    public final g7 E1;
    public ftg F;
    public final g7 F1;
    public kzz G;
    public final g7 G1;
    public vge H;
    public final g7 H1;
    public pw5 I;
    public fx7 I1;
    public jiu J;
    public final g7 J1;
    public ykg K;
    public final g7 K1;
    public cl00 L;
    public xyb L1;
    public aqu M;
    public da2 M1;
    public hm2 N;
    public har N1;
    public hi8 O;
    public dpe O1;
    public lce P;
    public ys00 P1;
    public akz Q;
    public final g7 Q1;
    public ene R;
    public ftg R1;
    public q810 S;
    public mlw S1;
    public u8h T;
    public final v2y T1;
    public p9b U;
    public final g7 U1;
    public lj4 V;
    public final sb60 V1;
    public final g7 W1;
    public final v2y X;
    public final g7 X1;
    public final g7 Y1;
    public final v2y Z;
    public final g7 Z1;
    public final g7 a2;
    public final g7 b2;
    public final g7 c2;
    public final g7 d2;
    public final g7 e2;
    public final g7 f2;
    public vz7 g2;
    public final g7 h2;
    public final g7 i1;
    public final g7 i2;
    public final g7 j2;
    public cmt k2;
    public final g7 l2;
    public final yj m2;
    public final yj n2;
    public final yj o2;
    public final yj p2;
    public final yj q2;
    public final yj r2;
    public final yj s2;
    public final yj t2;
    public final zn2 u2;
    public dol v2;
    public q06 w2;
    public laz x2;
    public final g7 y1;
    public h000 y2;
    public final g7 z1;
    public final xvh z2;
    public static final /* synthetic */ dgh[] B2 = {new khl(TrailDetailsFragment.class, "binding", "getBinding()Lcom/qazaqtour/databinding/FragmentTrailDetailBinding;", 0)};
    public static final wtz A2 = new wtz();
    public final v2y W = myh.b(new qtz(this, 18));
    public final al5 Y = new al5();

    /* JADX WARN: Multi-variable type inference failed */
    public TrailDetailsFragment() {
        byte b = 2;
        this.X = myh.b(new qtz(this, b));
        byte b2 = 5;
        this.Z = myh.b(new qtz(this, b2));
        byte b3 = 6;
        qtz qtzVar = new qtz(this, b3);
        byte b4 = 9;
        luz luzVar = new luz(this, b4);
        f2i f2iVar = f2i.NONE;
        byte b5 = 3;
        xvh xvhVarA = myh.a(f2iVar, new muz(luzVar, b5));
        uos uosVar = tos.a;
        byte b6 = 7;
        byte b7 = 8;
        this.i1 = new g7(uosVar.b(n500.class), new nuz(xvhVarA, b6), new kuz(this, xvhVarA, (byte) 14), new muz(qtzVar, xvhVarA, b7));
        qtz qtzVar2 = new qtz(this, b6);
        xvh xvhVarA2 = myh.a(f2iVar, new muz(new luz(this, (byte) 20), (byte) 17));
        byte b8 = 0;
        this.y1 = new g7(uosVar.b(fs6.class), new nuz(xvhVarA2, (byte) 26), qtzVar2, new ouz(xvhVarA2, b8));
        byte b9 = 4;
        xvh xvhVarA3 = myh.a(f2iVar, new dcs((Object) new luz(this, b9), (byte) 28));
        this.z1 = new g7(uosVar.b(n7x.class), new gvv(xvhVarA3, (byte) 25), new kuz(this, xvhVarA3, b7), new gvv(xvhVarA3, (byte) 26));
        xvh xvhVarA4 = myh.a(f2iVar, new muz(new luz(this, b7), b8));
        this.A1 = new g7(uosVar.b(rm.class), new gvv(xvhVarA4, (byte) 27), new kuz(this, xvhVarA4, b4), new gvv(xvhVarA4, (byte) 28));
        byte b10 = 10;
        final byte b11 = 1;
        xvh xvhVarA5 = myh.a(f2iVar, new muz(new luz(this, b10), b11));
        this.B1 = new g7(uosVar.b(xck.class), new gvv(xvhVarA5, (byte) 29), new kuz(this, xvhVarA5, b10), new nuz(xvhVarA5, b8));
        byte b12 = 11;
        xvh xvhVarA6 = myh.a(f2iVar, new muz(new luz(this, b12), b));
        this.C1 = new g7(uosVar.b(j4r.class), new nuz(xvhVarA6, b11), new kuz(this, xvhVarA6, b12), new nuz(xvhVarA6, b));
        byte b13 = 12;
        xvh xvhVarA7 = myh.a(f2iVar, new muz(new luz(this, b13), b9));
        this.D1 = new g7(uosVar.b(bv.class), new nuz(xvhVarA7, b5), new kuz(this, xvhVarA7, b13), new nuz(xvhVarA7, b9));
        byte b14 = HttpConstants.CR;
        xvh xvhVarA8 = myh.a(f2iVar, new muz(new luz(this, b14), b2));
        this.E1 = new g7(uosVar.b(wlt.class), new nuz(xvhVarA8, b2), new kuz(this, xvhVarA8, b14), new nuz(xvhVarA8, b3));
        qtz qtzVar3 = new qtz(this, b7);
        xvh xvhVarA9 = myh.a(f2iVar, new muz(new luz(this, (byte) 14), b3));
        ceh cehVarB = uosVar.b(blv.class);
        nuz nuzVar = new nuz(xvhVarA9, b7);
        byte b15 = 9;
        this.F1 = new g7(cehVarB, nuzVar, qtzVar3, new nuz(xvhVarA9, b15));
        qtz qtzVar4 = new qtz(this, b15);
        byte b16 = 15;
        xvh xvhVarA10 = myh.a(f2iVar, new muz(new luz(this, b16), (byte) 7));
        this.G1 = new g7(uosVar.b(vjv.class), new nuz(xvhVarA10, b10), qtzVar4, new nuz(xvhVarA10, b12));
        qtz qtzVar5 = new qtz(this, b10);
        xvh xvhVarA11 = myh.a(f2iVar, new muz(new luz(this, (byte) 16), (byte) 9));
        this.H1 = new g7(uosVar.b(nz5.class), new nuz(xvhVarA11, b13), qtzVar5, new nuz(xvhVarA11, b14));
        byte b17 = 0;
        this.J1 = p45.z(this, uosVar.b(q5z.class), new huz(this, b17), new juz(this, this, b17));
        xvh xvhVarA12 = myh.a(f2iVar, new muz(new luz(this, (byte) 17), b10));
        this.K1 = new g7(uosVar.b(nst.class), new nuz(xvhVarA12, (byte) 14), new kuz(this, xvhVarA12, b16), new nuz(xvhVarA12, b16));
        xvh xvhVarA13 = myh.a(f2iVar, new muz(new luz(this, (byte) 18), b12));
        this.Q1 = new g7(uosVar.b(vof.class), new nuz(xvhVarA13, (byte) 16), new kuz(this, xvhVarA13, (byte) 16), new nuz(xvhVarA13, (byte) 17));
        this.T1 = myh.b(new qtz(this, b12));
        qtz qtzVar6 = new qtz(this, b13);
        byte b18 = 19;
        xvh xvhVarA14 = myh.a(f2iVar, new muz(new luz(this, b18), b13));
        this.U1 = new g7(uosVar.b(snz.class), new nuz(xvhVarA14, (byte) 18), new kuz(this, xvhVarA14, (byte) 17), new muz(qtzVar6, xvhVarA14, b14));
        this.V1 = new sb60((byte) 15);
        qtz qtzVar7 = new qtz(this, b18);
        byte b19 = 21;
        xvh xvhVarA15 = myh.a(f2iVar, new muz(new luz(this, b19), (byte) 14));
        this.W1 = new g7(uosVar.b(ukf.class), new nuz(xvhVarA15, b18), new kuz(this, xvhVarA15, (byte) 18), new muz(qtzVar7, xvhVarA15, b16));
        byte b20 = 22;
        xvh xvhVarA16 = myh.a(f2iVar, new muz(new luz(this, b20), (byte) 16));
        this.X1 = new g7(uosVar.b(d7x.class), new nuz(xvhVarA16, (byte) 20), new kuz(this, xvhVarA16, b18), new nuz(xvhVarA16, b19));
        xvh xvhVarA17 = myh.a(f2iVar, new muz(new luz(this, (byte) 23), (byte) 18));
        this.Y1 = new g7(uosVar.b(c6z.class), new nuz(xvhVarA17, b20), new kuz(this, xvhVarA17, (byte) 20), new nuz(xvhVarA17, (byte) 23));
        xvh xvhVarA18 = myh.a(f2iVar, new muz(new luz(this, (byte) 24), b18));
        this.Z1 = new g7(uosVar.b(qkz.class), new nuz(xvhVarA18, (byte) 24), new kuz(this, xvhVarA18, b19), new nuz(xvhVarA18, (byte) 25));
        xvh xvhVarA19 = myh.a(f2iVar, new muz(new luz(this, (byte) 25), (byte) 20));
        this.a2 = new g7(uosVar.b(mux.class), new nuz(xvhVarA19, (byte) 27), new kuz(this, xvhVarA19, b20), new nuz(xvhVarA19, (byte) 28));
        qtz qtzVar8 = new qtz(this, (byte) 20);
        xvh xvhVarA20 = myh.a(f2iVar, new muz(new luz(this, (byte) 26), b19));
        byte b21 = 0;
        this.b2 = new g7(uosVar.b(anj.class), new nuz(xvhVarA20, (byte) 29), new kuz(this, xvhVarA20, b21), new muz(qtzVar8, xvhVarA20, b20));
        xvh xvhVarA21 = myh.a(f2iVar, new dcs(new luz(this, b21), b19));
        this.c2 = new g7(uosVar.b(imz.class), new gvv(xvhVarA21, b13), new kuz(this, xvhVarA21, b11), new gvv(xvhVarA21, b14));
        xvh xvhVarA22 = myh.a(f2iVar, new dcs(new luz(this, b11), b20));
        ceh cehVarB2 = uosVar.b(fvz.class);
        gvv gvvVar = new gvv(xvhVarA22, (byte) 14);
        gvv gvvVar2 = new gvv(xvhVarA22, b16);
        byte b22 = 2;
        this.d2 = new g7(cehVarB2, gvvVar, new kuz(this, xvhVarA22, b22), gvvVar2);
        xvh xvhVarA23 = myh.a(f2iVar, new dcs((Object) new luz(this, b22), (byte) 23));
        byte b23 = 3;
        this.e2 = new g7(uosVar.b(cm00.class), new gvv(xvhVarA23, (byte) 16), new kuz(this, xvhVarA23, b23), new gvv(xvhVarA23, (byte) 17));
        xvh xvhVarA24 = myh.a(f2iVar, new dcs((Object) new luz(this, b23), (byte) 24));
        this.f2 = new g7(uosVar.b(w200.class), new gvv(xvhVarA24, (byte) 18), new kuz(this, xvhVarA24, (byte) 4), new gvv(xvhVarA24, b18));
        this.h2 = p45.z(this, uosVar.b(ist.class), new huz(this, b11), new juz(this, this, b11));
        qtz qtzVar9 = new qtz(this, b11);
        xvh xvhVarA25 = myh.a(f2iVar, new dcs((Object) new luz(this, (byte) 5), (byte) 25));
        this.i2 = new g7(uosVar.b(stt.class), new gvv(xvhVarA25, (byte) 20), new kuz(this, xvhVarA25, (byte) 5), new dcs(qtzVar9, xvhVarA25));
        xvh xvhVarA26 = myh.a(f2iVar, new dcs((Object) new luz(this, (byte) 6), (byte) 27));
        this.j2 = new g7(uosVar.b(drq.class), new gvv(xvhVarA26, b19), new kuz(this, xvhVarA26, (byte) 6), new gvv(xvhVarA26, b20));
        xvh xvhVarA27 = myh.a(f2iVar, new dcs((Object) new luz(this, (byte) 7), (byte) 29));
        this.l2 = new g7(uosVar.b(s600.class), new gvv(xvhVarA27, (byte) 23), new kuz(this, xvhVarA27, (byte) 7), new gvv(xvhVarA27, (byte) 24));
        wj wjVar = new wj(false);
        final Object[] objArr = 0 == true ? 1 : 0;
        yj yjVarRegisterForActivityResult = registerForActivityResult(wjVar, new uj(this) { // from class: rtz
            public final /* synthetic */ TrailDetailsFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                Continuation continuation = null;
                switch (objArr) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        wtz wtzVar = TrailDetailsFragment.A2;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        TrailDetailsFragment trailDetailsFragment = this.c;
                        if (zBooleanValue) {
                            n500 n500VarY0 = trailDetailsFragment.y0();
                            ln1.f0(a930.G(n500VarY0), null, null, new wc1(n500VarY0, continuation, (byte) 17), 3);
                        } else if (!trailDetailsFragment.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            qtz qtzVar10 = new qtz(trailDetailsFragment, HttpConstants.CR);
                            e3z e3zVar = new e3z((byte) 19);
                            xh xhVar = new xh("PermissionDialog", trailDetailsFragment, new gsn((byte) 28), new sxn(1, PermissionDialog.v, lwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$Text;)Lcom/qazaqtour/infra/permissions/android/PermissionDialog;", 0, (byte) 26), new j6f(qtzVar10, e3zVar, (byte) 2));
                            String string = trailDetailsFragment.getString(R.string.permission_prompt_allow_files_title);
                            string.getClass();
                            String string2 = trailDetailsFragment.getString(R.string.permission_prompt_allow_files_description);
                            string2.getClass();
                            xhVar.I(new vyr(string, string2, trailDetailsFragment.getString(R.string.permission_prompt_never_mind), 4));
                        }
                        break;
                    default:
                        ActivityResult activityResult = (ActivityResult) obj;
                        wtz wtzVar2 = TrailDetailsFragment.A2;
                        activityResult.getClass();
                        if (activityResult.b == -1) {
                            e6x e6xVar = this.c.y0().J;
                            e6xVar.m(null, o500.a((o500) e6xVar.getValue(), null, false, false, true, 14335));
                        }
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult.getClass();
        this.m2 = yjVarRegisterForActivityResult;
        yj yjVarRegisterForActivityResult2 = registerForActivityResult(new xj(b11), new uj(this) { // from class: rtz
            public final /* synthetic */ TrailDetailsFragment c;

            {
                this.c = this;
            }

            @Override // defpackage.uj
            public final void a(Object obj) {
                Continuation continuation = null;
                switch (b11) {
                    case 0:
                        Boolean bool = (Boolean) obj;
                        wtz wtzVar = TrailDetailsFragment.A2;
                        bool.getClass();
                        boolean zBooleanValue = bool.booleanValue();
                        TrailDetailsFragment trailDetailsFragment = this.c;
                        if (zBooleanValue) {
                            n500 n500VarY0 = trailDetailsFragment.y0();
                            ln1.f0(a930.G(n500VarY0), null, null, new wc1(n500VarY0, continuation, (byte) 17), 3);
                        } else if (!trailDetailsFragment.shouldShowRequestPermissionRationale("android.permission.WRITE_EXTERNAL_STORAGE")) {
                            qtz qtzVar10 = new qtz(trailDetailsFragment, HttpConstants.CR);
                            e3z e3zVar = new e3z((byte) 19);
                            xh xhVar = new xh("PermissionDialog", trailDetailsFragment, new gsn((byte) 28), new sxn(1, PermissionDialog.v, lwp.class, "newInstance", "newInstance(Lcom/qazaqtour/qazaqtour/permissions/RationaleDialogContent$Text;)Lcom/qazaqtour/infra/permissions/android/PermissionDialog;", 0, (byte) 26), new j6f(qtzVar10, e3zVar, (byte) 2));
                            String string = trailDetailsFragment.getString(R.string.permission_prompt_allow_files_title);
                            string.getClass();
                            String string2 = trailDetailsFragment.getString(R.string.permission_prompt_allow_files_description);
                            string2.getClass();
                            xhVar.I(new vyr(string, string2, trailDetailsFragment.getString(R.string.permission_prompt_never_mind), 4));
                        }
                        break;
                    default:
                        ActivityResult activityResult = (ActivityResult) obj;
                        wtz wtzVar2 = TrailDetailsFragment.A2;
                        activityResult.getClass();
                        if (activityResult.b == -1) {
                            e6x e6xVar = this.c.y0().J;
                            e6xVar.m(null, o500.a((o500) e6xVar.getValue(), null, false, false, true, 14335));
                        }
                        break;
                }
            }
        });
        yjVarRegisterForActivityResult2.getClass();
        this.n2 = yjVarRegisterForActivityResult2;
        this.o2 = q2j.U(this, new stz(this, (byte) 0));
        this.p2 = q2j.U(this, new stz(this, b11));
        this.q2 = q2j.U(this, new stz(this, (byte) 2));
        this.r2 = q2j.U(this, new stz(this, (byte) 3));
        byte b24 = 4;
        this.s2 = q2j.U(this, new stz(this, b24));
        this.t2 = q2j.U(this, new stz(this, (byte) 5));
        this.u2 = e78.h(this);
        this.z2 = myh.a(f2iVar, new qtz(this, b24));
    }

    public static void N0(TrailDetailsFragment trailDetailsFragment, nc00 nc00Var, sc00 sc00Var, mm0 mm0Var, int i) {
        qc00 qc00VarA;
        if ((i & 2) != 0) {
            sc00Var = sc00.Unknown;
        }
        ftg ftgVarU0 = trailDetailsFragment.u0();
        vnz vnzVar = (vnz) trailDetailsFragment.w0().m.b.getValue();
        if (vnzVar != null) {
            if (vnzVar instanceof unz) {
                oc00 oc00Var = qc00.Companion;
                int i2 = ((unz) vnzVar).a.b.a;
                oc00Var.getClass();
                qc00VarA = oc00.a(i2);
            } else if (vnzVar instanceof tnz) {
                qc00VarA = qc00.Unknown;
            }
            long jV0 = trailDetailsFragment.v0();
            nc00Var.getClass();
            qc00VarA.getClass();
            sc00Var.getClass();
            ((hz0) ftgVarU0.c).b(new d200(nc00Var.toAnalyticsEnum(), qc00VarA.toAnalyticsEnum(), sc00Var.toAnalyticsEnum(), jV0));
            trailDetailsFragment.U0(new NavigatorAction$RequestSheetAtState(f7w.MidExpanded), null, null, mm0Var);
            return;
        }
        k530.a();
    }

    public static void S0(TrailDetailsFragment trailDetailsFragment, qc00 qc00Var, MapIdentifier mapIdentifier, sw0 sw0Var, int i) {
        qc00 qc00Var2 = (i & 1) != 0 ? qc00.Unknown : qc00Var;
        sw0 sw0Var2 = (i & 4) != 0 ? sw0.TrailDetailsPage : sw0Var;
        int i2 = xtz.a[qc00Var2.ordinal()];
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        ukf ukfVarP0 = trailDetailsFragment.p0();
        long jV0 = trailDetailsFragment.v0();
        sw0Var2.getClass();
        ftg ftgVar = ukfVarP0.e;
        ftgVar.getClass();
        ((hz0) ftgVar.c).b(new u600(Boolean.valueOf(z), qc00Var2.toAnalyticsEnum(), sw0Var2, jV0));
        da2 da2Var = trailDetailsFragment.M1;
        if (da2Var == null) {
            Intrinsics.l("downloadUseCase");
            throw null;
        }
        q qVarRequireActivity = trailDetailsFragment.requireActivity();
        qVarRequireActivity.getClass();
        y supportFragmentManager = trailDetailsFragment.requireActivity().getSupportFragmentManager();
        supportFragmentManager.getClass();
        da2Var.a(mapIdentifier, qVarRequireActivity, supportFragmentManager, trailDetailsFragment, new yuf(trailDetailsFragment, (byte) 25), new UpsellTrigger.Feature.PaywallWithParams.TrailPageDownloadCta(trailDetailsFragment.v0()), new au1((byte) 5), (320 & 128) != 0 ? new y92((byte) 1) : new ylx(1, trailDetailsFragment, TrailDetailsFragment.class, "launchBackpackingDownloadUpsell", "launchBackpackingDownloadUpsell(Ljava/lang/Long;)V", 0, (byte) 20));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v11 */
    /* JADX WARN: Type inference failed for: r4v12 */
    /* JADX WARN: Type inference failed for: r4v8 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.Throwable] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [nlz] */
    /* JADX WARN: Type inference failed for: r7v5 */
    public final void A0(plz plzVar) {
        ?? r4;
        vge vgeVar = this.H;
        if (vgeVar == null) {
            Intrinsics.l("handleTrailActionUseCase");
            throw null;
        }
        tfj tfjVar = (tfj) vgeVar.e;
        cl00 cl00Var = this.L;
        if (cl00Var == null) {
            Intrinsics.l("trailSourceUseCase");
            throw null;
        }
        g1s g1sVar = cl00Var.g;
        w7i w7iVarB = vbh.B(getLifecycle());
        j3h j3hVar = new j3h((Object) this, (byte) 20);
        tfj.b(tfjVar, "HandleTrailActionUC", "Handling action " + plzVar, null, 12);
        if (plzVar instanceof klz) {
            klz klzVar = (klz) plzVar;
            s9 s9Var = (s9) vgeVar.c;
            s9Var.getClass();
            ws10 ws10Var = s9Var.a.k;
            ws10Var.getClass();
            if (ws10Var.t()) {
                ln1.f0(w7iVarB, null, null, new yz0(g1sVar, klzVar, vgeVar, j3hVar, null, (byte) 4), 3);
            } else {
                tfj.b(tfjVar, "HandleTrailActionUC", "Skipping action " + klzVar + " due to user not being authenticated", null, 12);
            }
            r4 = 0;
        } else if ((plzVar instanceof olz) || (plzVar instanceof mlz)) {
            Continuation continuation = null;
            ln1.f0(w7iVarB, null, null, new z1c((Object) g1sVar, (Object) j3hVar, (Object) vgeVar, continuation, (byte) 17), 3);
            r4 = continuation;
        } else {
            r4 = 0;
            if (!(plzVar instanceof llz)) {
                k530.a();
                return;
            }
        }
        ?? r7 = plzVar instanceof nlz ? (nlz) plzVar : r4;
        if (r7 != 0) {
            hi8 hi8Var = this.O;
            if (hi8Var == null) {
                Intrinsics.l("deepLinkAnalyticsLogger");
                throw r4;
            }
            Long lValueOf = Long.valueOf(v0());
            boolean zB = r7.b();
            aw0 aw0VarA = r7.a();
            hz0 hz0Var = hi8Var.a;
            Boolean boolValueOf = Boolean.valueOf(zB);
            if (aw0VarA == null) {
                aw0VarA = aw0.Unknown;
            }
            hz0Var.b(new s130(boolValueOf, lValueOf, aw0VarA));
        }
    }

    public final void B0(uqz uqzVar) {
        Object value;
        Object value2;
        Object s2vVar;
        if (uqzVar instanceof sqz) {
            y0().U.l(null);
            return;
        }
        if (!(uqzVar instanceof tqz)) {
            if (!(uqzVar instanceof rqz)) {
                k530.a();
                return;
            }
            e6x e6xVar = p0().q;
            do {
                value = e6xVar.getValue();
            } while (!e6xVar.k(value, r2v.a));
            return;
        }
        if (szi.X(((o500) y0().K.b.getValue()).c).b) {
            ukf ukfVarP0 = p0();
            sb60 sb60Var = ukfVarP0.c;
            if (((Boolean) ukfVarP0.s.getValue()).booleanValue()) {
                e6x e6xVar2 = ukfVarP0.q;
                do {
                    value2 = e6xVar2.getValue();
                    s2vVar = (t2v) value2;
                    if (!(s2vVar instanceof s2v)) {
                        s2vVar = new s2v(s9j.S((List) ((g1s) sb60Var.h).b.getValue()), new bpy(R.string.reviews_search_filter_search_bar_hint), (String) ((g1s) sb60Var.d).b.getValue());
                    }
                } while (!e6xVar2.k(value2, s2vVar));
            }
        }
    }

    public final void C0(erz erzVar) {
        Intent intentT;
        if (erzVar instanceof drz) {
            fvz fvzVarQ0 = q0();
            long jV0 = v0();
            if (fvzVarQ0.i.isEmpty()) {
                return;
            }
            lmz lmzVar = fvzVarQ0.g;
            List list = fvzVarQ0.i;
            ArrayList arrayList = new ArrayList(jz4.q(10, list));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((s900) it.next()).a.getValue());
            }
            lmzVar.getClass();
            lmzVar.a.b(new gvz(arrayList.size(), arrayList, jV0));
            return;
        }
        Continuation continuation = null;
        if (erzVar instanceof xqz) {
            xqz xqzVar = (xqz) erzVar;
            q0().B6(xqzVar.a, v0());
            String str = xqzVar.b;
            Long l = xqzVar.c;
            if (l != null) {
                int i = GuideActivity.C;
                Context contextRequireContext = requireContext();
                contextRequireContext.getClass();
                intentT = fos.t(l.longValue(), contextRequireContext, null);
            } else {
                int i2 = GuideActivity.C;
                Context contextRequireContext2 = requireContext();
                contextRequireContext2.getClass();
                str.getClass();
                Intent intent = new Intent(contextRequireContext2, (Class<?>) GuideActivity.class);
                Bundle bundle = new Bundle();
                bundle.putString("SlugKey", str);
                intent.putExtras(bundle);
                intentT = intent;
            }
            startActivity(intentT);
            return;
        }
        if (erzVar instanceof yqz) {
            q0().B6(((yqz) erzVar).a, v0());
            D0();
            return;
        }
        if (erzVar instanceof crz) {
            q0().B6(((crz) erzVar).a, v0());
            e6x e6xVar = y0().U;
            e6xVar.getClass();
            e6xVar.m(null, n100.a);
            return;
        }
        byte b = 3;
        if (erzVar instanceof zqz) {
            q0().B6(((zqz) erzVar).a, v0());
            l8i viewLifecycleOwner = getViewLifecycleOwner();
            viewLifecycleOwner.getClass();
            ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new ytz(b, this, continuation), 3);
            return;
        }
        if (erzVar.equals(brz.a)) {
            l8i viewLifecycleOwner2 = getViewLifecycleOwner();
            viewLifecycleOwner2.getClass();
            ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new ytz((byte) 4, this, continuation), 3);
        } else {
            if (!(erzVar instanceof arz)) {
                k530.a();
                return;
            }
            q0().B6(((arz) erzVar).a, v0());
            l8i viewLifecycleOwner3 = getViewLifecycleOwner();
            viewLifecycleOwner3.getClass();
            ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new ytz((byte) 5, this, continuation), 3);
        }
    }

    public final void D0() {
        Object value;
        anj anjVarR0 = r0();
        xib xibVar = anjVarR0.i;
        long j = anjVarR0.l;
        Continuation continuation = null;
        xibVar.a.b(new hc4(3, null, Long.valueOf(j), null));
        ws10 ws10Var = anjVarR0.h.a.k;
        ws10Var.getClass();
        if (ws10Var.s()) {
            dl20 dl20Var = anjVarR0.c;
            dl20Var.getClass();
            qxa qxaVar = dl20Var.c;
            wmj wmjVar = wmj.a;
            if (qxaVar != null) {
                ((p8b) qxaVar).b(wmjVar);
            }
            ln1.f0(a930.G(dl20Var), null, null, new qs00((Object) dl20Var, (Object) wmjVar, continuation, (byte) 29), 3);
            return;
        }
        b6x b6xVar = anjVarR0.d;
        b6xVar.getClass();
        e6x e6xVar = b6xVar.c;
        do {
            value = e6xVar.getValue();
            ((dnj) b6xVar.U4()).getClass();
        } while (!e6xVar.k(value, dnj.c(anjVarR0.U4(), false, false, true, null, null, 27)));
        xibVar.a.b(new jc4(null, Long.valueOf(j), 1));
    }

    public final void E0(mrz mrzVar) {
        n500 n500VarY0 = y0();
        long j = mrzVar.a;
        dyz dyzVar = dyz.PermitInfoTab;
        dyzVar.getClass();
        ln1.f0(a930.G(n500VarY0), null, null, new wc1((Object) n500VarY0, j, (Object) dyzVar, (Continuation) null, (byte) 18), 3);
    }

    public final void F0(rrz rrzVar) {
        boolean z = rrzVar instanceof prz;
        if (!z && !(rrzVar instanceof orz)) {
            if (rrzVar instanceof qrz) {
                O0(new lsz(new isz(((qrz) rrzVar).a)));
                return;
            } else {
                k530.a();
                return;
            }
        }
        prz przVar = z ? (prz) rrzVar : null;
        Long lValueOf = przVar != null ? Long.valueOf(przVar.a) : null;
        prz przVar2 = z ? (prz) rrzVar : null;
        lqq lqqVar = przVar2 != null ? przVar2.b : null;
        ftg ftgVarU0 = u0();
        kp0 kp0Var = z ? kp0.TrailCardLinkBelowRouteCard : kp0.TrailCardOverflowLinkBelowRouteCard;
        long jV0 = v0();
        kp0Var.getClass();
        ((hz0) ftgVarU0.c).b(new kro(null, null, null, null, null, null, null, null, null, null, null, null, kp0Var, lValueOf, op0.TrailPage, lqqVar != null ? shj.Y(lqqVar) : null, null, String.valueOf(jV0), 13762559));
        U0(null, null, lValueOf, mm0.TrailDetails);
    }

    public final void G0(asz aszVar) {
        Continuation continuation = null;
        if (aszVar instanceof xrz) {
            O0(rqz.a);
            n500 n500VarY0 = y0();
            ln1.f0(a930.G(n500VarY0), null, null, new n400(n500VarY0, v0(), continuation, (byte) 0), 3);
            return;
        }
        if (aszVar instanceof zrz) {
            ((e6x) p0().d.c).m(null, ((zrz) aszVar).a);
            return;
        }
        if (aszVar instanceof wrz) {
            sb60 sb60Var = p0().d;
            ((e6x) sb60Var.e).l(((g1s) sb60Var.d).b.getValue());
            n500 n500VarY1 = y0();
            long jV0 = v0();
            n500VarY1.k.a(jV0, zg3.Reviews);
            ln1.f0(a930.G(n500VarY1), null, null, new n400(n500VarY1, jV0, continuation, (byte) 1), 3);
            return;
        }
        if (!(aszVar instanceof yrz)) {
            k530.a();
            return;
        }
        boolean z = ((yrz) aszVar).a;
        ukf ukfVarP0 = p0();
        long jV1 = v0();
        if (z) {
            ukfVarP0.f.a.b(new ltt(jV1));
        }
        if (z) {
            n500 n500VarY2 = y0();
            ln1.f0(a930.G(n500VarY2), null, null, new e400((byte) 1, n500VarY2, continuation), 3);
        }
    }

    public final void H0(fsz fszVar) {
        Continuation continuation = null;
        if (!(fszVar instanceof esz)) {
            if (fszVar instanceof bsz) {
                bv bvVarN0 = n0();
                po poVar = ((bsz) fszVar).a;
                gd0 gd0Var = gd0.TrailReviews;
                gd0Var.getClass();
                ftg ftgVar = bvVarN0.e;
                String str = poVar.a;
                String str2 = poVar.b;
                Long l = poVar.c;
                ftgVar.getClass();
                ((hz0) ftgVar.c).b(new ao(str, str2, l, gd0Var));
                return;
            }
            if (fszVar.equals(csz.a)) {
                bv bvVarN1 = n0();
                gd0 gd0Var2 = gd0.TrailReviews;
                gd0Var2.getClass();
                ftg ftgVar2 = bvVarN1.e;
                ftgVar2.getClass();
                ((hz0) ftgVar2.c).b(new uo(gd0Var2));
                return;
            }
            if (!(fszVar instanceof dsz)) {
                k530.a();
                return;
            }
            bv bvVarN2 = n0();
            po poVar2 = ((dsz) fszVar).a;
            gd0 gd0Var3 = gd0.TrailReviews;
            gd0Var3.getClass();
            ftg ftgVar3 = bvVarN2.e;
            String str3 = poVar2.a;
            String str4 = poVar2.b;
            Long l2 = poVar2.c;
            ftgVar3.getClass();
            ((hz0) ftgVar3.c).b(new i0t(str3, str4, l2, gd0Var3));
            baw bawVar = this.B;
            if (bawVar == null) {
                Intrinsics.l("showUpsellUseCase");
                throw null;
            }
            q qVarRequireActivity = requireActivity();
            qVarRequireActivity.getClass();
            ((car) bawVar).c(qVarRequireActivity, UpsellTrigger.Feature.Paywall.TDPAdUpsellButton, null);
            return;
        }
        wlt wltVar = (wlt) this.E1.getValue();
        mlt mltVar = ((esz) fszVar).a;
        cl20 cl20Var = wltVar.i;
        byte b = 6;
        if (mltVar instanceof elt) {
            elt eltVar = (elt) mltVar;
            if (eltVar instanceof blt) {
                cl20Var.b(new rlt(new ngr(wltVar, (blt) eltVar, (byte) 14)));
                return;
            }
            if (eltVar instanceof clt) {
                clt cltVar = (clt) eltVar;
                cl20Var.b(new nlt(cltVar.a, cltVar.b, cltVar.c, cltVar.d));
                return;
            }
            if (!(eltVar instanceof dlt)) {
                k530.a();
                return;
            }
            dlt dltVar = (dlt) eltVar;
            long j = dltVar.b;
            c06.b((c06) wltVar.c.c, j, null, 6);
            wltVar.d.b(new xh6(String.valueOf(dltVar.a), ar0.Review, String.valueOf(j), dltVar.c));
            cl20Var.b(ult.a);
            cl20Var.b(qlt.a);
            return;
        }
        if (mltVar instanceof hlt) {
            hlt hltVar = (hlt) mltVar;
            if (hltVar instanceof glt) {
                glt gltVar = (glt) hltVar;
                cl20Var.b(new plt(gltVar.a, gltVar.b));
                return;
            } else if (hltVar instanceof flt) {
                cl20Var.b(new olt(((flt) hltVar).a));
                return;
            } else {
                k530.a();
                return;
            }
        }
        if (mltVar instanceof klt) {
            ln1.f0(a930.G(wltVar), null, null, new g5t((Object) wltVar, mltVar, continuation, (byte) 5), 3);
            return;
        }
        if (mltVar instanceof jlt) {
            wltVar.g.J0(((jlt) mltVar).b, a930.G(wltVar), new sfs(1, wltVar, wlt.class, "displayFollowingSnackbar", "displayFollowingSnackbar(Lcom/qazaqtour/reviews/ui/connections/FollowSnackbarMessage;)V", 0, (byte) 18));
            return;
        }
        if (mltVar instanceof alt) {
            ln1.f0(a930.G(wltVar), null, null, new g5t((Object) wltVar, mltVar, continuation, (byte) 4), 3);
        } else if (mltVar instanceof llt) {
            ln1.f0(a930.G(wltVar), null, null, new g5t(wltVar, (llt) mltVar, continuation, b), 3);
        } else {
            if (mltVar.equals(ilt.a)) {
                return;
            }
            k530.a();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void I0(rsz rszVar) {
        Long lValueOf;
        Object[] objArr = 0;
        if (rszVar instanceof msz) {
            d7x d7xVarT0 = t0();
            boolean z = ((msz) rszVar).a;
            e6x e6xVar = d7xVarT0.i;
            e6xVar.getClass();
            e6xVar.m(null, e99.a);
            if (z) {
                d7xVarT0.e.a.b(new lyt(false, d7xVarT0.g));
                return;
            }
            return;
        }
        if (rszVar instanceof qsz) {
            d7x d7xVarT1 = t0();
            if (((qsz) rszVar).a) {
                d7xVarT1.e.a.b(new lyt(true, d7xVarT1.g));
                return;
            }
            return;
        }
        if (rszVar instanceof psz) {
            d7x d7xVarT2 = t0();
            ln1.f0(a930.G(d7xVarT2), null, null, new wc1(d7xVarT2, objArr == true ? 1 : 0, (byte) 15), 3);
            return;
        }
        boolean z2 = rszVar instanceof nsz;
        if (!z2 && !(rszVar instanceof osz)) {
            k530.a();
            return;
        }
        y50 y50VarA = t0().d.a();
        t0();
        jrq jrqVar = (jrq) ((drq) this.j2.getValue()).e.b.getValue();
        if (jrqVar != null) {
            if (jrqVar instanceof irq) {
                lValueOf = Long.valueOf(((irq) jrqVar).b);
            } else if ((jrqVar instanceof grq) || (jrqVar instanceof frq)) {
                lValueOf = null;
            }
            O0(new lsz(new ksz(y50VarA, z2, lValueOf != null ? Long.valueOf(Math.min(10L, lValueOf.longValue())) : null)));
            return;
        }
        k530.a();
    }

    public final void J0(pqz pqzVar) {
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        viewLifecycleOwner.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new sey((Object) this, (Object) pqzVar, (Continuation) null, (byte) 17), 3);
    }

    public final void K0() {
        n500 n500VarY0 = y0();
        e6x e6xVar = n500VarY0.U;
        e6xVar.getClass();
        e6xVar.m(null, n100.a);
        ln1.f0(a930.G(n500VarY0), null, null, new ywz((byte) 8, n500VarY0, null), 3);
    }

    public final void L0(boolean z) {
        ((a4y) this.Z.getValue()).d();
        R0(v0(), z);
        r01.e("Trail Details", getActivity());
        r01.d(s39.z("Trail Details View"), null);
        w0().u.g();
    }

    public final void M0() {
        Object next;
        dol dolVar;
        y0().H6();
        dol dolVar2 = this.v2;
        if (dolVar2 == null) {
            Intrinsics.l("navController");
            throw null;
        }
        TrailDetailsFragment trailDetailsFragment = dolVar2.b.o() != null ? this : null;
        if (trailDetailsFragment == null) {
            o1d o1dVar = new o1d(zlv.h(vlv.e(getParentFragment(), new ttz((byte) 1)), hbw.k));
            do {
                if (!o1dVar.hasNext()) {
                    next = null;
                    break;
                }
                next = o1dVar.next();
                dolVar = ((TrailDetailsFragment) next).v2;
                if (dolVar == null) {
                    Intrinsics.l("navController");
                    throw null;
                }
            } while (dolVar.b.o() == null);
            trailDetailsFragment = (TrailDetailsFragment) next;
        }
        if (trailDetailsFragment != null) {
            dol dolVar3 = trailDetailsFragment.v2;
            if (dolVar3 == null) {
                Intrinsics.l("navController");
                throw null;
            }
            dolVar3.e();
            trailDetailsFragment.R0(trailDetailsFragment.v0(), false);
            return;
        }
        q activity = getActivity();
        if (activity != null) {
            y supportFragmentManager = activity.getSupportFragmentManager();
            supportFragmentManager.getClass();
            if (supportFragmentManager.K() > 0) {
                supportFragmentManager.X();
            } else {
                activity.finish();
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v0, types: [kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r8v21 */
    public final void O0(etz etzVar) {
        List list;
        dof dofVar;
        il0 il0Var;
        Object value;
        Object value2;
        ch0 ch0Var;
        Object value3;
        Object objC;
        Object value4;
        Object objC2;
        Object value5;
        Object objC3;
        ao0 ao0Var;
        iw0 iw0Var;
        gw0 gw0Var;
        sv0 sv0Var;
        ao0 ao0Var2;
        cw0 cw0Var;
        s9w s9wVar;
        at0 at0Var;
        if (etzVar instanceof srz) {
            j4r j4rVar = (j4r) this.C1.getValue();
            long jV0 = v0();
            srz srzVar = (srz) etzVar;
            qc00 qc00Var = srzVar.c;
            jxw jxwVar = new jxw(0, this, TrailDetailsFragment.class, "displayConnectivityRequiredMessage", "displayConnectivityRequiredMessage()V", 0, (byte) 24);
            qc00Var.getClass();
            ftg ftgVar = j4rVar.f;
            qkd qkdVar = new qkd(qc00Var.toAnalyticsEnum(), null, si0.TrailDetails, Long.valueOf(jV0), 38);
            ftgVar.getClass();
            ((hz0) ftgVar.c).b(qkdVar);
            if (!Intrinsics.f(j4rVar.g.a(), jxm.c)) {
                jxwVar.invoke();
                return;
            }
            String str = srzVar.a;
            String str2 = srzVar.b;
            Context contextRequireContext = requireContext();
            long jV1 = v0();
            str.getClass();
            str2.getClass();
            if (contextRequireContext != null) {
                int i = FullscreenActivity.f;
                e3e e3eVar = new e3e(jV1, str, str2);
                Intent intent = new Intent(contextRequireContext, (Class<?>) FullscreenActivity.class);
                intent.putExtra("FullscreenDestinationKey", e3eVar);
                contextRequireContext.startActivity(intent);
            }
            Unit unit = Unit.a;
            return;
        }
        boolean z = etzVar instanceof usz;
        g7 g7Var = this.Y1;
        if (z) {
            c6z c6zVar = (c6z) g7Var.getValue();
            long jV2 = v0();
            usz uszVar = (usz) etzVar;
            b6z b6zVar = uszVar.a;
            b6z b6zVar2 = uszVar.b;
            lmz lmzVar = c6zVar.c;
            lmzVar.getClass();
            lmzVar.a.b(new cpz(lmz.b(b6zVar2), lmz.b(b6zVar), jV2));
            return;
        }
        if (etzVar instanceof tsz) {
            c6z c6zVar2 = (c6z) g7Var.getValue();
            long jV3 = v0();
            b6z b6zVar3 = ((tsz) etzVar).a;
            lmz lmzVar2 = c6zVar2.c;
            switch (mmz.a[b6zVar3.ordinal()]) {
                case 1:
                    s9wVar = s9w.SecondDescription;
                    break;
                case 2:
                    s9wVar = s9w.Contact;
                    break;
                case 3:
                    s9wVar = s9w.Facilities;
                    break;
                case 4:
                    s9wVar = s9w.GettingThere;
                    break;
                case 5:
                    s9wVar = s9w.Tips;
                    break;
                case 6:
                    s9wVar = s9w.Accessibility;
                    break;
                default:
                    k530.a();
                    return;
            }
            lmzVar2.getClass();
            s9wVar.getClass();
            hz0 hz0Var = lmzVar2.a;
            switch (kmz.a[s9wVar.ordinal()]) {
                case 1:
                    at0Var = at0.Overview;
                    break;
                case 2:
                    at0Var = at0.TrailDetailsDescription;
                    break;
                case 3:
                    at0Var = at0.Contact;
                    break;
                case 4:
                    at0Var = at0.Facilities;
                    break;
                case 5:
                    at0Var = at0.GettingThere;
                    break;
                case 6:
                    at0Var = at0.Tips;
                    break;
                case 7:
                    at0Var = at0.Unknown;
                    break;
                default:
                    k530.a();
                    return;
            }
            hz0Var.b(new z100(at0Var, jV3));
            return;
        }
        byte b = 6;
        aof aofVar = 0;
        sv0 sv0Var2 = null;
        if (etzVar instanceof frz) {
            N0(this, nc00.Inset, null, mm0.ExploreCardMapThumbnail, 6);
            return;
        }
        byte b2 = 24;
        byte b3 = 3;
        if (etzVar instanceof ssz) {
            if (((ssz) etzVar).a) {
                d7x d7xVarT0 = t0();
                ln1.f0(a930.G(d7xVarT0), null, null, new sno(d7xVarT0, aofVar, b2), 3);
            }
            N0(this, nc00.BelowFoldRouteCard, sc00.StaticMap, mm0.TrailDetails, 4);
            return;
        }
        byte b4 = 2;
        boolean z2 = false;
        byte b5 = 1;
        if (etzVar instanceof lpz) {
            qkz qkzVar = (qkz) this.Z1.getValue();
            wjz wjzVar = ((lpz) etzVar).a;
            long j = qkzVar.l;
            p8b p8bVar = qkzVar.j;
            if (wjzVar instanceof rjz) {
                int i2 = ((rjz) wjzVar).a;
                e6x e6xVar = qkzVar.o;
                Integer numValueOf = Integer.valueOf(i2);
                e6xVar.getClass();
                e6xVar.m(null, numValueOf);
                p8bVar.getClass();
                switch (i2) {
                    case 0:
                        cw0Var = cw0.CurrentDay;
                        break;
                    case 1:
                        cw0Var = cw0.DaysAfter1;
                        break;
                    case 2:
                        cw0Var = cw0.DaysAfter2;
                        break;
                    case 3:
                        cw0Var = cw0.DaysAfter3;
                        break;
                    case 4:
                        cw0Var = cw0.DaysAfter4;
                        break;
                    case 5:
                        cw0Var = cw0.DaysAfter5;
                        break;
                    case 6:
                        cw0Var = cw0.DaysAfter6;
                        break;
                    case 7:
                        cw0Var = cw0.DaysAfter7;
                        break;
                    default:
                        cw0Var = cw0.Unknown;
                        break;
                }
                p8bVar.a.b(new woz(cw0Var, Long.valueOf(j)));
                return;
            }
            if (wjzVar instanceof vjz) {
                vjz vjzVar = (vjz) wjzVar;
                qkzVar.j.d(qkzVar.l, mjz.CtaTapped, vjzVar.a, uv0.WeatherMap, ((dp5) qkzVar.q.b.getValue()).b instanceof un5);
                ln1.f0(a930.G(qkzVar), null, null, new okz(qkzVar, vjzVar, aofVar, b5), 3);
                return;
            }
            if (wjzVar instanceof sjz) {
                gdt gdtVar = ((sjz) wjzVar).a;
                p8bVar.getClass();
                hz0 hz0Var2 = p8bVar.a;
                yn0 yn0Var = yn0.TrailConditionsCard;
                int i3 = egz.f[gdtVar.ordinal()];
                if (i3 == 1) {
                    ao0Var2 = ao0.GeneralError;
                } else {
                    if (i3 != 2) {
                        k530.a();
                        return;
                    }
                    ao0Var2 = ao0.NoService;
                }
                hz0Var2.b(new fen(wn0.Retry, yn0Var, ao0Var2, Long.valueOf(j), 1));
                qkzVar.n.g();
                return;
            }
            if (!(wjzVar instanceof qjz)) {
                if (wjzVar instanceof ujz) {
                    ln1.f0(a930.G(qkzVar), null, null, new jkz(b5, qkzVar, aofVar), 3);
                    return;
                } else if (wjzVar instanceof tjz) {
                    ln1.f0(a930.G(qkzVar), null, null, new jkz(z2 ? 1 : 0, qkzVar, aofVar), 3);
                    return;
                } else {
                    k530.a();
                    return;
                }
            }
            qjz qjzVar = (qjz) wjzVar;
            if (!(qjzVar instanceof ojz)) {
                if (!(qjzVar instanceof pjz)) {
                    k530.a();
                    return;
                }
                gdt gdtVar2 = ((pjz) qjzVar).a;
                p8bVar.getClass();
                hz0 hz0Var3 = p8bVar.a;
                yn0 yn0Var2 = yn0.TrailConditionsCard;
                int i4 = egz.f[gdtVar2.ordinal()];
                if (i4 == 1) {
                    ao0Var = ao0.GeneralError;
                } else {
                    if (i4 != 2) {
                        k530.a();
                        return;
                    }
                    ao0Var = ao0.NoService;
                }
                hz0Var3.b(new qen(yn0Var2, ao0Var, null, 9));
                return;
            }
            ojz ojzVar = (ojz) qjzVar;
            vx20 vx20Var = ojzVar.a;
            Integer num = ojzVar.c;
            pn5 pn5Var = ojzVar.b;
            cy20 cy20Var = ojzVar.d;
            hz0 hz0Var4 = p8bVar.a;
            boolean z3 = vx20Var != null;
            if (vx20Var != null) {
                switch (egz.c[vx20Var.ordinal()]) {
                    case 1:
                        sv0Var = sv0.SomeMosquitoActivity;
                        break;
                    case 2:
                        sv0Var = sv0.HighMosquitoActivity;
                        break;
                    case 3:
                        sv0Var = sv0.PeakMosquitoActivity;
                        break;
                    case 4:
                    case 5:
                    case 6:
                        sv0Var = sv0.PoorAirQuality;
                        break;
                    case 7:
                    case 8:
                    case 9:
                        sv0Var = sv0.ExcessiveHeat;
                        break;
                    case 10:
                    case 11:
                    case 12:
                        sv0Var = sv0.HeavySnowfall;
                        break;
                    case 13:
                    case 14:
                    case 15:
                        sv0Var = sv0.HighWinds;
                        break;
                    case 16:
                        sv0Var = sv0.SevereThunderstorms;
                        break;
                    default:
                        k530.a();
                        return;
                }
                sv0Var2 = sv0Var;
            }
            sv0 sv0Var3 = sv0Var2;
            long jIntValue = num != null ? num.intValue() : 0L;
            int i5 = pn5Var == null ? -1 : egz.a[pn5Var.ordinal()];
            if (i5 != 1) {
                iw0Var = i5 != 2 ? iw0.Unknown : iw0.Ugc;
            } else {
                iw0Var = iw0.RelatedReviews;
            }
            iw0 iw0Var2 = iw0Var;
            switch (cy20Var != null ? egz.b[cy20Var.ordinal()] : -1) {
                case 1:
                    gw0Var = gw0.Dry;
                    break;
                case 2:
                    gw0Var = gw0.Muddy;
                    break;
                case 3:
                    gw0Var = gw0.MuddyAndIcy;
                    break;
                case 4:
                    gw0Var = gw0.DryAndDusty;
                    break;
                case 5:
                    gw0Var = gw0.Snowy;
                    break;
                case 6:
                    gw0Var = gw0.SnowyAndIcy;
                    break;
                case 7:
                    gw0Var = gw0.Icy;
                    break;
                default:
                    gw0Var = gw0.Unknown;
                    break;
            }
            hz0Var4.b(new moz(sv0Var3, z3, jIntValue, iw0Var2, gw0Var, j));
            return;
        }
        if (etzVar instanceof btz) {
            btz btzVar = (btz) etzVar;
            if (btzVar instanceof ysz) {
                cm00 cm00VarZ0 = z0();
                em00 em00Var = ((ysz) btzVar).a;
                jm00 jm00VarB6 = cm00VarZ0.U4();
                hm00 hm00Var = jm00VarB6 instanceof hm00 ? (hm00) jm00VarB6 : null;
                if (hm00Var == null) {
                    return;
                }
                em00 em00Var2 = hm00Var.d;
                cm00VarZ0.c.I4(new zd00(em00Var, cm00VarZ0, b));
                ol00 ol00Var = cm00VarZ0.g;
                long j2 = cm00VarZ0.k;
                ux0 ux0VarD6 = cm00.D6(em00Var2);
                ux0 ux0VarD7 = cm00.D6(em00Var);
                ol00Var.getClass();
                ux0VarD6.getClass();
                ux0VarD7.getClass();
                ol00Var.a.b(new u500(ux0VarD6, ux0VarD7, j2));
                return;
            }
            if (btzVar instanceof wsz) {
                cm00 cm00VarZ1 = z0();
                int i6 = ((wsz) btzVar).a;
                long j3 = cm00VarZ1.k;
                ol00 ol00Var2 = cm00VarZ1.g;
                b6x b6xVar = cm00VarZ1.c;
                jm00 jm00VarB7 = cm00VarZ1.U4();
                hm00 hm00Var2 = jm00VarB7 instanceof hm00 ? (hm00) jm00VarB7 : null;
                if (hm00Var2 == null) {
                    return;
                }
                int i7 = am00.a[hm00Var2.d.ordinal()];
                if (i7 == 1) {
                    dm00 dm00VarF0 = szi.f0(hm00Var2.f, i6);
                    b6xVar.getClass();
                    e6x e6xVar2 = b6xVar.c;
                    do {
                        value4 = e6xVar2.getValue();
                        objC2 = (jm00) b6xVar.U4();
                        objC2.getClass();
                        hm00 hm00Var3 = objC2 instanceof hm00 ? (hm00) objC2 : null;
                        if (hm00Var3 != null) {
                            objC2 = hm00.c(hm00Var3, null, null, dm00VarF0, null, 111);
                        }
                    } while (!e6xVar2.k(value4, objC2));
                    ol00Var2.a.b(new v500(j3, ol00.b(dm00VarF0.e + 6)));
                    return;
                }
                if (i7 != 2) {
                    k530.a();
                    return;
                }
                dm00 dm00VarF1 = szi.f0(hm00Var2.g, i6);
                b6xVar.getClass();
                e6x e6xVar3 = b6xVar.c;
                do {
                    value5 = e6xVar3.getValue();
                    objC3 = (jm00) b6xVar.U4();
                    objC3.getClass();
                    hm00 hm00Var4 = objC3 instanceof hm00 ? (hm00) objC3 : null;
                    if (hm00Var4 != null) {
                        objC3 = hm00.c(hm00Var4, null, null, null, dm00VarF1, 95);
                    }
                } while (!e6xVar3.k(value5, objC3));
                Month monthOf = Month.of(dm00VarF1.e + 1);
                monthOf.getClass();
                ol00Var2.getClass();
                ol00Var2.a.b(new w500(j3, ol00.c(monthOf)));
                return;
            }
            if (!(btzVar instanceof xsz)) {
                if (!(btzVar instanceof atz)) {
                    if (!(btzVar instanceof zsz)) {
                        k530.a();
                        return;
                    }
                    cm00 cm00VarZ2 = z0();
                    if (cm00VarZ2.U4() instanceof im00) {
                        gc2 gc2Var = cm00VarZ2.o;
                        gc2Var.getClass();
                        if (gc2Var.a) {
                            return;
                        }
                        cm00VarZ2.g.a.b(new r500(cm00VarZ2.k));
                        Unit unit2 = Unit.a;
                        gc2Var.a = true;
                        return;
                    }
                    return;
                }
                cm00 cm00VarZ3 = z0();
                jm00 jm00VarB8 = cm00VarZ3.U4();
                hm00 hm00Var5 = jm00VarB8 instanceof hm00 ? (hm00) jm00VarB8 : null;
                if (hm00Var5 == null) {
                    return;
                }
                le8 le8Var = hm00Var5.e;
                ql00 ql00Var = (ql00) CollectionsKt.W(le8Var instanceof ke8 ? ((ke8) le8Var).b : 0, cm00VarZ3.m);
                DayOfWeek dayOfWeek = ql00Var != null ? ql00Var.a : null;
                int i8 = hm00Var5.f.e + 6;
                Month monthOf2 = Month.of(hm00Var5.g.e + 1);
                if (dayOfWeek != null) {
                    ol00 ol00Var3 = cm00VarZ3.g;
                    long j4 = cm00VarZ3.k;
                    ux0 ux0VarD8 = cm00.D6(hm00Var5.d);
                    monthOf2.getClass();
                    ol00Var3.getClass();
                    ux0VarD8.getClass();
                    ol00Var3.a.b(new y500(ol00.a(dayOfWeek), ux0VarD8, ol00.b(i8), ol00.c(monthOf2), j4));
                    return;
                }
                return;
            }
            cm00 cm00VarZ4 = z0();
            int i9 = ((xsz) btzVar).a;
            jm00 jm00VarB9 = cm00VarZ4.U4();
            hm00 hm00Var6 = jm00VarB9 instanceof hm00 ? (hm00) jm00VarB9 : null;
            if (hm00Var6 == null) {
                return;
            }
            le8 le8Var2 = hm00Var6.e;
            if (!(le8Var2 instanceof ke8)) {
                tfj.h(cm00VarZ4.h, "TrailVisitationsViewModel", d6e.i(cm00VarZ4.j, "onDaySelected ignored: day picker is not ready for trailId="), null, null, null, 28);
                return;
            }
            int iD = ixr.d(i9, 0, iz4.i(((ke8) le8Var2).a));
            jp20 jp20Var = cm00VarZ4.e;
            List list2 = cm00VarZ4.m;
            le8 le8Var3 = cm00VarZ4.l;
            jp20Var.getClass();
            le8 le8VarA = jp20.a(list2, iD, le8Var3);
            dm00 dm00Var = (dm00) CollectionsKt.W(iD, cm00VarZ4.n);
            dm00 dm00VarF2 = dm00Var != null ? szi.f0(dm00Var, hm00Var6.f.e) : new dm00(0, 63, null, null);
            ql00 ql00Var2 = (ql00) CollectionsKt.W(iD, cm00VarZ4.m);
            DayOfWeek dayOfWeek2 = ql00Var2 != null ? ql00Var2.a : null;
            b6x b6xVar2 = cm00VarZ4.c;
            b6xVar2.getClass();
            e6x e6xVar4 = b6xVar2.c;
            do {
                value3 = e6xVar4.getValue();
                objC = (jm00) b6xVar2.U4();
                objC.getClass();
                hm00 hm00Var7 = objC instanceof hm00 ? (hm00) objC : null;
                if (hm00Var7 != null) {
                    objC = hm00.c(hm00Var7, em00.Day, le8VarA, dm00VarF2, null, 99);
                }
            } while (!e6xVar4.k(value3, objC));
            cm00VarZ4.l = le8VarA;
            if (dayOfWeek2 != null) {
                ol00 ol00Var4 = cm00VarZ4.g;
                long j5 = cm00VarZ4.k;
                ol00Var4.getClass();
                ol00Var4.a.b(new t500(j5, ol00.a(dayOfWeek2)));
                return;
            }
            return;
        }
        boolean z4 = etzVar instanceof kpz;
        g7 g7Var2 = this.c2;
        if (z4) {
            imz imzVar = (imz) g7Var2.getValue();
            long jV4 = v0();
            int i10 = imzVar.e;
            if (i10 == 0) {
                return;
            }
            imzVar.d.a.b(new jmz(i10, jV4));
            return;
        }
        if (!(etzVar instanceof oqz)) {
            if (etzVar instanceof jpz) {
                bv bvVarN0 = n0();
                gd0 gd0Var = gd0.TrailDetails;
                gd0Var.getClass();
                ftg ftgVar2 = bvVarN0.e;
                ftgVar2.getClass();
                ((hz0) ftgVar2.c).b(new uo(gd0Var));
                return;
            }
            if (etzVar instanceof ipz) {
                po poVar = ((ipz) etzVar).a;
                bv bvVarN1 = n0();
                gd0 gd0Var2 = gd0.TrailDetails;
                gd0Var2.getClass();
                ftg ftgVar3 = bvVarN1.e;
                String str3 = poVar.a;
                String str4 = poVar.b;
                Long l = poVar.c;
                ftgVar3.getClass();
                ((hz0) ftgVar3.c).b(new i0t(str3, str4, l, gd0Var2));
                baw bawVar = this.B;
                if (bawVar == null) {
                    Intrinsics.l("showUpsellUseCase");
                    throw null;
                }
                q qVarRequireActivity = requireActivity();
                qVarRequireActivity.getClass();
                ((car) bawVar).c(qVarRequireActivity, UpsellTrigger.Feature.Paywall.TDPAdUpsellButton, null);
                return;
            }
            if (etzVar instanceof hpz) {
                bv bvVarN2 = n0();
                po poVar2 = ((hpz) etzVar).a;
                gd0 gd0Var3 = gd0.TrailDetails;
                gd0Var3.getClass();
                ftg ftgVar4 = bvVarN2.e;
                String str5 = poVar2.a;
                String str6 = poVar2.b;
                Long l2 = poVar2.c;
                ftgVar4.getClass();
                ((hz0) ftgVar4.c).b(new ao(str5, str6, l2, gd0Var3));
                return;
            }
            if (etzVar instanceof lsz) {
                n500 n500VarY0 = y0();
                qri qriVar = ((lsz) etzVar).a;
                long jV5 = v0();
                lmz lmzVar3 = n500VarY0.k;
                if (qriVar.equals(hsz.b)) {
                    lmzVar3.a.b(new bwz(jV5));
                } else if (qriVar.equals(gsz.b)) {
                    lmzVar3.a.b(new dpz(jV5));
                } else if (qriVar instanceof jsz) {
                    lmzVar3.a.b(new wzz(jV5, Boolean.valueOf(((jsz) qriVar).b)));
                } else if (qriVar instanceof ksz) {
                    ksz kszVar = (ksz) qriVar;
                    if (kszVar.c) {
                        lmzVar3.a.b(new kyt(jV5));
                    } else {
                        Long l3 = kszVar.d;
                        c00 c00Var = j400.a[kszVar.b.ordinal()] == 1 ? c00.Satellite : c00.QazaqTour;
                        lmzVar3.getClass();
                        c00Var.getClass();
                        hz0 hz0Var5 = lmzVar3.a;
                        int i11 = kmz.g[c00Var.ordinal()];
                        if (i11 == 1) {
                            il0Var = il0.QazaqTour;
                        } else if (i11 == 2) {
                            il0Var = il0.Satellite;
                        } else {
                            k530.a();
                        }
                        hz0Var5.b(new myt(il0Var, l3, jV5));
                    }
                } else if (qriVar instanceof isz) {
                    lmzVar3.a.b(new swz(Long.valueOf(((isz) qriVar).b), jV5));
                } else {
                    k530.a();
                }
                if ((qriVar instanceof jsz) && szi.X(((o500) y0().K.b.getValue()).c).a) {
                    x0().B6(v0());
                    return;
                }
                return;
            }
            boolean z5 = etzVar instanceof wqz;
            g7 g7Var3 = this.Q1;
            if (z5) {
                n500 n500VarY1 = y0();
                wqz wqzVar = (wqz) etzVar;
                int i12 = wqzVar.a;
                String str7 = wqzVar.b;
                n500VarY1.D = Integer.valueOf(i12);
                n500VarY1.E = str7;
                vof vofVar = (vof) g7Var3.getValue();
                long jV6 = v0();
                Object value6 = vofVar.k.getValue();
                aofVar = value6 instanceof aof ? (aof) value6 : 0;
                if (aofVar == 0 || (list = aofVar.a) == null || (dofVar = (dof) CollectionsKt.W(i12, list)) == null) {
                    return;
                }
                long j6 = dofVar.a;
                vofVar.e.a.b(new wyz(null, String.valueOf(j6), null, jV6, 13));
                vofVar.m.add(Long.valueOf(j6));
                return;
            }
            if (etzVar instanceof vsz) {
                l0();
                return;
            }
            if (etzVar instanceof vqz) {
                ((vof) g7Var3.getValue()).C6(v0());
                return;
            }
            if (etzVar instanceof trz) {
                w200 w200VarX0 = x0();
                long jV7 = v0();
                y1x y1xVar = w200VarX0.k;
                if (y1xVar != null) {
                    y1xVar.a(null);
                }
                w200VarX0.k = ln1.f0(a930.G(w200VarX0), w200VarX0.f, null, new z32((Object) w200VarX0, jV7, (Continuation) aofVar, (byte) 11), 2);
                return;
            }
            if (Intrinsics.f(etzVar, vrz.a)) {
                x0().B6(v0());
                return;
            }
            if (Intrinsics.f(etzVar, urz.a)) {
                n500 n500VarY2 = y0();
                n500VarY2.k.a.b(new y100(v0()));
                e6x e6xVar5 = n500VarY2.U;
                e6xVar5.getClass();
                e6xVar5.m(null, n100.a);
                return;
            }
            if (etzVar instanceof uqz) {
                B0((uqz) etzVar);
                return;
            }
            if (etzVar instanceof asz) {
                G0((asz) etzVar);
                return;
            }
            if (etzVar instanceof rsz) {
                I0((rsz) etzVar);
                return;
            }
            if (etzVar instanceof fsz) {
                H0((fsz) etzVar);
                return;
            }
            if (etzVar instanceof rrz) {
                F0((rrz) etzVar);
                return;
            }
            if (etzVar instanceof pqz) {
                J0((pqz) etzVar);
                return;
            }
            if (etzVar instanceof qqz) {
                K0();
                return;
            }
            if (etzVar instanceof erz) {
                C0((erz) etzVar);
                return;
            }
            if (etzVar instanceof dtz) {
                D0();
                return;
            }
            if (etzVar instanceof ctz) {
                r0().E6(sw0.TrailDetailsPageSpottyServiceBanner);
                return;
            }
            if (etzVar instanceof irz) {
                return;
            }
            if (etzVar instanceof lrz) {
                jiu jiuVar = this.J;
                if (jiuVar != null) {
                    jiuVar.a(new SaveToListItem(((lrz) etzVar).a, x120.Trail, 0L, 12), nn1.H(this));
                    return;
                } else {
                    Intrinsics.l("saveToListItemClickHandler");
                    throw null;
                }
            }
            if (etzVar instanceof jrz) {
                return;
            }
            if (etzVar instanceof mrz) {
                E0((mrz) etzVar);
                return;
            }
            if (Intrinsics.f(etzVar, nrz.a)) {
                Q0();
                return;
            } else if (Intrinsics.f(etzVar, krz.a)) {
                ((m4w) y0().d.g).a(Unit.a);
                return;
            } else {
                k530.a();
                return;
            }
        }
        oqz oqzVar = (oqz) etzVar;
        if (oqzVar instanceof rpz) {
            yg9 yg9Var = ((rpz) oqzVar).a;
            ukf ukfVarP0 = p0();
            long jV8 = v0();
            yg9Var.getClass();
            ukfVarP0.e.getClass();
            String strZ = s39.z("Trail Action");
            HashMap map = new HashMap();
            String strK = fbu.k("action_type", map, MapboxServices.DIRECTIONS, strZ);
            HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
            r01.d(strK, map2);
            try {
                Map mapB = r01.b(map2);
                wk3 wk3Var = r01.e;
                if (wk3Var != null) {
                    ((xk3) wk3Var).a(s39.z(strK), mapB);
                }
            } catch (Exception e) {
                defpackage.y.b("AnalyticsUtil", "Error logging braze event", e);
            }
            lmz lmzVar4 = ukfVarP0.f;
            lmzVar4.getClass();
            hz0 hz0Var6 = lmzVar4.a;
            int i13 = kmz.e[yg9Var.ordinal()];
            if (i13 == 1) {
                ch0Var = ch0.SubtitleLink;
            } else if (i13 == 2) {
                ch0Var = ch0.BelowFoldCta;
            } else {
                if (i13 != 3) {
                    k530.a();
                    return;
                }
                ch0Var = ch0.ActionBarIcon;
            }
            hz0Var6.b(new fpz(ch0Var, eh0.TrailDetails, jV8));
            n500 n500VarY3 = y0();
            ln1.f0(a930.G(n500VarY3), null, null, new lhy((Object) n500VarY3, (Continuation) aofVar, (byte) 10), 3);
            return;
        }
        if (oqzVar instanceof aqz) {
            n500 n500VarY4 = y0();
            ln1.f0(a930.G(n500VarY4), null, null, new k400(n500VarY4, null), 3);
            return;
        }
        byte b6 = 14;
        if (oqzVar instanceof qpz) {
            ln1.f0(vbh.B(getLifecycle()), null, null, new h7x(this, oqzVar, aofVar, b6), 3);
            return;
        }
        boolean z6 = oqzVar instanceof tpz;
        g7 g7Var4 = this.J1;
        if (z6) {
            ((hz0) p0().e.c).b(new fhu(null, null, Long.valueOf(v0()), ol0.Trail, null, null, kl0.Trail, null, 871));
            SaveToListItem saveToListItem = new SaveToListItem(v0(), x120.Trail, 0L, 4);
            jiu jiuVar2 = this.J;
            if (jiuVar2 == null) {
                Intrinsics.l("saveToListItemClickHandler");
                throw null;
            }
            jiuVar2.a(saveToListItem, nn1.H(this));
            ((q5z) g7Var4.getValue()).E6(a.c(Tooltip.TrailDetail.Save.INSTANCE));
            return;
        }
        byte b7 = 5;
        if (oqzVar instanceof fqz) {
            n500 n500VarY5 = y0();
            ln1.f0(a930.G(n500VarY5), null, null, new ywz(b7, n500VarY5, aofVar), 3);
            return;
        }
        if (oqzVar instanceof eqz) {
            n500 n500VarY6 = y0();
            ln1.f0(a930.G(n500VarY6), null, null, new l400(n500VarY6, null), 3);
            return;
        }
        if (oqzVar instanceof spz) {
            if (Build.VERSION.SDK_INT < 29 && szr.n(requireContext(), "android.permission.WRITE_EXTERNAL_STORAGE") != 0) {
                this.m2.a("android.permission.WRITE_EXTERNAL_STORAGE", null);
                return;
            } else {
                n500 n500VarY7 = y0();
                ln1.f0(a930.G(n500VarY7), null, null, new wc1(n500VarY7, aofVar, (byte) 17), 3);
                return;
            }
        }
        if (oqzVar instanceof xpz) {
            U0(NavigatorAction$StartOnLanding.b, null, null, mm0.TrailDetails);
            ((q5z) g7Var4.getValue()).E6(a.c(Tooltip.TrailDetail.MapCta.INSTANCE));
            return;
        }
        if (oqzVar instanceof wpz) {
            N0(this, nc00.FloatingCtaFooter, null, mm0.TrailDetails, 6);
            return;
        }
        if (oqzVar instanceof gqz) {
            ukf ukfVarP1 = p0();
            e6x e6xVar6 = ukfVarP1.l;
            do {
                value2 = e6xVar6.getValue();
            } while (!e6xVar6.k(value2, cxz.a((cxz) value2, true)));
            ukfVarP1.e.getClass();
            r01.d("Trail Share", null);
            String strZ2 = s39.z("Trail Action");
            HashMap map3 = new HashMap();
            String strK2 = fbu.k("action_type", map3, "share", strZ2);
            HashMap map4 = !map3.isEmpty() ? new HashMap(map3) : null;
            r01.d(strK2, map4);
            try {
                Map mapB2 = r01.b(map4);
                wk3 wk3Var2 = r01.e;
                if (wk3Var2 != null) {
                    ((xk3) wk3Var2).a(s39.z(strK2), mapB2);
                }
            } catch (Exception e2) {
                defpackage.y.b("AnalyticsUtil", "Error logging braze event", e2);
            }
            ln1.f0(nn1.H(this), null, null, new fuz(b5, this, aofVar), 3);
            return;
        }
        if (oqzVar instanceof vpz) {
            ((fs6) this.y1.getValue()).B6(new btf(v0()));
            return;
        }
        if (oqzVar instanceof upz) {
            upz upzVar = (upz) oqzVar;
            int i14 = upzVar.a;
            String str8 = upzVar.b;
            p0().f.a.b(new quz(v0()));
            ene eneVar = this.R;
            if (eneVar == null) {
                Intrinsics.l("getCurrentNetworkConstraintTierUseCase");
                throw null;
            }
            if (eneVar.a().a()) {
                return;
            }
            n500 n500VarY8 = y0();
            ln1.f0(a930.G(n500VarY8), n500VarY8.m, null, new q400(n500VarY8, i14, str8, null), 2);
            return;
        }
        if (oqzVar instanceof mpz) {
            M0();
            return;
        }
        if (oqzVar instanceof opz) {
            if (((opz) oqzVar).a) {
                y0().k.a.b(new bmz(Boolean.FALSE, null, v0()));
                e6x e6xVar7 = y0().J;
                e6xVar7.m(null, o500.a((o500) e6xVar7.getValue(), null, true, false, false, 16381));
                return;
            }
            stz stzVar = new stz(this, b6);
            stz stzVar2 = new stz(this, (byte) 15);
            v2y v2yVar = this.Z;
            v93 v93Var = ((a4y) v2yVar.getValue()).h;
            v93Var.getClass();
            nhn nhnVar = new nhn(new vf3(v93Var, b7), b3);
            cl00 cl00Var = this.L;
            if (cl00Var == null) {
                Intrinsics.l("trailSourceUseCase");
                throw null;
            }
            e78.e(ln1.A0(ln1.Q(new fin(ln1.I(nhnVar, cn1.j(new w8b(new vpn(new jnu(cl00Var.g, HttpConstants.CR), (byte) 21), b5), h.b)), new s3x(new y5z(stzVar, this, stzVar2, b3), (byte) 24))), "TrailDetailsFragment", "Error removing completed item", new qtz(this, b6)), this.Y);
            ((a4y) v2yVar.getValue()).d();
            return;
        }
        if (oqzVar instanceof ypz) {
            n500 n500VarY9 = y0();
            Uri uri = ((ypz) oqzVar).a;
            cl20 cl20Var = n500VarY9.G;
            n500VarY9.g.getClass();
            cl20Var.b(new p300(uri));
            return;
        }
        if ((oqzVar instanceof iqz) || (oqzVar instanceof hqz)) {
            n500 n500VarY10 = y0();
            long jV9 = v0();
            n500VarY10.k.a(jV9, zg3.Reviews);
            ln1.f0(a930.G(n500VarY10), null, null, new n400(n500VarY10, jV9, aofVar, (byte) 1), 3);
            return;
        }
        if (oqzVar instanceof jqz) {
            n500 n500VarY11 = y0();
            n500VarY11.k.a(v0(), zg3.Activities);
            FirebaseAnalytics firebaseAnalytics = r01.a;
            HashMap map5 = new HashMap();
            map5.put("action_type", "tracks");
            r01.d("Trail Action", map5);
            cl20 cl20Var2 = n500VarY11.G;
            n500VarY11.g.getClass();
            cl20Var2.b(s300.a);
            return;
        }
        if (oqzVar instanceof kqz) {
            y0().k.a.b(new m200(v0()));
            s0o s0oVar = this.r;
            if (s0oVar == null) {
                Intrinsics.l("offlineController");
                throw null;
            }
            if (!s0oVar.isConnected()) {
                U(null, getString(R.string.error_internet_connection_not_available), null);
                return;
            } else {
                int i15 = ReportIssueActivity.s;
                this.n2.a(zti.D(getActivity(), v0(), xy9.TRAIL), null);
                return;
            }
        }
        if (oqzVar instanceof dqz) {
            y0().k.a.b(new z500(Long.valueOf(v0())));
            n500 n500VarY12 = y0();
            ln1.f0(a930.G(n500VarY12), null, null, new e400(b4, n500VarY12, aofVar), 3);
            return;
        }
        if (oqzVar instanceof bqz) {
            n500 n500VarY13 = y0();
            ln1.f0(a930.G(n500VarY13), n500VarY13.m, null, new f400(n500VarY13, v0(), null), 2);
            return;
        }
        if (oqzVar instanceof npz) {
            y0().C6(v0(), true);
            return;
        }
        if (oqzVar instanceof ppz) {
            y0().C6(v0(), false);
            return;
        }
        if (oqzVar instanceof nqz) {
            cm00 cm00VarZ5 = z0();
            cm00VarZ5.g.a.b(new s500(cm00VarZ5.k));
            U0(NavigatorAction$StartOnLanding.b, qlo.HeatmapOverlay, null, mm0.TrailDetails);
            return;
        }
        if (oqzVar instanceof mqz) {
            cm00 cm00VarZ6 = z0();
            cm00VarZ6.g.a.b(new x500(cm00VarZ6.k));
            T0(UpsellTrigger.Feature.Paywall.TDPTrailVisitationCta);
            return;
        }
        if (!(oqzVar instanceof zpz)) {
            if (oqzVar instanceof lqz) {
                T0(UpsellTrigger.Generic.TdpLiteUpgradeGlobalBanner);
                return;
            } else if (oqzVar instanceof cqz) {
                T0(((cqz) oqzVar).a);
                return;
            } else {
                k530.a();
                return;
            }
        }
        imz imzVar2 = (imz) g7Var2.getValue();
        long jV10 = v0();
        int i16 = imzVar2.e;
        if (i16 != 0) {
            imzVar2.d.a.b(new emz(i16, jV10));
        }
        b6x b6xVar3 = imzVar2.c;
        b6xVar3.getClass();
        e6x e6xVar8 = b6xVar3.c;
        do {
            value = e6xVar8.getValue();
            ((jlz) b6xVar3.U4()).getClass();
        } while (!e6xVar8.k(value, jlz.c(imzVar2.U4(), null, true, null, 5)));
    }

    public final void P0(bpz bpzVar) {
        dol dolVar = this.v2;
        if (dolVar != null) {
            zti.Z(dolVar, bpzVar);
        } else {
            Intrinsics.l("navController");
            throw null;
        }
    }

    public final void Q0() {
        int i = QazaqTourSettingsActivity.t;
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        u8h u8hVar = this.T;
        if (u8hVar == null) {
            Intrinsics.l("json");
            throw null;
        }
        ltl ltlVar = new ltl(ier.Notifications);
        Intent intent = new Intent(contextRequireContext, (Class<?>) QazaqTourSettingsActivity.class);
        nn1.C(intent, u8hVar, ltlVar);
        startActivity(intent);
    }

    public final void R0(long j, boolean z) {
        cl00 cl00Var = this.L;
        Continuation continuation = null;
        if (cl00Var == null) {
            Intrinsics.l("trailSourceUseCase");
            throw null;
        }
        w7i w7iVarH = nn1.H(this);
        io6 io6Var = cl00Var.e;
        y1x y1xVar = cl00Var.k;
        if (y1xVar != null) {
            y1xVar.a(null);
        }
        y1x y1xVar2 = cl00Var.l;
        if (y1xVar2 != null) {
            y1xVar2.a(null);
        }
        if (z) {
            cl00Var.f.m(null, db00.a);
        }
        cl00Var.h.m(null, Boolean.TRUE);
        cl00Var.k = ln1.f0(w7iVarH, io6Var, null, new oa1((byte) 2, j, cl00Var, null, z), 2);
        s9 s9Var = cl00Var.c;
        s9Var.getClass();
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        if (ws10Var.t()) {
            cl00Var.l = ln1.f0(w7iVarH, io6Var, null, new dpu(cl00Var, continuation, (byte) 11), 2);
        } else {
            cl00Var.j.m(null, oo9.i);
        }
    }

    public final void T0(UpsellTrigger upsellTrigger) {
        yj yjVar;
        upsellTrigger.getClass();
        if (upsellTrigger == UpsellTrigger.Behavioral.DrivingDirectionsTapped) {
            yjVar = this.o2;
        } else if (upsellTrigger == UpsellTrigger.Feature.Paywall.TrailDetailsBackpackingBannerCta || upsellTrigger == UpsellTrigger.Feature.Paywall.CustomRouteEditorTrailPageCta) {
            yjVar = this.p2;
        } else if (upsellTrigger == UpsellTrigger.Feature.Paywall.SendToGarminCta) {
            yjVar = this.q2;
        } else if (upsellTrigger == UpsellTrigger.Feature.Paywall.SendToCorosCta) {
            yjVar = this.r2;
        } else if (upsellTrigger == UpsellTrigger.Feature.Paywall.TDPTrailVisitationCta) {
            yjVar = this.t2;
        } else {
            yjVar = upsellTrigger instanceof UpsellTrigger.Feature.PaywallWithParams.TrailCardLowCellServiceCta ? this.s2 : null;
        }
        baw bawVar = this.B;
        if (bawVar == null) {
            Intrinsics.l("showUpsellUseCase");
            throw null;
        }
        q qVarRequireActivity = requireActivity();
        qVarRequireActivity.getClass();
        ((car) bawVar).c(qVarRequireActivity, upsellTrigger, yjVar);
    }

    public final void U0(f0m f0mVar, qlo qloVar, Long l, mm0 mm0Var) {
        hm2 hm2Var = this.N;
        if (hm2Var == null) {
            Intrinsics.l("authenticationManager");
            throw null;
        }
        if (!hm2Var.k.t()) {
            ((hz0) u0().c).b(new xzz(Long.valueOf(v0())));
            q activity = getActivity();
            if (activity != null) {
                v2y v2yVar = gn.a;
                PoiSelectionSource$Navigator$DeepLink.TrailDetailsPage trailDetailsPage = PoiSelectionSource$Navigator$DeepLink.TrailDetailsPage.b;
                gn.g(activity, mm0Var, qloVar, l, 64);
                return;
            }
            return;
        }
        ofy telemetry = getTelemetry();
        np1 np1Var = np1.NavigatorLoadTrailDetails;
        telemetry.f(np1Var);
        getTelemetry().i(np1Var);
        r7s r7sVar = this.A;
        if (r7sVar == null) {
            Intrinsics.l("recorderContentManager");
            throw null;
        }
        yd5 yd5VarH = r7sVar.r(v0(), sgm.TRAIL_DETAILS_PAGE).l(tvu.a).g(tvu.e).h(new qbz(new wbl(this, f0mVar, qloVar, l, (byte) 23), (byte) 1), cn1.g);
        al5 al5VarW = W();
        al5VarW.getClass();
        al5VarW.a(yd5VarH);
    }

    public final void V0() {
        q activity;
        if (Build.VERSION.SDK_INT >= 34 && (activity = getActivity()) != null) {
            try {
                activity.unregisterScreenCaptureCallback(yll.d(this.z2.getValue()));
            } catch (IllegalStateException e) {
                tfj.h(getTelemetry().a(), "TrailDetailsFragment", "Unable to unregister screenshot detection callback", e, null, null, 24);
            }
        }
    }

    public final void W0(fet fetVar) {
        n500 n500VarY0 = y0();
        ln1.f0(a930.G(n500VarY0), n500VarY0.m, null, new sey((Object) n500VarY0, (Object) fetVar, (Continuation) null, (byte) 25), 2);
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment
    public final boolean Z() {
        return true;
    }

    @Override // com.qazaqtour.qazaqtour.BaseTrailPhotoUploadFragment
    public final void g0() {
        vyx vyxVar = this.E;
        if (vyxVar == null) {
            Intrinsics.l("syncOrchestrationService");
            throw null;
        }
        vyxVar.s(p2y.PhotoUploaded);
        lce lceVar = this.P;
        if (lceVar == null) {
            Intrinsics.l("galleryUiEventBridge");
            throw null;
        }
        lceVar.a(ice.a, vbh.B(getLifecycle()));
    }

    public final void k0(Function1 function1) {
        ln1.f0(vbh.B(getLifecycle()), null, null, new sey((Object) this, (Object) function1, (Continuation) null, (byte) 16), 3);
    }

    public final void l0() {
        u0();
        String strZ = s39.z("Trail Action");
        HashMap map = new HashMap();
        String strK = fbu.k("action_type", map, "photo-add", strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        r01.d(strK, map2);
        try {
            Map mapB = r01.b(map2);
            wk3 wk3Var = r01.e;
            if (wk3Var != null) {
                ((xk3) wk3Var).a(s39.z(strK), mapB);
            }
        } catch (Exception e) {
            defpackage.y.b("AnalyticsUtil", "Error logging braze event", e);
        }
        q activity = getActivity();
        if (activity instanceof z13) {
            z13 z13Var = (z13) activity;
            if (!z13Var.g || z13Var.isFinishing()) {
                return;
            }
        } else if (activity == null) {
            return;
        }
        defpackage.y.a("BasePhotoUploadFragment", "BasePhotoUploadFragment showChoosePhotoTypeDialog");
        DialogFragment choosePhotoTypeDialog = (DialogFragment) getFragmentManager().F("ChoosePhotoTypeDialog");
        if (choosePhotoTypeDialog == null) {
            choosePhotoTypeDialog = new ChoosePhotoTypeDialog();
            choosePhotoTypeDialog.setTargetFragment(this, 0);
        }
        if (choosePhotoTypeDialog.isAdded()) {
            return;
        }
        try {
            choosePhotoTypeDialog.b0(getFragmentManager(), "ChoosePhotoTypeDialog");
        } catch (IllegalStateException unused) {
        }
    }

    public final h000 m0() {
        n500 n500VarY0 = y0();
        ukf ukfVarP0 = p0();
        vof vofVar = (vof) this.Q1.getValue();
        n7x n7xVar = (n7x) this.z1.getValue();
        rm rmVar = (rm) this.A1.getValue();
        xck xckVar = (xck) this.B1.getValue();
        c6z c6zVar = (c6z) this.Y1.getValue();
        qkz qkzVar = (qkz) this.Z1.getValue();
        w200 w200VarX0 = x0();
        return new h000(n500VarY0, ukfVarP0, vofVar, n7xVar, rmVar, xckVar, c6zVar, qkzVar, w0(), w200VarX0, n0(), (ist) this.h2.getValue(), t0(), (stt) this.i2.getValue(), (wlt) this.E1.getValue(), (nst) this.K1.getValue(), (drq) this.j2.getValue(), (mux) this.a2.getValue(), z0(), (s600) this.l2.getValue(), (blv) this.F1.getValue(), (vjv) this.G1.getValue(), (nz5) this.H1.getValue(), r0(), (imz) this.c2.getValue(), q0(), (q5z) this.J1.getValue(), (j4r) this.C1.getValue(), (fs6) this.y1.getValue());
    }

    public final bv n0() {
        return (bv) this.D1.getValue();
    }

    public final jzd o0() {
        return (jzd) this.u2.getValue(this, B2[0]);
    }

    @Override // com.qazaqtour.qazaqtour.ui.trail.Hilt_TrailDetailsFragment, com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        context.getClass();
        laz lazVarF = ((ofy) ((p28) ((o200) ml6.D(o200.class, context.getApplicationContext()))).c3.get()).f(np1.TrailDetailsFetch);
        this.x2 = lazVarF;
        lazVarF.g("hilt", "di_framework");
        laz lazVar = this.x2;
        if (lazVar == null) {
            Intrinsics.l("trace");
            throw null;
        }
        eaz eazVar = lazVar.b;
        ofy ofyVar = lazVar.a;
        ruw ruwVar = new ruw("inject", lazVar.c);
        lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("inject", ofyVar.o(), eazVar, ruwVar);
        try {
            super.onAttach(context);
            Unit unit = Unit.a;
            phd.k("inject", ofyVar.o(), eazVar, ruwVar);
        } catch (Throwable th) {
            phd.k("inject", ofyVar.o(), eazVar, lvwVar.c);
            throw th;
        }
    }

    @Override // com.qazaqtour.qazaqtour.BasePhotoUploadFragment, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        laz lazVar = this.x2;
        if (lazVar == null) {
            Intrinsics.l("trace");
            throw null;
        }
        eaz eazVar = lazVar.b;
        ofy ofyVar = lazVar.a;
        ruw ruwVar = new ruw("view_models", lazVar.c);
        lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("view_models", ofyVar.o(), eazVar, ruwVar);
        try {
            h000 h000VarM0 = m0();
            phd.k("view_models", ofyVar.o(), eazVar, ruwVar);
            this.y2 = h000VarM0;
            m7i lifecycle = getLifecycle();
            xyb xybVar = this.L1;
            if (xybVar == null) {
                Intrinsics.l("tileResourceProvider");
                throw null;
            }
            lifecycle.a(xybVar);
            getActivity();
            q activity = getActivity();
            if (activity != null) {
                q810 q810Var = this.S;
                if (q810Var == null) {
                    Intrinsics.l("uiAlertEventService");
                    throw null;
                }
                yg8.s(activity, q810Var, new ttz((byte) 0), "TrailDetailsFragment-" + s4c.b, new stz(this, (byte) 9), new stz(this, (byte) 16));
            }
            laz lazVar2 = this.x2;
            if (lazVar2 == null) {
                Intrinsics.l("trace");
                throw null;
            }
            eaz eazVar2 = lazVar2.b;
            ofy ofyVar2 = lazVar2.a;
            ruw ruwVar2 = new ruw("on_create", lazVar2.c);
            lvw lvwVar2 = new lvw(ofyVar2, eazVar2, ruwVar2);
            phd.r("on_create", ofyVar2.o(), eazVar2, ruwVar2);
            try {
                String str = "act_on_trail";
                ruw ruwVar3 = new ruw("act_on_trail", ruwVar2);
                lvw lvwVar3 = new lvw(ofyVar2, eazVar2, ruwVar3);
                ofyVar2.o().n(eazVar2, ruwVar3, new hvw(str));
                try {
                    k0(new stz(this, (byte) 17));
                    Unit unit = Unit.a;
                    ofyVar2.o().y(eazVar2, ruwVar3, new hvw(str));
                    String str2 = "handle_action";
                    ruw ruwVar4 = new ruw("handle_action", ruwVar2);
                    lvw lvwVar4 = new lvw(ofyVar2, eazVar2, ruwVar4);
                    ofyVar2.o().n(eazVar2, ruwVar4, new hvw(str2));
                    try {
                        plz plzVar = (plz) this.X.getValue();
                        if (plzVar != null) {
                            A0(plzVar);
                        }
                        ofyVar2.o().y(eazVar2, ruwVar4, new hvw(str2));
                        phd.k("on_create", ofyVar2.o(), eazVar2, ruwVar2);
                    } catch (Throwable th) {
                        ofyVar2.o().y(eazVar2, lvwVar4.c, new hvw(str2));
                        throw th;
                    }
                } catch (Throwable th2) {
                    ofyVar2.o().y(eazVar2, lvwVar3.c, new hvw(str));
                    throw th2;
                }
            } catch (Throwable th3) {
                phd.k("on_create", ofyVar2.o(), eazVar2, lvwVar2.c);
                throw th3;
            }
        } catch (Throwable th4) {
            phd.k("view_models", ofyVar.o(), eazVar, lvwVar.c);
            throw th4;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        layoutInflater.getClass();
        View viewInflate = LayoutInflater.from(requireActivity()).inflate(R.layout.fragment_trail_detail, viewGroup, false);
        int i = R.id.trail_details_feed;
        ComposeView composeView = (ComposeView) h7z.a(viewInflate, R.id.trail_details_feed);
        if (composeView != null) {
            i = R.id.view_block_userinteraction;
            View viewA = h7z.a(viewInflate, R.id.view_block_userinteraction);
            if (viewA != null) {
                jzd jzdVar = new jzd((FrameLayout) viewInflate, composeView, viewA);
                dgh dghVar = B2[0];
                zn2 zn2Var = this.u2;
                zn2Var.getClass();
                dghVar.getClass();
                zn2Var.d = jzdVar;
                ComposeView composeView2 = o0().b;
                composeView2.setViewCompositionStrategy(vlf.w);
                composeView2.setContent(new gh5(true, -25940419, new utz(this, (byte) 4)));
                FrameLayout frameLayout = o0().a;
                frameLayout.getClass();
                return frameLayout;
            }
        }
        k530.j("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i)));
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroyView() {
        this.Y.d();
        super.onDestroyView();
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onPause() {
        V0();
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        laz lazVar = this.x2;
        Continuation continuation = null;
        if (lazVar == null) {
            Intrinsics.l("trace");
            throw null;
        }
        eaz eazVar = lazVar.b;
        ofy ofyVar = lazVar.a;
        ruw ruwVar = new ruw("on_resume", lazVar.c);
        lvw lvwVar = new lvw(ofyVar, eazVar, ruwVar);
        phd.r("on_resume", ofyVar.o(), eazVar, ruwVar);
        try {
            String str = "reset_gallery_transition";
            ruw ruwVar2 = new ruw("reset_gallery_transition", ruwVar);
            lvw lvwVar2 = new lvw(ofyVar, eazVar, ruwVar2);
            ofyVar.o().n(eazVar, ruwVar2, new hvw(str));
            try {
                y0().H6();
                Unit unit = Unit.a;
                ofyVar.o().y(eazVar, ruwVar2, new hvw(str));
                String str2 = "load_data";
                ruw ruwVar3 = new ruw("load_data", ruwVar);
                lvw lvwVar3 = new lvw(ofyVar, eazVar, ruwVar3);
                ofyVar.o().n(eazVar, ruwVar3, new hvw(str2));
                byte b = 0;
                try {
                    L0(false);
                    ofyVar.o().y(eazVar, ruwVar3, new hvw(str2));
                    l8i viewLifecycleOwner = getViewLifecycleOwner();
                    viewLifecycleOwner.getClass();
                    ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new fuz(b, this, continuation), 3);
                    phd.k("on_resume", ofyVar.o(), eazVar, ruwVar);
                    if (Build.VERSION.SDK_INT < 34) {
                        return;
                    }
                    l8i viewLifecycleOwner2 = getViewLifecycleOwner();
                    viewLifecycleOwner2.getClass();
                    ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new guz(this, null), 3);
                } catch (Throwable th) {
                    ofyVar.o().y(eazVar, lvwVar3.c, new hvw(str2));
                    throw th;
                }
            } catch (Throwable th2) {
                ofyVar.o().y(eazVar, lvwVar2.c, new hvw(str));
                throw th2;
            }
        } catch (Throwable th3) {
            phd.k("on_resume", ofyVar.o(), eazVar, lvwVar.c);
            throw th3;
        }
    }

    @Override // com.qazaqtour.qazaqtour.ui.BaseFragment, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        h4o onBackPressedDispatcher;
        view.getClass();
        super.onViewCreated(view, bundle);
        l8i viewLifecycleOwner = getViewLifecycleOwner();
        un8 un8VarC = u.c(viewLifecycleOwner, viewLifecycleOwner);
        eh4 eh4Var = y0().H;
        k7i k7iVar = k7i.STARTED;
        Continuation continuation = null;
        ln1.f0(vbh.B(viewLifecycleOwner.getLifecycle()), null, null, new euz(un8VarC, k7iVar, eh4Var, null, this, (byte) 0), 3);
        l8i viewLifecycleOwner2 = getViewLifecycleOwner();
        Continuation continuation2 = null;
        ln1.f0(vbh.B(viewLifecycleOwner2.getLifecycle()), null, null, new euz(u.c(viewLifecycleOwner2, viewLifecycleOwner2), k7iVar, y0().c.e, continuation2, this, (byte) 1), 3);
        l8i viewLifecycleOwner3 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner3.getLifecycle()), null, null, new euz(u.c(viewLifecycleOwner3, viewLifecycleOwner3), k7iVar, y0().I, continuation2, this, (byte) 2), 3);
        l8i viewLifecycleOwner4 = getViewLifecycleOwner();
        ln1.f0(vbh.B(viewLifecycleOwner4.getLifecycle()), null, null, new euz(u.c(viewLifecycleOwner4, viewLifecycleOwner4), k7iVar, ((wlt) this.E1.getValue()).j, continuation2, this, (byte) 3), 3);
        l8i viewLifecycleOwner5 = getViewLifecycleOwner();
        viewLifecycleOwner5.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner5.getLifecycle()), null, null, new ytz((byte) 9, this, continuation), 3);
        l8i viewLifecycleOwner6 = getViewLifecycleOwner();
        viewLifecycleOwner6.getClass();
        byte b = 2;
        ln1.f0(vbh.B(viewLifecycleOwner6.getLifecycle()), null, null, new ytz(b, this, continuation), 3);
        l8i viewLifecycleOwner7 = getViewLifecycleOwner();
        viewLifecycleOwner7.getClass();
        byte b2 = 7;
        ln1.f0(vbh.B(viewLifecycleOwner7.getLifecycle()), null, null, new ytz(b2, this, continuation), 3);
        n500 n500VarY0 = y0();
        ln1.f0(a930.G(n500VarY0), null, null, new z32((Object) n500VarY0, v0(), continuation, (byte) 12), 3);
        cl00 cl00Var = this.L;
        if (cl00Var == null) {
            Intrinsics.l("trailSourceUseCase");
            throw null;
        }
        uq50.O(new ced(cl00Var.g, new buz(this, null), b), nn1.H(this));
        o0().c.setOnTouchListener(new nk3((byte) 1));
        y childFragmentManager = getChildFragmentManager();
        childFragmentManager.getClass();
        Context contextRequireContext = requireContext();
        contextRequireContext.getClass();
        this.w2 = new q06(contextRequireContext, childFragmentManager);
        q activity = getActivity();
        if (activity != null && (onBackPressedDispatcher = activity.getOnBackPressedDispatcher()) != null) {
            szr.f(onBackPressedDispatcher, getViewLifecycleOwner(), new stz(this, b2), 2);
        }
        l8i viewLifecycleOwner8 = getViewLifecycleOwner();
        viewLifecycleOwner8.getClass();
        ln1.f0(vbh.B(viewLifecycleOwner8.getLifecycle()), null, null, new ytz((byte) 10, this, continuation), 3);
        ys00 ys00Var = this.P1;
        if (ys00Var == null) {
            Intrinsics.l("triggerSmartDownloadIfEligibleUseCase");
            throw null;
        }
        long jV0 = v0();
        q qVarRequireActivity = requireActivity();
        qVarRequireActivity.getClass();
        l8i viewLifecycleOwner9 = getViewLifecycleOwner();
        viewLifecycleOwner9.getClass();
        ys00Var.a(jV0, qVarRequireActivity, viewLifecycleOwner9, new olw(mnw.ViewedTrail));
    }

    public final ukf p0() {
        return (ukf) this.W1.getValue();
    }

    public final fvz q0() {
        return (fvz) this.d2.getValue();
    }

    public final anj r0() {
        return (anj) this.b2.getValue();
    }

    public final lit s0() {
        p9b p9bVar = this.U;
        if (p9bVar != null) {
            return p9bVar;
        }
        Intrinsics.l("reviewFlowBottomSheetStateDelegate");
        throw null;
    }

    public final d7x t0() {
        return (d7x) this.X1.getValue();
    }

    public final ftg u0() {
        ftg ftgVar = this.F;
        if (ftgVar != null) {
            return ftgVar;
        }
        Intrinsics.l("tracker");
        throw null;
    }

    public final long v0() {
        return ((v30) this.W.getValue()).a;
    }

    public final snz w0() {
        return (snz) this.U1.getValue();
    }

    public final w200 x0() {
        return (w200) this.f2.getValue();
    }

    public final n500 y0() {
        return (n500) this.i1.getValue();
    }

    public final cm00 z0() {
        return (cm00) this.e2.getValue();
    }
}
