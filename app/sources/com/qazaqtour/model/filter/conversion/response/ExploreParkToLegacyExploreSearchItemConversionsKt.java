package com.qazaqtour.model.filter.conversion.response;

import defpackage.dpb;
import defpackage.k530;
import defpackage.urb;
import defpackage.vrb;
import defpackage.xob;
import defpackage.yob;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lvrb;", "Lyob;", "toLegacyExploreSearchItem", "(Lvrb;)Lyob;", "Lxob;", "toAreaType", "(Lvrb;)Lxob;", "base"}, k = 2, mv = {2, 4, 0}, xi = 48)
public final class ExploreParkToLegacyExploreSearchItemConversionsKt {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[urb.values().length];
            try {
                iArr[urb.National.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[urb.Other.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private static final xob toAreaType(vrb vrbVar) {
        int i = WhenMappings.$EnumSwitchMapping$0[vrbVar.g.ordinal()];
        if (i == 1) {
            return xob.NATIONAL_PARK;
        }
        if (i == 2) {
            return xob.UNKNOWN;
        }
        k530.a();
        return null;
    }

    public static final yob toLegacyExploreSearchItem(vrb vrbVar) {
        vrbVar.getClass();
        String str = vrbVar.b;
        return new yob(str, dpb.PARK, vrbVar.h, null, null, str, null, null, null, null, null, null, toAreaType(vrbVar), vrbVar, null, null, null, false, 0.0d, null, null, null, null, null, null, 134193112);
    }
}
