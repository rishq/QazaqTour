package com.qazaqtour.qazaqtour.ui.photo;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.util.Pair;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import defpackage.roy;
import defpackage.rr4;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class PhotoGalleryActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    public static Intent H(Context context, long j, long j2) {
        Intent intent = new Intent(context, (Class<?>) PhotoGalleryActivity.class);
        intent.putExtra("is recording key", true);
        intent.putExtra("MAP_LOCAL_ID", j);
        intent.putExtra("PHOTO_LOCAL_ID", j2);
        return intent;
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_photo_gallery);
        roy.n(getWindow(), false);
        this.f = (Toolbar) findViewById(R.id.toolbar);
        Pair pair = null;
        B(null);
        if (bundle == null) {
            long longExtra = getIntent().getLongExtra("PHOTO_LOCAL_ID", 0L);
            long longExtra2 = getIntent().getLongExtra("PHOTO_REMOTE_ID", 0L);
            long longExtra3 = getIntent().getLongExtra("MAP_LOCAL_ID", 0L);
            long longExtra4 = getIntent().getLongExtra("USER_REMOTE_ID", 0L);
            String stringExtra = getIntent().getStringExtra("USER_UUID");
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            if (longExtra3 != 0) {
                TrackDetailsPhotoFragment trackDetailsPhotoFragmentF0 = TrackDetailsPhotoFragment.f0(longExtra3, longExtra);
                trackDetailsPhotoFragmentF0.g0(this);
                pair = new Pair("TrackDetailsPhotoFragment", trackDetailsPhotoFragmentF0);
            } else if (longExtra4 != 0) {
                pair = new Pair("UserPhotoFragment", UserPhotoFragment.f0(longExtra4, longExtra, longExtra2, stringExtra));
            }
            if (pair != null) {
                aVarD.n(R.id.full_screen_layout, (Fragment) pair.second, (String) pair.first);
            }
            aVarD.g();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332 || isFinishing() || getSupportFragmentManager().Z(-1, 0)) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
