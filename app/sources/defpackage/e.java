package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import java.io.EOFException;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class e {
    public static final cs3 a;
    public static final cs3 b;
    public static final cs3 c;
    public static final cs3 d;
    public static final cs3 e;

    static {
        cs3 cs3Var = cs3.e;
        a = hct.s("/");
        b = hct.s("\\");
        c = hct.s("/\\");
        d = hct.s(".");
        e = hct.s(CallerDataConverter.DEFAULT_RANGE_DELIMITER);
    }

    public static final oqp a(oqp oqpVar, oqp oqpVar2, boolean z) {
        oqpVar2.getClass();
        if (c(oqpVar2) != -1 || oqpVar2.e() != null) {
            return oqpVar2;
        }
        cs3 cs3VarB = b(oqpVar);
        if (cs3VarB == null && (cs3VarB = b(oqpVar2)) == null) {
            cs3VarB = f(oqp.c);
        }
        fm3 fm3Var = new fm3();
        fm3Var.G(oqpVar.b);
        if (fm3Var.c > 0) {
            fm3Var.G(cs3VarB);
        }
        fm3Var.G(oqpVar2.b);
        return d(fm3Var, z);
    }

    public static final cs3 b(oqp oqpVar) {
        cs3 cs3Var = oqpVar.b;
        cs3 cs3Var2 = a;
        if (cs3.g(cs3Var, cs3Var2) != -1) {
            return cs3Var2;
        }
        cs3 cs3Var3 = oqpVar.b;
        cs3 cs3Var4 = b;
        if (cs3.g(cs3Var3, cs3Var4) != -1) {
            return cs3Var4;
        }
        return null;
    }

    public static final int c(oqp oqpVar) {
        cs3 cs3Var = oqpVar.b;
        if (cs3Var.d() != 0) {
            if (cs3Var.i(0) != 47) {
                if (cs3Var.i(0) == 92) {
                    if (cs3Var.d() > 2 && cs3Var.i(1) == 92) {
                        cs3 cs3Var2 = b;
                        cs3Var2.getClass();
                        int iF = cs3Var.f(2, cs3Var2.h());
                        return iF == -1 ? cs3Var.d() : iF;
                    }
                } else if (cs3Var.d() > 2 && cs3Var.i(1) == 58 && cs3Var.i(2) == 92) {
                    char cI = (char) cs3Var.i(0);
                    if ('a' <= cI && cI < '{') {
                        return 3;
                    }
                    if ('A' <= cI && cI < '[') {
                        return 3;
                    }
                }
            }
            return 1;
        }
        return -1;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0113 A[EDGE_INSN: B:100:0x0113->B:82:0x0113 BREAK  A[LOOP:1: B:54:0x00ae->B:113:0x00ae], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:101:0x0101 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:110:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x011f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:56:0x00b6  */
    /* JADX WARN: Code duplicated, block: B:58:0x00be  */
    /* JADX WARN: Code duplicated, block: B:59:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:84:0x011a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:85:0x011c  */
    /* JADX WARN: Code duplicated, block: B:89:0x0131  */
    public static final oqp d(fm3 fm3Var, boolean z) throws EOFException {
        cs3 cs3Var;
        long j;
        char cF;
        boolean z2;
        ArrayList arrayList;
        boolean zX0;
        cs3 cs3Var2;
        int size;
        int i;
        long jC;
        cs3 cs3VarO0;
        cs3 cs3Var3;
        fm3 fm3Var2 = new fm3();
        cs3 cs3VarE = null;
        int i2 = 0;
        while (true) {
            if (!fm3Var.i(0L, a)) {
                cs3Var = b;
                if (!fm3Var.i(0L, cs3Var)) {
                    break;
                }
            }
            byte b2 = fm3Var.readByte();
            if (cs3VarE == null) {
                cs3VarE = e(b2);
            }
            i2++;
        }
        boolean z3 = i2 >= 2 && Intrinsics.f(cs3VarE, cs3Var);
        cs3 cs3Var4 = c;
        if (!z3) {
            if (i2 > 0) {
                cs3VarE.getClass();
                fm3Var2.G(cs3VarE);
            } else {
                long jC2 = fm3Var.C(cs3Var4);
                if (cs3VarE == null) {
                    cs3VarE = jC2 == -1 ? f(oqp.c) : e(fm3Var.f(jC2));
                }
                if (Intrinsics.f(cs3VarE, cs3Var) && fm3Var.c >= 2) {
                    j = -1;
                    if (fm3Var.f(1L) == 58 && (('a' <= (cF = (char) fm3Var.f(0L)) && cF < '{') || ('A' <= cF && cF < '['))) {
                        if (jC2 == 2) {
                            fm3Var2.S(fm3Var, 3L);
                        } else {
                            fm3Var2.S(fm3Var, 2L);
                        }
                    }
                } else {
                    j = -1;
                }
                Unit unit = Unit.a;
            }
            if (fm3Var2.c > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            arrayList = new ArrayList();
            while (true) {
                zX0 = fm3Var.x0();
                cs3Var2 = d;
                if (!zX0) {
                    break;
                }
                jC = fm3Var.C(cs3Var4);
                if (jC == j) {
                    cs3VarO0 = fm3Var.o0(fm3Var.c);
                } else {
                    cs3VarO0 = fm3Var.o0(jC);
                    fm3Var.readByte();
                }
                cs3Var3 = e;
                if (Intrinsics.f(cs3VarO0, cs3Var3)) {
                    if (z2 || !arrayList.isEmpty()) {
                        if (z || (!z2 && (arrayList.isEmpty() || Intrinsics.f(CollectionsKt.d0(arrayList), cs3Var3)))) {
                            arrayList.add(cs3VarO0);
                        } else if (!z3 || arrayList.size() != 1) {
                            oz4.D(arrayList);
                        }
                    }
                } else if (Intrinsics.f(cs3VarO0, cs3Var2) && !Intrinsics.f(cs3VarO0, cs3.e)) {
                    arrayList.add(cs3VarO0);
                }
            }
            size = arrayList.size();
            for (i = 0; i < size; i++) {
                if (i > 0) {
                    fm3Var2.G(cs3VarE);
                }
                fm3Var2.G((cs3) arrayList.get(i));
            }
            if (fm3Var2.c == 0) {
                fm3Var2.G(cs3Var2);
            }
            return new oqp(fm3Var2.o0(fm3Var2.c));
        }
        cs3VarE.getClass();
        fm3Var2.G(cs3VarE);
        fm3Var2.G(cs3VarE);
        j = -1;
        if (fm3Var2.c > 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        arrayList = new ArrayList();
        while (true) {
            zX0 = fm3Var.x0();
            cs3Var2 = d;
            if (!zX0) {
                break;
                break;
            }
            jC = fm3Var.C(cs3Var4);
            if (jC == j) {
                cs3VarO0 = fm3Var.o0(fm3Var.c);
            } else {
                cs3VarO0 = fm3Var.o0(jC);
                fm3Var.readByte();
            }
            cs3Var3 = e;
            if (Intrinsics.f(cs3VarO0, cs3Var3)) {
                if (z2) {
                }
                if (z) {
                }
                arrayList.add(cs3VarO0);
            } else if (Intrinsics.f(cs3VarO0, cs3Var2)) {
            }
        }
        size = arrayList.size();
        while (i < size) {
            if (i > 0) {
                fm3Var2.G(cs3VarE);
            }
            fm3Var2.G((cs3) arrayList.get(i));
        }
        if (fm3Var2.c == 0) {
            fm3Var2.G(cs3Var2);
        }
        return new oqp(fm3Var2.o0(fm3Var2.c));
    }

    public static final cs3 e(byte b2) {
        if (b2 == 47) {
            return a;
        }
        if (b2 == 92) {
            return b;
        }
        k530.l(fbu.f(b2, "not a directory separator: "));
        return null;
    }

    public static final cs3 f(String str) {
        if (Intrinsics.f(str, "/")) {
            return a;
        }
        if (Intrinsics.f(str, "\\")) {
            return b;
        }
        k530.l(rr4.l("not a directory separator: ", str));
        return null;
    }
}
