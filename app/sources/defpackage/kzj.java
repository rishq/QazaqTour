package defpackage;

import com.google.protobuf.d;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class kzj {
    public final c9j a;
    public final Object b;

    public kzj(b730 b730Var, b730 b730Var2, Object obj) {
        this.a = new c9j((Object) b730Var, (Object) b730Var2, obj, (byte) 1);
        this.b = obj;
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
    public static int a(c9j c9jVar, Object obj, Object obj2) {
        int iE;
        int iH;
        int iD;
        int i;
        b730 b730Var;
        int iC;
        int iH2;
        int iD2;
        b730 b730Var2 = (b730) c9jVar.c;
        int i2 = nvc.c;
        int iE2 = 1;
        int iC2 = os4.c(1);
        b730 b730Var3 = b730.GROUP;
        if (b730Var2 == b730Var3) {
            iC2 *= 2;
        }
        int[] iArr = jvc.b;
        switch (iArr[b730Var2.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                iE = 8;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue >> 31) ^ (iIntValue << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue >> 63) ^ (jLongValue << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 2:
                ((Float) obj).getClass();
                iE = 4;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue2 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue2 >> 31) ^ (iIntValue2 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue2 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue2 >> 63) ^ (jLongValue2 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 3:
                iE = os4.e(((Long) obj).longValue());
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue3 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue3 >> 31) ^ (iIntValue3 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue3 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue3 >> 63) ^ (jLongValue3 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 4:
                iE = os4.e(((Long) obj).longValue());
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue4 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue4 >> 31) ^ (iIntValue4 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue4 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue4 >> 63) ^ (jLongValue4 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 5:
                iE = os4.a(((Integer) obj).intValue());
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue5 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue5 >> 31) ^ (iIntValue5 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue5 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue5 >> 63) ^ (jLongValue5 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 6:
                ((Long) obj).getClass();
                iE = 8;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue6 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue6 >> 31) ^ (iIntValue6 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue6 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue6 >> 63) ^ (jLongValue6 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 7:
                ((Integer) obj).getClass();
                iE = 4;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue7 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue7 >> 31) ^ (iIntValue7 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue7 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue7 >> 63) ^ (jLongValue7 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 8:
                ((Boolean) obj).getClass();
                iE = 1;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue8 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue8 >> 31) ^ (iIntValue8 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue8 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue8 >> 63) ^ (jLongValue8 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 9:
                iE = ((d) ((q1l) obj)).h(null);
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue9 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue9 >> 31) ^ (iIntValue9 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue9 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue9 >> 63) ^ (jLongValue9 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 10:
                iH = ((d) ((q1l) obj)).h(null);
                iD = os4.d(iH);
                iE = iH + iD;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue10 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue10 >> 31) ^ (iIntValue10 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue10 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue10 >> 63) ^ (jLongValue10 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 11:
                if (obj instanceof xr3) {
                    iH = ((xr3) obj).size();
                    iD = os4.d(iH);
                    iE = iH + iD;
                } else {
                    iE = os4.b((String) obj);
                }
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue11 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue11 >> 31) ^ (iIntValue11 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue11 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue11 >> 63) ^ (jLongValue11 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 12:
                if (obj instanceof xr3) {
                    iH = ((xr3) obj).size();
                    iD = os4.d(iH);
                } else {
                    iH = ((byte[]) obj).length;
                    iD = os4.d(iH);
                }
                iE = iH + iD;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue12 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue12 >> 31) ^ (iIntValue12 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue12 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue12 >> 63) ^ (jLongValue12 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 13:
                iE = os4.d(((Integer) obj).intValue());
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue13 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue13 >> 31) ^ (iIntValue13 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue13 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue13 >> 63) ^ (jLongValue13 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 14:
                ((Integer) obj).getClass();
                iE = 4;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue14 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue14 >> 31) ^ (iIntValue14 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue14 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue14 >> 63) ^ (jLongValue14 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 15:
                ((Long) obj).getClass();
                iE = 8;
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue15 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue15 >> 31) ^ (iIntValue15 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue15 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue15 >> 63) ^ (jLongValue15 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 16:
                int iIntValue16 = ((Integer) obj).intValue();
                iE = os4.d((iIntValue16 >> 31) ^ (iIntValue16 << 1));
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue17 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue17 >> 31) ^ (iIntValue17 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue16 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue16 >> 63) ^ (jLongValue16 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 17:
                long jLongValue17 = ((Long) obj).longValue();
                iE = os4.e((jLongValue17 << 1) ^ (jLongValue17 >> 63));
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue18 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue18 >> 31) ^ (iIntValue18 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue18 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue18 >> 63) ^ (jLongValue18 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            case 18:
                iE = obj instanceof svg ? os4.a(((svg) obj).getNumber()) : os4.a(((Integer) obj).intValue());
                i = iE + iC2;
                b730Var = (b730) c9jVar.d;
                iC = os4.c(2);
                if (b730Var == b730Var3) {
                    iC *= 2;
                }
                switch (iArr[b730Var.ordinal()]) {
                    case 1:
                        ((Double) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 2:
                        ((Float) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 3:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 4:
                        iE2 = os4.e(((Long) obj2).longValue());
                        return iE2 + iC + i;
                    case 5:
                        iE2 = os4.a(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 6:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 7:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 8:
                        ((Boolean) obj2).getClass();
                        return iE2 + iC + i;
                    case 9:
                        iE2 = ((d) ((q1l) obj2)).h(null);
                        return iE2 + iC + i;
                    case 10:
                        iH2 = ((d) ((q1l) obj2)).h(null);
                        iD2 = os4.d(iH2);
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 11:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                            iE2 = iD2 + iH2;
                        } else {
                            iE2 = os4.b((String) obj2);
                        }
                        return iE2 + iC + i;
                    case 12:
                        if (obj2 instanceof xr3) {
                            iH2 = ((xr3) obj2).size();
                            iD2 = os4.d(iH2);
                        } else {
                            iH2 = ((byte[]) obj2).length;
                            iD2 = os4.d(iH2);
                        }
                        iE2 = iD2 + iH2;
                        return iE2 + iC + i;
                    case 13:
                        iE2 = os4.d(((Integer) obj2).intValue());
                        return iE2 + iC + i;
                    case 14:
                        ((Integer) obj2).getClass();
                        iE2 = 4;
                        return iE2 + iC + i;
                    case 15:
                        ((Long) obj2).getClass();
                        iE2 = 8;
                        return iE2 + iC + i;
                    case 16:
                        int iIntValue19 = ((Integer) obj2).intValue();
                        iE2 = os4.d((iIntValue19 >> 31) ^ (iIntValue19 << 1));
                        return iE2 + iC + i;
                    case 17:
                        long jLongValue19 = ((Long) obj2).longValue();
                        iE2 = os4.e((jLongValue19 >> 63) ^ (jLongValue19 << 1));
                        return iE2 + iC + i;
                    case 18:
                        if (obj2 instanceof svg) {
                            iE2 = os4.a(((svg) obj2).getNumber());
                        } else {
                            iE2 = os4.a(((Integer) obj2).intValue());
                        }
                        return iE2 + iC + i;
                    default:
                        k530.m("There is no way to get here, but the compiler thinks otherwise.");
                        return 0;
                }
            default:
                k530.m("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static void b(os4 os4Var, c9j c9jVar, Object obj, Object obj2) {
        nvc.b(os4Var, (b730) c9jVar.c, 1, obj);
        nvc.b(os4Var, (b730) c9jVar.d, 2, obj2);
    }
}
