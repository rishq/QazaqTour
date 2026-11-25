package com.alltrails.alltrails.ui.guides;

import android.os.Bundle;
import androidx.fragment.app.y;
import com.alltrails.alltrails.ui.guides.GuideActivity;
import defpackage.aqu;
import defpackage.da2;
import defpackage.f2i;
import defpackage.gh5;
import defpackage.har;
import defpackage.hk;
import defpackage.idf;
import defpackage.ln1;
import defpackage.mg5;
import defpackage.myh;
import defpackage.q0b;
import defpackage.r07;
import defpackage.r7s;
import defpackage.roy;
import defpackage.v2y;
import defpackage.vbh;
import defpackage.wj;
import defpackage.wvh;
import defpackage.x5;
import defpackage.xvh;
import defpackage.yj;
import defpackage.z13;
import defpackage.z8f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class GuideActivity extends z13 {
    public static final /* synthetic */ int C = 0;
    public final yj A;
    public final v2y B;
    public aqu q;
    public wvh r;
    public final xvh s;
    public wvh t;
    public final xvh u;
    public r7s v;
    public q0b w;
    public da2 x;
    public har y;
    public final v2y z;

    public GuideActivity() {
        final byte b = 0;
        Function0 function0 = new Function0(this) { // from class: w8f
            public final /* synthetic */ GuideActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                GuideActivity guideActivity = this.c;
                switch (b2) {
                    case 0:
                        wvh wvhVar = guideActivity.r;
                        if (wvhVar != null) {
                            return (jiu) wvhVar.get();
                        }
                        Intrinsics.l("lazyAddToListController");
                        throw null;
                    case 1:
                        wvh wvhVar2 = guideActivity.t;
                        if (wvhVar2 != null) {
                            return (a8e) wvhVar2.get();
                        }
                        Intrinsics.l("lazyGalleryDataManager");
                        throw null;
                    default:
                        int i = GuideActivity.C;
                        y supportFragmentManager = guideActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(guideActivity, supportFragmentManager);
                }
            }
        };
        f2i f2iVar = f2i.NONE;
        this.s = myh.a(f2iVar, function0);
        final byte b2 = 1;
        this.u = myh.a(f2iVar, new Function0(this) { // from class: w8f
            public final /* synthetic */ GuideActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                GuideActivity guideActivity = this.c;
                switch (b3) {
                    case 0:
                        wvh wvhVar = guideActivity.r;
                        if (wvhVar != null) {
                            return (jiu) wvhVar.get();
                        }
                        Intrinsics.l("lazyAddToListController");
                        throw null;
                    case 1:
                        wvh wvhVar2 = guideActivity.t;
                        if (wvhVar2 != null) {
                            return (a8e) wvhVar2.get();
                        }
                        Intrinsics.l("lazyGalleryDataManager");
                        throw null;
                    default:
                        int i = GuideActivity.C;
                        y supportFragmentManager = guideActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(guideActivity, supportFragmentManager);
                }
            }
        });
        this.z = myh.b(new x5(this, this, (byte) 25));
        byte b3 = 6;
        this.A = registerForActivityResult(new wj(b3), new hk(this, b3));
        final byte b4 = 2;
        this.B = myh.b(new Function0(this) { // from class: w8f
            public final /* synthetic */ GuideActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                GuideActivity guideActivity = this.c;
                switch (b5) {
                    case 0:
                        wvh wvhVar = guideActivity.r;
                        if (wvhVar != null) {
                            return (jiu) wvhVar.get();
                        }
                        Intrinsics.l("lazyAddToListController");
                        throw null;
                    case 1:
                        wvh wvhVar2 = guideActivity.t;
                        if (wvhVar2 != null) {
                            return (a8e) wvhVar2.get();
                        }
                        Intrinsics.l("lazyGalleryDataManager");
                        throw null;
                    default:
                        int i = GuideActivity.C;
                        y supportFragmentManager = guideActivity.getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        return new q06(guideActivity, supportFragmentManager);
                }
            }
        });
    }

    public final idf H() {
        return (idf) this.z.getValue();
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        roy.n(getWindow(), true);
        mg5.a(this, new gh5(true, -880430448, new r07((Object) this, (byte) 28)));
        ln1.f0(vbh.B(getLifecycle()), null, null, new z8f(this, null, (byte) 1), 3);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onPause() {
        super.onPause();
        H().H6();
    }

    @Override // defpackage.z13, androidx.fragment.app.q, android.app.Activity
    public final void onResume() {
        super.onResume();
        H().I6();
        H().E6();
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
