package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jat implements hat {
    public final /* synthetic */ byte a = 0;
    public final String b;
    public final Map c;

    public jat(ou2 ou2Var) {
        pb2 pb2Var = ou2Var.b;
        pb2Var.getClass();
        this.c = l3j.B(pb2Var);
        this.b = ou2Var.a;
    }

    @Override // defpackage.la2
    public final Map getAttributes() {
        byte b = this.a;
        Map map = this.c;
        switch (b) {
            case 0:
                return (LinkedHashMap) map;
            default:
                return map;
        }
    }

    @Override // defpackage.hat
    public final hat h(hat hatVar) {
        byte b = this.a;
        String strQ = this.b;
        Map map = this.c;
        switch (b) {
            case 0:
                LinkedHashMap linkedHashMapH = sjk.h((LinkedHashMap) map, hatVar.getAttributes());
                if (strQ == null) {
                    strQ = hatVar.q();
                } else if (hatVar.q() != null && !strQ.equals(hatVar.q())) {
                    strQ = hatVar.q();
                }
                lb1 lb1Var = new lb1((byte) 1);
                if (strQ == null) {
                    strQ = null;
                }
                for (Map.Entry entry : linkedHashMapH.entrySet()) {
                    String str = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof String) {
                        String str2 = (String) value;
                        if (str != null) {
                            lb1Var.n(iwg.a(ra2.STRING, str), str2);
                        }
                    } else if (value instanceof Long) {
                        long jLongValue = ((Number) value).longValue();
                        if (str != null) {
                            lb1Var.n(iwg.a(ra2.LONG, str), Long.valueOf(jLongValue));
                        }
                    } else if (value instanceof Double) {
                        double dDoubleValue = ((Number) value).doubleValue();
                        if (str != null) {
                            lb1Var.n(iwg.a(ra2.DOUBLE, str), Double.valueOf(dDoubleValue));
                        }
                    } else if (value instanceof Boolean) {
                        Boolean bool = (Boolean) value;
                        if (str != null) {
                            lb1Var.n(iwg.a(ra2.BOOLEAN, str), bool);
                        }
                    } else if (value instanceof List) {
                        Iterable iterable = (Iterable) value;
                        boolean z = iterable instanceof Collection;
                        int i = 0;
                        if (!z || !((Collection) iterable).isEmpty()) {
                            Iterator it = iterable.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (!(it.next() instanceof String)) {
                                        if (!z || !((Collection) iterable).isEmpty()) {
                                            Iterator it2 = iterable.iterator();
                                            while (true) {
                                                if (it2.hasNext()) {
                                                    if (!(it2.next() instanceof Long)) {
                                                        if (!z || !((Collection) iterable).isEmpty()) {
                                                            Iterator it3 = iterable.iterator();
                                                            while (true) {
                                                                if (it3.hasNext()) {
                                                                    if (!(it3.next() instanceof Double)) {
                                                                        if (!z || !((Collection) iterable).isEmpty()) {
                                                                            Iterator it4 = iterable.iterator();
                                                                            while (true) {
                                                                                if (it4.hasNext()) {
                                                                                    if (!(it4.next() instanceof Boolean)) {
                                                                                        String string = value.toString();
                                                                                        if (str != null && string != null) {
                                                                                            lb1Var.n(iwg.a(ra2.STRING, str), string);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        ArrayList arrayList = new ArrayList(jz4.q(10, iterable));
                                                                        for (Object obj : iterable) {
                                                                            obj.getClass();
                                                                            arrayList.add((Boolean) obj);
                                                                        }
                                                                        boolean[] zArrH0 = CollectionsKt.H0(arrayList);
                                                                        boolean[] zArrCopyOf = Arrays.copyOf(zArrH0, zArrH0.length);
                                                                        if (str != null) {
                                                                            iwg iwgVarA = iwg.a(ra2.BOOLEAN_ARRAY, str);
                                                                            Boolean[] boolArr = new Boolean[zArrCopyOf.length];
                                                                            while (i < zArrCopyOf.length) {
                                                                                boolArr[i] = Boolean.valueOf(zArrCopyOf[i]);
                                                                                i++;
                                                                            }
                                                                            lb1Var.n(iwgVarA, Arrays.asList(boolArr));
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                        ArrayList arrayList2 = new ArrayList(jz4.q(10, iterable));
                                                        for (Object obj2 : iterable) {
                                                            obj2.getClass();
                                                            arrayList2.add((Double) obj2);
                                                        }
                                                        double[] dArrI0 = CollectionsKt.I0(arrayList2);
                                                        double[] dArrCopyOf = Arrays.copyOf(dArrI0, dArrI0.length);
                                                        if (str != null) {
                                                            iwg iwgVarA2 = iwg.a(ra2.DOUBLE_ARRAY, str);
                                                            Double[] dArr = new Double[dArrCopyOf.length];
                                                            while (i < dArrCopyOf.length) {
                                                                dArr[i] = Double.valueOf(dArrCopyOf[i]);
                                                                i++;
                                                            }
                                                            lb1Var.n(iwgVarA2, Arrays.asList(dArr));
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        ArrayList arrayList3 = new ArrayList(jz4.q(10, iterable));
                                        for (Object obj3 : iterable) {
                                            obj3.getClass();
                                            arrayList3.add((Long) obj3);
                                        }
                                        long[] jArrN0 = CollectionsKt.N0(arrayList3);
                                        long[] jArrCopyOf = Arrays.copyOf(jArrN0, jArrN0.length);
                                        if (str != null) {
                                            iwg iwgVarA3 = iwg.a(ra2.LONG_ARRAY, str);
                                            Long[] lArr = new Long[jArrCopyOf.length];
                                            while (i < jArrCopyOf.length) {
                                                lArr[i] = Long.valueOf(jArrCopyOf[i]);
                                                i++;
                                            }
                                            lb1Var.n(iwgVarA3, Arrays.asList(lArr));
                                        }
                                    }
                                }
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(jz4.q(10, iterable));
                        for (Object obj4 : iterable) {
                            obj4.getClass();
                            arrayList4.add((String) obj4);
                        }
                        String[] strArr = (String[]) arrayList4.toArray(new String[0]);
                        String[] strArr2 = (String[]) Arrays.copyOf(strArr, strArr.length);
                        if (str != null) {
                            lb1Var.n(iwg.a(ra2.STRING_ARRAY, str), Arrays.asList(strArr2));
                        }
                    } else {
                        String string2 = value.toString();
                        if (str != null && string2 != null) {
                            lb1Var.n(iwg.a(ra2.STRING, str), string2);
                        }
                    }
                }
                return new jat(ou2.a(lb1Var.j(), strQ));
            default:
                LinkedHashMap linkedHashMap = new LinkedHashMap(sjk.h(map, hatVar.getAttributes()));
                if (strQ == null) {
                    strQ = hatVar.q();
                } else if (hatVar.q() != null && !strQ.equals(hatVar.q())) {
                    strQ = hatVar.q();
                }
                return new jat(new ub2(Integer.MAX_VALUE, linkedHashMap, 2), strQ);
        }
    }

    @Override // defpackage.hat
    public final String q() {
        switch (this.a) {
            case 0:
                break;
        }
        return this.b;
    }

    public jat(ub2 ub2Var, String str) {
        this.b = str;
        this.c = sjk.m(ub2Var.c);
    }
}
