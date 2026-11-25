package defpackage;

import io.embrace.android.embracesdk.spans.ErrorCode;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public interface oe20 {
    static void g(oe20 oe20Var, String str, long j, long j2, v7a v7aVar, Map map, ArrayList arrayList, ErrorCode errorCode, int i) {
        ErrorCode errorCode2;
        Map map2;
        if ((i & 8) != 0) {
            v7aVar = null;
        }
        if ((i & 16) != 0) {
            map = aaa.b;
            map.getClass();
        }
        List list = arrayList;
        if ((i & 32) != 0) {
            list = y9a.b;
        }
        if ((i & 64) != 0) {
            map2 = map;
            errorCode2 = null;
        } else {
            errorCode2 = errorCode;
            map2 = map;
        }
        oe20Var.b(str, j, j2, errorCode2, v7aVar, map2, list);
    }

    void b(String str, long j, long j2, ErrorCode errorCode, v7a v7aVar, Map map, List list);
}
