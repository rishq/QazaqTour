package com.alltrails.alltrails;

import android.app.Application;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.content.FileProvider;
import ch.qos.logback.classic.Level;
import com.alltrails.alltrails.StartActivity;
import com.alltrails.alltrails.app.AllTrailsApplication;
import com.alltrails.invalid.localponent.ConfirmationDialogFragment;
import defpackage.a10;
import defpackage.a3x;
import defpackage.ag10;
import defpackage.ah3;
import defpackage.al5;
import defpackage.bfw;
import defpackage.bl2;
import defpackage.bp1;
import defpackage.cn1;
import defpackage.dgn;
import defpackage.djq;
import defpackage.dxw;
import defpackage.dy9;
import defpackage.ect;
import defpackage.ek8;
import defpackage.f2i;
import defpackage.f3v;
import defpackage.fbu;
import defpackage.fct;
import defpackage.feh;
import defpackage.fi8;
import defpackage.ftu;
import defpackage.g0r;
import defpackage.g5e;
import defpackage.gct;
import defpackage.gfw;
import defpackage.h5e;
import defpackage.hk8;
import defpackage.hm2;
import defpackage.hu5;
import defpackage.hys;
import defpackage.hz0;
import defpackage.hzg;
import defpackage.iz4;
import defpackage.k530;
import defpackage.kck;
import defpackage.kl2;
import defpackage.laz;
import defpackage.lk3;
import defpackage.ln1;
import defpackage.m79;
import defpackage.mj2;
import defpackage.myh;
import defpackage.ne5;
import defpackage.nj2;
import defpackage.nj8;
import defpackage.noe;
import defpackage.ntv;
import defpackage.o6s;
import defpackage.of2;
import defpackage.ofy;
import defpackage.pgj;
import defpackage.pq5;
import defpackage.q0b;
import defpackage.q6c;
import defpackage.q6s;
import defpackage.q9w;
import defpackage.qfu;
import defpackage.qo4;
import defpackage.qq1;
import defpackage.r01;
import defpackage.re5;
import defpackage.rew;
import defpackage.rj8;
import defpackage.rr4;
import defpackage.s39;
import defpackage.s9;
import defpackage.sjk;
import defpackage.tfj;
import defpackage.to6;
import defpackage.tvu;
import defpackage.ui8;
import defpackage.uwm;
import defpackage.var;
import defpackage.vbh;
import defpackage.vj8;
import defpackage.vo6;
import defpackage.vyx;
import defpackage.w2x;
import defpackage.w7i;
import defpackage.wj8;
import defpackage.ws10;
import defpackage.wvh;
import defpackage.x2x;
import defpackage.xj8;
import defpackage.xvh;
import defpackage.y;
import defpackage.y1x;
import defpackage.yk6;
import defpackage.z13;
import defpackage.z930;
import defpackage.zd5;
import defpackage.zf10;
import io.ktor.http.LinkHeader;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class StartActivity extends z13 implements hu5 {
    public static final /* synthetic */ int K1 = 0;
    public wvh A;
    public wvh A1;
    public final xvh B;
    public final xvh B1;
    public wvh C;
    public wvh C1;
    public final xvh D;
    public final xvh D1;
    public wvh E;
    public wvh E1;
    public final xvh F;
    public final xvh F1;
    public wvh G;
    public xj8 G1;
    public wvh H;
    public y1x H1;
    public final xvh I;
    public boolean I1;
    public to6 J;
    public final al5 J1;
    public wvh K;
    public final xvh L;
    public wvh M;
    public final xvh N;
    public wvh O;
    public final xvh P;
    public wvh Q;
    public final xvh R;
    public wvh S;
    public final xvh T;
    public wvh U;
    public final xvh V;
    public wvh W;
    public final xvh X;
    public wvh Y;
    public wvh Z;
    public final xvh i1;
    public q0b q;
    public g0r r;
    public s9 s;
    public hm2 t;
    public bp1 u;
    public q6s v;
    public hz0 w;
    public vyx x;
    public ofy y;
    public wvh y1;
    public nj2 z;
    public final xvh z1;

    public StartActivity() {
        final byte b = 11;
        Function0 function0 = new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                StartActivity startActivity = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.B = myh.a(f2iVar, function0);
        final byte b2 = 2;
        this.D = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                StartActivity startActivity = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b3 = 3;
        this.F = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                StartActivity startActivity = this.c;
                switch (b4) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b4 = 4;
        this.I = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                StartActivity startActivity = this.c;
                switch (b5) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b5 = 5;
        this.L = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b6 = b5;
                StartActivity startActivity = this.c;
                switch (b6) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b6 = 6;
        this.N = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b7 = b6;
                StartActivity startActivity = this.c;
                switch (b7) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b7 = 7;
        this.P = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                StartActivity startActivity = this.c;
                switch (b8) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b8 = 8;
        this.R = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b9 = b8;
                StartActivity startActivity = this.c;
                switch (b9) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b9 = 9;
        this.T = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b10 = b9;
                StartActivity startActivity = this.c;
                switch (b10) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b10 = 10;
        this.V = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b11 = b10;
                StartActivity startActivity = this.c;
                switch (b11) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b11 = 12;
        this.X = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b12 = b11;
                StartActivity startActivity = this.c;
                switch (b12) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b12 = HttpConstants.CR;
        this.i1 = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b13 = b12;
                StartActivity startActivity = this.c;
                switch (b13) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b13 = 14;
        this.z1 = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b14 = b13;
                StartActivity startActivity = this.c;
                switch (b14) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b14 = 15;
        this.B1 = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b15 = b14;
                StartActivity startActivity = this.c;
                switch (b15) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b15 = 0;
        this.D1 = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b16 = b15;
                StartActivity startActivity = this.c;
                switch (b16) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        final byte b16 = 1;
        this.F1 = myh.a(f2iVar, new Function0(this) { // from class: v2x
            public final /* synthetic */ StartActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b17 = b16;
                StartActivity startActivity = this.c;
                switch (b17) {
                    case 0:
                        wvh wvhVar = startActivity.C1;
                        if (wvhVar != null) {
                            return (fi8) wvhVar.get();
                        }
                        Intrinsics.l("lazyDeepLinkAnalytics");
                        throw null;
                    case 1:
                        wvh wvhVar2 = startActivity.E1;
                        if (wvhVar2 != null) {
                            return (lk3) wvhVar2.get();
                        }
                        Intrinsics.l("lazyBrazeDeepLinkParser");
                        throw null;
                    case 2:
                        wvh wvhVar3 = startActivity.C;
                        if (wvhVar3 != null) {
                            return (ag10) wvhVar3.get();
                        }
                        Intrinsics.l("lazyUpdateWorker");
                        throw null;
                    case 3:
                        wvh wvhVar4 = startActivity.E;
                        if (wvhVar4 != null) {
                            return (ah3) wvhVar4.get();
                        }
                        Intrinsics.l("lazyBottomNavLifecycleObserver");
                        throw null;
                    case 4:
                        wvh wvhVar5 = startActivity.H;
                        if (wvhVar5 != null) {
                            return (ntv) wvhVar5.get();
                        }
                        Intrinsics.l("lazySetAutomationDefaultsUseCase");
                        throw null;
                    case 5:
                        wvh wvhVar6 = startActivity.K;
                        if (wvhVar6 != null) {
                            return (m2q) wvhVar6.get();
                        }
                        Intrinsics.l("lazyPersistentAuthBackupOnStartPreference");
                        throw null;
                    case 6:
                        wvh wvhVar7 = startActivity.M;
                        if (wvhVar7 != null) {
                            return (rf2) wvhVar7.get();
                        }
                        Intrinsics.l("lazyAuthBackupRepository");
                        throw null;
                    case 7:
                        wvh wvhVar8 = startActivity.O;
                        if (wvhVar8 != null) {
                            return (d8w) wvhVar8.get();
                        }
                        Intrinsics.l("lazyShouldAttemptAuthRestoreFromBackup");
                        throw null;
                    case 8:
                        wvh wvhVar9 = startActivity.Q;
                        if (wvhVar9 != null) {
                            return (e8w) wvhVar9.get();
                        }
                        Intrinsics.l("lazyShouldBackupAuthOnStartup");
                        throw null;
                    case 9:
                        wvh wvhVar10 = startActivity.S;
                        if (wvhVar10 != null) {
                            return (q9w) wvhVar10.get();
                        }
                        Intrinsics.l("lazyShowAuthentication");
                        throw null;
                    case 10:
                        wvh wvhVar11 = startActivity.U;
                        if (wvhVar11 != null) {
                            return (ui8) wvhVar11.get();
                        }
                        Intrinsics.l("lazyDeepLinkParser2");
                        throw null;
                    case 11:
                        wvh wvhVar12 = startActivity.A;
                        if (wvhVar12 != null) {
                            return (noe) wvhVar12.get();
                        }
                        Intrinsics.l("lazyGetDeviceInformation");
                        throw null;
                    case 12:
                        wvh wvhVar13 = startActivity.W;
                        if (wvhVar13 != null) {
                            return (nj8) wvhVar13.get();
                        }
                        Intrinsics.l("lazyDeepLinkRouter");
                        throw null;
                    case 13:
                        wvh wvhVar14 = startActivity.Z;
                        if (wvhVar14 != null) {
                            return (jn3) wvhVar14.get();
                        }
                        Intrinsics.l("lazyBuildDefaultPostAuthNavStack");
                        throw null;
                    case 14:
                        wvh wvhVar15 = startActivity.y1;
                        if (wvhVar15 != null) {
                            return (sol) wvhVar15.get();
                        }
                        Intrinsics.l("lazyNavStackRouter");
                        throw null;
                    default:
                        wvh wvhVar16 = startActivity.A1;
                        if (wvhVar16 != null) {
                            return (tfj) wvhVar16.get();
                        }
                        Intrinsics.l("lazyLogWriter");
                        throw null;
                }
            }
        });
        this.J1 = new al5();
    }

    public final void H() {
        al5 al5Var = this.i;
        if (al5Var == null) {
            al5Var = new al5();
            this.i = al5Var;
        }
        al5 al5Var2 = al5Var;
        rew rewVar = new rew(new pq5(this, (byte) 7), (byte) 1);
        q0b q0bVar = this.q;
        if (q0bVar == null) {
            Intrinsics.l("workerScheduler");
            throw null;
        }
        gfw gfwVarL = rewVar.l(q0bVar);
        q0b q0bVar2 = this.q;
        if (q0bVar2 == null) {
            Intrinsics.l("workerScheduler");
            throw null;
        }
        ne5 ne5VarG = new zd5(gfwVarL.g(q0bVar2), new o6s(new ftu((byte) 20), (byte) 8), (byte) 2).g(tvu.e);
        kck kckVar = new kck(this, (byte) 1);
        h5e h5eVar = cn1.f;
        g5e g5eVar = cn1.e;
        int i = 0;
        Class<StartActivity> cls = StartActivity.class;
        al5Var2.a(cn1.i0(new re5(ne5VarG, h5eVar, h5eVar, g5eVar, g5eVar, kckVar), new m79(1, this, cls, "updateError", "updateError(Ljava/lang/Throwable;)V", i, (byte) 5), new feh(0, this, cls, "versionUpdateComplete", "versionUpdateComplete()V", i, (byte) 2)));
    }

    public final void I() {
        xvh xvhVar = this.B;
        String strB = ((noe) xvhVar.getValue()).b();
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("plain/text");
        intent.putExtra("android.intent.extra.EMAIL", new String[]{getString(R.string.email_address_contact)});
        intent.putExtra("android.intent.extra.SUBJECT", getString(R.string.email_subject_contact, strB));
        Application application = getApplication();
        AllTrailsApplication allTrailsApplication = application instanceof AllTrailsApplication ? (AllTrailsApplication) application : null;
        File fileF = allTrailsApplication != null ? pgj.F(allTrailsApplication, ((noe) xvhVar.getValue()).c((3 & 1) == 0, false)) : null;
        if (fileF != null) {
            intent.putExtra("android.intent.extra.STREAM", FileProvider.c(this, "com.alltrails.alltrails.provider", fileF)).getClass();
        } else {
            y.c("StartActivity", "failed to get log file uri", true);
        }
        intent.addFlags(1);
        startActivity(Intent.createChooser(intent, getString(R.string.send_mail)));
    }

    public final ofy J() {
        ofy ofyVar = this.y;
        if (ofyVar != null) {
            return ofyVar;
        }
        Intrinsics.l("telemetry");
        throw null;
    }

    public final void K(boolean z) {
        if (z) {
            H();
            return;
        }
        J().c(qq1.AppStart);
        ConfirmationDialogFragment confirmationDialogFragmentE = uwm.E(Level.TRACE_INT);
        confirmationDialogFragmentE.requireArguments().putInt("KEY_ICON_RESOURCE_ID", R.drawable.ic_lifeline_warning);
        confirmationDialogFragmentE.g0(getString(R.string.localization_required_no_network_title));
        confirmationDialogFragmentE.f0(getString(R.string.localization_required_no_network_retry_button));
        zf10 zf10Var = ((ag10) this.D.getValue()).n;
        if (zf10Var.getAllowContinueInEnglish()) {
            confirmationDialogFragmentE.c0(getString(R.string.localization_required_no_network_text_continue_available));
            confirmationDialogFragmentE.e0(getString(R.string.localization_required_no_network_continue_in_english));
        } else {
            confirmationDialogFragmentE.c0(getString(R.string.localization_required_no_network_text));
        }
        confirmationDialogFragmentE.u = new dgn((Object) this, (Object) zf10Var, (byte) 19);
        confirmationDialogFragmentE.b0(getSupportFragmentManager(), "ConfirmationDialogFragment");
        String strZ = s39.z("Update_Network_Prompt");
        String string = zf10Var.toString();
        HashMap map = new HashMap();
        String strK = fbu.k("update_reason", map, string, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        String strValueOf = String.valueOf(zf10Var.getAllowContinueInEnglish());
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("allow_continue_in_english"), strValueOf);
        r01.d(s39.z(strK), map2.isEmpty() ? null : new HashMap(map2));
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0202  */
    /* JADX WARN: Code duplicated, block: B:110:0x020c  */
    /* JADX WARN: Code duplicated, block: B:62:0x012e  */
    /* JADX WARN: Code duplicated, block: B:64:0x013b  */
    /* JADX WARN: Code duplicated, block: B:66:0x0146  */
    /* JADX WARN: Code duplicated, block: B:67:0x0150  */
    /* JADX WARN: Code duplicated, block: B:69:0x0153  */
    /* JADX WARN: Code duplicated, block: B:72:0x016d  */
    /* JADX WARN: Code duplicated, block: B:74:0x0176  */
    /* JADX WARN: Code duplicated, block: B:77:0x017b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0181  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code duplicated, block: B:81:0x0185  */
    public final Object L(yk6 yk6Var) {
        a3x a3xVar;
        Uri data;
        Object fctVar;
        String strL;
        hk8 hk8VarA;
        StartActivity startActivity;
        String str;
        String str2;
        hk8 hk8VarA2;
        StartActivity startActivity2;
        Object objA;
        String str3;
        xj8 xj8Var;
        xj8 xj8Var2;
        if (yk6Var instanceof a3x) {
            a3xVar = (a3x) yk6Var;
            int i = a3xVar.p;
            if ((i & Level.ALL_INT) != 0) {
                a3xVar.p = i - Level.ALL_INT;
            } else {
                a3xVar = new a3x(this, yk6Var);
            }
        } else {
            a3xVar = new a3x(this, yk6Var);
        }
        Object string = a3xVar.n;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = a3xVar.p;
        xvh xvhVar = this.V;
        xvh xvhVar2 = this.D1;
        xj8 xj8Var3 = null;
        if (i2 != 0) {
            if (i2 == 1) {
                data = a3xVar.h;
                hzg.W(string);
                str2 = (String) string;
                if (str2 == null) {
                    String string2 = data.toString();
                    string2.getClass();
                    N(string2, null);
                    return Unit.a;
                }
                hk8.Companion.getClass();
                hk8VarA2 = ek8.a(str2);
                if (hk8VarA2 != null) {
                    ((fi8) xvhVar2.getValue()).c(hk8VarA2);
                } else {
                    hk8VarA2 = null;
                }
                if (hk8VarA2 != null) {
                    ui8 ui8Var = (ui8) xvhVar.getValue();
                    a3xVar.h = null;
                    a3xVar.i = str2;
                    a3xVar.j = hk8VarA2;
                    a3xVar.k = null;
                    a3xVar.l = this;
                    a3xVar.p = 2;
                    objA = ui8Var.a(hk8VarA2, a3xVar);
                    if (objA != vo6Var) {
                        str3 = str2;
                        string = objA;
                        startActivity2 = this;
                    }
                    return vo6Var;
                }
                startActivity2 = this;
                startActivity2.G1 = xj8Var3;
                if (hk8VarA2 != null) {
                    xj8Var = this.G1;
                    if ((xj8Var instanceof rj8) || (xj8Var instanceof wj8)) {
                        N(str2, this.G1);
                    }
                } else {
                    N(str2, this.G1);
                }
            } else if (i2 == 2) {
                startActivity2 = a3xVar.l;
                hk8VarA2 = (hk8) a3xVar.j;
                str3 = a3xVar.i;
                hzg.W(string);
            } else {
                if (i2 != 3) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                startActivity = a3xVar.m;
                hk8VarA = a3xVar.k;
                str = (String) a3xVar.j;
                hzg.W(string);
                xj8Var3 = (xj8) string;
                strL = str;
                startActivity.G1 = xj8Var3;
                if (hk8VarA != null) {
                    xj8Var2 = this.G1;
                    if ((xj8Var2 instanceof rj8) || (xj8Var2 instanceof wj8)) {
                        N(strL, this.G1);
                    }
                } else {
                    N(strL, this.G1);
                }
            }
            xj8Var3 = (xj8) string;
            str2 = str3;
            startActivity2.G1 = xj8Var3;
            if (hk8VarA2 != null) {
                xj8Var = this.G1;
                if (xj8Var instanceof rj8) {
                    N(str2, this.G1);
                } else {
                    N(str2, this.G1);
                }
            } else {
                N(str2, this.G1);
            }
        } else {
            hzg.W(string);
            this.G1 = null;
            if (getIntent() != null) {
                Intent intent = getIntent();
                intent.getClass();
                data = intent.getData();
                if (data == null) {
                    try {
                        ect ectVar = gct.c;
                        fctVar = Uri.parse(intent.getStringExtra("uri"));
                    } catch (Throwable th) {
                        ect ectVar2 = gct.c;
                        fctVar = new fct(th);
                    }
                    if (fctVar instanceof fct) {
                        fctVar = null;
                    }
                    data = (Uri) fctVar;
                }
                if (data != null) {
                    String path = data.getPath();
                    if (path != null && StringsKt.L(path, "prompt_logs_export", false)) {
                        I();
                    }
                    if (Intrinsics.f(data.getHost(), "featureflagdefaults")) {
                        ntv.a((ntv) this.I.getValue(), this);
                        return Unit.a;
                    }
                    String host = data.getHost();
                    if ((host != null && host.length() != 0) || !Intrinsics.f(data.getQueryParameter("af_deeplink"), "true")) {
                        if (!CollectionsKt.O(data.getHost(), iz4.j("invalid.local.invali", "invalid.local.inv"))) {
                            a3xVar.h = data;
                            a3xVar.p = 1;
                            String host2 = data.getHost();
                            if (host2 != null && host2.hashCode() == 462123516 && host2.equals("ablink.email.invalid.local")) {
                                lk3 lk3Var = (lk3) this.F1.getValue();
                                String string3 = data.toString();
                                string3.getClass();
                                string = lk3Var.a(string3, a3xVar);
                            } else {
                                string = data.toString();
                            }
                            if (string != vo6Var) {
                                str2 = (String) string;
                                if (str2 == null) {
                                    String string4 = data.toString();
                                    string4.getClass();
                                    N(string4, null);
                                    return Unit.a;
                                }
                                hk8.Companion.getClass();
                                hk8VarA2 = ek8.a(str2);
                                if (hk8VarA2 != null) {
                                    ((fi8) xvhVar2.getValue()).c(hk8VarA2);
                                } else {
                                    hk8VarA2 = null;
                                }
                                if (hk8VarA2 != null) {
                                    ui8 ui8Var2 = (ui8) xvhVar.getValue();
                                    a3xVar.h = null;
                                    a3xVar.i = str2;
                                    a3xVar.j = hk8VarA2;
                                    a3xVar.k = null;
                                    a3xVar.l = this;
                                    a3xVar.p = 2;
                                    objA = ui8Var2.a(hk8VarA2, a3xVar);
                                    if (objA != vo6Var) {
                                        str3 = str2;
                                        string = objA;
                                        startActivity2 = this;
                                        xj8Var3 = (xj8) string;
                                        str2 = str3;
                                    }
                                } else {
                                    startActivity2 = this;
                                }
                                startActivity2.G1 = xj8Var3;
                                if (hk8VarA2 != null) {
                                    xj8Var = this.G1;
                                    if (xj8Var instanceof rj8) {
                                        N(str2, this.G1);
                                    } else {
                                        N(str2, this.G1);
                                    }
                                } else {
                                    N(str2, this.G1);
                                }
                            }
                        }
                    }
                    this.I1 = true;
                    return Unit.a;
                }
                if (Intrinsics.f(getIntent().getAction(), "com.google.android.gms.actions.SEARCH_ACTION")) {
                    String stringExtra = getIntent().getStringExtra("query");
                    if (stringExtra == null || StringsKt.T(stringExtra)) {
                        stringExtra = null;
                    }
                    if (stringExtra != null) {
                        strL = rr4.l("alltrails://search?query=", Uri.encode(stringExtra));
                        hk8.Companion.getClass();
                        hk8VarA = ek8.a(strL);
                        if (hk8VarA != null) {
                            ((fi8) xvhVar2.getValue()).c(hk8VarA);
                        } else {
                            hk8VarA = null;
                        }
                        if (hk8VarA != null) {
                            ui8 ui8Var3 = (ui8) xvhVar.getValue();
                            a3xVar.h = null;
                            a3xVar.i = null;
                            a3xVar.j = strL;
                            a3xVar.k = hk8VarA;
                            a3xVar.l = null;
                            a3xVar.m = this;
                            a3xVar.p = 3;
                            Object objA2 = ui8Var3.a(hk8VarA, a3xVar);
                            if (objA2 != vo6Var) {
                                str = strL;
                                string = objA2;
                                startActivity = this;
                                xj8Var3 = (xj8) string;
                                strL = str;
                            }
                        } else {
                            startActivity = this;
                        }
                        startActivity.G1 = xj8Var3;
                        if (hk8VarA != null) {
                            xj8Var2 = this.G1;
                            if (xj8Var2 instanceof rj8) {
                                N(strL, this.G1);
                            } else {
                                N(strL, this.G1);
                            }
                        } else {
                            N(strL, this.G1);
                        }
                    }
                }
                return vo6Var;
            }
        }
        return Unit.a;
    }

    public final void M() {
        String str;
        try {
            int i = getResources().getConfiguration().uiMode & 48;
            if (i != 16) {
                str = i != 32 ? "undefined" : "light";
            } else {
                str = "dark";
            }
            String strZ = s39.z("dark_mode_at_startup");
            HashMap map = new HashMap();
            map.put(s39.z(RtspHeaders.Values.MODE), str);
            r01.d(s39.z(strZ), !map.isEmpty() ? new HashMap(map) : null);
        } catch (Throwable th) {
            y.b("StartActivity", "something went wrong with logging dark mode", th);
        }
    }

    public final void N(String str, xj8 xj8Var) {
        xvh xvhVar = this.D1;
        if (xj8Var == null) {
            ((fi8) xvhVar.getValue()).b(str);
        } else {
            ((fi8) xvhVar.getValue()).a(xj8Var);
        }
        tfj.h((tfj) this.B1.getValue(), "StartActivity", rr4.l("DeepLinkParser2 found no deeplink for ", str), null, null, null, 28);
    }

    public final void O() {
        g0r g0rVar = this.r;
        if (g0rVar == null) {
            Intrinsics.l("preferencesManager");
            throw null;
        }
        Context baseContext = getBaseContext();
        baseContext.getClass();
        try {
            boolean zAreNotificationsEnabled = NotificationManagerCompat.from(baseContext).areNotificationsEnabled();
            if (g0rVar.a.getInt("preference_key_notification_status", 0) == 0) {
                r01.d("Push_Permission", sjk.e(new Pair("push_permission", zAreNotificationsEnabled ? "granted" : "denied"), new Pair("first_time", Boolean.TRUE)));
                g0rVar.i(zAreNotificationsEnabled ? 1 : -1, "preference_key_notification_status");
            } else {
                r01.d("Push_Permission", sjk.e(new Pair("push_permission", zAreNotificationsEnabled ? "granted" : "denied"), new Pair("first_time", Boolean.FALSE)));
                g0rVar.i(zAreNotificationsEnabled ? 1 : -1, "preference_key_notification_status");
            }
        } catch (Exception e) {
            y.b("NotificationLogUtil", "failed to log notification status", e);
        }
    }

    public final void P(boolean z) {
        y.e("StartActivity", "proceedToNextActivity");
        nj2 nj2Var = this.z;
        Continuation continuation = null;
        if (nj2Var == null) {
            Intrinsics.l("authSessionStateManager");
            throw null;
        }
        y.a("StartActivity", "Auth session state on startup: " + nj2Var.a());
        xj8 xj8Var = this.G1;
        vj8 vj8Var = xj8Var instanceof vj8 ? (vj8) xj8Var : null;
        if (vj8Var == null || vj8Var.a().isEmpty()) {
            vj8Var = null;
        }
        nj2 nj2Var2 = this.z;
        if (nj2Var2 == null) {
            Intrinsics.l("authSessionStateManager");
            throw null;
        }
        mj2 mj2VarA = nj2Var2.a();
        mj2 mj2Var = mj2.Invalid;
        xvh xvhVar = this.T;
        if (mj2VarA == mj2Var) {
            ((of2) ((q9w) xvhVar.getValue())).b(this, new kl2(vj8Var));
            return;
        }
        if (vj8Var != null) {
            ((nj8) this.X.getValue()).a(vj8Var);
            return;
        }
        if (this.I1) {
            ln1.f0(vbh.B(getLifecycle()), null, null, new a10((Object) this, z, continuation, (byte) 16), 3);
            return;
        }
        s9 s9Var = this.s;
        if (s9Var == null) {
            Intrinsics.l("withCurrentUser");
            throw null;
        }
        ws10 ws10Var = s9Var.a.k;
        ws10Var.getClass();
        if (!ws10Var.t()) {
            ((of2) ((q9w) xvhVar.getValue())).b(this, bl2.INSTANCE);
            return;
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new x2x(this, z, (Continuation) null), 3);
        Unit unit = Unit.a;
        hm2 hm2Var = this.t;
        if (hm2Var != null) {
            hm2Var.f();
        } else {
            Intrinsics.l("authenticationManager");
            throw null;
        }
    }

    @Override // defpackage.hu5
    public final void Q() {
        String strZ = s39.z("Preload Error Resolution Action");
        HashMap map = new HashMap();
        r01.d(fbu.k(LinkHeader.Parameters.Type, map, "ok", strZ), !map.isEmpty() ? new HashMap(map) : null);
        finish();
    }

    public final void R(Throwable th) {
        ConfirmationDialogFragment confirmationDialogFragmentE = uwm.E(Level.TRACE_INT);
        confirmationDialogFragmentE.requireArguments().putInt("KEY_ICON_RESOURCE_ID", R.drawable.ic_lifeline_warning);
        confirmationDialogFragmentE.g0(getString(R.string.localization_failed_title));
        confirmationDialogFragmentE.c0(getString(R.string.localization_failed_message));
        confirmationDialogFragmentE.f0(getString(R.string.localization_failed_retry_button));
        confirmationDialogFragmentE.e0(getString(R.string.localization_failed_email_us_button));
        String string = ((ag10) this.D.getValue()).n.toString();
        string.getClass();
        String strZ = s39.z("Update_Error");
        HashMap map = new HashMap();
        String strK = fbu.k("update_reason", map, string, strZ);
        HashMap map2 = !map.isEmpty() ? new HashMap(map) : null;
        String message = th.getMessage();
        if (map2 == null) {
            map2 = new HashMap();
        }
        map2.put(s39.z("error"), message);
        r01.d(s39.z(strK), map2.isEmpty() ? null : new HashMap(map2));
        confirmationDialogFragmentE.u = new hys(this, string, th, (byte) 9);
        confirmationDialogFragmentE.b0(getSupportFragmentManager(), "ConfirmationDialogFragment");
    }

    @Override // defpackage.hu5
    public final void e0() {
        String strZ = s39.z("Preload Error Resolution Action");
        HashMap map = new HashMap();
        r01.d(fbu.k(LinkHeader.Parameters.Type, map, "manage storage", strZ), !map.isEmpty() ? new HashMap(map) : null);
        startActivity(new Intent("android.settings.INTERNAL_STORAGE_SETTINGS"));
        finish();
    }

    @Override // android.app.Activity
    public final void finish() {
        super.finish();
        overridePendingTransition(0, 0);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) throws Exception {
        z930 dxwVar = Build.VERSION.SDK_INT >= 31 ? new dxw(this) : new z930(this);
        dxwVar.p();
        dxwVar.A(new qfu((byte) 14));
        super.onCreate(bundle);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        J().f(qq1.AppStart);
        J().f(qq1.AppStartEmbraceLegacy);
        ofy ofyVarJ = J();
        w2x w2xVar = w2x.ResetOneTimePerSessionFlags;
        ofyVarJ.f(w2xVar);
        try {
            new laz(ofyVarJ, w2xVar);
            g0r g0rVar = this.r;
            if (g0rVar == null) {
                Intrinsics.l("preferencesManager");
                throw null;
            }
            g0rVar.h("HAS_DIMISSED_MEMBER_SEARCH_PROMPT", false);
            g0r g0rVar2 = this.r;
            if (g0rVar2 == null) {
                Intrinsics.l("preferencesManager");
                throw null;
            }
            g0rVar2.h("HAS_SHOWN_GUIDE_LANGUAGE_DIALOG", false);
            ofyVarJ.c(w2xVar);
            ofy ofyVarJ2 = J();
            w2x w2xVar2 = w2x.LogPermissionStatus;
            ofyVarJ2.f(w2xVar2);
            try {
                new laz(ofyVarJ2, w2xVar2);
                O();
                ofyVarJ2.c(w2xVar2);
                ofy ofyVarJ3 = J();
                w2x w2xVar3 = w2x.LogDarkMode;
                ofyVarJ3.f(w2xVar3);
                try {
                    new laz(ofyVarJ3, w2xVar3);
                    M();
                    ofyVarJ3.c(w2xVar3);
                    this.H1 = ln1.f0(vbh.B(getLifecycle()), null, null, new djq(this, null), 3);
                    w7i w7iVarB = vbh.B(getLifecycle());
                    wvh wvhVar = this.Y;
                    if (wvhVar == null) {
                        Intrinsics.l("defaultDispatcherProvider");
                        throw null;
                    }
                    Object obj = wvhVar.get();
                    obj.getClass();
                    ln1.f0(w7iVarB, (CoroutineContext) obj, null, new x2x(this, continuation, (byte) 2), 2);
                    ofy ofyVarJ4 = J();
                    w2x w2xVar4 = w2x.ProcessLifecycleOwner;
                    ofyVarJ4.f(w2xVar4);
                    try {
                        new laz(ofyVarJ4, w2xVar4);
                        var.j.g.a((ah3) this.F.getValue());
                        ofyVarJ4.c(w2xVar4);
                    } catch (Exception e) {
                        ofyVarJ4.e(w2xVar4);
                        throw e;
                    }
                } catch (Exception e2) {
                    ofyVarJ3.e(w2xVar3);
                    throw e2;
                }
            } catch (Exception e3) {
                ofyVarJ2.e(w2xVar2);
                throw e3;
            }
        } catch (Exception e4) {
            ofyVarJ.e(w2xVar);
            throw e4;
        }
    }

    @Override // defpackage.z13, defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        bp1 bp1Var = this.u;
        if (bp1Var == null) {
            Intrinsics.l("appSessionPreferences");
            throw null;
        }
        if (bp1Var.a()) {
            bp1 bp1Var2 = this.u;
            if (bp1Var2 == null) {
                Intrinsics.l("appSessionPreferences");
                throw null;
            }
            bp1Var2.b();
        }
        this.J1.dispose();
        super.onDestroy();
    }

    @Override // androidx.activity.ComponentActivity, android.app.Activity
    public final void onNewIntent(Intent intent) {
        intent.getClass();
        super.onNewIntent(intent);
        setIntent(intent);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        q6c.c(this);
        r01.e("Start", this);
        r01.d("Start View", null);
        al5 al5Var = this.i;
        if (al5Var == null) {
            al5Var = new al5();
            this.i = al5Var;
        }
        byte b = 7;
        rew rewVar = new rew(new pq5(this, b), (byte) 1);
        q0b q0bVar = this.q;
        if (q0bVar == null) {
            Intrinsics.l("workerScheduler");
            throw null;
        }
        gfw gfwVarL = rewVar.l(q0bVar);
        q0b q0bVar2 = this.q;
        if (q0bVar2 != null) {
            al5Var.a(new bfw(gfwVarL.g(q0bVar2), new o6s(new ftu((byte) 19), b), (byte) 0).g(tvu.e).h(new qo4(new f3v(this, b), (byte) 5), cn1.g));
        } else {
            Intrinsics.l("workerScheduler");
            throw null;
        }
    }

    @Override // defpackage.hu5
    public final void p0() {
        try {
            I();
        } catch (Exception e) {
            y.b("StartActivity", "Error emailing log files", e);
        }
        finish();
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
