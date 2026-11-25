package defpackage;

import android.net.Uri;
import java.util.Collections;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public interface d98 extends s88 {
    void close();

    long e(j98 j98Var);

    Uri getUri();

    default Map h() {
        return Collections.EMPTY_MAP;
    }

    void n(nl8 nl8Var);
}
