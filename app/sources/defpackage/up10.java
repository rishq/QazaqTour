package defpackage;

import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class up10 implements hih {
    @Override // defpackage.hih
    public final String a(Object obj, dbo dboVar) {
        Uri uri = (Uri) obj;
        if (!Intrinsics.f(uri.getScheme(), "android.resource")) {
            return uri.toString();
        }
        StringBuilder sb = new StringBuilder();
        sb.append(uri);
        sb.append(CoreConstants.DASH_CHAR);
        Configuration configuration = dboVar.a.getResources().getConfiguration();
        Bitmap.Config[] configArr = i.a;
        sb.append(configuration.uiMode & 48);
        return sb.toString();
    }
}
