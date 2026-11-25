package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.Map;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class yr8 extends yez {
    public static final yr8 G = new yr8(new xr8());
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final SparseArray E;
    public final SparseBooleanArray F;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    static {
        cy3.p(1000, 1001, 1002, 1003, 1004);
        cy3.p(1005, 1006, 1007, 1008, 1009);
        cy3.p(1010, 1011, 1012, 1013, 1014);
        va20.L(1015);
        va20.L(1016);
        va20.L(1017);
        va20.L(1018);
    }

    public yr8(xr8 xr8Var) {
        super(xr8Var);
        this.x = xr8Var.x;
        this.y = xr8Var.y;
        this.z = xr8Var.z;
        this.A = xr8Var.A;
        this.B = xr8Var.B;
        this.C = xr8Var.C;
        this.D = xr8Var.D;
        this.E = xr8Var.E;
        this.F = xr8Var.F;
    }

    @Override // defpackage.yez
    public final xez a() {
        return new xr8(this);
    }

    @Override // defpackage.yez
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && yr8.class == obj.getClass()) {
            yr8 yr8Var = (yr8) obj;
            if (super.equals(yr8Var) && this.x == yr8Var.x && this.y == yr8Var.y && this.z == yr8Var.z && this.A == yr8Var.A && this.B == yr8Var.B && this.C == yr8Var.C && this.D == yr8Var.D) {
                SparseBooleanArray sparseBooleanArray = yr8Var.F;
                SparseBooleanArray sparseBooleanArray2 = this.F;
                int size = sparseBooleanArray2.size();
                if (sparseBooleanArray.size() == size) {
                    for (int i = 0; i < size; i++) {
                        if (sparseBooleanArray.indexOfKey(sparseBooleanArray2.keyAt(i)) >= 0) {
                        }
                    }
                    SparseArray sparseArray = yr8Var.E;
                    SparseArray sparseArray2 = this.E;
                    int size2 = sparseArray2.size();
                    if (sparseArray.size() == size2) {
                        for (int i2 = 0; i2 < size2; i2++) {
                            int iIndexOfKey = sparseArray.indexOfKey(sparseArray2.keyAt(i2));
                            if (iIndexOfKey >= 0) {
                                Map map = (Map) sparseArray2.valueAt(i2);
                                Map map2 = (Map) sparseArray.valueAt(iIndexOfKey);
                                if (map2.size() == map.size()) {
                                    for (Map.Entry entry : map.entrySet()) {
                                        hbz hbzVar = (hbz) entry.getKey();
                                        if (!map2.containsKey(hbzVar) || !Objects.equals(entry.getValue(), map2.get(hbzVar))) {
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

    @Override // defpackage.yez
    public final int hashCode() {
        return (((((((((((((((super.hashCode() + 31) * 31) + (this.x ? 1 : 0)) * 961) + (this.y ? 1 : 0)) * 961) + (this.z ? 1 : 0)) * 28629151) + (this.A ? 1 : 0)) * 31) + (this.B ? 1 : 0)) * 31) + (this.C ? 1 : 0)) * 961) + (this.D ? 1 : 0)) * 31;
    }
}
