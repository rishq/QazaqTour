package com.alltrails.alltrails.ui.user.stats.v2;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.dy9;
import defpackage.k530;
import defpackage.mb20;
import defpackage.scj;
import defpackage.y30;
import defpackage.z13;
import defpackage.z30;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class UserStatsV2Activity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_fragment_placeholder);
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        Bundle extras = getIntent().getExtras();
        if (extras == null) {
            k530.f("user remote id must be provided");
            return;
        }
        long j = extras.getLong("USER_REMOTE_ID");
        y30 y30Var = z30.Companion;
        Bundle extras2 = getIntent().getExtras();
        String string = extras2 != null ? extras2.getString("USER_UUID") : null;
        y30Var.getClass();
        mb20 mb20VarA = y30.a(string);
        Bundle extras3 = getIntent().getExtras();
        aVar.n(R.id.full_screen_layout, scj.G(j, mb20VarA, extras3 != null ? extras3.getString("DEEP_LINK_ACHIEVEMENT") : null), "UserStatsV2Activity");
        aVar.g();
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
