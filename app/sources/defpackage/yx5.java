package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class yx5 implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ yx5(int i, n0d n0dVar) {
        this.b = (byte) 1;
        this.c = i;
        this.d = n0dVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        boolean z = true;
        z = true;
        int i = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                fy5 fy5Var = (fy5) obj;
                z64 z64Var = new z64(fy5Var, (byte) 10);
                b6x b6xVar = fy5Var.d;
                b6xVar.I4(z64Var);
                b6xVar.I4(new cs(fy5Var, i, z ? (byte) 1 : (byte) 0));
                return Unit.a;
            case 1:
                n0d n0dVar = (n0d) obj;
                if (i <= 0 && !(n0dVar instanceof l0d)) {
                    z = false;
                }
                return Boolean.valueOf(z);
            case 2:
                muk mukVar = (muk) obj;
                mukVar.g.invoke(Long.valueOf(mukVar.e.b), Integer.valueOf(i));
                return Unit.a;
            default:
                return Integer.valueOf(((bev) obj).f.b.d(i));
        }
    }

    public /* synthetic */ yx5(Object obj, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
    }
}
