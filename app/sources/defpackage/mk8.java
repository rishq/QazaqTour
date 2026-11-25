package defpackage;

import java.util.Locale;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class mk8 implements ww, yw {
    public static final mk8 a = new mk8();
    public static final euw b = new euw(Logger.getLogger(mk8.class.getName()));

    @Override // defpackage.yw
    public final boolean a(st2 st2Var) {
        yw ywVar;
        switch (lk8.a[st2Var.e.ordinal()]) {
            case 1:
            case 2:
            case 3:
            case 4:
                ywVar = wpx.a;
                break;
            case 5:
                ywVar = m7b.b;
                break;
            case 6:
            case 7:
                ywVar = rqh.a;
                break;
            default:
                Level level = Level.WARNING;
                String str = "Unable to find default aggregation for instrument: " + st2Var;
                euw euwVar = b;
                euwVar.getClass();
                Level level2 = Level.WARNING;
                zxr zxrVar = (zxr) euwVar.f;
                AtomicBoolean atomicBoolean = (AtomicBoolean) euwVar.d;
                Logger logger = (Logger) euwVar.c;
                if (logger.isLoggable(level2)) {
                    if (atomicBoolean.get()) {
                        if (zxrVar.a()) {
                            logger.log(level2, str);
                        }
                    } else if (((zxr) euwVar.e).a()) {
                        logger.log(level2, str);
                    } else if (atomicBoolean.compareAndSet(false, true)) {
                        zxrVar.a();
                        String string = TimeUnit.MINUTES.toString();
                        Locale locale = Locale.ROOT;
                        logger.log(level2, String.format(locale, "Too many log messages detected. Will only log %.0f time(s) per %s from now on.", Double.valueOf(1.0d), d6e.g(1, 0, string.toLowerCase(locale))));
                        logger.log(level2, str);
                    }
                }
                ywVar = ot9.a;
                break;
        }
        return ywVar.a(st2Var);
    }

    public final String toString() {
        return "DefaultAggregation";
    }
}
