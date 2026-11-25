package defpackage;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vqw {
    public final Function1 a;
    public boolean c;
    public final zi5 d;
    public final f3v e;
    public o6s h;
    public uqw i;
    public final AtomicReference b = new AtomicReference(null);
    public final cil f = new cil(new uqw[16]);
    public final Object g = new Object();
    public long j = -1;

    public vqw(Function1 function1) {
        this.a = function1;
        byte b = 6;
        this.d = new zi5(this, b);
        this.e = new f3v(this, b);
    }

    public final void a() {
        synchronized (this.g) {
            try {
                cil cilVar = this.f;
                Object[] objArr = cilVar.b;
                int i = cilVar.d;
                for (int i2 = 0; i2 < i; i2++) {
                    uqw uqwVar = (uqw) objArr[i2];
                    uqwVar.e.a();
                    uqwVar.f.a();
                    uqwVar.l.a();
                    uqwVar.m.clear();
                }
                Unit unit = Unit.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:10:0x001f  */
    /* JADX WARN: Code duplicated, block: B:25:0x0072 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:26:0x0074 A[Catch: all -> 0x0091, LOOP:1: B:14:0x002d->B:26:0x0074, LOOP_END, TryCatch #0 {all -> 0x0091, blocks: (B:4:0x0007, B:8:0x0011, B:27:0x0078, B:32:0x0083, B:37:0x0093, B:34:0x0088, B:11:0x0021, B:14:0x002d, B:16:0x0041, B:18:0x004f, B:20:0x0059, B:22:0x0069, B:26:0x0074, B:38:0x0097), top: B:43:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:50:0x0078 A[EDGE_INSN: B:50:0x0078->B:27:0x0078 BREAK  A[LOOP:1: B:14:0x002d->B:26:0x0074], SYNTHETIC] */
    public final void b(Object obj) {
        int i;
        synchronized (this.g) {
            try {
                cil cilVar = this.f;
                int i2 = cilVar.d;
                int i3 = 0;
                int i4 = 0;
                while (true) {
                    Object[] objArr = cilVar.b;
                    if (i3 < i2) {
                        uqw uqwVar = (uqw) objArr[i3];
                        ugl uglVar = (ugl) uqwVar.f.j(obj);
                        if (uglVar == null) {
                            i = i3;
                        } else {
                            Object[] objArr2 = uglVar.b;
                            int[] iArr = uglVar.c;
                            long[] jArr = uglVar.a;
                            int length = jArr.length - 2;
                            if (length >= 0) {
                                int i5 = 0;
                                while (true) {
                                    long j = jArr[i5];
                                    i = i3;
                                    if ((((~j) << 7) & j & (-9187201950435737472L)) != -9187201950435737472L) {
                                        int i6 = 8 - ((~(i5 - length)) >>> 31);
                                        for (int i7 = 0; i7 < i6; i7++) {
                                            if ((j & 255) < 128) {
                                                int i8 = (i5 << 3) + i7;
                                                Object obj2 = objArr2[i8];
                                                int i9 = iArr[i8];
                                                uqwVar.c(obj, obj2);
                                            }
                                            j >>= 8;
                                        }
                                        if (i6 != 8) {
                                            break;
                                        }
                                        if (i5 != length) {
                                            break;
                                        }
                                        i5++;
                                        i3 = i;
                                    } else if (i5 != length) {
                                        break;
                                        break;
                                    } else {
                                        i5++;
                                        i3 = i;
                                    }
                                }
                            } else {
                                i = i3;
                            }
                        }
                        if (!(uqwVar.f.e != 0)) {
                            i4++;
                        } else if (i4 > 0) {
                            Object[] objArr3 = cilVar.b;
                            objArr3[i - i4] = objArr3[i];
                        }
                        i3 = i + 1;
                    } else {
                        int i10 = i2 - i4;
                        Arrays.fill(objArr, i10, i2, (Object) null);
                        cilVar.d = i10;
                        Unit unit = Unit.a;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final boolean c() {
        boolean z;
        Set set;
        Set set2;
        synchronized (this.g) {
            z = this.c;
        }
        if (z) {
            return false;
        }
        boolean z2 = false;
        while (true) {
            AtomicReference atomicReference = this.b;
            while (true) {
                Object obj = atomicReference.get();
                set = null;
                Object obj2 = null;
                Object objSubList = null;
                if (obj == null) {
                    break;
                }
                if (obj instanceof Set) {
                    set2 = (Set) obj;
                } else {
                    if (!(obj instanceof List)) {
                        wk5.b("Unexpected notification");
                        lr6.f();
                        return false;
                    }
                    List list = (List) obj;
                    Set set3 = (Set) list.get(0);
                    if (list.size() == 2) {
                        objSubList = list.get(1);
                    } else if (list.size() > 2) {
                        objSubList = list.subList(1, list.size());
                    }
                    set2 = set3;
                    obj2 = objSubList;
                }
                do {
                    if (atomicReference.compareAndSet(obj, obj2)) {
                        set = set2;
                        break;
                    }
                } while (atomicReference.get() == obj);
            }
            if (set == null) {
                return z2;
            }
            synchronized (this.g) {
                try {
                    cil cilVar = this.f;
                    Object[] objArr = cilVar.b;
                    int i = cilVar.d;
                    for (int i2 = 0; i2 < i; i2++) {
                        z2 = ((uqw) objArr[i2]).a(set) || z2;
                    }
                    Unit unit = Unit.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:134:0x021b A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:91:0x01d6  */
    /* JADX WARN: Multi-variable type inference failed */
    public final void d(Object obj, Function1 function1, Function0 function0) {
        Object obj2;
        uqw uqwVar;
        boolean z;
        uqw uqwVar2;
        long j;
        Unit unit;
        long j2;
        uqw uqwVar3;
        wpw oq00Var;
        long j3;
        ugl uglVar;
        int i;
        long j4;
        ugl uglVar2;
        long jF = zfj.F();
        synchronized (this.g) {
            cil cilVar = this.f;
            Object[] objArr = cilVar.b;
            int i2 = cilVar.d;
            int i3 = 0;
            while (true) {
                if (i3 >= i2) {
                    obj2 = null;
                    break;
                }
                obj2 = objArr[i3];
                if (((uqw) obj2).a == function1) {
                    break;
                } else {
                    i3++;
                }
            }
            uqwVar = (uqw) obj2;
            z = true;
            if (uqwVar == null) {
                function1.getClass();
                p310.e(1, function1);
                uqwVar = new uqw(function1);
                cilVar.c(uqwVar);
            }
            uqwVar2 = this.i;
            j = this.j;
            unit = Unit.a;
        }
        Object obj3 = unit;
        if (j != -1) {
            obj3 = unit;
            if (j != jF) {
                StringBuilder sbP = fbu.p(j, "Detected multithreaded access to SnapshotStateObserver: previousThreadId=", "), currentThread={id=");
                sbP.append(jF);
                sbP.append(", name=");
                sbP.append(zfj.G());
                sbP.append("}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.");
                fyq.a(sbP.toString());
                obj3 = "}. Note that observation on multiple threads in layout/draw is not supported. Make sure your measure/layout/draw for each Owner (AndroidComposeView) is executed on the same thread.";
            }
        }
        try {
            synchronized (this.g) {
                try {
                    this.i = uqwVar;
                    this.j = jF;
                } catch (Throwable th) {
                    th = th;
                    j2 = obj3;
                }
            }
            f3v f3vVar = this.e;
            Object obj4 = uqwVar.b;
            ugl uglVar3 = uqwVar.c;
            int i4 = uqwVar.d;
            uqwVar.b = obj;
            uqwVar.c = (ugl) uqwVar.f.g(obj);
            if (uqwVar.d == -1) {
                uqwVar.d = Long.hashCode(cqw.h().g());
            }
            tqw tqwVar = uqwVar.i;
            cil cilVarA = pqw.a();
            try {
                cilVarA.c(tqwVar);
                if (f3vVar == null) {
                    function0.invoke();
                    uqwVar3 = uqwVar;
                } else {
                    wpw wpwVar = (wpw) cqw.b.f();
                    if (wpwVar instanceof oq00) {
                        uqwVar3 = uqwVar;
                        if (((oq00) wpwVar).t == zfj.F()) {
                            Function1 function2 = ((oq00) wpwVar).r;
                            Function1 function3 = ((oq00) wpwVar).s;
                            try {
                                ((oq00) wpwVar).r = cqw.i(f3vVar, function2, true);
                                ((oq00) wpwVar).s = function3;
                                function0.invoke();
                                ((oq00) wpwVar).r = function2;
                                ((oq00) wpwVar).s = function3;
                            } catch (Throwable th2) {
                                ((oq00) wpwVar).r = function2;
                                ((oq00) wpwVar).s = function3;
                                throw th2;
                            }
                        }
                    } else {
                        uqwVar3 = uqwVar;
                    }
                    if (wpwVar == null || (wpwVar instanceof shl)) {
                        oq00Var = new oq00(wpwVar instanceof shl ? (shl) wpwVar : null, f3vVar, null, true, false);
                    } else {
                        oq00Var = wpwVar.u(f3vVar);
                    }
                    try {
                        wpw wpwVarJ = oq00Var.j();
                        try {
                            function0.invoke();
                            wpw.q(wpwVarJ);
                            oq00Var.c();
                        } catch (Throwable th3) {
                            try {
                                wpw.q(wpwVarJ);
                                throw th3;
                            } catch (Throwable th4) {
                                th = th4;
                                try {
                                    oq00Var.c();
                                    throw th;
                                } catch (Throwable th5) {
                                    th = th5;
                                    cilVarA.n(cilVarA.d - 1);
                                    throw th;
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                }
                cilVarA.n(cilVarA.d - 1);
                uqw uqwVar4 = uqwVar3;
                Object obj5 = uqwVar4.b;
                obj5.getClass();
                int i5 = uqwVar4.d;
                ugl uglVar4 = uqwVar4.c;
                if (uglVar4 != null) {
                    try {
                        long[] jArr = uglVar4.a;
                        int length = jArr.length - 2;
                        if (length >= 0) {
                            int i6 = 0;
                            while (true) {
                                long j5 = jArr[i6];
                                boolean z2 = z;
                                ugl uglVar5 = uglVar4;
                                if ((((~j5) << 7) & j5 & (-9187201950435737472L)) != -9187201950435737472L) {
                                    int i7 = 8 - ((~(i6 - length)) >>> 31);
                                    int i8 = 0;
                                    while (i8 < i7) {
                                        if ((j5 & 255) < 128) {
                                            i = i8;
                                            int i9 = (i6 << 3) + i;
                                            j4 = j5;
                                            uglVar2 = uglVar5;
                                            Object obj6 = uglVar2.b[i9];
                                            j3 = j;
                                            try {
                                                boolean z3 = uglVar2.c[i9] != i5 ? z2 : false;
                                                if (z3) {
                                                    uqwVar4.c(obj5, obj6);
                                                }
                                                if (z3) {
                                                    uglVar2.f(i9);
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                j2 = j3;
                                                synchronized (this.g) {
                                                    this.i = uqwVar2;
                                                    this.j = j2;
                                                    Unit unit2 = Unit.a;
                                                }
                                                throw th;
                                            }
                                        } else {
                                            i = i8;
                                            j4 = j5;
                                            uglVar2 = uglVar5;
                                            j3 = j;
                                        }
                                        i8 = i + 1;
                                        long j6 = j3;
                                        uglVar5 = uglVar2;
                                        j5 = j4 >> 8;
                                        j = j6;
                                    }
                                    uglVar = uglVar5;
                                    j3 = j;
                                    if (i7 != 8) {
                                        break;
                                    }
                                } else {
                                    uglVar = uglVar5;
                                    j3 = j;
                                }
                                if (i6 == length) {
                                    break;
                                }
                                i6++;
                                uglVar4 = uglVar;
                                z = z2;
                                j = j3;
                            }
                        } else {
                            j3 = j;
                        }
                    } catch (Throwable th8) {
                        th = th8;
                        j3 = j;
                        j2 = j3;
                        synchronized (this.g) {
                            this.i = uqwVar2;
                            this.j = j2;
                            Unit unit3 = Unit.a;
                            throw th;
                        }
                    }
                } else {
                    j3 = j;
                }
                uqwVar4.b = obj4;
                uqwVar4.c = uglVar3;
                uqwVar4.d = i4;
                synchronized (this.g) {
                    this.i = uqwVar2;
                    this.j = j3;
                    Unit unit4 = Unit.a;
                }
            } catch (Throwable th9) {
                th = th9;
            }
        } catch (Throwable th10) {
            th = th10;
            j2 = j;
        }
    }

    public final void e() {
        zi5 zi5Var = this.d;
        cqw.b(cqw.a);
        synchronized (cqw.c) {
            cqw.h = CollectionsKt.t0(cqw.h, zi5Var);
            Unit unit = Unit.a;
        }
        this.h = new o6s(zi5Var, (byte) 6);
    }
}
