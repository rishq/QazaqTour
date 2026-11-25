package com.qazaqtour.invalid.localmunity.feed.singlepost;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.qazaqtour.qazaqtour.R;
import defpackage.dew;
import defpackage.dy9;
import defpackage.ijf;
import defpackage.k530;
import defpackage.rr4;
import defpackage.snx;
import defpackage.u8h;
import defpackage.usu;
import defpackage.xme;
import defpackage.z13;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class SingleCommunityFeedPostActivity extends z13 implements snx {
    public static final /* synthetic */ int s = 0;
    public u8h q;
    public xme r;

    public final dew H(u8h u8hVar) {
        String string;
        Bundle extras = getIntent().getExtras();
        if (extras == null || (string = extras.getString("launch_config")) == null) {
            return null;
        }
        return (dew) u8hVar.b(dew.Companion.serializer(), string);
    }

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragmentE;
        super.onCreate(bundle);
        dy9.b(this, null, 3);
        setContentView(R.layout.activity_generic_container_no_toolbar);
        if (getSupportFragmentManager().F("SingleCommunityFeedPostFragment") == null) {
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            u8h u8hVar = this.q;
            if (u8hVar == null) {
                Intrinsics.l("json");
                throw null;
            }
            Bundle extras = getIntent().getExtras();
            String string = extras != null ? extras.getString("post_url") : null;
            if (string != null) {
                SingleCommunityFeedPostFragment.D.getClass();
                singleCommunityFeedPostFragmentE = usu.d(string);
            } else {
                dew dewVarH = H(u8hVar);
                if (dewVarH == null) {
                    k530.f("Either URL or config must be provided");
                    return;
                } else {
                    SingleCommunityFeedPostFragment.D.getClass();
                    singleCommunityFeedPostFragmentE = usu.e(dewVarH, u8hVar);
                }
            }
            aVarD.n(R.id.full_screen_layout, singleCommunityFeedPostFragmentE, "SingleCommunityFeedPostFragment");
            aVarD.g();
            xme xmeVar = this.r;
            if (xmeVar == null) {
                Intrinsics.l("markNotificationAsReadBridge");
                throw null;
            }
            u8h u8hVar2 = this.q;
            if (u8hVar2 != null) {
                xmeVar.B(H(u8hVar2));
            } else {
                Intrinsics.l("json");
                throw null;
            }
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

    @Override // defpackage.snx
    public final void q(boolean z) {
        ijf ijfVarF = getSupportFragmentManager().F("SingleCommunityFeedPostFragment");
        snx snxVar = ijfVarF instanceof snx ? (snx) ijfVarF : null;
        if (snxVar != null) {
            snxVar.q(z);
        }
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
