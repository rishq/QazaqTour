package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class qch implements dkl {
    public static final List d;
    public final String[] a;
    public final Set b;
    public final ArrayList c;

    static {
        String strB0 = CollectionsKt.b0(iz4.j('k', 'o', 't', 'l', 'i', 'n'), "", null, null, null, 62);
        List listJ = iz4.j(strB0.concat("/Any"), strB0.concat("/Nothing"), strB0.concat("/Unit"), strB0.concat("/Throwable"), strB0.concat("/Number"), strB0.concat("/Byte"), strB0.concat("/Double"), strB0.concat("/Float"), strB0.concat("/Int"), strB0.concat("/Long"), strB0.concat("/Short"), strB0.concat("/Boolean"), strB0.concat("/Char"), strB0.concat("/CharSequence"), strB0.concat("/String"), strB0.concat("/Comparable"), strB0.concat("/Enum"), strB0.concat("/Array"), strB0.concat("/ByteArray"), strB0.concat("/DoubleArray"), strB0.concat("/FloatArray"), strB0.concat("/IntArray"), strB0.concat("/LongArray"), strB0.concat("/ShortArray"), strB0.concat("/BooleanArray"), strB0.concat("/CharArray"), strB0.concat("/Cloneable"), strB0.concat("/Annotation"), strB0.concat("/collections/Iterable"), strB0.concat("/collections/MutableIterable"), strB0.concat("/collections/Collection"), strB0.concat("/collections/MutableCollection"), strB0.concat("/collections/List"), strB0.concat("/collections/MutableList"), strB0.concat("/collections/Set"), strB0.concat("/collections/MutableSet"), strB0.concat("/collections/Map"), strB0.concat("/collections/MutableMap"), strB0.concat("/collections/Map.Entry"), strB0.concat("/collections/MutableMap.MutableEntry"), strB0.concat("/collections/Iterator"), strB0.concat("/collections/MutableIterator"), strB0.concat("/collections/ListIterator"), strB0.concat("/collections/MutableListIterator"));
        d = listJ;
        u52 u52VarT0 = CollectionsKt.T0(listJ);
        int iA = rjk.a(jz4.q(10, u52VarT0));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        Iterator it = u52VarT0.iterator();
        while (true) {
            s3 s3Var = (s3) it;
            if (!((Iterator) s3Var.d).hasNext()) {
                return;
            }
            IndexedValue indexedValue = (IndexedValue) s3Var.next();
            linkedHashMap.put((String) indexedValue.b, Integer.valueOf(indexedValue.a));
        }
    }

    public qch(mdh mdhVar, String[] strArr) {
        mdhVar.getClass();
        strArr.getClass();
        List list = mdhVar.d;
        Set setQ0 = list.isEmpty() ? jaa.b : CollectionsKt.Q0(list);
        List<ldh> list2 = mdhVar.c;
        list2.getClass();
        ArrayList arrayList = new ArrayList();
        arrayList.ensureCapacity(list2.size());
        for (ldh ldhVar : list2) {
            int i = ldhVar.d;
            for (int i2 = 0; i2 < i; i2++) {
                arrayList.add(ldhVar);
            }
        }
        arrayList.trimToSize();
        setQ0.getClass();
        this.a = strArr;
        this.b = setQ0;
        this.c = arrayList;
    }

    @Override // defpackage.dkl
    public final boolean a(int i) {
        return this.b.contains(Integer.valueOf(i));
    }

    @Override // defpackage.dkl
    public final String b(int i) {
        return getString(i);
    }

    /* JADX WARN: Code duplicated, block: B:17:0x0042  */
    @Override // defpackage.dkl
    public final String getString(int i) {
        String strReplace;
        ldh ldhVar = (ldh) this.c.get(i);
        int i2 = ldhVar.c;
        if ((i2 & 4) == 4) {
            Object obj = ldhVar.f;
            if (obj instanceof String) {
                strReplace = (String) obj;
            } else {
                as3 as3Var = (as3) obj;
                String strY = as3Var.y();
                if (as3Var.q()) {
                    ldhVar.f = strY;
                }
                strReplace = strY;
            }
        } else if ((i2 & 2) == 2) {
            List list = d;
            int size = list.size();
            int i3 = ldhVar.e;
            if (i3 < 0 || i3 >= size) {
                strReplace = this.a[i];
            } else {
                strReplace = (String) list.get(i3);
            }
        } else {
            strReplace = this.a[i];
        }
        if (ldhVar.h.size() >= 2) {
            List list2 = ldhVar.h;
            list2.getClass();
            Integer num = (Integer) list2.get(0);
            Integer num2 = (Integer) list2.get(1);
            if (num.intValue() >= 0 && num.intValue() <= num2.intValue() && num2.intValue() <= strReplace.length()) {
                strReplace = strReplace.substring(num.intValue(), num2.intValue());
            }
        }
        if (ldhVar.j.size() >= 2) {
            List list3 = ldhVar.j;
            list3.getClass();
            Integer num3 = (Integer) list3.get(0);
            Integer num4 = (Integer) list3.get(1);
            strReplace.getClass();
            strReplace = strReplace.replace((char) num3.intValue(), (char) num4.intValue());
            strReplace.getClass();
        }
        kdh kdhVar = ldhVar.g;
        if (kdhVar == null) {
            kdhVar = kdh.NONE;
        }
        int i4 = rch.a[kdhVar.ordinal()];
        if (i4 != 1) {
            if (i4 == 2) {
                strReplace.getClass();
                strReplace = strReplace.replace(CoreConstants.DOLLAR, CoreConstants.DOT);
                strReplace.getClass();
            } else {
                if (i4 != 3) {
                    k530.a();
                    return null;
                }
                if (strReplace.length() >= 2) {
                    strReplace = d6e.g(1, 1, strReplace);
                }
                strReplace = strReplace.replace(CoreConstants.DOLLAR, CoreConstants.DOT);
                strReplace.getClass();
            }
        }
        strReplace.getClass();
        return strReplace;
    }
}
