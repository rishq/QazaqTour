package com.google.protobuf;

import defpackage.awg;
import defpackage.bwm;
import defpackage.ea20;
import defpackage.epp;
import defpackage.fbu;
import defpackage.gd10;
import defpackage.i1f;
import defpackage.jwu;
import defpackage.k530;
import defpackage.lhe;
import defpackage.os4;
import defpackage.rbc;
import defpackage.rnr;
import defpackage.s0f;
import defpackage.whe;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class d extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, d> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected j unknownFields;

    public d() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = j.f;
    }

    public static d l(Class cls) {
        d dVar = defaultInstanceMap.get(cls);
        if (dVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                dVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                i1f.n("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (dVar != null) {
            return dVar;
        }
        try {
            d dVar2 = (d) ((d) gd10.a.allocateInstance(cls)).k(whe.GET_DEFAULT_INSTANCE);
            if (dVar2 != null) {
                defaultInstanceMap.put(cls, dVar2);
                return dVar2;
            }
            ea20.q();
            return null;
        } catch (InstantiationException e2) {
            bwm.r(e2);
            return null;
        }
    }

    public static Object m(Method method, d dVar, Object... objArr) {
        try {
            return method.invoke(dVar, objArr);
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

    public static final boolean n(d dVar, boolean z) {
        byte bByteValue = ((Byte) dVar.k(whe.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        rnr rnrVar = rnr.c;
        rnrVar.getClass();
        boolean zC = rnrVar.a(dVar.getClass()).c(dVar);
        if (z) {
            dVar.k(whe.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zC;
    }

    public static awg q(awg awgVar) {
        int size = awgVar.size();
        return awgVar.o(size == 0 ? 10 : size * 2);
    }

    public static void s(Class cls, d dVar) {
        dVar.p();
        defaultInstanceMap.put(cls, dVar);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        rnr rnrVar = rnr.c;
        rnrVar.getClass();
        return rnrVar.a(getClass()).i(this, (d) obj);
    }

    @Override // defpackage.q1l
    public final epp g() {
        return (epp) k(whe.GET_PARSER);
    }

    @Override // com.google.protobuf.a
    public final int h(jwu jwuVar) {
        int iH;
        int iH2;
        if (o()) {
            if (jwuVar == null) {
                rnr rnrVar = rnr.c;
                rnrVar.getClass();
                iH2 = rnrVar.a(getClass()).h(this);
            } else {
                iH2 = jwuVar.h(this);
            }
            if (iH2 >= 0) {
                return iH2;
            }
            k530.f(fbu.f(iH2, "serialized size must be non-negative, was "));
            return 0;
        }
        int i = this.memoizedSerializedSize;
        if ((i & Integer.MAX_VALUE) != Integer.MAX_VALUE) {
            return i & Integer.MAX_VALUE;
        }
        if (jwuVar == null) {
            rnr rnrVar2 = rnr.c;
            rnrVar2.getClass();
            iH = rnrVar2.a(getClass()).h(this);
        } else {
            iH = jwuVar.h(this);
        }
        t(iH);
        return iH;
    }

    public final int hashCode() {
        if (o()) {
            rnr rnrVar = rnr.c;
            rnrVar.getClass();
            return rnrVar.a(getClass()).g(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        rnr rnrVar2 = rnr.c;
        rnrVar2.getClass();
        int iG = rnrVar2.a(getClass()).g(this);
        this.memoizedHashCode = iG;
        return iG;
    }

    public final lhe j() {
        return (lhe) k(whe.NEW_BUILDER);
    }

    public abstract Object k(whe wheVar);

    public final boolean o() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final void p() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final d r() {
        return (d) k(whe.NEW_MUTABLE_INSTANCE);
    }

    public final void t(int i) {
        if (i < 0) {
            k530.f(fbu.f(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        }
    }

    public final String toString() {
        return e.d(this, super.toString());
    }

    public final lhe u() {
        lhe lheVar = (lhe) k(whe.NEW_BUILDER);
        lheVar.l(this);
        return lheVar;
    }

    public final void v(os4 os4Var) {
        rnr rnrVar = rnr.c;
        rnrVar.getClass();
        jwu jwuVarA = rnrVar.a(getClass());
        s0f s0fVar = os4Var.a;
        if (s0fVar == null) {
            s0fVar = new s0f(os4Var);
        }
        jwuVarA.e(this, s0fVar);
    }
}
