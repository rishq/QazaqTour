package com.qazaqtour.qazaqtour.ui.parks;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.qazaqtour.parks.ui.deeplink.android.ParkScreenDeepLink;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class a {
    public static Intent a(Context context, long j, ParkScreenDeepLink parkScreenDeepLink, ParkActivityNavigationBehavior parkActivityNavigationBehavior, int i) {
        int i2 = ParkActivity.L;
        if ((i & 4) != 0) {
            parkScreenDeepLink = null;
        }
        if ((i & 8) != 0) {
            parkActivityNavigationBehavior = ParkActivityNavigationBehavior.Default.b;
        }
        context.getClass();
        Intent intent = new Intent(context, (Class<?>) ParkActivity.class);
        intent.setFlags(131072);
        Bundle bundle = new Bundle();
        bundle.putLong("ParkIdKey", j);
        if (parkScreenDeepLink != null) {
            bundle.putParcelable("ParkDeepLink", parkScreenDeepLink);
        }
        bundle.putParcelable("ParkNavigationBehavior", parkActivityNavigationBehavior);
        intent.putExtras(bundle);
        return intent;
    }

    public static Intent b(Context context, String str) {
        int i = ParkActivity.L;
        ParkActivityNavigationBehavior.Default r0 = ParkActivityNavigationBehavior.Default.b;
        context.getClass();
        str.getClass();
        Intent intent = new Intent(context, (Class<?>) ParkActivity.class);
        intent.setFlags(131072);
        Bundle bundle = new Bundle();
        bundle.putString("ParkSlugKey", str);
        bundle.putParcelable("ParkNavigationBehavior", r0);
        intent.putExtras(bundle);
        return intent;
    }
}
