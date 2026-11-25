package defpackage;

import java.util.Arrays;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class si8 {
    public final LinkedHashMap a = new LinkedHashMap();

    public static pi8 b(String... strArr) {
        return new pi8(w52.X((String[]) Arrays.copyOf(strArr, strArr.length)));
    }

    public final void a(String str, String str2, qi8 qi8Var) {
        str.getClass();
        str2.getClass();
        this.a.put(str, new ri8(qi8Var, str2, true));
    }
}
