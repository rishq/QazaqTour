package defpackage;

import android.os.Parcelable;
import java.io.Serializable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class jfj implements ifj {
    public final ufy a;
    public final xs5 b;
    public final fej c;
    public final g8a d;
    public final pej e;
    public final boolean f;

    public jfj(ufy ufyVar, xs5 xs5Var, fej fejVar, g8a g8aVar) {
        ufyVar.getClass();
        xs5Var.getClass();
        fejVar.getClass();
        this.a = ufyVar;
        this.b = xs5Var;
        this.c = fejVar;
        this.d = g8aVar;
        zs5 zs5Var = (zs5) xs5Var;
        this.e = zs5Var.m;
        String str = zs5Var.x;
        this.f = str == null || str.length() == 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v1, types: [fct] */
    /* JADX WARN: Type inference failed for: r7v11 */
    /* JADX WARN: Type inference failed for: r7v19 */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v21, types: [java.util.LinkedHashMap, java.util.Map] */
    /* JADX WARN: Type inference failed for: r7v22 */
    /* JADX WARN: Type inference failed for: r7v3 */
    public final void a(String str, kfj kfjVar, LinkedHashMap linkedHashMap, Function1 function1) {
        ?? fctVar;
        LinkedHashMap linkedHashMap2;
        Iterator it;
        xs5 xs5Var;
        int i;
        Integer num;
        String strJ;
        str.getClass();
        kfjVar.getClass();
        String lowerCase = kfjVar.toString().toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        String strConcat = lowerCase.concat("_log");
        fej fejVar = this.c;
        fejVar.getClass();
        zcj zcjVar = (zcj) sjk.c(kfjVar, fejVar.b);
        AtomicInteger atomicInteger = zcjVar.b;
        int i2 = atomicInteger.get();
        int iIntValue = ((Number) zcjVar.a.invoke()).intValue();
        g8a g8aVar = this.d;
        if (i2 >= iIntValue) {
            g8aVar.c(strConcat, vq1.DROP);
            return;
        }
        atomicInteger.incrementAndGet();
        int iIntValue2 = 128;
        try {
            ect ectVar = gct.c;
            if (this.f) {
                fctVar = new LinkedHashMap(rjk.a(linkedHashMap.size()));
                for (Object obj : linkedHashMap.entrySet()) {
                    Object key = ((Map.Entry) obj).getKey();
                    Object value = ((Map.Entry) obj).getValue();
                    if (!(value instanceof Parcelable) && !(value instanceof Serializable)) {
                        value = "not serializable";
                    }
                    fctVar.put(key, value.toString());
                }
            } else {
                if (linkedHashMap.size() > 100) {
                    g8aVar.c(strConcat, vq1.TRUNCATE_ATTRIBUTES);
                }
                List<Map.Entry> listF0 = CollectionsKt.F0(100, linkedHashMap.entrySet());
                int iA = rjk.a(jz4.q(10, listF0));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap(iA);
                for (Map.Entry entry : listF0) {
                    String str2 = (String) entry.getKey();
                    Object value2 = entry.getValue();
                    String strB = b(128, str2, "log_attribute_key");
                    if (!(value2 instanceof Parcelable) && !(value2 instanceof Serializable)) {
                        value2 = "not serializable";
                    }
                    String string = value2.toString();
                    if (!str2.equals("exception.stacktrace")) {
                        string = b(1024, string, "log_attribute_value");
                    }
                    linkedHashMap3.put(strB, string);
                }
                fctVar = linkedHashMap3;
            }
            while (true) {
                boolean zHasNext = it.hasNext();
                xs5Var = this.b;
                if (!zHasNext) {
                    break;
                }
                Map.Entry entry2 = (Map.Entry) it.next();
                Object key2 = entry2.getKey();
                String str3 = (String) entry2.getKey();
                String str4 = (String) entry2.getValue();
                if (((zs5) xs5Var).l.a(str3)) {
                    str4 = "<redacted>";
                }
                linkedHashMap2.put(key2, str4);
            }
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        aaa aaaVar = aaa.b;
        aaaVar.getClass();
        ect ectVar3 = gct.c;
        boolean z = fctVar instanceof fct;
        ?? r7 = fctVar;
        if (z) {
            r7 = aaaVar;
        }
        Map map = (Map) r7;
        linkedHashMap2 = new LinkedHashMap(rjk.a(map.size()));
        it = map.entrySet().iterator();
        axu axuVar = (axu) function1.invoke(new pfy(linkedHashMap2));
        if (((zs5) xs5Var).y == mo1.UNITY) {
            i = 16384;
        } else {
            dfj dfjVar = this.e.a;
            if (dfjVar != null && (num = dfjVar.a) != null) {
                iIntValue2 = num.intValue();
            }
            i = iIntValue2;
        }
        if (str.length() > i) {
            g8aVar.c(strConcat, vq1.TRUNCATE_STRING);
            strJ = i <= 3 ? sdx.J(i, str) : sdx.J(i - 3, str).concat("...");
        } else {
            strJ = str;
        }
        zti.y(this.a, axuVar, kfjVar, strJ, null, 24);
    }

    public final String b(int i, String str, String str2) {
        str.getClass();
        String strConcat = str.length() <= i ? str : sdx.J(i - 3, str).concat("...");
        if (!strConcat.equals(str)) {
            this.d.c(str2, vq1.TRUNCATE_STRING);
        }
        return strConcat;
    }
}
