package androidx.health.platform.client.proto;

import defpackage.bwm;
import defpackage.ea20;
import defpackage.fbu;
import defpackage.fd10;
import defpackage.i1f;
import defpackage.iwu;
import defpackage.k530;
import defpackage.khe;
import defpackage.kx50;
import defpackage.ls4;
import defpackage.pnr;
import defpackage.rbc;
import defpackage.v42;
import defpackage.vhe;
import defpackage.x5c;
import defpackage.zvg;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class l extends a {
    private static final int MEMOIZED_SERIALIZED_SIZE_MASK = Integer.MAX_VALUE;
    private static final int MUTABLE_FLAG_MASK = Integer.MIN_VALUE;
    static final int UNINITIALIZED_HASH_CODE = 0;
    static final int UNINITIALIZED_SERIALIZED_SIZE = Integer.MAX_VALUE;
    private static Map<Object, l> defaultInstanceMap = new ConcurrentHashMap();
    private int memoizedSerializedSize;
    protected v unknownFields;

    public l() {
        this.memoizedHashCode = 0;
        this.memoizedSerializedSize = -1;
        this.unknownFields = v.f;
    }

    public static l e(Class cls) {
        l lVar = defaultInstanceMap.get(cls);
        if (lVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                lVar = defaultInstanceMap.get(cls);
            } catch (ClassNotFoundException e) {
                i1f.n("Class initialization cannot fail.", e);
                return null;
            }
        }
        if (lVar != null) {
            return lVar;
        }
        try {
            l lVar2 = (l) ((l) fd10.a.allocateInstance(cls)).d(vhe.GET_DEFAULT_INSTANCE);
            if (lVar2 != null) {
                defaultInstanceMap.put(cls, lVar2);
                return lVar2;
            }
            ea20.q();
            return null;
        } catch (InstantiationException e2) {
            bwm.r(e2);
            return null;
        }
    }

    public static Object f(Method method, l lVar, Object... objArr) {
        try {
            return method.invoke(lVar, objArr);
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

    public static final boolean g(l lVar, boolean z) {
        byte bByteValue = ((Byte) lVar.d(vhe.GET_MEMOIZED_IS_INITIALIZED)).byteValue();
        if (bByteValue == 1) {
            return true;
        }
        if (bByteValue == 0) {
            return false;
        }
        pnr pnrVar = pnr.c;
        pnrVar.getClass();
        boolean zC = pnrVar.a(lVar.getClass()).c(lVar);
        if (z) {
            lVar.d(vhe.SET_MEMOIZED_IS_INITIALIZED);
        }
        return zC;
    }

    public static zvg k(zvg zvgVar) {
        int size = zvgVar.size();
        return zvgVar.o(size == 0 ? 10 : size * 2);
    }

    public static l m(l lVar, byte[] bArr) throws InvalidProtocolBufferException {
        int length = bArr.length;
        x5c x5cVarA = x5c.a();
        l lVarL = lVar.l();
        try {
            pnr pnrVar = pnr.c;
            pnrVar.getClass();
            iwu iwuVarA = pnrVar.a(lVarL.getClass());
            v42 v42Var = new v42((byte) 0);
            x5cVarA.getClass();
            iwuVarA.i(lVarL, bArr, 0, length, v42Var);
            iwuVarA.b(lVarL);
            if (g(lVarL, true)) {
                return lVarL;
            }
            throw new InvalidProtocolBufferException(new UninitializedMessageException().getMessage());
        } catch (InvalidProtocolBufferException e) {
            throw e;
        } catch (UninitializedMessageException e2) {
            throw new InvalidProtocolBufferException(e2.getMessage());
        } catch (IOException e3) {
            if (e3.getCause() instanceof InvalidProtocolBufferException) {
                throw ((InvalidProtocolBufferException) e3.getCause());
            }
            throw new InvalidProtocolBufferException(e3.getMessage(), e3);
        } catch (IndexOutOfBoundsException unused) {
            throw InvalidProtocolBufferException.d();
        }
    }

    public static void n(Class cls, l lVar) {
        lVar.j();
        defaultInstanceMap.put(cls, lVar);
    }

    @Override // androidx.health.platform.client.proto.a
    public final int a(iwu iwuVar) {
        int iH;
        int iH2;
        if (h()) {
            if (iwuVar == null) {
                pnr pnrVar = pnr.c;
                pnrVar.getClass();
                iH2 = pnrVar.a(getClass()).h(this);
            } else {
                iH2 = iwuVar.h(this);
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
        if (iwuVar == null) {
            pnr pnrVar2 = pnr.c;
            pnrVar2.getClass();
            iH = pnrVar2.a(getClass()).h(this);
        } else {
            iH = iwuVar.h(this);
        }
        o(iH);
        return iH;
    }

    @Override // androidx.health.platform.client.proto.a
    public final void b(ls4 ls4Var) {
        pnr pnrVar = pnr.c;
        pnrVar.getClass();
        iwu iwuVarA = pnrVar.a(getClass());
        kx50 kx50Var = ls4Var.a;
        if (kx50Var == null) {
            kx50Var = new kx50(ls4Var);
        }
        iwuVarA.e(this, kx50Var);
    }

    public final khe c() {
        return (khe) d(vhe.NEW_BUILDER);
    }

    public abstract Object d(vhe vheVar);

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        pnr pnrVar = pnr.c;
        pnrVar.getClass();
        return pnrVar.a(getClass()).g(this, (l) obj);
    }

    public final boolean h() {
        return (this.memoizedSerializedSize & Integer.MIN_VALUE) != 0;
    }

    public final int hashCode() {
        if (h()) {
            pnr pnrVar = pnr.c;
            pnrVar.getClass();
            return pnrVar.a(getClass()).f(this);
        }
        int i = this.memoizedHashCode;
        if (i != 0) {
            return i;
        }
        pnr pnrVar2 = pnr.c;
        pnrVar2.getClass();
        int iF = pnrVar2.a(getClass()).f(this);
        this.memoizedHashCode = iF;
        return iF;
    }

    public final void i() {
        pnr pnrVar = pnr.c;
        pnrVar.getClass();
        pnrVar.a(getClass()).b(this);
        j();
    }

    public final void j() {
        this.memoizedSerializedSize &= Integer.MAX_VALUE;
    }

    public final l l() {
        return (l) d(vhe.NEW_MUTABLE_INSTANCE);
    }

    public final void o(int i) {
        if (i < 0) {
            k530.f(fbu.f(i, "serialized size must be non-negative, was "));
        } else {
            this.memoizedSerializedSize = (i & Integer.MAX_VALUE) | (this.memoizedSerializedSize & Integer.MIN_VALUE);
        }
    }

    public final String toString() {
        String string = super.toString();
        char[] cArr = m.a;
        StringBuilder sb = new StringBuilder();
        sb.append("# ");
        sb.append(string);
        m.c(this, sb, 0);
        return sb.toString();
    }
}
