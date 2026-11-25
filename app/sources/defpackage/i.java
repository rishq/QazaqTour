package defpackage;

import android.graphics.Bitmap;
import android.net.Uri;
import android.webkit.MimeTypeMap;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import java.io.Closeable;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class i {
    public static final Bitmap.Config[] a = {Bitmap.Config.ARGB_8888, Bitmap.Config.RGBA_F16};
    public static final Bitmap.Config b = Bitmap.Config.HARDWARE;
    public static final vkf c = new vkf((String[]) new ArrayList(20).toArray(new String[0]));

    public static final void a(Closeable closeable) {
        try {
            closeable.close();
        } catch (RuntimeException e) {
            throw e;
        } catch (Exception unused) {
        }
    }

    public static final String b(MimeTypeMap mimeTypeMap, String str) {
        if (str == null || StringsKt.T(str)) {
            return null;
        }
        int iU = StringsKt.U(str, '#', 0, 6);
        if (iU != -1) {
            str = str.substring(0, iU);
        }
        int iU2 = StringsKt.U(str, '?', 0, 6);
        if (iU2 != -1) {
            str = str.substring(0, iU2);
        }
        return mimeTypeMap.getMimeTypeFromExtension(StringsKt.k0(CoreConstants.DOT, StringsKt.k0('/', str, str), ""));
    }

    public static final boolean c(Uri uri) {
        return Intrinsics.f(uri.getScheme(), Action.FILE_ATTRIBUTE) && Intrinsics.f((String) CollectionsKt.firstOrNull(uri.getPathSegments()), "android_asset");
    }

    public static final int d(ut3 ut3Var, xtu xtuVar) {
        if (ut3Var instanceof cg9) {
            return ((cg9) ut3Var).c;
        }
        int i = h.b[xtuVar.ordinal()];
        if (i == 1) {
            return Level.ALL_INT;
        }
        if (i == 2) {
            return Integer.MAX_VALUE;
        }
        k530.a();
        return 0;
    }
}
