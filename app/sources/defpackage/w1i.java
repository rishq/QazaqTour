package defpackage;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicReference;
import java.util.function.Function;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class w1i {
    public static final Logger a = Logger.getLogger(w1i.class.getName());
    public static final nj6 b;

    static {
        kry kryVar;
        ArrayList arrayList;
        AtomicReference atomicReference = new AtomicReference();
        String property = System.getProperty("io.opentelemetry.context.contextStorageProvider", "");
        if ("default".equals(property)) {
            kryVar = kry.INSTANCE;
        } else {
            hpk hpkVarM = hpk.m(w1i.class.getClassLoader());
            ArrayList arrayList2 = new ArrayList();
            Iterator it = hpkVarM.E().iterator();
            if (it.hasNext()) {
                throw u.e(it);
            }
            if (arrayList2.isEmpty()) {
                kryVar = kry.INSTANCE;
            } else if (!property.isEmpty()) {
                Iterator it2 = arrayList2.iterator();
                if (it2.hasNext()) {
                    throw u.e(it2);
                }
                atomicReference.set(new IllegalStateException("io.opentelemetry.context.contextStorageProvider property set but no matching class could be found, requested: " + property + " but found providers: " + arrayList2));
                kryVar = kry.INSTANCE;
            } else if (arrayList2.size() == 1) {
                arrayList2.get(0).getClass();
                rbc.f();
                return;
            } else {
                atomicReference.set(new IllegalStateException("Found multiple ContextStorageProvider. Set the io.opentelemetry.context.contextStorageProvider property to the fully qualified class name of the provider to use. Falling back to default ContextStorage. Found providers: " + arrayList2));
                kryVar = kry.INSTANCE;
            }
        }
        nj6 nj6VarA = kryVar;
        if (Boolean.getBoolean("io.opentelemetry.context.enableStrictContext")) {
            nj6VarA = vcx.a(kryVar);
        }
        synchronized (pj6.b) {
            arrayList = pj6.a;
        }
        Iterator it3 = arrayList.iterator();
        nj6 nj6Var = nj6VarA;
        while (it3.hasNext()) {
            nj6Var = (nj6) ((Function) it3.next()).apply(nj6Var);
        }
        b = nj6Var;
        synchronized (pj6.b) {
        }
        Throwable th = (Throwable) atomicReference.get();
        if (th != null) {
            a.log(Level.WARNING, "ContextStorageProvider initialized failed. Using default", th);
        }
    }
}
