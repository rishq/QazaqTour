package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class knf extends w86 {
    public w86[] u0 = new w86[4];
    public int v0 = 0;

    public final void W(w86 w86Var) {
        if (w86Var == this || w86Var == null) {
            return;
        }
        int i = this.v0 + 1;
        w86[] w86VarArr = this.u0;
        if (i > w86VarArr.length) {
            w86VarArr = (w86[]) Arrays.copyOf(w86VarArr, w86VarArr.length * 2);
            this.u0 = w86VarArr;
        }
        int i2 = this.v0;
        w86VarArr[i2] = w86Var;
        this.v0 = i2 + 1;
    }

    public final void X(int i, q230 q230Var, ArrayList arrayList) {
        for (int i2 = 0; i2 < this.v0; i2++) {
            q230Var.a(this.u0[i2]);
        }
        for (int i3 = 0; i3 < this.v0; i3++) {
            p9q.A(this.u0[i3], i, arrayList, q230Var);
        }
    }

    @Override // defpackage.w86
    public void h(w86 w86Var, HashMap map) {
        super.h(w86Var, map);
        knf knfVar = (knf) w86Var;
        this.v0 = 0;
        int i = knfVar.v0;
        for (int i2 = 0; i2 < i; i2++) {
            W((w86) map.get(knfVar.u0[i2]));
        }
    }
}
