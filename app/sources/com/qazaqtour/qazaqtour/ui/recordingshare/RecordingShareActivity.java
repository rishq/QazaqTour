package com.qazaqtour.qazaqtour.ui.recordingshare;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.appcompat.widget.Toolbar;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import com.qazaqtour.qazaqtour.ui.recordingshare.RecordingShareActivity;
import defpackage.dy9;
import defpackage.myh;
import defpackage.rr4;
import defpackage.u2j;
import defpackage.v2y;
import defpackage.z13;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class RecordingShareActivity extends z13 {
    public static final /* synthetic */ int u = 0;
    public final v2y q;
    public final v2y r;
    public final v2y s;
    public final v2y t;

    public RecordingShareActivity() {
        final byte b = 0;
        this.q = myh.b(new Function0(this) { // from class: vhs
            public final /* synthetic */ RecordingShareActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b2 = b;
                RecordingShareActivity recordingShareActivity = this.c;
                switch (b2) {
                    case 0:
                        int i = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the remote id key", 0L));
                    case 1:
                        int i2 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the local id key", 0L));
                    case 2:
                        int i3 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the preselected photo id key", 0L));
                    default:
                        int i4 = RecordingShareActivity.u;
                        return Boolean.valueOf(recordingShareActivity.getIntent().getBooleanExtra("this is the new recording key", false));
                }
            }
        });
        final byte b2 = 1;
        this.r = myh.b(new Function0(this) { // from class: vhs
            public final /* synthetic */ RecordingShareActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b3 = b2;
                RecordingShareActivity recordingShareActivity = this.c;
                switch (b3) {
                    case 0:
                        int i = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the remote id key", 0L));
                    case 1:
                        int i2 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the local id key", 0L));
                    case 2:
                        int i3 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the preselected photo id key", 0L));
                    default:
                        int i4 = RecordingShareActivity.u;
                        return Boolean.valueOf(recordingShareActivity.getIntent().getBooleanExtra("this is the new recording key", false));
                }
            }
        });
        final byte b3 = 2;
        this.s = myh.b(new Function0(this) { // from class: vhs
            public final /* synthetic */ RecordingShareActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b4 = b3;
                RecordingShareActivity recordingShareActivity = this.c;
                switch (b4) {
                    case 0:
                        int i = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the remote id key", 0L));
                    case 1:
                        int i2 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the local id key", 0L));
                    case 2:
                        int i3 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the preselected photo id key", 0L));
                    default:
                        int i4 = RecordingShareActivity.u;
                        return Boolean.valueOf(recordingShareActivity.getIntent().getBooleanExtra("this is the new recording key", false));
                }
            }
        });
        final byte b4 = 3;
        this.t = myh.b(new Function0(this) { // from class: vhs
            public final /* synthetic */ RecordingShareActivity c;

            {
                this.c = this;
            }

            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                byte b5 = b4;
                RecordingShareActivity recordingShareActivity = this.c;
                switch (b5) {
                    case 0:
                        int i = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the remote id key", 0L));
                    case 1:
                        int i2 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the local id key", 0L));
                    case 2:
                        int i3 = RecordingShareActivity.u;
                        return Long.valueOf(recordingShareActivity.getIntent().getLongExtra("this is the preselected photo id key", 0L));
                    default:
                        int i4 = RecordingShareActivity.u;
                        return Boolean.valueOf(recordingShareActivity.getIntent().getBooleanExtra("this is the new recording key", false));
                }
            }
        });
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_container);
        this.f = (Toolbar) findViewById(R.id.toolbar);
        B(getString(R.string.share_recording_title));
        if (getSupportFragmentManager().F("RecordingShareFragment") == null) {
            RecordingShareFragment recordingShareFragmentK = u2j.K(((Boolean) this.t.getValue()).booleanValue(), ((Number) this.q.getValue()).longValue(), ((Number) this.r.getValue()).longValue(), ((Number) this.s.getValue()).longValue());
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.j(R.id.full_screen_layout, recordingShareFragmentK, "RecordingShareFragment", 1);
            aVarD.g();
        }
    }

    @Override // android.app.Activity
    public final boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getClass();
        if (menuItem.getItemId() != 16908332) {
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
