package androidx.datastore.preferences.protobuf;

import defpackage.bwm;
import defpackage.ea20;
import defpackage.fbu;
import defpackage.hd10;
import defpackage.i1f;
import defpackage.k530;
import defpackage.kwu;
import defpackage.ns4;
import defpackage.rbc;
import defpackage.s0f;
import defpackage.snr;
import defpackage.xhe;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class e extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, e> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected k unknownFields;

    public e() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = k.f;
    }

    public static e c(Class cls) {
        e eVar = defaultInstanceMap.get(cls);
        if (eVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                eVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                i1f.n("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (eVar != null) {
            return eVar;
        }
        try {
            e eVar2 = (e) ((e) hd10.a.allocateInstance(cls)).b(xhe.GET_DEFAULT_INSTANCE);
            if (eVar2 != null) {
                defaultInstanceMap.put(cls, eVar2);
                return eVar2;
            }
            ea20.q();
            return null;
        } catch (InstantiationException e2) {
            bwm.r(e2);
            return null;
        }
    }

    public static Object d(Method method, e eVar, Object... objArr) {
        try {
            return method.invoke(eVar, objArr);
        } catch (IllegalAccessException e) {
            rbc.i("Couldn't use Java reflection to implement protocol message reflection.", e);
            return null;
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            rbc.i("Unexpected exception thrown by generated accessor method.", cause);
            return null;
        }
    }

    public static final boolean e(e eVar, boolean z) {
        byte bByteValue = ((Byte) eVar.b(xhe.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        snr snrVar = snr.c;
        snrVar.getClass();
        boolean zC = snrVar.a(eVar.getClass()).c(eVar);
        if (z) {
            eVar.b(xhe.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zC;
    }

    public static void i(Class cls, e eVar) {
        eVar.g();
        defaultInstanceMap.put(cls, eVar);
    }

    @Override // androidx.datastore.preferences.protobuf.a
    public final int a(kwu kwuVar) {
        int iG;
        int iG2;
        if (f()) {
            if (kwuVar == null) {
                snr snrVar = snr.c;
                snrVar.getClass();
                iG2 = snrVar.a(getClass()).g(this);
            } else {
                iG2 = kwuVar.g(this);
            }
            if (iG2 >= 0) {
                return iG2;
            }
            k530.f(fbu.f(iG2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (kwuVar == null) {
            snr snrVar2 = snr.c;
            snrVar2.getClass();
            iG = snrVar2.a(getClass()).g(this);
        } else {
            iG = kwuVar.g(this);
        }
        j(iG);
        return iG;
    }

    public abstract Object b(xhe xheVar);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        snr snrVar = snr.c;
        snrVar.getClass();
        return snrVar.a(getClass()).i(this, (e) obj);
    }

    public final boolean f() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void g() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final e h() {
        return (e) b(xhe.NEW_MUTABLE_INSTANCE);
    }

    public final int hashCode() {
        if (f()) {
            snr snrVar = snr.c;
            snrVar.getClass();
            return snrVar.a(getClass()).h(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        snr snrVar2 = snr.c;
        snrVar2.getClass();
        int iH = snrVar2.a(getClass()).h(this);
        this.memoizedHashCode = iH;
        return iH;
    }

    public final void j(int i) {
        if (i < 0) {
            k530.f(fbu.f(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        }
    }

    public final void k(ns4 ns4Var) {
        snr snrVar = snr.c;
        snrVar.getClass();
        kwu kwuVarA = snrVar.a(getClass());
        s0f s0fVar = ns4Var.a;
        if (s0fVar == null) {
            s0fVar = new s0f(ns4Var);
        }
        kwuVarA.e(this, s0fVar);
    }

    public final String toString() {
        return f.d(this, super.toString());
    }
}
