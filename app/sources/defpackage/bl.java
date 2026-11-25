package defpackage;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class bl implements Function2 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ jk8 c;
    public final /* synthetic */ e1i d;
    public final /* synthetic */ int e;

    public /* synthetic */ bl(jk8 jk8Var, e1i e1iVar, int i, byte b) {
        this.b = b;
        this.c = jk8Var;
        this.d = e1iVar;
        this.e = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.b;
        int i = this.e;
        e1i e1iVar = this.d;
        jk8 jk8Var = this.c;
        rk5 rk5Var = (rk5) obj;
        ((Integer) obj2).getClass();
        switch (b) {
            case 0:
                wv7.I(jk8Var, e1iVar, rk5Var, p45.i0(i | 1));
                break;
            default:
                wv7.H(jk8Var, e1iVar, rk5Var, p45.i0(i | 1));
                break;
        }
        return Unit.a;
    }
}
