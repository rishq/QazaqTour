package defpackage;

import android.content.Context;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class an1 {
    public final HashMap a;

    public an1(byte b) {
        switch (b) {
            case 1:
                this.a = new HashMap();
                break;
            default:
                this.a = new HashMap();
                break;
        }
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0024 A[Catch: all -> 0x0050, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x0036, B:17:0x0040, B:19:0x0046, B:10:0x0017, B:7:0x000b), top: B:27:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:19:0x0046 A[Catch: all -> 0x0050, LOOP:1: B:17:0x0040->B:19:0x0046, LOOP_END, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:11:0x001a, B:12:0x001e, B:14:0x0024, B:16:0x0036, B:17:0x0040, B:19:0x0046, B:10:0x0017, B:7:0x000b), top: B:27:0x0001, inners: #1 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0036 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:34:0x001e A[SYNTHETIC] */
    public synchronized void a(j2q j2qVar) {
        srv srvVarC;
        Iterator it;
        Set<Map.Entry> set = null;
        if (qp6.a.contains(j2qVar)) {
            for (Map.Entry entry : set) {
                srvVarC = c((y6) entry.getKey());
                if (srvVarC != null) {
                    it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        srvVarC.a((zm1) it.next());
                    }
                }
            }
        } else {
            try {
                Set setEntrySet = j2qVar.b.entrySet();
                setEntrySet.getClass();
                set = setEntrySet;
            } catch (Throwable th) {
                qp6.a(j2qVar, th);
            }
            while (r4.hasNext()) {
                srvVarC = c((y6) entry.getKey());
                if (srvVarC != null) {
                    it = ((List) entry.getValue()).iterator();
                    while (it.hasNext()) {
                        srvVarC.a((zm1) it.next());
                    }
                }
            }
        }
        throw th;
    }

    public z58 b() throws Throwable {
        z58 z58Var = new z58(this.a);
        z58.e(z58Var);
        return z58Var;
    }

    public synchronized srv c(y6 y6Var) {
        Context contextA;
        fc2 fc2VarL;
        srv srvVar = (srv) this.a.get(y6Var);
        if (srvVar == null && (fc2VarL = k4q.L((contextA = y8c.a()))) != null) {
            srvVar = new srv(fc2VarL, ln1.T(contextA));
        }
        if (srvVar == null) {
            return null;
        }
        this.a.put(y6Var, srvVar);
        return srvVar;
    }

    public synchronized Set d() {
        Set setKeySet;
        setKeySet = this.a.keySet();
        setKeySet.getClass();
        return setKeySet;
    }

    public void e(Object obj, String str) {
        HashMap map = this.a;
        if (obj == null) {
            map.put(str, null);
            return;
        }
        Class<?> cls = obj.getClass();
        if (cls == Boolean.class || cls == Byte.class || cls == Integer.class || cls == Long.class || cls == Float.class || cls == Double.class || cls == String.class || cls == Boolean[].class || cls == Byte[].class || cls == Integer[].class || cls == Long[].class || cls == Float[].class || cls == Double[].class || cls == String[].class) {
            map.put(str, obj);
            return;
        }
        int i = 0;
        if (cls == boolean[].class) {
            boolean[] zArr = (boolean[]) obj;
            String str2 = z58.b;
            Boolean[] boolArr = new Boolean[zArr.length];
            while (i < zArr.length) {
                boolArr[i] = Boolean.valueOf(zArr[i]);
                i++;
            }
            map.put(str, boolArr);
            return;
        }
        if (cls == byte[].class) {
            byte[] bArr = (byte[]) obj;
            String str3 = z58.b;
            Byte[] bArr2 = new Byte[bArr.length];
            while (i < bArr.length) {
                bArr2[i] = Byte.valueOf(bArr[i]);
                i++;
            }
            map.put(str, bArr2);
            return;
        }
        if (cls == int[].class) {
            int[] iArr = (int[]) obj;
            String str4 = z58.b;
            Integer[] numArr = new Integer[iArr.length];
            while (i < iArr.length) {
                numArr[i] = Integer.valueOf(iArr[i]);
                i++;
            }
            map.put(str, numArr);
            return;
        }
        if (cls == long[].class) {
            long[] jArr = (long[]) obj;
            String str5 = z58.b;
            Long[] lArr = new Long[jArr.length];
            while (i < jArr.length) {
                lArr[i] = Long.valueOf(jArr[i]);
                i++;
            }
            map.put(str, lArr);
            return;
        }
        if (cls == float[].class) {
            float[] fArr = (float[]) obj;
            String str6 = z58.b;
            Float[] fArr2 = new Float[fArr.length];
            while (i < fArr.length) {
                fArr2[i] = Float.valueOf(fArr[i]);
                i++;
            }
            map.put(str, fArr2);
            return;
        }
        if (cls != double[].class) {
            ea20.i("Key ", str, " has invalid type ", cls);
            return;
        }
        double[] dArr = (double[]) obj;
        String str7 = z58.b;
        Double[] dArr2 = new Double[dArr.length];
        while (i < dArr.length) {
            dArr2[i] = Double.valueOf(dArr[i]);
            i++;
        }
        map.put(str, dArr2);
    }

    public void f(HashMap map) {
        for (Map.Entry entry : map.entrySet()) {
            e(entry.getValue(), (String) entry.getKey());
        }
    }
}
