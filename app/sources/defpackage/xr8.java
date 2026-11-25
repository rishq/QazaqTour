package defpackage;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class xr8 extends xez {
    public final boolean A;
    public final boolean B;
    public final boolean C;
    public final boolean D;
    public final SparseArray E;
    public final SparseBooleanArray F;
    public final boolean x;
    public final boolean y;
    public final boolean z;

    public xr8(yr8 yr8Var) {
        c(yr8Var);
        this.x = yr8Var.x;
        this.y = yr8Var.y;
        this.z = yr8Var.z;
        this.A = yr8Var.A;
        this.B = yr8Var.B;
        this.C = yr8Var.C;
        this.D = yr8Var.D;
        SparseArray sparseArray = yr8Var.E;
        SparseArray sparseArray2 = new SparseArray();
        for (int i = 0; i < sparseArray.size(); i++) {
            sparseArray2.put(sparseArray.keyAt(i), new HashMap((Map) sparseArray.valueAt(i)));
        }
        this.E = sparseArray2;
        this.F = yr8Var.F.clone();
    }

    @Override // defpackage.xez
    public final yez a() {
        return new yr8(this);
    }

    @Override // defpackage.xez
    public final xez b(int i) {
        super.b(i);
        return this;
    }

    @Override // defpackage.xez
    public final xez d() {
        this.u = -3;
        return this;
    }

    @Override // defpackage.xez
    public final xez e(vez vezVar) {
        super.e(vezVar);
        return this;
    }

    @Override // defpackage.xez
    public final xez f() {
        super.f();
        return this;
    }

    @Override // defpackage.xez
    public final xez g(String[] strArr) {
        super.g(strArr);
        return this;
    }

    @Override // defpackage.xez
    public final xez h() {
        this.s = false;
        return this;
    }

    @Override // defpackage.xez
    public final xez i(int i, boolean z) {
        super.i(i, z);
        return this;
    }

    public final void j(Set set) {
        this.w.clear();
        this.w.addAll(set);
    }

    public xr8() {
        this.E = new SparseArray();
        this.F = new SparseBooleanArray();
        this.x = true;
        this.y = true;
        this.z = true;
        this.A = true;
        this.B = true;
        this.C = true;
        this.D = true;
    }
}
