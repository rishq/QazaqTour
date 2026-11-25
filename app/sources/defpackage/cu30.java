package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cu30 implements xx30, b140, Iterable {
    public final TreeMap b;
    public final TreeMap c;

    public cu30(List list) {
        this();
        if (list != null) {
            for (int i = 0; i < list.size(); i++) {
                v(i, (b140) list.get(i));
            }
        }
    }

    @Override // defpackage.b140
    public final Double c() {
        TreeMap treeMap = this.b;
        if (treeMap.size() == 1) {
            return n(0).c();
        }
        return treeMap.size() <= 0 ? Double.valueOf(0.0d) : Double.valueOf(Double.NaN);
    }

    @Override // defpackage.b140
    public final String d() {
        return r(",");
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof cu30)) {
            return false;
        }
        cu30 cu30Var = (cu30) obj;
        if (q() != cu30Var.q()) {
            return false;
        }
        TreeMap treeMap = this.b;
        if (treeMap.isEmpty()) {
            return cu30Var.b.isEmpty();
        }
        for (int iIntValue = ((Integer) treeMap.firstKey()).intValue(); iIntValue <= ((Integer) treeMap.lastKey()).intValue(); iIntValue++) {
            if (!n(iIntValue).equals(cu30Var.n(iIntValue))) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:49:0x00d8 A[PHI: r23
  0x00d8: PHI (r23v8 byte) = 
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v0 byte)
  (r23v5 byte)
  (r23v0 byte)
 binds: [B:48:0x00d5, B:117:0x0193, B:112:0x0186, B:108:0x017a, B:104:0x0170, B:100:0x0166, B:96:0x0159, B:92:0x014f, B:88:0x0145, B:84:0x013b, B:80:0x0131, B:76:0x0126, B:72:0x011b, B:68:0x0110, B:64:0x0105, B:60:0x00fa, B:56:0x00ed, B:115:0x018b, B:52:0x00e2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:50:0x00da A[PHI: r6 r23
  0x00da: PHI (r6v23 java.lang.String) = (r6v2 java.lang.String), (r6v3 java.lang.String), (r6v24 java.lang.String) binds: [B:125:0x01b4, B:121:0x01a4, B:49:0x00d8] A[DONT_GENERATE, DONT_INLINE]
  0x00da: PHI (r23v7 byte) = (r23v0 byte), (r23v0 byte), (r23v8 byte) binds: [B:125:0x01b4, B:121:0x01a4, B:49:0x00d8] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code restructure failed: missing block: B:206:0x0393, code lost:
    
        if (defpackage.thj.U(r26, r28, (defpackage.t140) r0, java.lang.Boolean.FALSE, java.lang.Boolean.TRUE).q() != q()) goto L239;
     */
    @Override // defpackage.b140
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final defpackage.b140 f(java.lang.String r27, defpackage.gi40 r28, java.util.ArrayList r29) {
        /*
            Method dump skipped, instruction units count: 2296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: defpackage.cu30.f(java.lang.String, gi40, java.util.ArrayList):b140");
    }

    @Override // defpackage.b140
    public final Iterator h() {
        return new ht30(this.b.keySet().iterator(), this.c.keySet().iterator());
    }

    public final int hashCode() {
        return this.b.hashCode() * 31;
    }

    @Override // defpackage.b140
    public final b140 i() {
        cu30 cu30Var = new cu30();
        for (Map.Entry entry : this.b.entrySet()) {
            boolean z = entry.getValue() instanceof xx30;
            TreeMap treeMap = cu30Var.b;
            if (z) {
                treeMap.put((Integer) entry.getKey(), (b140) entry.getValue());
            } else {
                treeMap.put((Integer) entry.getKey(), ((b140) entry.getValue()).i());
            }
        }
        return cu30Var;
    }

    @Override // java.lang.Iterable
    public final Iterator iterator() {
        return new ps3(this);
    }

    @Override // defpackage.b140
    public final Boolean k() {
        return Boolean.TRUE;
    }

    @Override // defpackage.xx30
    public final b140 l(String str) {
        b140 b140Var;
        if ("length".equals(str)) {
            return new ow30(Double.valueOf(q()));
        }
        return (!t(str) || (b140Var = (b140) this.c.get(str)) == null) ? b140.p1 : b140Var;
    }

    public final b140 n(int i) {
        b140 b140Var;
        if (i < q()) {
            return (!x(i) || (b140Var = (b140) this.b.get(Integer.valueOf(i))) == null) ? b140.p1 : b140Var;
        }
        wg3.m("Attempting to get element outside of current array");
        return null;
    }

    public final void p(b140 b140Var) {
        v(q(), b140Var);
    }

    public final int q() {
        TreeMap treeMap = this.b;
        if (treeMap.isEmpty()) {
            return 0;
        }
        return ((Integer) treeMap.lastKey()).intValue() + 1;
    }

    public final String r(String str) {
        if (str == null) {
            str = "";
        }
        StringBuilder sb = new StringBuilder();
        if (!this.b.isEmpty()) {
            for (int i = 0; i < q(); i++) {
                b140 b140VarN = n(i);
                sb.append(str);
                if (!(b140VarN instanceof g540) && !(b140VarN instanceof c040)) {
                    sb.append(b140VarN.d());
                }
            }
            sb.delete(0, str.length());
        }
        return sb.toString();
    }

    public final void s(int i) {
        TreeMap treeMap = this.b;
        int iIntValue = ((Integer) treeMap.lastKey()).intValue();
        if (i > iIntValue || i < 0) {
            return;
        }
        treeMap.remove(Integer.valueOf(i));
        if (i == iIntValue) {
            int i2 = i - 1;
            if (treeMap.containsKey(Integer.valueOf(i2)) || i2 < 0) {
                return;
            }
            treeMap.put(Integer.valueOf(i2), b140.p1);
            return;
        }
        while (true) {
            i++;
            if (i > ((Integer) treeMap.lastKey()).intValue()) {
                return;
            }
            b140 b140Var = (b140) treeMap.get(Integer.valueOf(i));
            if (b140Var != null) {
                treeMap.put(Integer.valueOf(i - 1), b140Var);
                treeMap.remove(Integer.valueOf(i));
            }
        }
    }

    @Override // defpackage.xx30
    public final boolean t(String str) {
        return "length".equals(str) || this.c.containsKey(str);
    }

    public final String toString() {
        return r(",");
    }

    @Override // defpackage.xx30
    public final void u(String str, b140 b140Var) {
        TreeMap treeMap = this.c;
        if (b140Var == null) {
            treeMap.remove(str);
        } else {
            treeMap.put(str, b140Var);
        }
    }

    public final void v(int i, b140 b140Var) {
        if (i > 32468) {
            k530.f("Array too large");
            return;
        }
        if (i < 0) {
            wg3.m(fbu.f(i, "Out of bounds index: "));
            return;
        }
        TreeMap treeMap = this.b;
        if (b140Var == null) {
            treeMap.remove(Integer.valueOf(i));
        } else {
            treeMap.put(Integer.valueOf(i), b140Var);
        }
    }

    public final boolean x(int i) {
        if (i >= 0) {
            TreeMap treeMap = this.b;
            if (i <= ((Integer) treeMap.lastKey()).intValue()) {
                return treeMap.containsKey(Integer.valueOf(i));
            }
        }
        wg3.m(fbu.f(i, "Out of bounds index: "));
        return false;
    }

    public final Iterator y() {
        return this.b.keySet().iterator();
    }

    public final ArrayList z() {
        ArrayList arrayList = new ArrayList(q());
        for (int i = 0; i < q(); i++) {
            arrayList.add(n(i));
        }
        return arrayList;
    }

    public cu30() {
        this.b = new TreeMap();
        this.c = new TreeMap();
    }

    public cu30(b140... b140VarArr) {
        this(Arrays.asList(b140VarArr));
    }
}
