package com.google.android.gms.location;

import android.app.Activity;
import android.content.Context;
import defpackage.b040;
import defpackage.fi1;
import defpackage.iyu;
import defpackage.sj;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class ActivityRecognition {

    @Deprecated
    public static final fi1 API = b040.b;

    @Deprecated
    public static final sj ActivityRecognitionApi = new iyu(11);

    private ActivityRecognition() {
    }

    public static ActivityRecognitionClient getClient(Activity activity) {
        return new b040(activity);
    }

    public static ActivityRecognitionClient getClient(Context context) {
        return new b040(context);
    }
}
