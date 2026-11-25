package com.alltrails.alltrails.healthconnect;

import android.net.Uri;
import android.os.Bundle;
import com.alltrails.alltrails.R;
import defpackage.l3j;
import defpackage.mk1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class PermissionsRationaleActivity extends mk1 {
    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        String string = getString(R.string.link_privacy);
        string.getClass();
        Uri uri = Uri.parse(string);
        uri.getClass();
        l3j.M(this, uri, 60);
        finish();
    }
}
