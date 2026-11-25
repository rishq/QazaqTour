package com.alltrails.alltrails.ui.map;

import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.dy9;
import defpackage.kdw;
import defpackage.xb;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class TrackingSaveTrailSelectionListActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        long longExtra = getIntent().getLongExtra("KEY_MAP_LOCAL_ID", 0L);
        long longExtra2 = getIntent().getLongExtra("KEY_TRAIL_REMOTE_ID", 0L);
        setContentView(R.layout.activity_save_trail_selection_list);
        View viewFindViewById = findViewById(R.id.toolbar);
        viewFindViewById.getClass();
        Toolbar toolbar = (Toolbar) viewFindViewById;
        this.f = toolbar;
        setSupportActionBar(toolbar);
        xb supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.v();
            supportActionBar.q(true);
            supportActionBar.t(R.drawable.ic_denali_close);
            supportActionBar.s(false);
        }
        if (bundle == null) {
            TrackingSaveTrailSelectionListFragment.t.getClass();
            TrackingSaveTrailSelectionListFragment trackingSaveTrailSelectionListFragmentK = kdw.k(longExtra, longExtra2);
            trackingSaveTrailSelectionListFragmentK.a0(this);
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.n(R.id.full_screen_layout, trackingSaveTrailSelectionListFragmentK, "TrackingSaveTrailSelectionListFragment");
            aVar.g();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        y supportFragmentManager = getSupportFragmentManager();
        supportFragmentManager.getClass();
        if (supportFragmentManager.K() == 0) {
            finish();
            return true;
        }
        supportFragmentManager.X();
        return true;
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
