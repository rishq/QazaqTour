package com.qazaqtour.infra.ui.exoplayer;

import android.os.Bundle;
import androidx.activity.ComponentActivity;
import defpackage.a3e;
import defpackage.dy9;
import defpackage.fhe;
import defpackage.gh5;
import defpackage.il20;
import defpackage.luf;
import defpackage.m4g;
import defpackage.mg5;
import defpackage.u84;
import defpackage.wh;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class FullScreenVideoActivity extends ComponentActivity implements fhe {
    public static final /* synthetic */ int g = 0;
    public volatile wh c;
    public final Object d = new Object();
    public boolean e = false;
    public m4g f;

    public FullScreenVideoActivity() {
        addOnContextAvailableListener(new luf(this, (byte) 2));
    }

    @Override // defpackage.ehe
    public final Object C() {
        return r().C();
    }

    @Override // androidx.activity.ComponentActivity, defpackage.ijf
    public final il20 getDefaultViewModelProviderFactory() {
        return u84.x(this, super.getDefaultViewModelProviderFactory());
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        s(bundle);
        dy9.b(this, null, 3);
        mg5.a(this, new gh5(true, -54970986, new a3e(this, (byte) 0)));
    }

    @Override // android.app.Activity
    public final void onDestroy() {
        super.onDestroy();
        r().a();
    }

    public final wh r() {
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

    public final void s(Bundle bundle) {
        super.onCreate(bundle);
        r().c();
    }
}
