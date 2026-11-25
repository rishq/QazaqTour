package defpackage;

import com.mapbox.bindgen.Cleaner;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final /* synthetic */ class en1 implements Runnable {
    public final /* synthetic */ byte b;

    public /* synthetic */ en1(byte b) {
        this.b = b;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Set setD = null;
        switch (this.b) {
            case 0:
                if (qp6.a.contains(fn1.class)) {
                    return;
                }
                try {
                    fn1.c = null;
                    ScheduledThreadPoolExecutor scheduledThreadPoolExecutor = ao1.c;
                    if (eo1.w() != zn1.EXPLICIT_ONLY) {
                        fn1.d(ajd.TIMER);
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    qp6.a(fn1.class, th);
                    return;
                }
            case 1:
                HashSet hashSet = new HashSet();
                an1 an1Var = fn1.a;
                if (!qp6.a.contains(fn1.class)) {
                    try {
                        setD = fn1.a.d();
                    } catch (Throwable th2) {
                        qp6.a(fn1.class, th2);
                    }
                    break;
                }
                Iterator it = setD.iterator();
                while (it.hasNext()) {
                    hashSet.add(((y6) it.next()).b);
                }
                Iterator it2 = hashSet.iterator();
                while (it2.hasNext()) {
                    avc.f((String) it2.next(), true);
                }
                return;
            case 2:
                Cleaner.lambda$create$0();
                return;
            default:
                AtomicBoolean atomicBoolean = dml.c;
                if (qp6.a.contains(dml.class)) {
                    return;
                }
                try {
                    try {
                        Iterator it3 = dml.b.iterator();
                        while (it3.hasNext()) {
                            ((cml) it3.next()).a(true);
                        }
                        atomicBoolean.set(false);
                        return;
                    } catch (Throwable th3) {
                        qp6.a(dml.class, th3);
                        return;
                    }
                } catch (Throwable th4) {
                    atomicBoolean.set(false);
                    throw th4;
                }
        }
    }
}
