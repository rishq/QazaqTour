package defpackage;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class ovc {
    public static final ovc c = new ovc(0);
    public final lkw a = new lkw(16);
    public boolean b;

    public ovc(int i) {
        f();
    }

    public static int c(c730 c730Var, Object obj) {
        switch (kvc.b[c730Var.ordinal()]) {
            case 1:
                ((Double) obj).getClass();
                return 8;
            case 2:
                ((Float) obj).getClass();
                return 4;
            case 3:
                return ps4.g(((Long) obj).longValue());
            case 4:
                return ps4.g(((Long) obj).longValue());
            case 5:
                return ps4.c(((Integer) obj).intValue());
            case 6:
                ((Long) obj).getClass();
                return 8;
            case 7:
                ((Integer) obj).getClass();
                return 4;
            case 8:
                ((Boolean) obj).getClass();
                return 1;
            case 9:
                try {
                    byte[] bytes = ((String) obj).getBytes("UTF-8");
                    return ps4.f(bytes.length) + bytes.length;
                } catch (UnsupportedEncodingException e) {
                    rbc.i("UTF-8 not supported.", e);
                    return 0;
                }
            case 10:
                if (obj instanceof as3) {
                    as3 as3Var = (as3) obj;
                    return as3Var.size() + ps4.f(as3Var.size());
                }
                byte[] bArr = (byte[]) obj;
                return ps4.f(bArr.length) + bArr.length;
            case 11:
                return ps4.f(((Integer) obj).intValue());
            case 12:
                ((Integer) obj).getClass();
                return 4;
            case 13:
                ((Long) obj).getClass();
                return 8;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                return ps4.f((iIntValue >> 31) ^ (iIntValue << 1));
            case 15:
                long jLongValue = ((Long) obj).longValue();
                return ps4.g((jLongValue >> 63) ^ (jLongValue << 1));
            case 16:
                return ((s4) obj).c();
            case 17:
                return ps4.e((s4) obj);
            case 18:
                return obj instanceof rvg ? ps4.c(((rvg) obj).getNumber()) : ps4.c(((Integer) obj).intValue());
            default:
                k530.m("There is no way to get here, but the compiler thinks otherwise.");
                return 0;
        }
    }

    public static int d(the theVar, Object obj) {
        c730 c730Var = theVar.c;
        short s = theVar.b;
        if (!theVar.d) {
            int iH = ps4.h(s);
            if (c730Var == c730.GROUP) {
                iH *= 2;
            }
            return c(c730Var, obj) + iH;
        }
        int iC = 0;
        for (Object obj2 : (List) obj) {
            int iH2 = ps4.h(s);
            if (c730Var == c730.GROUP) {
                iH2 *= 2;
            }
            iC += c(c730Var, obj2) + iH2;
        }
        return iC;
    }

    public static boolean e(Map.Entry entry) {
        the theVar = (the) entry.getKey();
        if (theVar.c.getJavaType() != g730.MESSAGE) {
            return true;
        }
        if (theVar.d) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                if (!((s4) it.next()).a()) {
                }
            }
            return true;
        }
        Object value = entry.getValue();
        if (!(value instanceof s4)) {
            k530.l("Wrong object type used with protocol message reflection.");
            return false;
        }
        if (((s4) value).a()) {
            return true;
        }
        return false;
    }

    public static Object h(hs4 hs4Var, c730 c730Var) {
        switch (kvc.b[c730Var.ordinal()]) {
            case 1:
                return Double.valueOf(Double.longBitsToDouble(hs4Var.j()));
            case 2:
                return Float.valueOf(Float.intBitsToFloat(hs4Var.i()));
            case 3:
                return Long.valueOf(hs4Var.l());
            case 4:
                return Long.valueOf(hs4Var.l());
            case 5:
                return Integer.valueOf(hs4Var.k());
            case 6:
                return Long.valueOf(hs4Var.j());
            case 7:
                return Integer.valueOf(hs4Var.i());
            case 8:
                return Boolean.valueOf(hs4Var.l() != 0);
            case 9:
                int iK = hs4Var.k();
                int i = hs4Var.b;
                int i2 = hs4Var.d;
                if (iK > i - i2 || iK <= 0) {
                    return iK == 0 ? "" : new String(hs4Var.h(iK), "UTF-8");
                }
                String str = new String(hs4Var.a, i2, iK, "UTF-8");
                hs4Var.d += iK;
                return str;
            case 10:
                return hs4Var.f();
            case 11:
                return Integer.valueOf(hs4Var.k());
            case 12:
                return Integer.valueOf(hs4Var.i());
            case 13:
                return Long.valueOf(hs4Var.j());
            case 14:
                int iK2 = hs4Var.k();
                return Integer.valueOf((-(iK2 & 1)) ^ (iK2 >>> 1));
            case 15:
                long jL = hs4Var.l();
                return Long.valueOf((-(jL & 1)) ^ (jL >>> 1));
            case 16:
                k530.l("readPrimitiveField() cannot handle nested groups.");
                return null;
            case 17:
                k530.l("readPrimitiveField() cannot handle embedded messages.");
                return null;
            case 18:
                k530.l("readPrimitiveField() cannot handle enums.");
                return null;
            default:
                k530.m("There is no way to get here, but the compiler thinks otherwise.");
                return null;
        }
    }

    /* JADX WARN: Code duplicated, block: B:11:0x0021  */
    public static void j(c730 c730Var, Object obj) {
        obj.getClass();
        boolean z = true;
        boolean z2 = false;
        switch (kvc.a[c730Var.getJavaType().ordinal()]) {
            case 1:
                z2 = obj instanceof Integer;
                break;
            case 2:
                z2 = obj instanceof Long;
                break;
            case 3:
                z2 = obj instanceof Float;
                break;
            case 4:
                z2 = obj instanceof Double;
                break;
            case 5:
                z2 = obj instanceof Boolean;
                break;
            case 6:
                z2 = obj instanceof String;
                break;
            case 7:
                if (!(obj instanceof as3) && !(obj instanceof byte[])) {
                    z = false;
                }
                z2 = z;
                break;
            case 8:
                if (!(obj instanceof Integer) && !(obj instanceof rvg)) {
                    z = false;
                }
                z2 = z;
                break;
            case 9:
                z2 = obj instanceof s4;
                break;
        }
        if (z2) {
            return;
        }
        k530.l("Wrong object type used with protocol message reflection.");
    }

    public static void k(ps4 ps4Var, c730 c730Var, Object obj) {
        switch (kvc.b[c730Var.ordinal()]) {
            case 1:
                double dDoubleValue = ((Double) obj).doubleValue();
                ps4Var.getClass();
                ps4Var.w(Double.doubleToRawLongBits(dDoubleValue));
                break;
            case 2:
                float fFloatValue = ((Float) obj).floatValue();
                ps4Var.getClass();
                ps4Var.v(Float.floatToRawIntBits(fFloatValue));
                break;
            case 3:
                ps4Var.y(((Long) obj).longValue());
                break;
            case 4:
                ps4Var.y(((Long) obj).longValue());
                break;
            case 5:
                ps4Var.p(((Integer) obj).intValue());
                break;
            case 6:
                ps4Var.w(((Long) obj).longValue());
                break;
            case 7:
                ps4Var.v(((Integer) obj).intValue());
                break;
            case 8:
                ps4Var.s(((Boolean) obj).booleanValue() ? 1 : 0);
                break;
            case 9:
                ps4Var.getClass();
                byte[] bytes = ((String) obj).getBytes("UTF-8");
                ps4Var.x(bytes.length);
                ps4Var.u(bytes);
                break;
            case 10:
                if (!(obj instanceof as3)) {
                    byte[] bArr = (byte[]) obj;
                    ps4Var.getClass();
                    ps4Var.x(bArr.length);
                    ps4Var.u(bArr);
                } else {
                    as3 as3Var = (as3) obj;
                    ps4Var.getClass();
                    ps4Var.x(as3Var.size());
                    ps4Var.t(as3Var);
                }
                break;
            case 11:
                ps4Var.x(((Integer) obj).intValue());
                break;
            case 12:
                ps4Var.v(((Integer) obj).intValue());
                break;
            case 13:
                ps4Var.w(((Long) obj).longValue());
                break;
            case 14:
                int iIntValue = ((Integer) obj).intValue();
                ps4Var.x((iIntValue >> 31) ^ (iIntValue << 1));
                break;
            case 15:
                long jLongValue = ((Long) obj).longValue();
                ps4Var.y((jLongValue >> 63) ^ (jLongValue << 1));
                break;
            case 16:
                ps4Var.getClass();
                ((s4) obj).f(ps4Var);
                break;
            case 17:
                ps4Var.r((s4) obj);
                break;
            case 18:
                if (!(obj instanceof rvg)) {
                    ps4Var.p(((Integer) obj).intValue());
                } else {
                    ps4Var.p(((rvg) obj).getNumber());
                }
                break;
        }
    }

    public final void a(the theVar, Object obj) {
        List arrayList;
        if (!theVar.d) {
            k530.l("addRepeatedField() can only be called on repeated fields.");
            return;
        }
        j(theVar.c, obj);
        lkw lkwVar = this.a;
        Object obj2 = lkwVar.get(theVar);
        if (obj2 == null) {
            arrayList = new ArrayList();
            lkwVar.put(theVar, arrayList);
        } else {
            arrayList = (List) obj2;
        }
        arrayList.add(obj);
    }

    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final ovc clone() {
        lkw lkwVar;
        ovc ovcVar = new ovc();
        int i = 0;
        while (true) {
            lkwVar = this.a;
            if (i >= lkwVar.c.size()) {
                break;
            }
            Map.Entry entry = (Map.Entry) lkwVar.c.get(i);
            ovcVar.i((the) entry.getKey(), entry.getValue());
            i++;
        }
        for (Map.Entry entry2 : lkwVar.c()) {
            ovcVar.i((the) entry2.getKey(), entry2.getValue());
        }
        return ovcVar;
    }

    public final void f() {
        if (this.b) {
            return;
        }
        lkw lkwVar = this.a;
        if (!lkwVar.e) {
            for (int i = 0; i < lkwVar.c.size(); i++) {
                Map.Entry entry = (Map.Entry) lkwVar.c.get(i);
                if (((the) entry.getKey()).d) {
                    entry.setValue(Collections.unmodifiableList((List) entry.getValue()));
                }
            }
            for (Map.Entry entry2 : lkwVar.c()) {
                if (((the) entry2.getKey()).d) {
                    entry2.setValue(Collections.unmodifiableList((List) entry2.getValue()));
                }
            }
        }
        if (!lkwVar.e) {
            lkwVar.d = lkwVar.d.isEmpty() ? Collections.EMPTY_MAP : Collections.unmodifiableMap(lkwVar.d);
            lkwVar.e = true;
        }
        this.b = true;
    }

    public final void g(Map.Entry entry) {
        the theVar = (the) entry.getKey();
        Object value = entry.getValue();
        boolean z = theVar.d;
        lkw lkwVar = this.a;
        if (z) {
            Object arrayList = lkwVar.get(theVar);
            if (arrayList == null) {
                arrayList = new ArrayList();
            }
            for (Object obj : (List) value) {
                List list = (List) arrayList;
                if (obj instanceof byte[]) {
                    byte[] bArr = (byte[]) obj;
                    byte[] bArr2 = new byte[bArr.length];
                    System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
                    obj = bArr2;
                }
                list.add(obj);
            }
            lkwVar.put(theVar, arrayList);
            return;
        }
        if (theVar.c.getJavaType() != g730.MESSAGE) {
            if (value instanceof byte[]) {
                byte[] bArr3 = (byte[]) value;
                byte[] bArr4 = new byte[bArr3.length];
                System.arraycopy(bArr3, 0, bArr4, 0, bArr3.length);
                value = bArr4;
            }
            lkwVar.put(theVar, value);
            return;
        }
        Object obj2 = lkwVar.get(theVar);
        if (obj2 != null) {
            lkwVar.put(theVar, ((s4) obj2).e().e((yhe) ((s4) value)).c());
            return;
        }
        if (value instanceof byte[]) {
            byte[] bArr5 = (byte[]) value;
            byte[] bArr6 = new byte[bArr5.length];
            System.arraycopy(bArr5, 0, bArr6, 0, bArr5.length);
            value = bArr6;
        }
        lkwVar.put(theVar, value);
    }

    public final void i(the theVar, Object obj) {
        boolean z = theVar.d;
        c730 c730Var = theVar.c;
        if (!z) {
            j(c730Var, obj);
        } else {
            if (!(obj instanceof List)) {
                k530.l("Wrong object type used with protocol message reflection.");
                return;
            }
            ArrayList arrayList = new ArrayList();
            arrayList.addAll((List) obj);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                j(c730Var, it.next());
            }
            obj = arrayList;
        }
        this.a.put(theVar, obj);
    }

    public ovc() {
    }
}
