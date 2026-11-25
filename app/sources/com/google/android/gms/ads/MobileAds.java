package com.google.android.gms.ads;

import defpackage.cn1;
import defpackage.ln50;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class MobileAds {
    private static void setPlugin(String str) {
        synchronized (ln50.a().a) {
            cn1.z("MobileAds.initialize() must be called prior to setting the plugin.", false);
            throw null;
        }
    }
}
