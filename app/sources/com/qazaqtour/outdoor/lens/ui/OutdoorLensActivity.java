package com.qazaqtour.outdoor.lens.ui;

import android.R;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.ar.finder.ui.ArFinderPermissionFragment;
import com.qazaqtour.outdoor.lens.ui.OutdoorLensActivity;
import defpackage.a930;
import defpackage.aqu;
import defpackage.cph;
import defpackage.dol;
import defpackage.dy9;
import defpackage.ejf;
import defpackage.el20;
import defpackage.emn;
import defpackage.f2i;
import defpackage.g7;
import defpackage.geo;
import defpackage.hph;
import defpackage.hrm;
import defpackage.htn;
import defpackage.ido;
import defpackage.jdo;
import defpackage.jrn;
import defpackage.ky1;
import defpackage.ln1;
import defpackage.mk1;
import defpackage.myh;
import defpackage.n4l;
import defpackage.ofy;
import defpackage.p1;
import defpackage.p61;
import defpackage.qi9;
import defpackage.rhm;
import defpackage.tos;
import defpackage.uos;
import defpackage.ut3;
import defpackage.v0k;
import defpackage.vbh;
import defpackage.wpn;
import defpackage.wvh;
import defpackage.xvh;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class OutdoorLensActivity extends mk1 implements hph, v0k, ejf {
    public static final /* synthetic */ int t = 0;
    public el20 c;
    public wvh d;
    public final xvh e;
    public wvh f;
    public final xvh g;
    public wvh h;
    public aqu i;
    public qi9 j;
    public ofy k;
    public final g7 l;
    public final g7 m;
    public final g7 n;
    public final g7 o;
    public final g7 p;
    public final g7 q;
    public final g7 r;
    public dol s;

    public OutdoorLensActivity() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.e = myh.a(f2iVar, function0);
        final byte b2 = 1;
        this.g = myh.a(f2iVar, new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        });
        final byte b3 = 2;
        myh.a(f2iVar, new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b4) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        });
        final byte b4 = 3;
        Function0 function1 = new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b5) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        };
        uos uosVar = tos.a;
        final byte b5 = 8;
        final byte b6 = 9;
        this.l = new g7(uosVar.b(geo.class), new jdo(this, b5), function1, new jdo(this, b6));
        final byte b7 = 4;
        this.m = new g7(uosVar.b(ky1.class), new jdo(this, (byte) 10), new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b8 = b7;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b8) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        }, new jdo(this, (byte) 11));
        final byte b8 = 5;
        this.n = new g7(uosVar.b(cph.class), new jdo(this, (byte) 12), new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b9 = b8;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b9) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        }, new jdo(this, HttpConstants.CR));
        final byte b9 = 6;
        this.o = new g7(uosVar.b(emn.class), new jdo(this, b), new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b10 = b9;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b10) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        }, new jdo(this, b2));
        final byte b10 = 7;
        this.p = new g7(uosVar.b(htn.class), new jdo(this, b3), new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b11 = b10;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b11) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        }, new jdo(this, b4));
        this.q = new g7(uosVar.b(wpn.class), new jdo(this, b7), new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b11 = b5;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b11) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        }, new jdo(this, b8));
        this.r = new g7(uosVar.b(jrn.class), new jdo(this, b9), new Function0(this) { // from class: edo
            public final /* synthetic */ OutdoorLensActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b11 = b6;
                OutdoorLensActivity outdoorLensActivity = this.c;
                switch (b11) {
                    case 0:
                        wvh wvhVar = outdoorLensActivity.d;
                        if (wvhVar != null) {
                            return (da2) wvhVar.get();
                        }
                        Intrinsics.l("attemptDefaultLayerDownloadUseCaseProvider");
                        throw null;
                    case 1:
                        wvh wvhVar2 = outdoorLensActivity.f;
                        if (wvhVar2 != null) {
                            return (gph) wvhVar2.get();
                        }
                        Intrinsics.l("landmarkLensActivityNavigationProvider");
                        throw null;
                    case 2:
                        wvh wvhVar3 = outdoorLensActivity.h;
                        if (wvhVar3 != null) {
                            return (baw) wvhVar3.get();
                        }
                        Intrinsics.l("showUpsellLazy");
                        throw null;
                    case 3:
                        int i = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 4:
                        int i2 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 5:
                        int i3 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 6:
                        int i4 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 7:
                        int i5 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    case 8:
                        int i6 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                    default:
                        int i7 = OutdoorLensActivity.t;
                        return outdoorLensActivity.t();
                }
            }
        }, new jdo(this, b10));
    }

    @Override // defpackage.v0k
    public final void X2(String str, String str2) {
        str.getClass();
        str2.getClass();
        geo geoVarS = s();
        ln1.f0(a930.G(geoVarS), null, null, new n4l(geoVarS, str, str2, null, (byte) 6), 3);
    }

    @Override // defpackage.ejf
    public final p61 androidInjector() {
        qi9 qi9Var = this.j;
        if (qi9Var != null) {
            return qi9Var;
        }
        Intrinsics.l("dispatchingAndroidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        ut3.w0(this);
        super.onCreate(bundle);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new ido(this, continuation, (byte) 5), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new ido(this, continuation, (byte) 1), 3);
        ln1.f0(vbh.B(getLifecycle()), null, null, new ido(this, continuation, (byte) 3), 3);
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onStart() {
        super.onStart();
        ky1 ky1Var = (ky1) this.m.getValue();
        int i = 0;
        int i2 = 0;
        Class<OutdoorLensActivity> cls = OutdoorLensActivity.class;
        ln1.f0(a930.G(ky1Var), null, null, new p1((Object) ky1Var, (Object) new hrm(i2, this, cls, "showSetupFragment", "showSetupFragment()V", i, (byte) 22), (Object) new hrm(i2, this, cls, "showSetupFragment", "showSetupFragment()V", i, (byte) 23), (Continuation) null, (byte) 8), 3);
    }

    public final geo s() {
        return (geo) this.l.getValue();
    }

    public final el20 t() {
        el20 el20Var = this.c;
        if (el20Var != null) {
            return el20Var;
        }
        Intrinsics.l("viewModelFactory");
        throw null;
    }

    public final void u() {
        if (this.s != null) {
            return;
        }
        ArFinderPermissionFragment arFinderPermissionFragment = new ArFinderPermissionFragment();
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.n(R.id.content, arFinderPermissionFragment, "ArFinderPermissionFragment");
        aVar.g();
    }

    @Override // defpackage.v0k
    public final void w4(String str) {
        geo geoVarS = s();
        ln1.f0(a930.G(geoVarS), null, null, new rhm(str, geoVarS, null, (byte) 18), 3);
    }
}
