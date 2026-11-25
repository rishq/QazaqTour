package com.alltrails.alltrails.track.util;

import defpackage.gf20;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0013\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;", "Lgf20;", "toVerifierPointKmm", "(Lcom/alltrails/alltrails/track/util/MapVerifier$VerifierPoint;)Lgf20;", "app"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class MapVerifierKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final gf20 toVerifierPointKmm(MapVerifier.VerifierPoint verifierPoint) {
        return new gf20(verifierPoint.getLatitude$app(), verifierPoint.getLongitude$app(), verifierPoint.getElevation$app(), verifierPoint.getSeg_id$app(), verifierPoint.is_verified$app());
    }
}
