package defpackage;

import android.util.Log;
import io.netty.handler.codec.http.HttpConstants;
import java.util.ArrayDeque;
import java.util.HashMap;
import java.util.List;
import java.util.NavigableMap;
import java.util.TreeMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class lwh {
    public final int a;
    public int b;
    public final Object c;
    public final Object d;
    public final Object e;
    public final Object f;

    public lwh(int i) {
        this.c = new p9b(HttpConstants.CR);
        this.d = new lnj((byte) 0);
        this.e = new HashMap();
        this.f = new HashMap();
        this.a = i;
    }

    public long a(int i, int i2) {
        int i3;
        anc ancVar = (anc) this.c;
        int[] iArr = (int[]) ancVar.c;
        if (i2 == 1) {
            i3 = iArr[i];
        } else {
            int i4 = (i2 + i) - 1;
            int[] iArr2 = (int[]) ancVar.d;
            i3 = (iArr2[i4] + iArr[i4]) - iArr2[i];
        }
        if (i3 < 0) {
            i3 = 0;
        }
        if (i3 < 0) {
            img.a("width must be >= 0");
        }
        return e96.h(i3, i3, 0, Integer.MAX_VALUE);
    }

    public void b(int i, Class cls) {
        NavigableMap navigableMapH = h(cls);
        Integer num = (Integer) navigableMapH.get(Integer.valueOf(i));
        if (num != null) {
            if (num.intValue() == 1) {
                navigableMapH.remove(Integer.valueOf(i));
                return;
            } else {
                navigableMapH.put(Integer.valueOf(i), Integer.valueOf(num.intValue() - 1));
                return;
            }
        }
        throw new NullPointerException("Tried to decrement empty size, size: " + i + ", this: " + this);
    }

    public void c(int i) {
        while (this.b > i) {
            Object objT = ((p9b) this.c).t();
            mcj.H(objT);
            sq3 sq3VarE = e(objT.getClass());
            this.b -= sq3VarE.b() * sq3VarE.a(objT);
            b(sq3VarE.a(objT), objT.getClass());
            if (Log.isLoggable(sq3VarE.c(), 2)) {
                Log.v(sq3VarE.c(), "evicted: " + sq3VarE.a(objT));
            }
        }
    }

    public synchronized Object d(int i, Class cls) {
        knj knjVar;
        int i2;
        try {
            Integer num = (Integer) h(cls).ceilingKey(Integer.valueOf(i));
            boolean z = num != null && ((i2 = this.b) == 0 || this.a / i2 >= 2 || num.intValue() <= i * 8);
            lnj lnjVar = (lnj) this.d;
            if (z) {
                int iIntValue = num.intValue();
                gvq gvqVarV1 = (gvq) ((ArrayDeque) lnjVar.c).poll();
                if (gvqVarV1 == null) {
                    gvqVarV1 = lnjVar.V1();
                }
                knjVar = (knj) gvqVarV1;
                knjVar.b = iIntValue;
                knjVar.c = cls;
            } else {
                gvq gvqVarV2 = (gvq) ((ArrayDeque) lnjVar.c).poll();
                if (gvqVarV2 == null) {
                    gvqVarV2 = lnjVar.V1();
                }
                knjVar = (knj) gvqVarV2;
                knjVar.b = i;
                knjVar.c = cls;
            }
        } catch (Throwable th) {
            throw th;
        }
        return g(knjVar, cls);
    }

    public sq3 e(Class cls) {
        sq3 sq3Var;
        HashMap map = (HashMap) this.f;
        sq3 sq3Var2 = (sq3) map.get(cls);
        if (sq3Var2 != null) {
            return sq3Var2;
        }
        if (cls.equals(int[].class)) {
            sq3Var = new sq3((byte) 1);
        } else {
            if (!cls.equals(byte[].class)) {
                k530.l("No array pool found for: ".concat(cls.getSimpleName()));
                return null;
            }
            sq3Var = new sq3((byte) 0);
        }
        map.put(cls, sq3Var);
        return sq3Var;
    }

    public rwh f(int i) {
        hs8 hs8VarB = ((uwh) this.f).b(i);
        int i2 = hs8VarB.b;
        int size = hs8VarB.a.size();
        int i3 = 0;
        int i4 = (size == 0 || i2 + size == this.a) ? 0 : this.b;
        qwh[] qwhVarArr = new qwh[size];
        int i5 = 0;
        while (true) {
            List list = hs8VarB.a;
            if (i3 >= size) {
                return new rwh(i, qwhVarArr, (anc) this.d, list, i4);
            }
            int i6 = (int) ((d5f) list.get(i3)).a;
            int i7 = i4;
            qwh qwhVarV1 = ((kwh) this.e).V1(i2 + i3, i5, i6, a(i5, i6), i7);
            i5 += i6;
            Unit unit = Unit.a;
            qwhVarArr[i3] = qwhVarV1;
            i3++;
            i4 = i7;
        }
    }

    public Object g(knj knjVar, Class cls) {
        sq3 sq3VarE = e(cls);
        Object objC = ((p9b) this.c).c(knjVar);
        if (objC != null) {
            this.b -= sq3VarE.b() * sq3VarE.a(objC);
            b(sq3VarE.a(objC), cls);
        }
        if (objC != null) {
            return objC;
        }
        if (Log.isLoggable(sq3VarE.c(), 2)) {
            Log.v(sq3VarE.c(), "Allocated " + knjVar.b + " bytes");
        }
        int i = knjVar.b;
        switch (sq3VarE.a) {
            case 0:
                return new byte[i];
            default:
                return new int[i];
        }
    }

    public NavigableMap h(Class cls) {
        HashMap map = (HashMap) this.e;
        NavigableMap navigableMap = (NavigableMap) map.get(cls);
        if (navigableMap != null) {
            return navigableMap;
        }
        TreeMap treeMap = new TreeMap();
        map.put(cls, treeMap);
        return treeMap;
    }

    public synchronized void i(Object obj) {
        Class<?> cls = obj.getClass();
        sq3 sq3VarE = e(cls);
        int iA = sq3VarE.a(obj);
        int iB = sq3VarE.b() * iA;
        if (iB <= this.a / 2) {
            lnj lnjVar = (lnj) this.d;
            gvq gvqVarV1 = (gvq) ((ArrayDeque) lnjVar.c).poll();
            if (gvqVarV1 == null) {
                gvqVarV1 = lnjVar.V1();
            }
            knj knjVar = (knj) gvqVarV1;
            knjVar.b = iA;
            knjVar.c = cls;
            ((p9b) this.c).s(knjVar, obj);
            NavigableMap navigableMapH = h(cls);
            Integer num = (Integer) navigableMapH.get(Integer.valueOf(knjVar.b));
            Integer numValueOf = Integer.valueOf(knjVar.b);
            int iIntValue = 1;
            if (num != null) {
                iIntValue = 1 + num.intValue();
            }
            navigableMapH.put(numValueOf, Integer.valueOf(iIntValue));
            this.b += iB;
            c(this.a);
        }
    }

    public lwh(anc ancVar, int i, int i2, kwh kwhVar, uwh uwhVar) {
        this.d = ancVar;
        this.c = ancVar;
        this.a = i;
        this.b = i2;
        this.e = kwhVar;
        this.f = uwhVar;
    }
}
