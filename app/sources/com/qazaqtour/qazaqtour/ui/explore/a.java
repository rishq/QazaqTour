package com.qazaqtour.qazaqtour.ui.explore;

import android.content.Context;
import android.content.Intent;
import android.os.Parcelable;
import defpackage.plz;
import defpackage.y60;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static Intent a(Context context, y60 y60Var, boolean z, int i) {
        if ((i & 8) != 0) {
            z = false;
        }
        y60Var.getClass();
        Intent intentB = b(context, y60Var.b, 24);
        intentB.putExtra("SHOW_CLOSE_NAV_ID", z);
        intentB.putExtra("TOOLTIP_ID", (String) null);
        return intentB;
    }

    public static Intent b(Context context, long j, int i) {
        Intent intent = new Intent(context, (Class<?>) TrailDetailsActivity.class);
        intent.putExtra("TRAIL_REMOTE_ID", j);
        intent.putExtra("TRAIL_ACTION", (Parcelable) null);
        intent.putExtra("SHOW_CLOSE_NAV_ID", false);
        intent.putExtra("TOOLTIP_ID", (String) null);
        return intent;
    }

    public static Intent c(Context context, String str, plz plzVar, String str2, int i) {
        if ((i & 4) != 0) {
            plzVar = null;
        }
        Intent intent = new Intent(context, (Class<?>) TrailDetailsActivity.class);
        intent.putExtra("TRAIL_SLUG", str);
        intent.putExtra("TRAIL_ACTION", plzVar != null ? b.b(plzVar) : null);
        intent.putExtra("SHOW_CLOSE_NAV_ID", false);
        intent.putExtra("ORIGINAL_URI", (Parcelable) null);
        intent.putExtra("TOOLTIP_ID", str2);
        return intent;
    }
}
