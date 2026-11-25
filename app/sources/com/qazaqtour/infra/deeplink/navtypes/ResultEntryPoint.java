package com.qazaqtour.infra.deeplink.navtypes;

import defpackage.egh;
import defpackage.esa;
import defpackage.f2i;
import defpackage.jct;
import defpackage.k530;
import defpackage.kct;
import defpackage.lmv;
import defpackage.ln1;
import defpackage.lws;
import defpackage.myh;
import defpackage.wra;
import defpackage.xvh;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\u0081\u0002\u0018\u0000 \u00072\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\bB\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/qazaqtour/infra/deeplink/navtypes/ResultEntryPoint;", "", "<init>", "(Ljava/lang/String;I)V", "", "isNewObservation", "()Z", "Companion", "jct", "Camera", "Logbook", "Profile", "Upload", "QazaqTour.infra:infra-deeplink"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public enum ResultEntryPoint {
    Camera,
    Logbook,
    Profile,
    Upload;

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    public static final jct Companion = new jct();
    private static final xvh $cachedSerializer$delegate = myh.a(f2i.PUBLICATION, new lws(10));

    /* JADX INFO: Access modifiers changed from: private */
    public static final egh _init_$_anonymous_() {
        ResultEntryPoint[] resultEntryPointArrValues = values();
        resultEntryPointArrValues.getClass();
        return new esa("com.qazaqtour.infra.deeplink.navtypes.ResultEntryPoint", resultEntryPointArrValues);
    }

    public static wra getEntries() {
        return $ENTRIES;
    }

    public final boolean isNewObservation() {
        int i = kct.a[ordinal()];
        if (i == 1 || i == 2) {
            return true;
        }
        if (i == 3 || i == 4) {
            return false;
        }
        k530.a();
        return false;
    }
}
