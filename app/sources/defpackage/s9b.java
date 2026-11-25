package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class s9b implements Function2 {
    public final /* synthetic */ byte b = 1;
    public final /* synthetic */ bpy c;
    public final /* synthetic */ Function0 d;

    public /* synthetic */ s9b(bpy bpyVar, Function0 function0) {
        this.c = bpyVar;
        this.d = function0;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.b) {
            case 0:
                ((Integer) obj2).getClass();
                kf60.f(this.c, this.d, (rk5) obj, p45.i0(1));
                break;
            default:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    jy9 jy9Var = jy9.r;
                    bpy bpyVar = this.c;
                    jy9Var.E(bpyVar, bpyVar, this.d, null, null, false, false, null, null, 0, 0, wceVar, 0, 4088);
                } else {
                    wceVar.w0();
                }
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ s9b(bpy bpyVar, Function0 function0, int i) {
        this.c = bpyVar;
        this.d = function0;
    }
}
