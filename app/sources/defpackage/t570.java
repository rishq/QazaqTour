package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class t570 extends sl40 {
    public static final /* synthetic */ int t = 0;
    public final boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;
    public final boolean q;
    public final SparseArray r;
    public final SparseBooleanArray s;

    static {
        new t570(new s570());
        int i = vi50.a;
        Integer.toString(1000, 36);
        Integer.toString(1001, 36);
        Integer.toString(1002, 36);
        Integer.toString(1003, 36);
        Integer.toString(1004, 36);
        Integer.toString(1005, 36);
        Integer.toString(1006, 36);
        Integer.toString(1007, 36);
        Integer.toString(1008, 36);
        Integer.toString(1009, 36);
        Integer.toString(1010, 36);
        Integer.toString(1011, 36);
        Integer.toString(1012, 36);
        Integer.toString(1013, 36);
        Integer.toString(1014, 36);
        Integer.toString(1015, 36);
        Integer.toString(1016, 36);
        Integer.toString(1017, 36);
        Integer.toString(1018, 36);
    }

    public t570(s570 s570Var) {
        super(s570Var);
        this.k = s570Var.k;
        this.l = s570Var.l;
        this.m = s570Var.m;
        this.n = s570Var.n;
        this.o = s570Var.o;
        this.p = s570Var.p;
        this.q = s570Var.q;
        this.r = s570Var.r;
        this.s = s570Var.s;
    }

    @Override // defpackage.sl40
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && t570.class == obj.getClass()) {
            t570 t570Var = (t570) obj;
            if (super.equals(t570Var) && this.k == t570Var.k && this.l == t570Var.l && this.m == t570Var.m && this.n == t570Var.n && this.o == t570Var.o && this.p == t570Var.p && this.q == t570Var.q) {
                SparseBooleanArray sparseBooleanArray = t570Var.s;
                SparseBooleanArray sparseBooleanArray2 = this.s;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i = 0; i < size; i++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = t570Var.r;
                    SparseArray sparseArray2 = this.r;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i2 = 0; i2 < size2; i2++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i2));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i2);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        e570 e570Var = (e570) entry.getKey();
                                        if (map2.containsKey(e570Var)) {
                                            Object value = entry.getValue();
                                            Object obj2 = map2.get(e570Var);
                                            int i3 = vi50.a;
                                            if (!Objects.equals(value, obj2)) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // defpackage.sl40
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.k ? 1 : 0)) * 961) + (this.l ? 1 : 0)) * 961) + (this.m ? 1 : 0)) * 28629151) + (this.n ? 1 : 0)) * 31) + (this.o ? 1 : 0)) * 31) + (this.p ? 1 : 0)) * 961) + (this.q ? 1 : 0)) * 31;
    }
}
