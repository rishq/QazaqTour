package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class gh9 implements Function2 {
    public final /* synthetic */ byte b = 0;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ bpy d;
    public final /* synthetic */ Function0 e;

    public /* synthetic */ gh9(bpy bpyVar, Function0 function0, boolean z) {
        this.d = bpyVar;
        this.e = function0;
        this.c = z;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        l7l l7lVar = l7l.b;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(iIntValue & 1, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    o7l o7lVarE = phw.e(l7lVar, 1.0f);
                    bpy bpyVar = this.d;
                    jy9Var.E(bpyVar, bpyVar, this.e, o7lVarE, null, false, this.c, null, null, 0, 0, wceVar, 3072, 4016);
                } else {
                    wceVar.w0();
                }
                break;
            default:
                rk5 rk5Var2 = (rk5) obj;
                int iIntValue2 = ((Integer) obj2).intValue();
                wce wceVar2 = (wce) rk5Var2;
                if (wceVar2.t0(iIntValue2 & 1, (iIntValue2 & 3) != 2)) {
                    jy9 jy9Var2 = jy9.r;
                    boolean z = !this.c;
                    o7l o7lVarE2 = phw.e(l7lVar, 1.0f);
                    bpy bpyVar2 = this.d;
                    jy9Var2.B(bpyVar2, bpyVar2, this.e, o7lVarE2, null, z, false, null, 0, 0, wceVar2, 3072, 4048);
                } else {
                    wceVar2.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ gh9(boolean z, bpy bpyVar, Function0 function0) {
        this.c = z;
        this.d = bpyVar;
        this.e = function0;
    }
}
