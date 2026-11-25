package com.qazaqtour.qazaqtour.ui.trail.flyovers.ui;

import android.os.Bundle;
import defpackage.ut3;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a {
    public static Bundle a(long j, String str, String str2) {
        str.getClass();
        str2.getClass();
        return b(new FlyoverArgs.Trail(j, str, str2));
    }

    public static Bundle b(FlyoverArgs flyoverArgs) {
        flyoverArgs.getClass();
        return ut3.X(new Pair("flyover_args_bundle_key", flyoverArgs));
    }
}
