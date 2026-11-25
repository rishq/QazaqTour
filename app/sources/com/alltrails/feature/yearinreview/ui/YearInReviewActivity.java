package com.alltrails.feature.yearinreview.ui;

import android.os.Bundle;
import defpackage.bc30;
import defpackage.byx;
import defpackage.dy9;
import defpackage.f3y;
import defpackage.fhe;
import defpackage.gh5;
import defpackage.il20;
import defpackage.luf;
import defpackage.mg5;
import defpackage.mk1;
import defpackage.mxt;
import defpackage.u84;
import defpackage.wh;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class YearInReviewActivity extends mk1 implements fhe {
    public static final /* synthetic */ int g = 0;
    public volatile wh c;
    public final Object d = new Object();
    public boolean e = false;
    public mxt f;

    public YearInReviewActivity() {
        addOnContextAvailableListener(new luf(this, (byte) 5));
    }

    @Override // defpackage.ehe
    public final Object C() {
        return s().C();
    }

    @Override // androidx.activity.ComponentActivity, defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        return u84.x(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        dy9.a(this, new f3y(0, 0, 2, new byx(false)), new f3y(0, 0, 2, new byx(false)));
        t(bundle);
        mg5.a(this, new gh5(true, 55347507, new bc30(this, (byte) 0)));
    }

    @Override // defpackage.mk1, androidx.fragment.app.q, android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        s().a();
    }

    public final wh s() {
        if (this.c == null) {
            synchronized (this.d) {
                try {
                    if (this.c == null) {
                        this.c = new wh(this);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.c;
    }

    public final void t(Bundle bundle) {
        super.onCreate(bundle);
        s().c();
    }
}
