package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class yxc {
    public static final int a(String str) {
        int iQ;
        char c = File.separatorChar;
        int iQ2 = StringsKt.Q(str, c, 0, 4);
        if (iQ2 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iQ = StringsKt.Q(str, c, 2, 4)) < 0) {
                return 1;
            }
            int iQ3 = StringsKt.Q(str, c, iQ + 1, 4);
            return iQ3 >= 0 ? iQ3 + 1 : str.length();
        }
        if (iQ2 > 0 && str.charAt(iQ2 - 1) == ':') {
            return iQ2 + 1;
        }
        if (iQ2 == -1 && StringsKt.N(str, CoreConstants.COLON_CHAR)) {
            return str.length();
        }
        return 0;
    }

    public static final wwc b(File file) {
        List list;
        file.getClass();
        String path = file.getPath();
        path.getClass();
        int iA = a(path);
        String strSubstring = path.substring(0, iA);
        String strSubstring2 = path.substring(iA);
        if (strSubstring2.length() == 0) {
            list = y9a.b;
        } else {
            List listB0 = StringsKt.b0(strSubstring2, new char[]{File.separatorChar});
            ArrayList arrayList = new ArrayList(jz4.q(10, listB0));
            Iterator it = listB0.iterator();
            while (it.hasNext()) {
                arrayList.add(new File((String) it.next()));
            }
            list = arrayList;
        }
        return new wwc(new File(strSubstring), list);
    }
}
