package com.alltrails.observations.domain.navigation;

import defpackage.egh;
import defpackage.esa;
import defpackage.f2i;
import defpackage.lmv;
import defpackage.ln1;
import defpackage.myh;
import defpackage.ux00;
import defpackage.wra;
import defpackage.xvh;
import defpackage.zg10;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0007\b\u0087\u0081\u0002\u0018\u0000 \u00042\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0005B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0006j\u0002\b\u0007¨\u0006\b"}, d2 = {"Lcom/alltrails/observations/domain/navigation/UploadEntryPoint;", "", "<init>", "(Ljava/lang/String;I)V", "Companion", "zg10", "Camera", "Logbook", "observations-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
@lmv
public enum UploadEntryPoint {
    Camera,
    Logbook;

    private static final /* synthetic */ wra $ENTRIES = ln1.O(values());
    public static final zg10 Companion = new zg10();
    private static final xvh $cachedSerializer$delegate = myh.a(f2i.PUBLICATION, new ux00(20));

    /* JADX INFO: Access modifiers changed from: private */
    public static final egh _init_$_anonymous_() {
        UploadEntryPoint[] uploadEntryPointArrValues = values();
        uploadEntryPointArrValues.getClass();
        return new esa("com.alltrails.observations.domain.navigation.UploadEntryPoint", uploadEntryPointArrValues);
    }

    public static wra getEntries() {
        return $ENTRIES;
    }
}
