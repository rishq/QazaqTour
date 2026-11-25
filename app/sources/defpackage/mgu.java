package defpackage;

import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.Serializable;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class mgu implements xvh, Serializable {
    public static final lgu d = new lgu(null);
    public static final AtomicReferenceFieldUpdater e = AtomicReferenceFieldUpdater.newUpdater(mgu.class, Object.class, "c");
    public static final /* synthetic */ long f = rp.a.objectFieldOffset(mgu.class.getDeclaredField("c"));
    public volatile Function0 b;
    public volatile Object c;

    private final void readObject(ObjectInputStream objectInputStream) throws InvalidObjectException {
        throw new InvalidObjectException("Deserialization is supported via proxy only");
    }

    private final Object writeReplace() {
        return new hlg(getValue());
    }

    @Override // defpackage.xvh
    public final boolean a() {
        return this.c != q610.a;
    }

    @Override // defpackage.xvh
    public final Object getValue() {
        mgu mguVar;
        Object obj = this.c;
        q610 q610Var = q610.a;
        if (obj != q610Var) {
            return obj;
        }
        Function0 function0 = this.b;
        if (function0 != null) {
            Object objInvoke = function0.invoke();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = e;
            while (true) {
                atomicReferenceFieldUpdater.getClass();
                mguVar = this;
                if (rp.a.compareAndSwapObject(mguVar, f, q610Var, objInvoke)) {
                    mguVar.b = null;
                    return objInvoke;
                }
                if (rp.a.getObjectVolatile(mguVar, f) == q610Var) {
                    this = mguVar;
                }
            }
        } else {
            mguVar = this;
        }
        return mguVar.c;
    }

    public final String toString() {
        return a() ? String.valueOf(getValue()) : "Lazy value not initialized yet.";
    }
}
