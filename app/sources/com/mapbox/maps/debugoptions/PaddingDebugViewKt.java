package com.mapbox.maps.debugoptions;

import android.graphics.Color;
import defpackage.r05;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0010\b\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0002"}, d2 = {"GREEN_DARK", "", "maps-sdk_release"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PaddingDebugViewKt {
    private static final int GREEN_DARK;

    static {
        ThreadLocal threadLocal = r05.a;
        GREEN_DARK = Color.argb((int) ((Color.alpha(-16777216) * 0.25f) + (Color.alpha(-16711936) * 0.75f)), (int) ((Color.red(-16777216) * 0.25f) + (Color.red(-16711936) * 0.75f)), (int) ((Color.green(-16777216) * 0.25f) + (Color.green(-16711936) * 0.75f)), (int) ((Color.blue(-16777216) * 0.25f) + (Color.blue(-16711936) * 0.75f)));
    }
}
