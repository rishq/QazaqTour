package defpackage;

import android.os.Build;
import android.os.Trace;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import io.netty.handler.codec.http.HttpConstants;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.text.StringsKt__StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class u9z {
    public static long a;
    public static Method b;
    public static Method c;

    /* JADX WARN: Code duplicated, block: B:19:0x005d  */
    public static final String a(String str, vei veiVar) {
        LinkedHashMap linkedHashMap;
        List listSplit$default;
        if (str == null) {
            linkedHashMap = new LinkedHashMap();
        } else {
            if (str.length() <= 0) {
                str = null;
            }
            if (str == null || (listSplit$default = StringsKt__StringsKt.split$default(str, new String[]{"&"}, false, 0, 6, null)) == null) {
                linkedHashMap = new LinkedHashMap();
            } else {
                List list = listSplit$default;
                int iA = rjk.a(jz4.q(10, list));
                if (iA < 16) {
                    iA = 16;
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap(iA);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    List listSplit$default2 = StringsKt__StringsKt.split$default((String) it.next(), new String[]{"="}, false, 0, 6, null);
                    linkedHashMap2.put(CollectionsKt.W(0, listSplit$default2), CollectionsKt.W(1, listSplit$default2));
                }
                linkedHashMap = new LinkedHashMap(linkedHashMap2);
            }
        }
        sjk.k(linkedHashMap, veiVar);
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            arrayList.add(((String) entry.getKey()) + "=" + ((String) entry.getValue()));
        }
        return CollectionsKt.b0(arrayList, "&", null, null, null, 62);
    }

    public static void b(String str, Exception exc) {
        if (exc instanceof InvocationTargetException) {
            Throwable cause = exc.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            i1f.q(cause);
            return;
        }
        Log.v("Trace", "Unable to call " + str + " via reflection", exc);
    }

    public static final nc0 c(b2 b2Var, m7i m7iVar) {
        if (m7iVar.b().compareTo(k7i.DESTROYED) <= 0) {
            i1f.m("Cannot configure ", b2Var, " to disposeComposition at Lifecycle ON_DESTROY: ", m7iVar, "is already destroyed");
            return null;
        }
        yj20 yj20Var = new yj20(b2Var, (byte) 0);
        m7iVar.a(yj20Var);
        return new nc0(m7iVar, yj20Var, HttpConstants.CR);
    }

    public static boolean d() {
        if (Build.VERSION.SDK_INT >= 29) {
            return v9z.a();
        }
        try {
            Method method = b;
            if (method == null) {
                a = Trace.class.getField("TRACE_TAG_APP").getLong(null);
                method = Trace.class.getMethod("isTagEnabled", Long.TYPE);
                b = method;
            }
            return ((Boolean) method.invoke(null, Long.valueOf(a))).booleanValue();
        } catch (Exception e) {
            b("isTagEnabled", e);
            return false;
        }
    }

    public static void e(int i, String str) {
        if (Build.VERSION.SDK_INT >= 29) {
            v9z.b(i, f(str));
            return;
        }
        String strF = f(str);
        try {
            Method method = c;
            if (method == null) {
                method = Trace.class.getMethod("traceCounter", Long.TYPE, String.class, Integer.TYPE);
                c = method;
            }
            method.invoke(null, Long.valueOf(a), strF, Integer.valueOf(i));
        } catch (Exception e) {
            b("traceCounter", e);
        }
    }

    public static String f(String str) {
        return str.length() <= 127 ? str : str.substring(0, ModuleDescriptor.MODULE_VERSION);
    }
}
