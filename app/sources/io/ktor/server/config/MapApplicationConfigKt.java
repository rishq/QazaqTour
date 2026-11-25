package io.ktor.server.config;

import ch.qos.logback.core.CoreConstants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010%\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a\u001f\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0002¢\u0006\u0004\b\u0003\u0010\u0004\u001a+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00002\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"", "root", "relative", "combine", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "input", "", "", "listElements", "", "findListElements", "(Ljava/lang/String;Ljava/util/Map;)V", "ktor-server-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class MapApplicationConfigKt {
    /* JADX INFO: Access modifiers changed from: private */
    public static final String combine(String str, String str2) {
        if (str.length() == 0) {
            return str2;
        }
        return str + CoreConstants.DOT + str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void findListElements(String str, Map<String, Integer> map) {
        int iQ = StringsKt.Q(str, CoreConstants.DOT, 0, 6);
        while (iQ != str.length()) {
            int i = iQ + 1;
            int iQ2 = StringsKt.Q(str, CoreConstants.DOT, i, 4);
            if (iQ2 == -1) {
                iQ2 = str.length();
            }
            Integer intOrNull = StringsKt.toIntOrNull(str.substring(i, iQ2));
            if (intOrNull != null) {
                int iIntValue = intOrNull.intValue();
                String strSubstring = str.substring(0, iQ);
                int iMax = iIntValue + 1;
                Integer num = map.get(strSubstring);
                if (num != null) {
                    iMax = Math.max(num.intValue(), iMax);
                }
                map.put(strSubstring, Integer.valueOf(iMax));
            }
            iQ = iQ2;
        }
    }
}
