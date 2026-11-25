package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ndx extends mdx {
    public static String b(String str) {
        return zlv.m(zlv.o(new v52(str, (byte) 3), new nln("    ", (byte) 27)), "\n");
    }

    public static String c(String str) throws IOException {
        List listC;
        int length;
        yci yciVar = new yci(str);
        if (yciVar.hasNext()) {
            Object next = yciVar.next();
            if (yciVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (yciVar.hasNext()) {
                    arrayList.add(yciVar.next());
                }
                listC = arrayList;
            } else {
                listC = a.c(next);
            }
        } else {
            listC = y9a.b;
        }
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : listC) {
            if (!StringsKt.T((String) obj)) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList(jz4.q(10, arrayList2));
        Iterator it = arrayList2.iterator();
        while (true) {
            length = 0;
            if (!it.hasNext()) {
                break;
            }
            String str2 = (String) it.next();
            int length2 = str2.length();
            while (true) {
                if (length >= length2) {
                    length = -1;
                    break;
                }
                if (!CharsKt.c(str2.charAt(length))) {
                    break;
                }
                length++;
            }
            if (length == -1) {
                length = str2.length();
            }
            arrayList3.add(Integer.valueOf(length));
        }
        Integer num = (Integer) CollectionsKt.k0(arrayList3);
        int iIntValue = num != null ? num.intValue() : 0;
        int length3 = str.length();
        listC.size();
        int size = listC.size() - 1;
        ArrayList arrayList4 = new ArrayList();
        for (Object obj2 : listC) {
            int i = length + 1;
            if (length < 0) {
                iz4.p();
                throw null;
            }
            String str3 = (String) obj2;
            String strE = ((length == 0 || length == size) && StringsKt.T(str3)) ? null : sdx.E(iIntValue, str3);
            if (strE != null) {
                arrayList4.add(strE);
            }
            length = i;
        }
        StringBuilder sb = new StringBuilder(length3);
        CollectionsKt.a0(arrayList4, sb, "\n", null, null, null, 124);
        return sb.toString();
    }

    public static String d(String str) throws IOException {
        List listC;
        if (StringsKt.T("|")) {
            k530.l("marginPrefix must be non-blank string.");
            return null;
        }
        yci yciVar = new yci(str);
        if (yciVar.hasNext()) {
            Object next = yciVar.next();
            if (yciVar.hasNext()) {
                ArrayList arrayList = new ArrayList();
                arrayList.add(next);
                while (yciVar.hasNext()) {
                    arrayList.add(yciVar.next());
                }
                listC = arrayList;
            } else {
                listC = a.c(next);
            }
        } else {
            listC = y9a.b;
        }
        int length = str.length();
        listC.size();
        int size = listC.size() - 1;
        ArrayList arrayList2 = new ArrayList();
        int i = 0;
        for (Object obj : listC) {
            int i2 = i + 1;
            if (i < 0) {
                iz4.p();
                throw null;
            }
            String str2 = (String) obj;
            if ((i == 0 || i == size) && StringsKt.T(str2)) {
                str2 = null;
            } else {
                int length2 = str2.length();
                int i3 = 0;
                while (true) {
                    if (i3 >= length2) {
                        i3 = -1;
                        break;
                    }
                    if (!CharsKt.c(str2.charAt(i3))) {
                        break;
                    }
                    i3++;
                }
                String strSubstring = (i3 != -1 && c.s(i3, false, str2, "|")) ? str2.substring("|".length() + i3) : null;
                if (strSubstring != null) {
                    str2 = strSubstring;
                }
            }
            if (str2 != null) {
                arrayList2.add(str2);
            }
            i = i2;
        }
        StringBuilder sb = new StringBuilder(length);
        CollectionsKt.a0(arrayList2, sb, "\n", null, null, null, 124);
        return sb.toString();
    }
}
