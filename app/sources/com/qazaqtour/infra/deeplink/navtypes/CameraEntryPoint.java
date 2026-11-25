package com.qazaqtour.infra.deeplink.navtypes;

import defpackage.au1;
import defpackage.egh;
import defpackage.esa;
import defpackage.f2i;
import defpackage.lmv;
import defpackage.ln1;
import defpackage.myh;
import defpackage.t24;
import defpackage.wra;
import defpackage.xvh;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\f\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/qazaqtour/infra/deeplink/navtypes/CameraEntryPoint;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "t24", "Deeplink", "Explore", "Logbook", "Navigator", "Result", "Profile", "Notification", "QazaqTour.infra:infra-deeplink"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public enum CameraEntryPoint {
    Deeplink,
    Explore,
    Logbook,
    Navigator,
    Result,
    Profile,
    Notification;

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    public static final t24 Companion = new t24();
    private static final xvh $cachedSerializer$delegate = myh.a(f2i.PUBLICATION, new au1(22));

    /* JADX INFO: Access modifiers changed from: private */
    public static final egh _init_$_anonymous_() {
        CameraEntryPoint[] cameraEntryPointArrValues = values();
        cameraEntryPointArrValues.getClass();
        return new esa("com.qazaqtour.infra.deeplink.navtypes.CameraEntryPoint", cameraEntryPointArrValues);
    }

    public static wra getEntries() {
        return $ENTRIES;
    }
}
