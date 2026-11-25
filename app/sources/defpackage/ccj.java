package defpackage;

import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class ccj implements Function1 {
    public final fcj b;
    public final ConcurrentHashMap c;
    public final Function1 d;

    public ccj(fcj fcjVar, ConcurrentHashMap concurrentHashMap, Function1 function1) {
        this.b = fcjVar;
        this.c = concurrentHashMap;
        this.d = function1;
    }

    public static /* synthetic */ void a(int i) {
        String str = (i == 3 || i == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i == 3 || i == 4) ? 2 : 3];
        if (i == 1) {
            objArr[0] = b40.PRESENTATION_TYPE_MAP;
        } else if (i == 2) {
            objArr[0] = "compute";
        } else if (i == 3 || i == 4) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[0] = "storageManager";
        }
        if (i == 3) {
            objArr[1] = "recursionDetected";
        } else if (i != 4) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
        } else {
            objArr[1] = "raceCondition";
        }
        if (i != 3 && i != 4) {
            objArr[2] = "<init>";
        }
        String str2 = String.format(str, objArr);
        if (i != 3 && i != 4) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    public final AssertionError b(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Inconsistent key detected. " + dcj.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.b);
        fcj.e(assertionError);
        return assertionError;
    }

    public final AssertionError c(Object obj, Object obj2) {
        AssertionError assertionError = new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.b);
        fcj.e(assertionError);
        return assertionError;
    }

    public final AssertionError e(Object obj, Throwable th) {
        AssertionError assertionError = new AssertionError("Unable to remove " + obj + " under " + this.b, th);
        fcj.e(assertionError);
        return assertionError;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) throws Throwable {
        AssertionError assertionErrorC;
        Object obj2 = cn1.j;
        fcj fcjVar = this.b;
        vlf vlfVar = fcjVar.b;
        mcw mcwVar = fcjVar.a;
        ConcurrentHashMap concurrentHashMap = this.c;
        Object obj3 = concurrentHashMap.get(obj);
        if (obj3 != null && obj3 != dcj.COMPUTING) {
            cn1.t0(obj3);
            if (obj3 == obj2) {
                return null;
            }
            return obj3;
        }
        mcwVar.lock();
        try {
            Object obj4 = concurrentHashMap.get(obj);
            dcj dcjVar = dcj.COMPUTING;
            if (obj4 == dcjVar) {
                obj4 = dcj.RECURSION_WAS_DETECTED;
                ecj ecjVarD = fcjVar.d(obj, "");
                if (ecjVarD == null) {
                    a(3);
                    throw null;
                }
                if (!ecjVarD.d()) {
                    Object objC = ecjVarD.c();
                    mcwVar.unlock();
                    return objC;
                }
            }
            if (obj4 == dcj.RECURSION_WAS_DETECTED) {
                ecj ecjVarD2 = fcjVar.d(obj, "");
                if (ecjVarD2 == null) {
                    a(3);
                    throw null;
                }
                if (!ecjVarD2.d()) {
                    Object objC2 = ecjVarD2.c();
                    mcwVar.unlock();
                    return objC2;
                }
            }
            if (obj4 != null) {
                cn1.t0(obj4);
                Object obj5 = obj4 != obj2 ? obj4 : null;
                mcwVar.unlock();
                return obj5;
            }
            try {
                concurrentHashMap.put(obj, dcjVar);
                Object objInvoke = this.d.invoke(obj);
                if (objInvoke != null) {
                    obj2 = objInvoke;
                }
                Object objPut = concurrentHashMap.put(obj, obj2);
                if (objPut == dcjVar) {
                    mcwVar.unlock();
                    return objInvoke;
                }
                assertionErrorC = c(obj, objPut);
                try {
                    throw assertionErrorC;
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                assertionErrorC = null;
            }
            if (sao.Q(th)) {
                try {
                    Object objRemove = concurrentHashMap.remove(obj);
                    if (objRemove != dcj.COMPUTING) {
                        throw b(obj, objRemove);
                    }
                    throw th;
                } catch (Throwable th3) {
                    throw e(obj, th3);
                }
            }
            if (th != assertionErrorC) {
                Object objPut2 = concurrentHashMap.put(obj, new sa30(th));
                if (objPut2 != dcj.COMPUTING) {
                    throw c(obj, objPut2);
                }
                vlfVar.getClass();
                sao.V(th);
                throw null;
            }
            try {
                concurrentHashMap.remove(obj);
                vlfVar.getClass();
                sao.V(th);
                throw null;
            } catch (Throwable th4) {
                throw e(obj, th4);
            }
            mcwVar.unlock();
            throw th;
        } catch (Throwable th5) {
            mcwVar.unlock();
            throw th5;
        }
    }
}
