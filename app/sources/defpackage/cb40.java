package defpackage;

import android.os.SystemClock;
import android.text.TextUtils;
import ch.qos.logback.core.CoreConstants;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cb40 {
    public final LinkedList a = new LinkedList();
    public final LinkedHashMap b;
    public final Object c;

    public cb40(String str) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.b = linkedHashMap;
        this.c = new Object();
        linkedHashMap.put("action", "make_wv");
        linkedHashMap.put("ad_format", str);
    }

    public static final za40 d() {
        g470.A.getClass();
        return new za40(SystemClock.elapsedRealtime(), null, null);
    }

    public final wuc a() {
        wuc wucVar;
        boolean zBooleanValue = ((Boolean) qb40.d.c.a(xa40.P1)).booleanValue();
        StringBuilder sb = new StringBuilder();
        HashMap map = new HashMap();
        synchronized (this.c) {
            try {
                for (za40 za40Var : this.a) {
                    long j = za40Var.a;
                    String str = za40Var.b;
                    za40 za40Var2 = za40Var.c;
                    if (za40Var2 != null && j > 0) {
                        long j2 = j - za40Var2.a;
                        sb.append(str);
                        sb.append(CoreConstants.DOT);
                        sb.append(j2);
                        sb.append(',');
                        if (zBooleanValue) {
                            boolean zContainsKey = map.containsKey(Long.valueOf(za40Var2.a));
                            long j3 = za40Var2.a;
                            if (zContainsKey) {
                                StringBuilder sb2 = (StringBuilder) map.get(Long.valueOf(j3));
                                sb2.append('+');
                                sb2.append(str);
                            } else {
                                map.put(Long.valueOf(j3), new StringBuilder(str));
                            }
                        }
                    }
                }
                this.a.clear();
                String string = null;
                if (!TextUtils.isEmpty(null)) {
                    sb.append((String) null);
                } else if (sb.length() > 0) {
                    sb.setLength(sb.length() - 1);
                }
                StringBuilder sb3 = new StringBuilder();
                if (zBooleanValue) {
                    for (Map.Entry entry : map.entrySet()) {
                        sb3.append((CharSequence) entry.getValue());
                        sb3.append(CoreConstants.DOT);
                        long jLongValue = ((Long) entry.getKey()).longValue();
                        g470.A.getClass();
                        sb3.append((jLongValue - SystemClock.elapsedRealtime()) + System.currentTimeMillis());
                        sb3.append(',');
                    }
                    if (sb3.length() > 0) {
                        sb3.setLength(sb3.length() - 1);
                    }
                    string = sb3.toString();
                }
                wucVar = new wuc(sb.toString(), string, false);
            } catch (Throwable th) {
                throw th;
            }
        }
        return wucVar;
    }

    public final void b(String str, String str2) {
        dl dlVarC;
        if (TextUtils.isEmpty(str2) || (dlVarC = g470.A.g.c()) == null) {
            return;
        }
        synchronized (this.c) {
            ya40 ya40Var = (ya40) ((HashMap) dlVarC.e).get(str);
            if (ya40Var == null) {
                ya40Var = ya40.b;
            }
            LinkedHashMap linkedHashMap = this.b;
            linkedHashMap.put(str, ya40Var.a((String) linkedHashMap.get(str), str2));
        }
    }

    public final void c(za40 za40Var, long j, String... strArr) {
        synchronized (this.c) {
            this.a.add(new za40(j, strArr[0], za40Var));
        }
    }
}
