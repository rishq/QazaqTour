package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class an9 implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ bpy c;

    public /* synthetic */ an9(bpy bpyVar) {
        this.b = (byte) 0;
        this.c = bpyVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        bpy bpyVar = this.c;
        switch (b) {
            case 0:
                rk5 rk5Var = (rk5) obj;
                int iIntValue = ((Integer) obj2).intValue();
                wce wceVar = (wce) rk5Var;
                if (wceVar.t0(1 & iIntValue, (iIntValue & 3) != 2)) {
                    vlf vlfVar = vlf.u;
                    mx8 mx8Var = zfx.a;
                    vlfVar.I(this.c, null, null, l29.d, uiy.Size200, 0, 0, null, null, null, wceVar, 24576, 0, 998);
                } else {
                    wceVar.w0();
                }
                break;
            case 1:
                ((Integer) obj2).getClass();
                l3j.e(bpyVar, (rk5) obj, p45.i0(1));
                break;
            case 2:
                ((Integer) obj2).getClass();
                dl5.q(bpyVar, (rk5) obj, p45.i0(1));
                break;
            case 3:
                ((Integer) obj2).getClass();
                gfj.L(bpyVar, (rk5) obj, p45.i0(1));
                break;
            default:
                ((Integer) obj2).getClass();
                j0x.a(bpyVar, (rk5) obj, p45.i0(49));
                break;
        }
        return Unit.a;
    }

    public /* synthetic */ an9(bpy bpyVar, int i, byte b) {
        this.b = b;
        this.c = bpyVar;
    }
}
