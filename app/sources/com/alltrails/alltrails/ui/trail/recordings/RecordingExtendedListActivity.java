package com.alltrails.alltrails.ui.trail.recordings;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.dbu;
import defpackage.dy9;
import defpackage.ezz;
import defpackage.k530;
import defpackage.z13;
import java.io.Serializable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class RecordingExtendedListActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_container_flat_toolbar);
        this.f = (Toolbar) findViewById(R.id.toolbar);
        B(null);
        y supportFragmentManager = getSupportFragmentManager();
        TrailDetailsRecordingListFragment.H.getClass();
        if (supportFragmentManager.F("TrailDetailsRecordingListFragment") == null) {
            long longExtra = getIntent().getLongExtra("trail_remote_id_key", 0L);
            Serializable serializableExtra = getIntent().getSerializableExtra("NAVIGATION_SOURCE_KEY");
            ezz ezzVar = serializableExtra instanceof ezz ? (ezz) serializableExtra : null;
            if (ezzVar == null) {
                k530.f("navigationSource is a required arg");
                return;
            }
            TrailDetailsRecordingListFragment trailDetailsRecordingListFragmentG = dbu.g(longExtra, 0, ezzVar, false);
            y supportFragmentManager2 = getSupportFragmentManager();
            supportFragmentManager2.getClass();
            a aVar = new a(supportFragmentManager2);
            aVar.n(R.id.full_screen_layout, trailDetailsRecordingListFragmentG, "TrailDetailsRecordingListFragment");
            aVar.g();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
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
