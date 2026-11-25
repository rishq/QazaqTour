package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class gip implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jip c;
    public final /* synthetic */ nip d;

    public /* synthetic */ gip(jip jipVar, nip nipVar, int i, byte b) {
        this.b = b;
        this.c = jipVar;
        this.d = nipVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        nip nipVar = this.d;
        jip jipVar = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                jipVar.g(nipVar, rk5Var, p45.i0(57));
                break;
            default:
                jipVar.e(nipVar, rk5Var, p45.i0(57));
                break;
        }
        return Unit.a;
    }
}
