package defpackage;

import android.view.ContentInfo;
import android.view.View;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class sj20 {
    public static String[] a(View view) {
        return view.getReceiveContentMimeTypes();
    }

    public static wb6 b(View view, wb6 wb6Var) {
        ContentInfo contentInfoD = wb6Var.a.d();
        Objects.requireNonNull(contentInfoD);
        ContentInfo contentInfoPerformReceiveContent = view.performReceiveContent(contentInfoD);
        if (contentInfoPerformReceiveContent == null) {
            return null;
        }
        return contentInfoPerformReceiveContent == contentInfoD ? wb6Var : new wb6(new sb6(contentInfoPerformReceiveContent));
    }
}
