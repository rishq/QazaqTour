package com.google.firebase.crashlytics.ndk;

import android.content.Context;
import defpackage.d3d;
import defpackage.lxc;
import defpackage.mr6;
import defpackage.p45;
import defpackage.sg5;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class a implements sg5 {
    @Override // defpackage.sg5
    public final Object j(lxc lxcVar) {
        Context context = (Context) lxcVar.get(Context.class);
        return new d3d(new mr6(context, new JniNativeApi(context), new lxc(context)), !(p45.O(context, "com.google.firebase.crashlytics.unity_version", "string") != 0));
    }
}
