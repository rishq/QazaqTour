package com.qazaqtour.qazaqtour.ui.user;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import defpackage.dy9;
import defpackage.evg;
import defpackage.z13;
import java.text.DateFormat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class CalorieInfoActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_multiline_toolbar);
        this.f = (Toolbar) findViewById(R.id.toolbar);
        B(null);
        setTitle(getString(R.string.calorie_info_title));
        if (bundle == null) {
            DateFormat dateFormat = CalorieInfoFragment.q;
            CalorieInfoFragment calorieInfoFragmentR = evg.R();
            y supportFragmentManager = getSupportFragmentManager();
            supportFragmentManager.getClass();
            a aVar = new a(supportFragmentManager);
            aVar.n(R.id.full_screen_layout, calorieInfoFragmentR, "CalorieInfoFragment");
            aVar.g();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        if (isFinishing() || getSupportFragmentManager().Z(-1, 0)) {
            return true;
        }
        finish();
        return true;
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
