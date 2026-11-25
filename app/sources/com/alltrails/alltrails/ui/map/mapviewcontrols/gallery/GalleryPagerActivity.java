package com.alltrails.alltrails.ui.map.mapviewcontrols.gallery;

import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import defpackage.dy9;
import defpackage.myh;
import defpackage.rr4;
import defpackage.s7c;
import defpackage.us5;
import defpackage.uwm;
import defpackage.v2y;
import defpackage.z13;
import io.netty.handler.codec.http.HttpConstants;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class GalleryPagerActivity extends z13 {
    public static final /* synthetic */ int r = 0;
    public final v2y q = myh.b(new s7c(this, HttpConstants.CR));

    static {
        new us5((byte) 12, false);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.empty_frame_layout);
        if (getSupportFragmentManager().F("GalleryPagerFragment") == null) {
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.j(R.id.empty_frame_layout, uwm.D((String) this.q.getValue()), null, 1);
            aVarD.g();
        }
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
