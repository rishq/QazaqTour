package defpackage;

import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.functions.Function1;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rfl {
    public final nhl a;

    public /* synthetic */ rfl(nhl nhlVar) {
        this.a = nhlVar;
    }

    public static final void a(nhl nhlVar, Object obj, Object obj2) {
        int iF = nhlVar.f(obj);
        boolean z = iF < 0;
        Object obj3 = z ? null : nhlVar.c[iF];
        if (obj3 != null) {
            if (obj3 instanceof ygl) {
                ygl yglVar = (ygl) obj3;
                yglVar.a(obj2);
                obj2 = yglVar;
            } else {
                Object[] objArr = kgn.a;
                ygl yglVar2 = new ygl(2);
                yglVar2.a(obj3);
                yglVar2.a(obj2);
                obj2 = yglVar2;
            }
        }
        if (!z) {
            nhlVar.c[iF] = obj2;
            return;
        }
        int i = ~iF;
        nhlVar.b[i] = obj;
        nhlVar.c[i] = obj2;
    }

    public static final void b(nhl nhlVar) {
        nhlVar.a();
    }

    public static nhl c() {
        return new nhl();
    }

    public static final ygl d(nhl nhlVar, ecl eclVar) {
        Object objG = nhlVar.g(eclVar);
        if (objG == null) {
            ygl yglVar = kgn.b;
            yglVar.getClass();
            return yglVar;
        }
        if (objG instanceof ygl) {
            return (ygl) objG;
        }
        Object[] objArr = kgn.a;
        ygl yglVar2 = new ygl(1);
        yglVar2.a(objG);
        return yglVar2;
    }

    public static final boolean e(nhl nhlVar) {
        return nhlVar.e != 0;
    }

    public static final Object f(nhl nhlVar, ccl cclVar) {
        Object objG = nhlVar.g(cclVar);
        if (objG == null) {
            return null;
        }
        if (!(objG instanceof ygl)) {
            nhlVar.j(cclVar);
            return objG;
        }
        ygl yglVar = (ygl) objG;
        if (yglVar.j()) {
            wg3.r("List is empty.");
            return null;
        }
        int i = yglVar.b - 1;
        Object objG2 = yglVar.g(i);
        yglVar.m(i);
        objG2.getClass();
        if (yglVar.j()) {
            nhlVar.j(cclVar);
        }
        if (yglVar.b == 1) {
            nhlVar.l(cclVar, yglVar.f());
        }
        return objG2;
    }

    public static final void g(nhl nhlVar, ccl cclVar, Function1 function1) {
        Object objG = nhlVar.g(cclVar);
        if (objG != null) {
            if (!(objG instanceof ygl)) {
                if (((Boolean) function1.invoke(objG)).booleanValue()) {
                    nhlVar.j(cclVar);
                    return;
                }
                return;
            }
            ygl yglVar = (ygl) objG;
            int i = yglVar.b;
            Object[] objArr = yglVar.a;
            int i2 = 0;
            IntRange intRangeL = ixr.l(0, i);
            int i3 = intRangeL.b;
            int i4 = intRangeL.c;
            if (i3 <= i4) {
                while (true) {
                    objArr[i3 - i2] = objArr[i3];
                    if (((Boolean) function1.invoke(objArr[i3])).booleanValue()) {
                        i2++;
                    }
                    if (i3 == i4) {
                        break;
                    } else {
                        i3++;
                    }
                }
            }
            t52.l(i - i2, i, null, objArr);
            yglVar.b -= i2;
            if (yglVar.j()) {
                nhlVar.j(cclVar);
            }
            if (yglVar.b == 1) {
                nhlVar.l(cclVar, yglVar.f());
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:21:0x005c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:22:0x005e A[LOOP:0: B:9:0x001c->B:22:0x005e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:25:0x0061 A[EDGE_INSN: B:25:0x0061->B:23:0x0061 BREAK  A[LOOP:0: B:9:0x001c->B:22:0x005e], SYNTHETIC] */
    public static final ygl h(nhl nhlVar) {
        if (nhlVar.i()) {
            ygl yglVar = kgn.b;
            yglVar.getClass();
            return yglVar;
        }
        ygl yglVar2 = new ygl();
        Object[] objArr = nhlVar.c;
        long[] jArr = nhlVar.a;
        int length = jArr.length - 2;
        if (length >= 0) {
            int i = 0;
            while (true) {
                long j = jArr[i];
                if ((((~j) << 7) & j & (-9187201950435737472L)) == -9187201950435737472L) {
                    if (i != length) {
                        break;
                        break;
                    }
                    i++;
                } else {
                    int i2 = 8 - ((~(i - length)) >>> 31);
                    for (int i3 = 0; i3 < i2; i3++) {
                        if ((255 & j) < 128) {
                            Object obj = objArr[(i << 3) + i3];
                            if (obj instanceof ygl) {
                                yglVar2.b((ygl) obj);
                            } else {
                                obj.getClass();
                                yglVar2.a(obj);
                            }
                        }
                        j >>= 8;
                    }
                    if (i2 != 8) {
                        break;
                    }
                    if (i != length) {
                        break;
                    }
                    i++;
                }
            }
        }
        return yglVar2;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof rfl) {
            return this.a.equals(((rfl) obj).a);
        }
        return false;
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return "MultiValueMap(map=" + this.a + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
