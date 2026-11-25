package com.qazaqtour.onboarding.ui.welcome;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import defpackage.dy9;
import defpackage.mk1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class PlusWelcomeActivity extends mk1 {
    public static final /* synthetic */ int c = 0;

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        overridePendingTransition(R.anim.fade_in_400_ms, R.anim.fade_out_400_ms);
        setContentView(R.layout.activity_generic_fragment_placeholder);
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.n(R.id.full_screen_layout, new PlusWelcomeFragment(), null);
        if (isFinishing()) {
            return;
        }
        aVar.h(true, true);
    }
}
