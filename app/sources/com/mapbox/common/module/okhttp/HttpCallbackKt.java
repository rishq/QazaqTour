package com.mapbox.common.module.okhttp;

import defpackage.kbt;
import defpackage.vkf;
import java.util.HashMap;
import java.util.Locale;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a3\u0010\u0005\u001a\u001e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002j\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003`\u00042\u0006\u0010\u0001\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Lkbt;", "response", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "generateOutputHeaders", "(Lkbt;)Ljava/util/HashMap;", "common_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class HttpCallbackKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final HashMap<String, String> generateOutputHeaders(kbt kbtVar) {
        HashMap<String, String> map = new HashMap<>();
        vkf vkfVar = kbtVar.g;
        int size = vkfVar.size();
        for (int i = 0; i < size; i++) {
            String lowerCase = vkfVar.k(i).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            map.put(lowerCase, vkfVar.p(i));
        }
        return map;
    }
}
