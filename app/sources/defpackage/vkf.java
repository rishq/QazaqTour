package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.TreeMap;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class vkf implements Iterable, efh {
    public final String[] b;

    public vkf(String[] strArr) {
        this.b = strArr;
    }

    public final long d() {
        String[] strArr = this.b;
        long length = strArr.length * 2;
        for (String str : strArr) {
            length += (long) str.length();
        }
        return length;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof vkf) {
            return Arrays.equals(this.b, ((vkf) obj).b);
        }
        return false;
    }

    public final String f(String str) {
        str.getClass();
        String[] strArr = this.b;
        int length = strArr.length - 2;
        int iM = vbh.M(length, 0, -2);
        if (iM > length) {
            return null;
        }
        while (!c.n(str, strArr[length], true)) {
            if (length == iM) {
                return null;
            }
            length -= 2;
        }
        return strArr[length + 1];
    }

    public final int hashCode() {
        return Arrays.hashCode(this.b);
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        int size = size();
        Pair[] pairArr = new Pair[size];
        for (int i = 0; i < size; i++) {
            pairArr[i] = new Pair(k(i), p(i));
        }
        return new s3(pairArr);
    }

    public final String k(int i) {
        return this.b[i * 2];
    }

    public final lb1 l() {
        lb1 lb1Var = new lb1((byte) 4);
        oz4.x(lb1Var.b, this.b);
        return lb1Var;
    }

    public final TreeMap n() {
        adx.a.getClass();
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeMap treeMap = new TreeMap(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            String strK = k(i);
            Locale locale = Locale.US;
            locale.getClass();
            String lowerCase = strK.toLowerCase(locale);
            lowerCase.getClass();
            List arrayList = (List) treeMap.get(lowerCase);
            if (arrayList == null) {
                arrayList = new ArrayList(2);
                treeMap.put(lowerCase, arrayList);
            }
            arrayList.add(p(i));
        }
        return treeMap;
    }

    public final Set names() {
        adx.a.getClass();
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        comparator.getClass();
        TreeSet treeSet = new TreeSet(comparator);
        int size = size();
        for (int i = 0; i < size; i++) {
            treeSet.add(k(i));
        }
        Set setUnmodifiableSet = Collections.unmodifiableSet(treeSet);
        setUnmodifiableSet.getClass();
        return setUnmodifiableSet;
    }

    public final String p(int i) {
        return this.b[(i * 2) + 1];
    }

    public final List q(String str) {
        str.getClass();
        int size = size();
        ArrayList arrayList = null;
        for (int i = 0; i < size; i++) {
            if (c.n(str, k(i), true)) {
                if (arrayList == null) {
                    arrayList = new ArrayList(2);
                }
                arrayList.add(p(i));
            }
        }
        if (arrayList == null) {
            return y9a.b;
        }
        List listUnmodifiableList = Collections.unmodifiableList(arrayList);
        listUnmodifiableList.getClass();
        return listUnmodifiableList;
    }

    public final int size() {
        return this.b.length / 2;
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        int size = size();
        for (int i = 0; i < size; i++) {
            String strK = k(i);
            String strP = p(i);
            sb.append(strK);
            sb.append(": ");
            if (ua20.q(strK)) {
                strP = "██";
            }
            sb.append(strP);
            sb.append("\n");
        }
        return sb.toString();
    }
}
