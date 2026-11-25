package com.alltrails.alltrails.ui.photo;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.egj;
import defpackage.roy;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class TrailPhotoEditActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        TrailPhotoEditFragment trailPhotoEditFragmentT;
        super.onCreate(bundle);
        roy.n(getWindow(), false);
        setContentView(R.layout.activity_generic_container);
        this.f = (Toolbar) findViewById(R.id.toolbar);
        B(getString(R.string.edit_caption_title));
        long longExtra = getIntent().getLongExtra("TRAIL_PHOTO_LOCAL_ID", -1L);
        long longExtra2 = getIntent().getLongExtra("MAP_PHOTO_LOCAL_ID", -1L);
        if (longExtra != -1) {
            trailPhotoEditFragmentT = egj.U(longExtra);
        } else {
            if (longExtra2 == -1) {
                finish();
                return;
            }
            trailPhotoEditFragmentT = egj.T(longExtra2);
        }
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        a aVar = new a(supportFragmentManager);
        aVar.n(R.id.full_screen_layout, trailPhotoEditFragmentT, "TrailPhotoEditFragment");
        aVar.h(true, true);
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
