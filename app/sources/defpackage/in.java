package defpackage;

import android.content.Context;
import android.content.Intent;
import com.qazaqtour.qazaqtour.ui.navigator.NavigatorActivity;
import com.qazaqtour.shared.poi.ui.PoiSelectionSource$Navigator$DeepLink;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class in implements hn {
    public final Intent a(Context context, Long l, Boolean bool) {
        int i = NavigatorActivity.K;
        return vo5.e(context, null, null, null, l, Intrinsics.f(bool, Boolean.TRUE) ? PoiSelectionSource$Navigator$DeepLink.PushNotification.b : null, null, null, 206);
    }
}
