package defpackage;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rig extends i410 {
    public final t310[] b;
    public final c410[] c;
    public final boolean d;

    public rig(t310[] t310VarArr, c410[] c410VarArr, boolean z) {
        t310VarArr.getClass();
        c410VarArr.getClass();
        this.b = t310VarArr;
        this.c = c410VarArr;
        this.d = z;
    }

    @Override // defpackage.i410
    public final boolean b() {
        return this.d;
    }

    @Override // defpackage.i410
    public final c410 d(vmh vmhVar) {
        vmhVar.getClass();
        do4 do4VarC = vmhVar.c0().C();
        t310 t310Var = do4VarC instanceof t310 ? (t310) do4VarC : null;
        if (t310Var != null) {
            int index = t310Var.getIndex();
            t310[] t310VarArr = this.b;
            if (index < t310VarArr.length && Intrinsics.f(t310VarArr[index].f(), t310Var.f())) {
                return this.c[index];
            }
        }
        return null;
    }

    @Override // defpackage.i410
    public final boolean e() {
        return this.c.length == 0;
    }
}
