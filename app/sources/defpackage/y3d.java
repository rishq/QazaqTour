package defpackage;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class y3d extends uup {
    public static final b71 b = b71.d();
    public final jaz a;

    public y3d(jaz jazVar) {
        this.a = jazVar;
    }

    public static boolean d(jaz jazVar, int i) {
        if (jazVar != null) {
            b71 b71Var = b;
            if (i > 1) {
                b71Var.f("Exceed MAX_SUBTRACE_DEEP:1");
                return false;
            }
            for (Map.Entry entry : jazVar.C().entrySet()) {
                String str = (String) entry.getKey();
                if (str != null) {
                    String strTrim = str.trim();
                    if (strTrim.isEmpty()) {
                        b71Var.f("counterId is empty");
                    } else if (strTrim.length() > 100) {
                        b71Var.f("counterId exceeded max length 100");
                    } else if (((Long) entry.getValue()) == null) {
                        b71Var.f("invalid CounterValue:" + entry.getValue());
                        return false;
                    }
                }
                b71Var.f("invalid CounterId:" + ((String) entry.getKey()));
                return false;
            }
            Iterator it = jazVar.I().iterator();
            while (it.hasNext()) {
                if (!d((jaz) it.next(), i + 1)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean e(jaz jazVar, int i) {
        Long l;
        b71 b71Var = b;
        if (jazVar == null) {
            b71Var.f("TraceMetric is null");
            return false;
        }
        if (i > 1) {
            b71Var.f("Exceed MAX_SUBTRACE_DEEP:1");
            return false;
        }
        String strG = jazVar.G();
        if (strG != null) {
            String strTrim = strG.trim();
            if (!strTrim.isEmpty() && strTrim.length() <= 100) {
                if (jazVar.F() <= 0) {
                    b71Var.f("invalid TraceDuration:" + jazVar.F());
                    return false;
                }
                if (!jazVar.J()) {
                    b71Var.f("clientStartTimeUs is null.");
                    return false;
                }
                if (jazVar.G().startsWith("_st_") && ((l = (Long) jazVar.C().get(a76.FRAMES_TOTAL.toString())) == null || l.compareTo((Long) 0L) <= 0)) {
                    b71Var.f("non-positive totalFrames in screen trace " + jazVar.G());
                    return false;
                }
                Iterator it = jazVar.I().iterator();
                while (it.hasNext()) {
                    if (!e((jaz) it.next(), i + 1)) {
                        return false;
                    }
                }
                for (Map.Entry entry : jazVar.D().entrySet()) {
                    try {
                        uup.b((String) entry.getKey(), (String) entry.getValue());
                    } catch (IllegalArgumentException e) {
                        b71Var.f(e.getLocalizedMessage());
                        return false;
                    }
                }
                return true;
            }
        }
        b71Var.f("invalid TraceId:" + jazVar.G());
        return false;
    }

    @Override // defpackage.uup
    public final boolean a() {
        jaz jazVar = this.a;
        boolean zE = e(jazVar, 0);
        b71 b71Var = b;
        if (!zE) {
            b71Var.f("Invalid Trace:" + jazVar.G());
            return false;
        }
        if (jazVar.B() <= 0) {
            Iterator it = jazVar.I().iterator();
            while (it.hasNext()) {
                if (((jaz) it.next()).B() > 0) {
                }
            }
            return true;
        }
        if (d(jazVar, 0)) {
            return true;
        }
        b71Var.f("Invalid Counters for Trace:" + jazVar.G());
        return false;
    }
}
