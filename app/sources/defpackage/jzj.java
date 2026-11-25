package defpackage;

import androidx.health.platform.client.proto.a;
import androidx.health.platform.client.proto.l;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class jzj {
    public final xme a;

    public jzj(a730 a730Var, a730 a730Var2, l lVar) {
        this.a = new xme(a730Var, a730Var2, lVar);
    }

    /* JADX WARN: Code duplicated, block: B:41:0x011c  */
    /* JADX WARN: Code duplicated, block: B:44:0x0127  */
    /* JADX WARN: Code duplicated, block: B:46:0x012b  */
    /* JADX WARN: Code duplicated, block: B:48:0x012f  */
    /* JADX WARN: Code duplicated, block: B:49:0x013c  */
    /* JADX WARN: Code duplicated, block: B:50:0x0149  */
    /* JADX WARN: Code duplicated, block: B:51:0x015b  */
    /* JADX WARN: Code duplicated, block: B:52:0x016d  */
    /* JADX WARN: Code duplicated, block: B:54:0x0176  */
    /* JADX WARN: Code duplicated, block: B:56:0x017f  */
    /* JADX WARN: Code duplicated, block: B:57:0x018c  */
    /* JADX WARN: Code duplicated, block: B:59:0x0190  */
    /* JADX WARN: Code duplicated, block: B:61:0x019f  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:64:0x01ac  */
    /* JADX WARN: Code duplicated, block: B:65:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:66:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:68:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:69:0x01df  */
    /* JADX WARN: Code duplicated, block: B:70:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:71:0x01ed  */
    /* JADX WARN: Code duplicated, block: B:72:0x01f9  */
    /* JADX WARN: Code duplicated, block: B:73:0x0205  */
    /* JADX WARN: Code duplicated, block: B:74:0x0211  */
    /* JADX WARN: Code duplicated, block: B:75:0x0219  */
    public static int a(xme xmeVar, Object obj, Object obj2) {
        int iJ;
        int iA;
        int i;
        int i2;
        a730 a730Var;
        int iH;
        int iA2;
        int i3;
        a730 a730Var2 = (a730) xmeVar.b;
        int i4 = mvc.c;
        int iJ2 = 1;
        int iH2 = ls4.h(1);
        a730 a730Var3 = a730.GROUP;
        if (a730Var2 == a730Var3) {
            iH2 *= 2;
        }
        int[] iArr = ivc.b;
        switch (iArr[a730Var2.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                iJ = 8;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue >> 31) ^ (iIntValue << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue >> 63) ^ (jLongValue << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                ((Float) obj).getClass();
                iJ = 4;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                iJ = ls4.j(((Long) obj).longValue());
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                iJ = ls4.j(((Long) obj).longValue());
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                iJ = ls4.f(((Integer) obj).intValue());
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Long) obj).getClass();
                iJ = 8;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Integer) obj).getClass();
                iJ = 4;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                ((Boolean) obj).getClass();
                iJ = 1;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                iJ = ((l) ((a) obj)).a(null);
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                iA = ((l) ((a) obj)).a(null);
                i = ls4.i(iA);
                iJ = iA + i;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof wr3) {
                    iA = ((wr3) obj).size();
                    i = ls4.i(iA);
                    iJ = iA + i;
                } else {
                    iJ = ls4.g((String) obj);
                }
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                if (obj instanceof wr3) {
                    iA = ((wr3) obj).size();
                    i = ls4.i(iA);
                } else {
                    iA = ((byte[]) obj).length;
                    i = ls4.i(iA);
                }
                iJ = iA + i;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                iJ = ls4.i(((Integer) obj).intValue());
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 14:
                ((Integer) obj).getClass();
                iJ = 4;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                iJ = 8;
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                int iIntValue16 = ((Integer) obj).intValue();
                iJ = ls4.i((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue17 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 17:
                long jLongValue17 = ((Long) obj).longValue();
                iJ = ls4.j((jLongValue17 << 1) ^ (jLongValue17 >> 63));
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue18 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 18:
                iJ = obj instanceof cxp ? ls4.f(((cxp) obj).getNumber()) : ls4.f(((Integer) obj).intValue());
                i2 = iJ + iH2;
                a730Var = (a730) xmeVar.c;
                iH = ls4.h(2);
                if (a730Var == a730Var3) {
                    iH *= 2;
                }
                switch (iArr[a730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 2:
                        ((Float) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 3:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 4:
                        iJ2 = ls4.j(((Long) obj2).longValue());
                        return iJ2 + iH + i2;
                    case 5:
                        iJ2 = ls4.f(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 6:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 7:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iJ2 + iH + i2;
                    case 9:
                        iJ2 = ((l) ((a) obj2)).a(null);
                        return iJ2 + iH + i2;
                    case 10:
                        iA2 = ((l) ((a) obj2)).a(null);
                        i3 = ls4.i(iA2);
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 11:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                            iJ2 = i3 + iA2;
                        } else {
                            iJ2 = ls4.g((String) obj2);
                        }
                        return iJ2 + iH + i2;
                    case 12:
                        if (obj2 instanceof wr3) {
                            iA2 = ((wr3) obj2).size();
                            i3 = ls4.i(iA2);
                        } else {
                            iA2 = ((byte[]) obj2).length;
                            i3 = ls4.i(iA2);
                        }
                        iJ2 = i3 + iA2;
                        return iJ2 + iH + i2;
                    case 13:
                        iJ2 = ls4.i(((Integer) obj2).intValue());
                        return iJ2 + iH + i2;
                    case 14:
                        ((Integer) obj2).getClass();
                        iJ2 = 4;
                        return iJ2 + iH + i2;
                    case 15:
                        ((Long) obj2).getClass();
                        iJ2 = 8;
                        return iJ2 + iH + i2;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iJ2 = ls4.i((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iJ2 + iH + i2;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iJ2 = ls4.j((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iJ2 + iH + i2;
                    case 18:
                        if (obj2 instanceof cxp) {
                            iJ2 = ls4.f(((cxp) obj2).getNumber());
                        } else {
                            iJ2 = ls4.f(((Integer) obj2).intValue());
                        }
                        return iJ2 + iH + i2;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                k530.m("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static void b(ls4 ls4Var, xme xmeVar, Object obj, Object obj2) {
        mvc.b(ls4Var, (a730) xmeVar.b, 1, obj);
        mvc.b(ls4Var, (a730) xmeVar.c, 2, obj2);
    }
}
