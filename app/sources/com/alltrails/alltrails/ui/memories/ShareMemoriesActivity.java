package com.alltrails.alltrails.ui.memories;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import com.alltrails.alltrails.R;
import com.alltrails.memories.ui.interop.ShareMemoriesFragment;
import defpackage.dy9;
import defpackage.jyk;
import defpackage.rr4;
import defpackage.z13;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class ShareMemoriesActivity extends z13 {
    public static final /* synthetic */ int q = 0;

    @Override // defpackage.z13, androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_generic_container_no_toolbar);
        dy9.b(this, null, 3);
        getWindow().addFlags(512);
        if (getSupportFragmentManager().F("ShareMemoriesFragment") == null) {
            long longExtra = getIntent().getLongExtra("ShareMemoriesActivity.MapRemoteIdKey", 0L);
            long longExtra2 = getIntent().getLongExtra("ShareMemoriesActivity.MapUserIdKey", 0L);
            Intent intent = getIntent();
            intent.getClass();
            jyk jykVar = jyk.values()[intent.getIntExtra("ShareMemoriesActivity.EntryPointKey", jyk.values()[0].ordinal())];
            jykVar.getClass();
            ShareMemoriesFragment shareMemoriesFragment = new ShareMemoriesFragment();
            Bundle bundle2 = new Bundle();
            bundle2.putLong("ShareMemoriesFragment.RemoteIdKey", longExtra);
            bundle2.putLong("ShareMemoriesFragment.OwnerIdKey", longExtra2);
            bundle2.putInt("ShareMemoriesFragment.EntryPointKey", jykVar.ordinal());
            shareMemoriesFragment.setArguments(bundle2);
            y supportFragmentManager = getSupportFragmentManager();
            a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
            aVarD.j(R.id.full_screen_layout, shareMemoriesFragment, "ShareMemoriesFragment", 1);
            aVarD.g();
        }
    }

    @Override // defpackage.z13
    public final boolean u() {
        return false;
    }
}
