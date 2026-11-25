package com.alltrails.alltrails.ui.map;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.dy9;
import defpackage.rr4;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class EditWaypointActivity extends z13 {
    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_container);
        this.f = (Toolbar) findViewById(R.id.toolbar);
        B(null);
        setTitle(R.string.edit_waypoint_title);
        if (bundle == null) {
            long longExtra = getIntent().getLongExtra("KEY_MAP_LOCAL_ID", 0L);
            long longExtra2 = getIntent().getLongExtra("KEY_WAYPOINT_LOCAL_ID", 0L);
            double doubleExtra = getIntent().getDoubleExtra("KEY_LATITUDE", Double.MIN_VALUE);
            double doubleExtra2 = getIntent().getDoubleExtra("KEY_LONGITUDE", Double.MIN_VALUE);
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            EditWaypointFragment editWaypointFragment = new EditWaypointFragment();
            Bundle bundle2 = new Bundle(4);
            bundle2.putLong("KEY_MAP_LOCAL_ID", longExtra);
            bundle2.putLong("KEY_WAYPOINT_LOCAL_ID", longExtra2);
            bundle2.putDouble("KEY_LATITUDE", doubleExtra);
            bundle2.putDouble("KEY_LONGITUDE", doubleExtra2);
            editWaypointFragment.setArguments(bundle2);
            aVarD.n(R.id.full_screen_layout, editWaypointFragment, "EditWaypointFragment");
            aVarD.g();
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
