package com.alltrails.alltrails.ui.parkdownloadeducation;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.parks.download.ui.education.navigation.ParkDownloadEducationFragment;
import defpackage.dy9;
import defpackage.egn;
import defpackage.f2i;
import defpackage.k530;
import defpackage.kap;
import defpackage.ln1;
import defpackage.myh;
import defpackage.oap;
import defpackage.q2j;
import defpackage.qyn;
import defpackage.rr4;
import defpackage.vbh;
import defpackage.wvh;
import defpackage.xvh;
import defpackage.yj;
import defpackage.z13;
import io.netty.handler.codec.http.HttpConstants;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class ParkDownloadEducationActivity extends z13 {
    public static final /* synthetic */ int u = 0;
    public oap q;
    public wvh r;
    public final xvh s = myh.a(f2i.NONE, new qyn(this, (byte) 8));
    public final yj t = q2j.T(this, new egn(this, HttpConstants.CR));

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        Continuation continuation = null;
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_container_no_toolbar);
        byte b = 1;
        if (getSupportFragmentManager().F("ParkDownloadEducationFragment") == null) {
            ParkDownloadEducationFragment.ParkDownloadEducationInfo parkDownloadEducationInfo = (ParkDownloadEducationFragment.ParkDownloadEducationInfo) getIntent().getParcelableExtra("ParkDownloadEducationActivity.ParkDownloadEducationInfoKey");
            if (parkDownloadEducationInfo == null) {
                k530.f("Park Dl Edu Info required");
                return;
            }
            ParkDownloadEducationFragment parkDownloadEducationFragment = new ParkDownloadEducationFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putLong("parkIdKey", parkDownloadEducationInfo.b);
            bundle2.putString("parkName", parkDownloadEducationInfo.c);
            Integer num = parkDownloadEducationInfo.d;
            if (num != null) {
                bundle2.putInt("parkTrailCount", num.intValue());
            }
            Long l = parkDownloadEducationInfo.e;
            if (l != null) {
                bundle2.putLong("parkDownloadSizeMb", l.longValue());
            }
            bundle2.putInt("parkDownloadEducationLocationKey", parkDownloadEducationInfo.f.ordinal());
            parkDownloadEducationFragment.setArguments(bundle2);
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.j(R.id.full_screen_layout, parkDownloadEducationFragment, "ParkDownloadEducationFragment", 1);
            aVarD.g();
        }
        ln1.f0(vbh.B(getLifecycle()), null, null, new kap(this, continuation, b), 3);
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
