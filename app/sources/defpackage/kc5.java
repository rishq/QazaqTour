package defpackage;

import java.io.IOException;
import java.io.InvalidObjectException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;
import java.util.AbstractMap;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class kc5 extends AbstractMap implements Serializable {
    public static final Object k = new Object();
    public transient Object b;
    public transient int[] c;
    public transient Object[] d;
    public transient Object[] e;
    public transient int f;
    public transient int g;
    public transient hc5 h;
    public transient hc5 i;
    public transient t4 j;

    public static kc5 a(int i) {
        kc5 kc5Var = new kc5();
        kc5Var.g(i);
        return kc5Var;
    }

    private void readObject(ObjectInputStream objectInputStream) throws ClassNotFoundException, IOException {
        objectInputStream.defaultReadObject();
        int i = objectInputStream.readInt();
        if (i < 0) {
            throw new InvalidObjectException(fbu.f(i, "Invalid size: "));
        }
        g(i);
        for (int i2 = 0; i2 < i; i2++) {
            put(objectInputStream.readObject(), objectInputStream.readObject());
        }
    }

    private void writeObject(ObjectOutputStream objectOutputStream) throws IOException {
        objectOutputStream.defaultWriteObject();
        objectOutputStream.writeInt(size());
        Map mapB = b();
        Iterator it = mapB != null ? mapB.entrySet().iterator() : new gc5(this, (byte) 1);
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            objectOutputStream.writeObject(entry.getKey());
            objectOutputStream.writeObject(entry.getValue());
        }
    }

    public final Map b() {
        Object obj = this.b;
        if (obj instanceof Map) {
            return (Map) obj;
        }
        return null;
    }

    public final int c() {
        return (1 << (this.f & 31)) - 1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final void clear() {
        if (i()) {
            return;
        }
        this.f += 32;
        Map mapB = b();
        if (mapB != null) {
            this.f = Math.min(Math.max(size(), 3), 1073741823);
            mapB.clear();
            this.b = null;
            this.g = 0;
            return;
        }
        Arrays.fill(l(), 0, this.g, (Object) null);
        Arrays.fill(m(), 0, this.g, (Object) null);
        Object obj = this.b;
        Objects.requireNonNull(obj);
        if (obj instanceof byte[]) {
            Arrays.fill((byte[]) obj, (byte) 0);
        } else if (obj instanceof short[]) {
            Arrays.fill((short[]) obj, (short) 0);
        } else {
            Arrays.fill((int[]) obj, 0);
        }
        Arrays.fill(k(), 0, this.g, 0);
        this.g = 0;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsKey(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsKey(obj);
        }
        return e(obj) != -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean containsValue(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.containsValue(obj);
        }
        for (int i = 0; i < this.g; i++) {
            if (z7j.C(obj, m()[i])) {
                return true;
            }
        }
        return false;
    }

    public final int e(Object obj) {
        if (i()) {
            return -1;
        }
        int iU = hzg.U(obj);
        int iC = c();
        Object obj2 = this.b;
        Objects.requireNonNull(obj2);
        int iX = gn1.X(iU & iC, obj2);
        if (iX == 0) {
            return -1;
        }
        int i = ~iC;
        int i2 = iU & i;
        do {
            int i3 = iX - 1;
            int i4 = k()[i3];
            if ((i4 & i) == i2 && z7j.C(obj, l()[i3])) {
                return i3;
            }
            iX = i4 & iC;
        } while (iX != 0);
        return -1;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set entrySet() {
        hc5 hc5Var = this.i;
        if (hc5Var != null) {
            return hc5Var;
        }
        hc5 hc5Var2 = new hc5(this, (byte) 0);
        this.i = hc5Var2;
        return hc5Var2;
    }

    public final void g(int i) {
        ln1.v("Expected size must be >= 0", i >= 0);
        this.f = Math.min(Math.max(i, 1), 1073741823);
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object get(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.get(obj);
        }
        int iE = e(obj);
        if (iE == -1) {
            return null;
        }
        return m()[iE];
    }

    public final void h(int i, int i2) {
        Object obj = this.b;
        Objects.requireNonNull(obj);
        int[] iArrK = k();
        Object[] objArrL = l();
        Object[] objArrM = m();
        int size = size();
        int i3 = size - 1;
        if (i >= i3) {
            objArrL[i] = null;
            objArrM[i] = null;
            iArrK[i] = 0;
            return;
        }
        Object obj2 = objArrL[i3];
        objArrL[i] = obj2;
        objArrM[i] = objArrM[i3];
        objArrL[i3] = null;
        objArrM[i3] = null;
        iArrK[i] = iArrK[i3];
        iArrK[i3] = 0;
        int iU = hzg.U(obj2) & i2;
        int iX = gn1.X(iU, obj);
        if (iX == size) {
            gn1.Y(iU, i + 1, obj);
            return;
        }
        while (true) {
            int i4 = iX - 1;
            int i5 = iArrK[i4];
            int i6 = i5 & i2;
            if (i6 == size) {
                iArrK[i4] = gn1.L(i5, i + 1, i2);
                return;
            }
            iX = i6;
        }
    }

    public final boolean i() {
        return this.b == null;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final boolean isEmpty() {
        return size() == 0;
    }

    public final Object j(Object obj) {
        if (!i()) {
            int iC = c();
            Object obj2 = this.b;
            Objects.requireNonNull(obj2);
            int iS = gn1.S(obj, null, iC, obj2, k(), l(), null);
            if (iS != -1) {
                Object obj3 = m()[iS];
                h(iS, iC);
                this.g--;
                this.f += 32;
                return obj3;
            }
        }
        return k;
    }

    public final int[] k() {
        int[] iArr = this.c;
        Objects.requireNonNull(iArr);
        return iArr;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Set keySet() {
        hc5 hc5Var = this.h;
        if (hc5Var != null) {
            return hc5Var;
        }
        hc5 hc5Var2 = new hc5(this, (byte) 1);
        this.h = hc5Var2;
        return hc5Var2;
    }

    public final Object[] l() {
        Object[] objArr = this.d;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final Object[] m() {
        Object[] objArr = this.e;
        Objects.requireNonNull(objArr);
        return objArr;
    }

    public final int n(int i, int i2, int i3, int i4) {
        Object objD = gn1.D(i2);
        int i5 = i2 - 1;
        if (i4 != 0) {
            gn1.Y(i3 & i5, i4 + 1, objD);
        }
        Object obj = this.b;
        Objects.requireNonNull(obj);
        int[] iArrK = k();
        for (int i6 = 0; i6 <= i; i6++) {
            int iX = gn1.X(i6, obj);
            while (iX != 0) {
                int i7 = iX - 1;
                int i8 = iArrK[i7];
                int i9 = ((~i) & i8) | i6;
                int i10 = i9 & i5;
                int iX2 = gn1.X(i10, objD);
                gn1.Y(i10, iX, objD);
                iArrK[i7] = gn1.L(i9, iX2, i5);
                iX = i8 & i;
            }
        }
        this.b = objD;
        this.f = gn1.L(this.f, 32 - Integer.numberOfLeadingZeros(i5), 31);
        return i5;
    }

    /* JADX WARN: Code duplicated, block: B:40:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:42:0x0100 A[LOOP:1: B:39:0x00e9->B:42:0x0100, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:63:0x00e4 A[EDGE_INSN: B:63:0x00e4->B:37:0x00e4 BREAK  A[LOOP:1: B:39:0x00e9->B:42:0x0100], SYNTHETIC] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:41:0x00fe -> B:37:0x00e4). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // java.util.AbstractMap, java.util.Map
    public final java.lang.Object put(java.lang.Object r23, java.lang.Object r24) {
        /*
            Method dump skipped, instruction units count: 405
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.kc5.put(java.lang.Object, java.lang.Object):java.lang.Object");
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Object remove(Object obj) {
        Map mapB = b();
        if (mapB != null) {
            return mapB.remove(obj);
        }
        Object objJ = j(obj);
        if (objJ == k) {
            return null;
        }
        return objJ;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final int size() {
        Map mapB = b();
        return mapB != null ? mapB.size() : this.g;
    }

    @Override // java.util.AbstractMap, java.util.Map
    public final Collection values() {
        t4 t4Var = this.j;
        if (t4Var != null) {
            return t4Var;
        }
        t4 t4Var2 = new t4((Serializable) this, (byte) 1);
        this.j = t4Var2;
        return t4Var2;
    }
}
