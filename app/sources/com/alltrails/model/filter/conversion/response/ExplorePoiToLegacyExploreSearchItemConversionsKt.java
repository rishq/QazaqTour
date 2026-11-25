package com.alltrails.model.filter.conversion.response;

import defpackage.dpb;
import defpackage.wrb;
import defpackage.yob;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lwrb;", "Lyob;", "toLegacyExploreSearchItem", "(Lwrb;)Lyob;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ExplorePoiToLegacyExploreSearchItemConversionsKt {
    public static final yob toLegacyExploreSearchItem(wrb wrbVar) {
        wrbVar.getClass();
        String str = wrbVar.c;
        return new yob(str, dpb.POI, wrbVar.d, null, null, str, null, null, null, null, null, null, null, null, wrbVar, null, null, false, 0.0d, null, null, null, null, null, null, 134184920);
    }
}
