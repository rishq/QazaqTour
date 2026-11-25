package defpackage;

import com.typesafe.config.ConfigException;
import java.io.StringReader;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class urp {
    public static final ecw a = ecw.f("path parameter");

    public static void a(String str, ArrayList arrayList, boolean z) {
        int iIndexOf = z ? -1 : str.indexOf(46);
        srp srpVar = (srp) u.f(1, arrayList);
        if (iIndexOf >= 0) {
            srpVar.a.append(str.substring(0, iIndexOf));
            arrayList.add(new srp());
            a(str.substring(iIndexOf + 1), arrayList, false);
        } else {
            srpVar.a.append(str);
            if (z && srpVar.a.length() == 0) {
                srpVar.b = true;
            }
        }
    }

    public static nqp b(nqp nqpVar, String str, int i) {
        int iLastIndexOf = str.lastIndexOf(46, i - 1);
        nqp nqpVar2 = new nqp(str.substring(iLastIndexOf + 1, i), nqpVar);
        return iLastIndexOf < 0 ? nqpVar2 : b(nqpVar2, str, iLastIndexOf);
    }

    public static nqp c(String str) {
        String strSubstring;
        int iCodePointAt;
        int i;
        nqp nqpVarB;
        int length = str.length();
        if (length == 0) {
            strSubstring = str;
        } else {
            int iCharCount = 0;
            while (iCharCount < length) {
                char cCharAt = str.charAt(iCharCount);
                if (cCharAt != ' ' && cCharAt != '\n') {
                    int iCodePointAt2 = str.codePointAt(iCharCount);
                    if (!rr5.c(iCodePointAt2)) {
                        break;
                    }
                    iCharCount = Character.charCount(iCodePointAt2) + iCharCount;
                } else {
                    iCharCount++;
                }
            }
            while (length > iCharCount) {
                int i2 = length - 1;
                char cCharAt2 = str.charAt(i2);
                if (cCharAt2 != ' ' && cCharAt2 != '\n') {
                    if (Character.isLowSurrogate(cCharAt2)) {
                        iCodePointAt = str.codePointAt(length - 2);
                        i = 2;
                    } else {
                        iCodePointAt = str.codePointAt(i2);
                        i = 1;
                    }
                    if (!rr5.c(iCodePointAt)) {
                        break;
                    }
                    length -= i;
                } else {
                    length--;
                }
            }
            strSubstring = str.substring(iCharCount, length);
        }
        int length2 = strSubstring.length();
        if (!strSubstring.isEmpty() && strSubstring.charAt(0) != '.' && strSubstring.charAt(length2 - 1) != '.') {
            int i3 = 0;
            boolean z = true;
            while (true) {
                if (i3 >= length2) {
                    if (!z) {
                        nqpVarB = b(null, strSubstring, strSubstring.length());
                        break;
                    }
                    break;
                }
                char cCharAt3 = strSubstring.charAt(i3);
                if ((cCharAt3 >= 'a' && cCharAt3 <= 'z') || ((cCharAt3 >= 'A' && cCharAt3 <= 'Z') || cCharAt3 == '_')) {
                    z = false;
                } else if (cCharAt3 == '.') {
                    if (!z) {
                        z = true;
                    }
                } else if (cCharAt3 != '-' || z) {
                }
                i3++;
                nqpVarB = null;
                break;
            }
        } else {
            nqpVarB = null;
            break;
        }
        if (nqpVarB != null) {
            return nqpVarB;
        }
        StringReader stringReader = new StringReader(str);
        try {
            ecw ecwVar = a;
            et5 et5Var = et5.CONF;
            i0z i0zVar = new i0z(ecwVar, stringReader, et5Var != et5.JSON);
            i0zVar.next();
            return d(i0zVar, ecwVar, str, null, et5Var);
        } finally {
            stringReader.close();
        }
    }

    public static nqp d(Iterator it, ns5 ns5Var, String str, ArrayList arrayList, et5 et5Var) {
        String strA;
        ArrayList<srp> arrayList2 = new ArrayList();
        arrayList2.add(new srp());
        if (!it.hasNext()) {
            throw new ConfigException.BadPath(ns5Var, str, "Expecting a field name or path here, but got nothing");
        }
        while (it.hasNext()) {
            lxy lxyVar = (lxy) it.next();
            if (arrayList != null) {
                arrayList.add(lxyVar);
            }
            lxy lxyVar2 = q0z.a;
            if (!(lxyVar instanceof k0z)) {
                if (q0z.c(lxyVar, ht5.STRING)) {
                    a(q0z.b(lxyVar).M(), arrayList2, true);
                } else if (lxyVar != q0z.b) {
                    if (lxyVar instanceof p0z) {
                        i2 i2VarB = q0z.b(lxyVar);
                        if (arrayList != null) {
                            arrayList.remove(arrayList.size() - 1);
                            arrayList.addAll(e(lxyVar, et5Var));
                        }
                        strA = i2VarB.M();
                    } else {
                        if (!(lxyVar instanceof o0z)) {
                            throw new ConfigException.BadPath(ns5Var, str, "Token not allowed in path expression: " + lxyVar + " (you can double-quote this token if you really want it here)");
                        }
                        if (arrayList != null) {
                            arrayList.remove(arrayList.size() - 1);
                            arrayList.addAll(e(lxyVar, et5Var));
                        }
                        strA = q0z.a(lxyVar);
                    }
                    a(strA, arrayList2, false);
                } else {
                    continue;
                }
            }
        }
        Stack stack = new Stack();
        for (srp srpVar : arrayList2) {
            if (srpVar.a.length() == 0 && !srpVar.b) {
                throw new ConfigException.BadPath(ns5Var, str, "path has a leading, trailing, or two adjacent period '.' (use quoted \"\" empty string if you want an empty element)");
            }
            stack.push(srpVar.a.toString());
        }
        nqp nqpVar = null;
        while (!stack.isEmpty()) {
            nqpVar = new nqp((String) stack.pop(), nqpVar);
        }
        return nqpVar;
    }

    public static List e(lxy lxyVar, et5 et5Var) {
        String strE = lxyVar.e();
        if (strE.equals(".")) {
            return Collections.singletonList(lxyVar);
        }
        String[] strArrSplit = strE.split("\\.");
        ArrayList arrayList = new ArrayList();
        for (String str : strArrSplit) {
            if (et5Var == et5.CONF) {
                ns5 ns5VarD = lxyVar.d();
                lxy lxyVar2 = q0z.a;
                arrayList.add(new o0z(ns5VarD, str));
            } else {
                ns5 ns5VarD2 = lxyVar.d();
                String strB = d6e.B("\"", str, "\"");
                lxy lxyVar3 = q0z.a;
                arrayList.add(new p0z(new bt5(ns5VarD2, str), strB));
            }
            arrayList.add(new o0z(lxyVar.d(), "."));
        }
        if (strE.charAt(strE.length() - 1) != '.') {
            arrayList.remove(arrayList.size() - 1);
        }
        return arrayList;
    }
}
