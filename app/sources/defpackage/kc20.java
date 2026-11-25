package defpackage;

import java.util.List;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class kc20 extends lc20 {
    public final v2y n;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kc20(cw3 cw3Var, lc20 lc20Var, int i, zg1 zg1Var, ckl cklVar, vmh vmhVar, boolean z, boolean z2, boolean z3, vmh vmhVar2, ysw yswVar, Function0 function0) {
        super(cw3Var, lc20Var, i, zg1Var, cklVar, vmhVar, z, z2, z3, vmhVar2, yswVar);
        zg1Var.getClass();
        cklVar.getClass();
        vmhVar.getClass();
        yswVar.getClass();
        this.n = myh.b(function0);
    }

    @Override // defpackage.lc20
    public final lc20 r0(t4e t4eVar, ckl cklVar, int i) {
        cklVar.getClass();
        zg1 annotations = getAnnotations();
        annotations.getClass();
        vmh type = getType();
        type.getClass();
        return new kc20(t4eVar, null, i, annotations, cklVar, type, t0(), this.j, this.k, this.l, ysw.P0, new xa10(this, (byte) 1));
    }

    public final List z0() {
        return (List) this.n.getValue();
    }
}
