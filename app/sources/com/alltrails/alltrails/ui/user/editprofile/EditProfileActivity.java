package com.alltrails.alltrails.ui.user.editprofile;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.dy9;
import defpackage.oq9;
import defpackage.szr;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class EditProfileActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        szr.f(getOnBackPressedDispatcher(), this, new oq9((Object) this, (byte) 5), 2);
        setContentView(R.layout.empty_frame_layout);
        if (getSupportFragmentManager().F("EditProfileFragment") == null) {
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.d("EditProfileFragment");
            aVar.j(R.id.empty_frame_layout, new EditProfileFragment(), "EditProfileFragment", 1);
            aVar.g();
        }
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
