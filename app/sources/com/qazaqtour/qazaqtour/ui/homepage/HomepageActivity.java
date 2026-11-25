package com.qazaqtour.qazaqtour.ui.homepage;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.homepage.HomepageActivity;
import com.qazaqtour.model.MapIdentifier;
import com.qazaqtour.model.filter.Filter;
import com.google.android.gms.common.GoogleApiAvailability;
import defpackage.a23;
import defpackage.ahb;
import defpackage.al6;
import defpackage.axf;
import defpackage.baj;
import defpackage.bb20;
import defpackage.bwp;
import defpackage.bxe;
import defpackage.c2f;
import defpackage.cd8;
import defpackage.cn1;
import defpackage.cv9;
import defpackage.cxf;
import defpackage.d6e;
import defpackage.d810;
import defpackage.da2;
import defpackage.dab;
import defpackage.daj;
import defpackage.dd8;
import defpackage.dms;
import defpackage.dy9;
import defpackage.e6x;
import defpackage.ect;
import defpackage.ehb;
import defpackage.el20;
import defpackage.ezf;
import defpackage.f2i;
import defpackage.fct;
import defpackage.g7;
import defpackage.gct;
import defpackage.gwp;
import defpackage.h2f;
import defpackage.hpr;
import defpackage.hxf;
import defpackage.jq6;
import defpackage.jxf;
import defpackage.k530;
import defpackage.k6o;
import defpackage.k7i;
import defpackage.kib;
import defpackage.lib;
import defpackage.ln1;
import defpackage.luv;
import defpackage.m7i;
import defpackage.myh;
import defpackage.nhn;
import defpackage.nn1;
import defpackage.nwf;
import defpackage.oib;
import defpackage.osy;
import defpackage.oul;
import defpackage.pfj;
import defpackage.phm;
import defpackage.psy;
import defpackage.qwf;
import defpackage.qwp;
import defpackage.r01;
import defpackage.rib;
import defpackage.rwf;
import defpackage.srl;
import defpackage.swp;
import defpackage.szr;
import defpackage.tbb;
import defpackage.tfj;
import defpackage.tos;
import defpackage.twf;
import defpackage.u8h;
import defpackage.uib;
import defpackage.un8;
import defpackage.uo1;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v23;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.vib;
import defpackage.vu9;
import defpackage.vwf;
import defpackage.w52;
import defpackage.wu9;
import defpackage.wvh;
import defpackage.wwf;
import defpackage.x93;
import defpackage.xb;
import defpackage.xo1;
import defpackage.xvh;
import defpackage.xyb;
import defpackage.y13;
import defpackage.ycd;
import defpackage.yz0;
import defpackage.zwp;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class HomepageActivity extends v23 implements psy, ahb, qwp, a23 {
    public static final long N1;
    public static final /* synthetic */ int O1 = 0;
    public final xvh A1;
    public final xvh B1;
    public final x93 C1;
    public final hpr D1;
    public final hpr E1;
    public final x93 F1;
    public final e6x G1;
    public final v2y H1;
    public xyb I;
    public final v2y I1;
    public d810 J;
    public final x93 J1;
    public el20 K;
    public final x93 K1;
    public wvh L;
    public final x93 L1;
    public final xvh M;
    public final x93 M1;
    public wvh N;
    public final xvh O;
    public wvh P;
    public final xvh Q;
    public wvh R;
    public final xvh S;
    public wvh T;
    public final xvh U;
    public wvh V;
    public final xvh W;
    public bwp X;
    public gwp Y;
    public da2 Z;
    public phm i1;
    public final g7 y1;
    public final g7 z1;

    static {
        vu9 vu9Var = wu9.c;
        N1 = bb20.G0(600, cv9.MILLISECONDS);
    }

    public HomepageActivity() {
        final byte b = 4;
        Function0 function0 = new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                HomepageActivity homepageActivity = this.c;
                switch (b2) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.M = myh.a(f2iVar, function0);
        final byte b2 = 7;
        this.O = myh.a(f2iVar, new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                HomepageActivity homepageActivity = this.c;
                switch (b3) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        final byte b3 = 8;
        this.Q = myh.a(f2iVar, new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                HomepageActivity homepageActivity = this.c;
                switch (b4) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        final byte b4 = 9;
        this.S = myh.a(f2iVar, new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                HomepageActivity homepageActivity = this.c;
                switch (b5) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        final byte b5 = 10;
        this.U = myh.a(f2iVar, new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                HomepageActivity homepageActivity = this.c;
                switch (b6) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        final byte b6 = 11;
        this.W = myh.a(f2iVar, new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                HomepageActivity homepageActivity = this.c;
                switch (b7) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        final byte b7 = 0;
        Function0 function1 = new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                HomepageActivity homepageActivity = this.c;
                switch (b8) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        };
        uos uosVar = tos.a;
        final byte b8 = 1;
        this.y1 = new g7(uosVar.b(dms.class), new cxf(this, b7), function1, new cxf(this, b8));
        Function0 function2 = new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b9 = b8;
                HomepageActivity homepageActivity = this.c;
                switch (b9) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        };
        final byte b9 = 2;
        final byte b10 = 3;
        this.z1 = new g7(uosVar.b(hxf.class), new cxf(this, b9), function2, new cxf(this, b10));
        this.A1 = myh.a(f2iVar, new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b11 = b9;
                HomepageActivity homepageActivity = this.c;
                switch (b11) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        this.B1 = myh.a(f2iVar, new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b11 = b10;
                HomepageActivity homepageActivity = this.c;
                switch (b11) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        this.C1 = new x93();
        this.D1 = new hpr();
        this.E1 = new hpr();
        this.F1 = new x93();
        this.G1 = al6.O(Boolean.FALSE);
        final byte b11 = 5;
        this.H1 = myh.b(new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b12 = b11;
                HomepageActivity homepageActivity = this.c;
                switch (b12) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        final byte b12 = 6;
        this.I1 = myh.b(new Function0(this) { // from class: owf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b13 = b12;
                HomepageActivity homepageActivity = this.c;
                switch (b13) {
                    case 0:
                        int i = HomepageActivity.O1;
                        el20 el20Var = homepageActivity.K;
                        if (el20Var != null) {
                            return el20Var;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        el20 el20Var2 = homepageActivity.K;
                        if (el20Var2 != null) {
                            return el20Var2;
                        }
                        Intrinsics.l("viewModelFactory");
                        throw null;
                    case 2:
                        int i3 = HomepageActivity.O1;
                        phm phmVar = homepageActivity.i1;
                        if (phmVar == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        gwp gwpVar = homepageActivity.Y;
                        if (gwpVar != null) {
                            return phmVar.v(homepageActivity, gwpVar);
                        }
                        Intrinsics.l("notificationPermissionDelegate");
                        throw null;
                    case 3:
                        int i4 = HomepageActivity.O1;
                        phm phmVar2 = homepageActivity.i1;
                        if (phmVar2 == null) {
                            Intrinsics.l("permissionManagerFactory");
                            throw null;
                        }
                        bwp bwpVar = homepageActivity.X;
                        if (bwpVar != null) {
                            return phmVar2.v(homepageActivity, bwpVar);
                        }
                        Intrinsics.l("locationPermissionDelegate");
                        throw null;
                    case 4:
                        wvh wvhVar = homepageActivity.L;
                        if (wvhVar != null) {
                            return (tbb) wvhVar.get();
                        }
                        Intrinsics.l("lazyExploreFilterer");
                        throw null;
                    case 5:
                        int i5 = HomepageActivity.O1;
                        ll20 viewModelStore = homepageActivity.getViewModelStore();
                        il20 il20VarT = baj.T(homepageActivity);
                        hw6 hw6VarS = baj.S(homepageActivity);
                        viewModelStore.getClass();
                        il20VarT.getClass();
                        hw6VarS.getClass();
                        return (jxf) euw.m(new euw(viewModelStore, il20VarT, hw6VarS), tos.a.b(jxf.class));
                    case 6:
                        int i6 = HomepageActivity.O1;
                        y supportFragmentManager = homepageActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(homepageActivity, supportFragmentManager);
                    case 7:
                        wvh wvhVar2 = homepageActivity.N;
                        if (wvhVar2 != null) {
                            return (daj) wvhVar2.get();
                        }
                        Intrinsics.l("lazyLocationObservableBroker");
                        throw null;
                    case 8:
                        wvh wvhVar3 = homepageActivity.P;
                        if (wvhVar3 != null) {
                            return (ea2) wvhVar3.get();
                        }
                        Intrinsics.l("lazyRestorePurchaseUseCase");
                        throw null;
                    case 9:
                        wvh wvhVar4 = homepageActivity.R;
                        if (wvhVar4 != null) {
                            return (bfb) wvhVar4.get();
                        }
                        Intrinsics.l("lazyExploreLocationDeeplinkResolver");
                        throw null;
                    case 10:
                        wvh wvhVar5 = homepageActivity.T;
                        if (wvhVar5 != null) {
                            return (i8w) wvhVar5.get();
                        }
                        Intrinsics.l("lazyShouldPromptForLocationPermission");
                        throw null;
                    default:
                        wvh wvhVar6 = homepageActivity.V;
                        if (wvhVar6 != null) {
                            return (k8w) wvhVar6.get();
                        }
                        Intrinsics.l("lazyShouldPromptForNotificationPermission");
                        throw null;
                }
            }
        });
        this.J1 = new x93();
        this.K1 = new x93();
        this.L1 = new x93();
        this.M1 = x93.J("");
        ReentrantReadWriteLock reentrantReadWriteLock = new ReentrantReadWriteLock();
        reentrantReadWriteLock.readLock();
        reentrantReadWriteLock.writeLock();
        new AtomicReference(x93.i);
        new AtomicReference();
        new AtomicReference();
    }

    @Override // defpackage.v23
    public final int I() {
        return R.layout.activity_homepage_bottom_navigation;
    }

    @Override // defpackage.v23
    public final int L() {
        return R.menu.bottom_navigation_explore;
    }

    @Override // defpackage.v23
    public final int N() {
        return R.id.navigation_explore;
    }

    @Override // defpackage.v23
    public final k6o P() {
        return k6o.EXPLORE;
    }

    public final void V() {
        tfj.i(this.k.a(), "HomepageActivity", "Going to fetch ip location due location services or permission is disabled!", null, 12);
        ln1.f0(vbh.B(getLifecycle()), null, null, new h2f(this, null, (byte) 6), 3);
    }

    public final tbb W() {
        return (tbb) this.M.getValue();
    }

    public final swp X() {
        return (swp) this.B1.getValue();
    }

    public final zwp Y() {
        Object fctVar;
        oul oulVar;
        Intent intent = getIntent();
        intent.getClass();
        int intExtra = intent.getIntExtra("HomepageLauncherOriginKey", -1);
        ezf ezfVarC = intExtra > -1 ? ezf.values()[intExtra] : null;
        if (ezfVarC == null) {
            Intent intent2 = getIntent();
            intent2.getClass();
            u8h u8hVarO = O();
            String stringExtra = intent2.getStringExtra("CURRENT_NAVIGATION_ENTRY_KEY");
            if (stringExtra != null) {
                try {
                    ect ectVar = gct.c;
                    Object objB = u8hVarO.b(jq6.i0(u8hVarO.b, tos.b(oul.class)), stringExtra);
                    if (!(objB instanceof srl)) {
                        objB = null;
                    }
                    fctVar = (srl) objB;
                } catch (Throwable th) {
                    ect ectVar2 = gct.c;
                    fctVar = new fct(th);
                }
                if (fctVar instanceof fct) {
                    fctVar = null;
                }
                oulVar = (oul) fctVar;
            } else {
                oulVar = null;
            }
            srl srlVar = (srl) oulVar;
            ezfVarC = srlVar != null ? srlVar.c() : null;
        }
        int i = ezfVarC == null ? -1 : rwf.a[ezfVarC.ordinal()];
        if (i != -1) {
            if (i == 1 || i == 2) {
                return zwp.PostAuth;
            }
            if (i != 3) {
                k530.a();
                return null;
            }
        }
        return zwp.AppOpen;
    }

    public final void Z(vib vibVar) {
        String strA;
        String strB;
        boolean z = vibVar instanceof oib;
        String strD = null;
        if (z) {
            strA = ((oib) vibVar).a();
        } else if (vibVar instanceof rib) {
            strA = ((rib) vibVar).a();
        } else if (vibVar instanceof uib) {
            strA = ((uib) vibVar).a();
        } else {
            if (!vibVar.equals(kib.INSTANCE) && !vibVar.equals(lib.INSTANCE)) {
                k530.a();
                return;
            }
            strA = null;
        }
        if (strA != null) {
            Filter filterD = ((dab) W()).d();
            LinkedHashSet linkedHashSetP0 = CollectionsKt.P0(filterD.getActivityUids());
            linkedHashSetP0.add(strA);
            tbb.a(W(), Filter.copy$default(filterD, null, null, false, null, null, null, null, null, null, new ArrayList(linkedHashSetP0), null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33553919, null), 6);
        }
        if (z) {
            strB = ((oib) vibVar).b();
        } else if (vibVar instanceof rib) {
            strB = ((rib) vibVar).b();
        } else if (vibVar instanceof uib) {
            strB = ((uib) vibVar).b();
        } else {
            if (!vibVar.equals(kib.INSTANCE) && !vibVar.equals(lib.INSTANCE)) {
                k530.a();
                return;
            }
            strB = null;
        }
        if (strB != null) {
            Filter filterD2 = ((dab) W()).d();
            LinkedHashSet linkedHashSetP1 = CollectionsKt.P0(filterD2.getFeatureUids());
            linkedHashSetP1.add(strB);
            tbb.a(W(), Filter.copy$default(filterD2, null, null, false, null, null, null, null, null, null, null, new ArrayList(linkedHashSetP1), null, null, null, null, null, null, null, null, null, null, null, null, false, false, 33553407, null), 6);
        }
        if (z) {
            strD = ((oib) vibVar).d();
        } else if (vibVar instanceof rib) {
            strD = ((rib) vibVar).e();
        } else if (vibVar instanceof uib) {
            strD = ((uib) vibVar).d();
        } else if (!vibVar.equals(kib.INSTANCE) && !vibVar.equals(lib.INSTANCE)) {
            k530.a();
            return;
        }
        if (strD != null) {
            Filter filterD3 = ((dab) W()).d();
            LinkedHashSet linkedHashSetP2 = CollectionsKt.P0(filterD3.getSuitabilityUids());
            linkedHashSetP2.add(strD);
            tbb.a(W(), Filter.copy$default(filterD3, null, null, false, null, null, null, null, null, null, null, null, new ArrayList(linkedHashSetP2), null, null, null, null, null, null, null, null, null, null, null, false, false, 33552383, null), 6);
        }
    }

    @Override // defpackage.psy
    public final ehb a() {
        xyb xybVar = this.I;
        if (xybVar != null) {
            return xybVar.a();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.a23
    public final uo1 c() {
        return uo1.EXPLORE;
    }

    @Override // defpackage.psy
    public final osy e() {
        xyb xybVar = this.I;
        if (xybVar != null) {
            return xybVar.e();
        }
        Intrinsics.l("tileResourceProvider");
        throw null;
    }

    @Override // defpackage.ahb
    public final void g(MapIdentifier mapIdentifier) {
        ln1.f0(vbh.B(getLifecycle()), null, null, new twf(this, mapIdentifier, null), 3);
    }

    @Override // defpackage.qwp
    public final void k() {
        this.C1.g(Boolean.FALSE);
        this.E1.g(Unit.a);
    }

    @Override // defpackage.qwp
    public final void n() {
        this.C1.g(Boolean.FALSE);
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public final void onActivityResult(int i, int i2, Intent intent) {
        if (i == 1) {
            this.F1.g(Boolean.valueOf(i2 == -1));
        } else {
            super.onActivityResult(i, i2, intent);
        }
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        Object fctVar;
        oul oulVar;
        vib vibVarB;
        Continuation continuation = null;
        final byte b = 3;
        dy9.b(this, null, 3);
        super.onCreate(bundle);
        ln1.f0(vbh.B(getLifecycle()), null, null, new wwf(this, bundle, null), 3);
        final byte b2 = 1;
        final byte b3 = 2;
        szr.f(getOnBackPressedDispatcher(), this, new qwf(this, b2), 2);
        m7i lifecycle = getLifecycle();
        xyb xybVar = this.I;
        if (xybVar == null) {
            Intrinsics.l("tileResourceProvider");
            throw null;
        }
        lifecycle.a(xybVar);
        ((jxf) this.H1.getValue()).getClass();
        xb supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.g();
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new vwf(b2, this, continuation), 3);
        X().l(this);
        boolean zB = X().b();
        this.k.d(new cd8(zB ? "granted" : "denied", dd8.SESSION));
        x93 x93Var = this.C1;
        if (!Intrinsics.f(x93Var.K(), Boolean.TRUE)) {
            tfj.b(this.k.a(), "HomepageActivity", d6e.p("Device location services will be used: ", zB), luv.b(pfj.a), 4);
            x93Var.g(Boolean.valueOf(zB));
        }
        un8 un8Var = new un8(this);
        ycd ycdVarC6 = ((dms) this.y1.getValue()).C6();
        k7i k7iVar = k7i.STARTED;
        Continuation continuation2 = null;
        ln1.f0(vbh.B(getLifecycle()), null, null, new axf(un8Var, k7iVar, ycdVarC6, continuation2, this, (byte) 0), 3);
        final byte b4 = 0;
        S(un8Var, new nwf(this, b4));
        ln1.f0(vbh.B(getLifecycle()), null, null, new axf(un8Var, k7iVar, ((hxf) this.z1.getValue()).l, continuation2, this, (byte) 1), 3);
        defpackage.y.h("HomepageActivity", "will checkToDisplayReferralsThanksForJoiningDialog");
        ln1.f0(vbh.B(getLifecycle()), null, null, new vwf(b3, this, continuation), 3);
        x93 x93Var2 = this.F1;
        x93Var2.getClass();
        ut3.l0(cn1.k0(new nhn(x93Var2, (byte) 3), new Function1(this) { // from class: pwf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b3;
                HomepageActivity homepageActivity = this.c;
                switch (b5) {
                    case 0:
                        Throwable th = (Throwable) obj;
                        int i = HomepageActivity.O1;
                        th.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location permission", th, null, null, 24);
                        break;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        ln1.f0(vbh.B(homepageActivity.getLifecycle()), null, null, new vwf((byte) 0, homepageActivity, null), 3);
                        break;
                    case 2:
                        Throwable th2 = (Throwable) obj;
                        int i3 = HomepageActivity.O1;
                        th2.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location services", th2, null, null, 24);
                        break;
                    default:
                        int i4 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        break;
                }
                return Unit.a;
            }
        }, null, new Function1(this) { // from class: pwf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b;
                HomepageActivity homepageActivity = this.c;
                switch (b5) {
                    case 0:
                        Throwable th = (Throwable) obj;
                        int i = HomepageActivity.O1;
                        th.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location permission", th, null, null, 24);
                        break;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        ln1.f0(vbh.B(homepageActivity.getLifecycle()), null, null, new vwf((byte) 0, homepageActivity, null), 3);
                        break;
                    case 2:
                        Throwable th2 = (Throwable) obj;
                        int i3 = HomepageActivity.O1;
                        th2.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location services", th2, null, null, 24);
                        break;
                    default:
                        int i4 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        break;
                }
                return Unit.a;
            }
        }, 2), this);
        ut3.l0(cn1.k0(new nhn(new nhn(x93Var, (byte) 2), (byte) 3), new Function1(this) { // from class: pwf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b4;
                HomepageActivity homepageActivity = this.c;
                switch (b5) {
                    case 0:
                        Throwable th = (Throwable) obj;
                        int i = HomepageActivity.O1;
                        th.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location permission", th, null, null, 24);
                        break;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        ln1.f0(vbh.B(homepageActivity.getLifecycle()), null, null, new vwf((byte) 0, homepageActivity, null), 3);
                        break;
                    case 2:
                        Throwable th2 = (Throwable) obj;
                        int i3 = HomepageActivity.O1;
                        th2.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location services", th2, null, null, 24);
                        break;
                    default:
                        int i4 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        break;
                }
                return Unit.a;
            }
        }, null, new Function1(this) { // from class: pwf
            public final /* synthetic */ HomepageActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                byte b5 = b2;
                HomepageActivity homepageActivity = this.c;
                switch (b5) {
                    case 0:
                        Throwable th = (Throwable) obj;
                        int i = HomepageActivity.O1;
                        th.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location permission", th, null, null, 24);
                        break;
                    case 1:
                        int i2 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        ln1.f0(vbh.B(homepageActivity.getLifecycle()), null, null, new vwf((byte) 0, homepageActivity, null), 3);
                        break;
                    case 2:
                        Throwable th2 = (Throwable) obj;
                        int i3 = HomepageActivity.O1;
                        th2.getClass();
                        tfj.h(homepageActivity.k.a(), "HomepageActivity", "Problem subscribing to location services", th2, null, null, 24);
                        break;
                    default:
                        int i4 = HomepageActivity.O1;
                        if (Intrinsics.f((Boolean) obj, Boolean.FALSE)) {
                            homepageActivity.V();
                        }
                        break;
                }
                return Unit.a;
            }
        }, 2), this);
        Intent intent = getIntent();
        intent.getClass();
        u8h u8hVarO = O();
        String stringExtra = intent.getStringExtra("CURRENT_NAVIGATION_ENTRY_KEY");
        if (stringExtra != null) {
            try {
                ect ectVar = gct.c;
                Object objB = u8hVarO.b(jq6.i0(u8hVarO.b, tos.b(oul.class)), stringExtra);
                if (!(objB instanceof srl)) {
                    objB = null;
                }
                fctVar = (srl) objB;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            oulVar = (oul) fctVar;
        } else {
            oulVar = null;
        }
        srl srlVar = (srl) oulVar;
        if (srlVar != null && (vibVarB = srlVar.b()) != null) {
            if (vibVarB instanceof rib) {
                this.K1.g(Unit.a);
                Z(vibVarB);
                rib ribVar = (rib) vibVarB;
                if (ribVar.c() != null || ribVar.d() != null) {
                    ln1.f0(vbh.B(getLifecycle()), null, null, new yz0(ribVar.c(), ribVar.d(), this, ribVar, null, (byte) 5), 3);
                }
            } else if (vibVarB instanceof oib) {
                this.J1.g(Unit.a);
                Z(vibVarB);
                String strC = ((oib) vibVarB).c();
                if (strC != null) {
                    ln1.f0(vbh.B(getLifecycle()), null, null, new c2f((Object) this, (Object) strC, continuation, (byte) 15), 3);
                }
            } else if (vibVarB instanceof uib) {
                Z(vibVarB);
                this.M1.g(((uib) vibVarB).c());
                Unit unit = Unit.a;
            } else if (vibVarB.equals(kib.INSTANCE)) {
                Unit unit2 = Unit.a;
            } else {
                if (!vibVarB.equals(lib.INSTANCE)) {
                    k530.a();
                    return;
                }
                this.L1.g(Unit.a);
            }
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new vwf(b, this, continuation), 3);
        d810 d810Var = this.J;
        if (d810Var != null) {
            baj.b0(this, d810Var, new bxe((byte) 29), "HomepageActivity-ui-alerts");
        } else {
            Intrinsics.l("uiAlertConnection");
            throw null;
        }
    }

    @Override // defpackage.v23, androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        Bundle extras = intent.getExtras();
        Long lValueOf = extras != null ? Long.valueOf(extras.getLong("ParkIdKey")) : null;
        Bundle extras2 = intent.getExtras();
        Boolean boolValueOf = extras2 != null ? Boolean.valueOf(extras2.getBoolean("ParkLandingMapKey")) : null;
        Bundle extras3 = intent.getExtras();
        Boolean boolValueOf2 = extras3 != null ? Boolean.valueOf(extras3.getBoolean("StartInDownloadAreaModeKey")) : null;
        Intent intent2 = getIntent();
        if (lValueOf != null) {
            intent2.putExtra("ParkIdKey", lValueOf.longValue());
            intent2.putExtra("ParkLandingMapKey", boolValueOf);
        }
        if (boolValueOf2 != null) {
            intent2.putExtra("StartInDownloadAreaModeKey", boolValueOf2.booleanValue());
        }
        setIntent(intent2);
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, android.app.Activity
    public final void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        strArr.getClass();
        iArr.getClass();
        super.onRequestPermissionsResult(i, strArr, iArr);
        String str = (String) w52.x(strArr);
        if (str != null) {
            if (!str.equals("android.permission.ACCESS_FINE_LOCATION")) {
                if (str.equals("android.permission.POST_NOTIFICATIONS")) {
                    ((swp) this.A1.getValue()).h(strArr, iArr);
                    return;
                }
                return;
            }
            X().h(strArr, iArr);
            boolean zC = X().c();
            this.k.d(new cd8(zC ? "granted" : "denied", dd8.SESSION));
            this.D1.g(Boolean.valueOf(zC));
            this.C1.g(Boolean.valueOf(zC));
            if (zC) {
                ((daj) this.O.getValue()).c();
            } else {
                tfj.h(this.k.a(), "HomepageActivity", "User denied location permission from OS dialog, falling back to IP look up", null, null, null, 28);
            }
        }
    }

    @Override // defpackage.v23, defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        Object fctVar;
        super.onResume();
        Object obj = null;
        boolean zD = true;
        try {
            GoogleApiAvailability googleApiAvailability = GoogleApiAvailability.getInstance();
            int iIsGooglePlayServicesAvailable = googleApiAvailability.isGooglePlayServicesAvailable(this);
            if (iIsGooglePlayServicesAvailable != 0) {
                if (googleApiAvailability.isUserResolvableError(iIsGooglePlayServicesAvailable)) {
                    r01.d("Google Play Services Update Prompted", null);
                    defpackage.y.h("BaseActivity", String.format("Google play services unavailable, not user resolvable.  Status %d", Integer.valueOf(iIsGooglePlayServicesAvailable)));
                    googleApiAvailability.showErrorDialogFragment(this, iIsGooglePlayServicesAvailable, 5002, new y13());
                } else {
                    r01.d("Google Play Services Unresolvable Error", null);
                    defpackage.y.c("BaseActivity", String.format("Google play services unavailable, not user resolvable.  Status %d", Integer.valueOf(iIsGooglePlayServicesAvailable)), true);
                }
            }
        } catch (Exception e) {
            r01.d("Google Play Services Unavailable", null);
            defpackage.y.b("BaseActivity", "Google play services not found", e);
            Toast.makeText(this, R.string.error_google_play_services_not_found, 1).show();
            finish();
        }
        xo1 xo1VarK = K();
        uo1 uo1Var = uo1.EXPLORE;
        Intent intent = getIntent();
        intent.getClass();
        u8h u8hVarO = O();
        String stringExtra = intent.getStringExtra("CURRENT_NAVIGATION_ENTRY_KEY");
        if (stringExtra != null) {
            try {
                ect ectVar = gct.c;
                Object objB = u8hVarO.b(jq6.i0(u8hVarO.b, tos.b(oul.class)), stringExtra);
                if (!(objB instanceof srl)) {
                    objB = null;
                }
                fctVar = (srl) objB;
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                fctVar = new fct(th);
            }
            obj = (oul) (fctVar instanceof fct ? null : fctVar);
        }
        srl srlVar = (srl) obj;
        if (srlVar != null) {
            if (!srlVar.d()) {
                Intent intent2 = getIntent();
                intent2.getClass();
                nn1.C(intent2, O(), srl.a(srlVar, 7));
            }
            zD = srlVar.d();
        }
        xo1VarK.d(uo1Var, zD);
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
