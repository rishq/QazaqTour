package com.alltrails.alltrails.ui.referral;

import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.alltrails.ui.referral.invite.ReferralInviteFragment;
import defpackage.awd;
import defpackage.dy9;
import defpackage.ek20;
import defpackage.myh;
import defpackage.rr4;
import defpackage.us5;
import defpackage.v2y;
import defpackage.w8r;
import defpackage.z13;
import defpackage.z68;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class ReferralActivity extends z13 {
    public static final /* synthetic */ int r = 0;
    public final v2y q = myh.b(new w8r(this, 7));

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        LayoutInflater layoutInflater = getLayoutInflater();
        int i = awd.u;
        DataBinderMapperImpl dataBinderMapperImpl = z68.a;
        awd awdVar = (awd) ek20.i(layoutInflater, R.layout.fragment_container, null, false, null);
        awdVar.getClass();
        setContentView(awdVar.d);
        if (!getSupportFragmentManager().c.f().isEmpty() || getIntent() == null) {
            return;
        }
        y supportFragmentManager = getSupportFragmentManager();
        a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
        ReferralInviteFragment.l.getClass();
        aVarD.n(R.id.full_screen_layout, us5.h(), "ReferralInviteFragment");
        aVarD.g();
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
