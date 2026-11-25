package com.github.kittinunf.fuel.android.util;

import android.os.Handler;
import android.os.Looper;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/github/kittinunf/fuel/android/util/AndroidEnvironment;", "", "<init>", "()V", "fuel-android_release"}, k = 1, mv = {1, 4, 0})
public final class AndroidEnvironment {
    public AndroidEnvironment() {
        new Handler(Looper.getMainLooper());
    }
}
