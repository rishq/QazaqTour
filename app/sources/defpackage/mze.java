package defpackage;

import android.content.Context;
import ch.qos.logback.classic.Level;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class mze {
    public final io6 a;
    public final WeakReference b;
    public final ofy c;

    public mze(io6 io6Var, WeakReference weakReference, ofy ofyVar) {
        io6Var.getClass();
        ofyVar.getClass();
        this.a = io6Var;
        this.b = weakReference;
        this.c = ofyVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object a(yk6 yk6Var) {
        ize izeVar;
        if (yk6Var instanceof ize) {
            izeVar = (ize) yk6Var;
            int i = izeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                izeVar.j = i - Level.ALL_INT;
            } else {
                izeVar = new ize(this, yk6Var);
            }
        } else {
            izeVar = new ize(this, yk6Var);
        }
        Object obj = izeVar.h;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = izeVar.j;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            Function2 cb9Var = new cb9(2, continuation, (byte) 6);
            izeVar.j = 1;
            if (e(cb9Var, izeVar) == obj2) {
                return obj2;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object b(yk6 yk6Var) {
        jze jzeVar;
        Object fctVar;
        if (yk6Var instanceof jze) {
            jzeVar = (jze) yk6Var;
            int i = jzeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                jzeVar.j = i - Level.ALL_INT;
            } else {
                jzeVar = new jze(this, yk6Var);
            }
        } else {
            jzeVar = new jze(this, yk6Var);
        }
        Object objE = jzeVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = jzeVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objE);
                ect ectVar = gct.c;
                Function2 lfcVar = new lfc((Object) this, continuation, (byte) 29);
                jzeVar.j = 1;
                objE = e(lfcVar, jzeVar);
                if (objE == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objE);
            }
            fctVar = (sq20) objE;
            if (fctVar == null) {
                throw new IllegalStateException("Datastore wasn't available!");
            }
            ect ectVar2 = gct.c;
            if (gct.b(fctVar) == null) {
                return (sq20) fctVar;
            }
            tfj.h(this.c.a(), "GetWatchdogStateUseCase", "Couldn't get watchdog state, using default value", null, null, null, 28);
            return sq20.k;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
    }

    /* JADX WARN: Code duplicated, block: B:32:0x00c4  */
    /* JADX WARN: Code duplicated, block: B:36:0x00e3  */
    /* JADX WARN: Code duplicated, block: B:40:0x0109  */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(k98 k98Var, yk6 yk6Var) {
        kze kzeVar;
        int i;
        int iIntValue;
        Object objJ;
        int i2;
        k98 k98Var2;
        int iIntValue2;
        Object objJ2;
        int i3;
        int i4;
        boolean zBooleanValue;
        Object objJ3;
        int i5;
        int i6;
        boolean z;
        if (yk6Var instanceof kze) {
            kzeVar = (kze) yk6Var;
            int i7 = kzeVar.o;
            if ((i7 & Level.ALL_INT) != 0) {
                kzeVar.o = i7 - Level.ALL_INT;
            } else {
                kzeVar = new kze(this, yk6Var);
            }
        } else {
            kzeVar = new kze(this, yk6Var);
        }
        Object objJ4 = kzeVar.m;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i8 = kzeVar.o;
        if (i8 == 0) {
            hzg.W(objJ4);
            d0r d0rVar = sq20.f;
            Integer num = new Integer(0);
            kzeVar.h = k98Var;
            kzeVar.o = 1;
            objJ4 = p9q.J(k98Var, d0rVar, num, new xb8((byte) 16), kzeVar);
            if (objJ4 != vo6Var) {
            }
            return vo6Var;
        }
        if (i8 == 1) {
            k98Var = kzeVar.h;
            hzg.W(objJ4);
        } else {
            if (i8 == 2) {
                int i9 = kzeVar.i;
                k98 k98Var3 = kzeVar.h;
                hzg.W(objJ4);
                i = i9;
                k98Var = k98Var3;
                iIntValue = ((Number) objJ4).intValue();
                d0r d0rVar2 = sq20.h;
                Integer num2 = new Integer(0);
                kzeVar.h = k98Var;
                kzeVar.i = i;
                kzeVar.j = iIntValue;
                kzeVar.o = 3;
                objJ = p9q.J(k98Var, d0rVar2, num2, new xb8((byte) 16), kzeVar);
                if (objJ != vo6Var) {
                    k98 k98Var4 = k98Var;
                    i2 = iIntValue;
                    objJ4 = objJ;
                    k98Var2 = k98Var4;
                    iIntValue2 = ((Number) objJ4).intValue();
                    d0r d0rVar3 = sq20.i;
                    Boolean bool = Boolean.FALSE;
                    kzeVar.h = k98Var2;
                    kzeVar.i = i;
                    kzeVar.j = i2;
                    kzeVar.k = iIntValue2;
                    kzeVar.o = 4;
                    objJ2 = p9q.J(k98Var2, d0rVar3, bool, new xb8((byte) 16), kzeVar);
                    if (objJ2 != vo6Var) {
                        int i10 = i2;
                        i3 = iIntValue2;
                        objJ4 = objJ2;
                        i4 = i10;
                        zBooleanValue = ((Boolean) objJ4).booleanValue();
                        d0r d0rVar4 = sq20.j;
                        Long l = new Long(0L);
                        kzeVar.h = null;
                        kzeVar.i = i;
                        kzeVar.j = i4;
                        kzeVar.k = i3;
                        kzeVar.l = zBooleanValue;
                        kzeVar.o = 5;
                        objJ3 = p9q.J(k98Var2, d0rVar4, l, new xb8((byte) 16), kzeVar);
                        if (objJ3 != vo6Var) {
                            i5 = i3;
                            i6 = i4;
                            z = zBooleanValue;
                            objJ4 = objJ3;
                        }
                    }
                }
                return vo6Var;
            }
            if (i8 == 3) {
                i2 = kzeVar.j;
                i = kzeVar.i;
                k98Var2 = kzeVar.h;
                hzg.W(objJ4);
                iIntValue2 = ((Number) objJ4).intValue();
                d0r d0rVar5 = sq20.i;
                Boolean bool2 = Boolean.FALSE;
                kzeVar.h = k98Var2;
                kzeVar.i = i;
                kzeVar.j = i2;
                kzeVar.k = iIntValue2;
                kzeVar.o = 4;
                objJ2 = p9q.J(k98Var2, d0rVar5, bool2, new xb8((byte) 16), kzeVar);
                if (objJ2 != vo6Var) {
                    int i11 = i2;
                    i3 = iIntValue2;
                    objJ4 = objJ2;
                    i4 = i11;
                    zBooleanValue = ((Boolean) objJ4).booleanValue();
                    d0r d0rVar6 = sq20.j;
                    Long l2 = new Long(0L);
                    kzeVar.h = null;
                    kzeVar.i = i;
                    kzeVar.j = i4;
                    kzeVar.k = i3;
                    kzeVar.l = zBooleanValue;
                    kzeVar.o = 5;
                    objJ3 = p9q.J(k98Var2, d0rVar6, l2, new xb8((byte) 16), kzeVar);
                    if (objJ3 != vo6Var) {
                        i5 = i3;
                        i6 = i4;
                        z = zBooleanValue;
                        objJ4 = objJ3;
                    }
                }
                return vo6Var;
            }
            if (i8 == 4) {
                i3 = kzeVar.k;
                int i12 = kzeVar.j;
                int i13 = kzeVar.i;
                k98Var2 = kzeVar.h;
                hzg.W(objJ4);
                i4 = i12;
                i = i13;
                zBooleanValue = ((Boolean) objJ4).booleanValue();
                d0r d0rVar7 = sq20.j;
                Long l3 = new Long(0L);
                kzeVar.h = null;
                kzeVar.i = i;
                kzeVar.j = i4;
                kzeVar.k = i3;
                kzeVar.l = zBooleanValue;
                kzeVar.o = 5;
                objJ3 = p9q.J(k98Var2, d0rVar7, l3, new xb8((byte) 16), kzeVar);
                if (objJ3 != vo6Var) {
                    i5 = i3;
                    i6 = i4;
                    z = zBooleanValue;
                    objJ4 = objJ3;
                }
                return vo6Var;
            }
            if (i8 != 5) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z2 = kzeVar.l;
            int i14 = kzeVar.k;
            int i15 = kzeVar.j;
            int i16 = kzeVar.i;
            hzg.W(objJ4);
            z = z2;
            i5 = i14;
            i6 = i15;
            i = i16;
        }
        return new sq20(i, i6, i5, z, ((Number) objJ4).longValue());
        int iIntValue3 = ((Number) objJ4).intValue();
        d0r d0rVar8 = sq20.g;
        Integer num3 = new Integer(0);
        kzeVar.h = k98Var;
        kzeVar.i = iIntValue3;
        kzeVar.o = 2;
        Object objJ5 = p9q.J(k98Var, d0rVar8, num3, new xb8((byte) 16), kzeVar);
        if (objJ5 != vo6Var) {
            i = iIntValue3;
            objJ4 = objJ5;
            iIntValue = ((Number) objJ4).intValue();
            d0r d0rVar9 = sq20.h;
            Integer num4 = new Integer(0);
            kzeVar.h = k98Var;
            kzeVar.i = i;
            kzeVar.j = iIntValue;
            kzeVar.o = 3;
            objJ = p9q.J(k98Var, d0rVar9, num4, new xb8((byte) 16), kzeVar);
            if (objJ != vo6Var) {
                k98 k98Var5 = k98Var;
                i2 = iIntValue;
                objJ4 = objJ;
                k98Var2 = k98Var5;
                iIntValue2 = ((Number) objJ4).intValue();
                d0r d0rVar10 = sq20.i;
                Boolean bool3 = Boolean.FALSE;
                kzeVar.h = k98Var2;
                kzeVar.i = i;
                kzeVar.j = i2;
                kzeVar.k = iIntValue2;
                kzeVar.o = 4;
                objJ2 = p9q.J(k98Var2, d0rVar10, bool3, new xb8((byte) 16), kzeVar);
                if (objJ2 != vo6Var) {
                    int i17 = i2;
                    i3 = iIntValue2;
                    objJ4 = objJ2;
                    i4 = i17;
                    zBooleanValue = ((Boolean) objJ4).booleanValue();
                    d0r d0rVar11 = sq20.j;
                    Long l4 = new Long(0L);
                    kzeVar.h = null;
                    kzeVar.i = i;
                    kzeVar.j = i4;
                    kzeVar.k = i3;
                    kzeVar.l = zBooleanValue;
                    kzeVar.o = 5;
                    objJ3 = p9q.J(k98Var2, d0rVar11, l4, new xb8((byte) 16), kzeVar);
                    if (objJ3 != vo6Var) {
                        i5 = i3;
                        i6 = i4;
                        z = zBooleanValue;
                        objJ4 = objJ3;
                        return new sq20(i, i6, i5, z, ((Number) objJ4).longValue());
                    }
                }
            }
        }
        return vo6Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object d(sq20 sq20Var, yk6 yk6Var) {
        lze lzeVar;
        Object fctVar;
        if (yk6Var instanceof lze) {
            lzeVar = (lze) yk6Var;
            int i = lzeVar.j;
            if ((i & Level.ALL_INT) != 0) {
                lzeVar.j = i - Level.ALL_INT;
            } else {
                lzeVar = new lze(this, yk6Var);
            }
        } else {
            lzeVar = new lze(this, yk6Var);
        }
        Object objE = lzeVar.h;
        Object obj = vo6.COROUTINE_SUSPENDED;
        int i2 = lzeVar.j;
        Continuation continuation = null;
        try {
            if (i2 == 0) {
                hzg.W(objE);
                ect ectVar = gct.c;
                Function2 z1cVar = new z1c(this, sq20Var, continuation, (byte) 14);
                lzeVar.j = 1;
                objE = e(z1cVar, lzeVar);
                if (objE == obj) {
                    return obj;
                }
            } else {
                if (i2 != 1) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(objE);
            }
            fctVar = (Unit) objE;
            ect ectVar2 = gct.c;
        } catch (Throwable th) {
            ect ectVar3 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            tfj.h(this.c.a(), "GetWatchdogStateUseCase", "Problem storing watchdog state in preferences store", thB, null, null, 24);
        }
        return fctVar;
    }

    public final Object e(Function2 function2, yk6 yk6Var) {
        Context context = (Context) this.b.get();
        k98 k98Var = context != null ? (k98) nze.b.getValue(context, nze.a[0]) : null;
        if (k98Var != null) {
            return function2.invoke(k98Var, yk6Var);
        }
        return null;
    }
}
