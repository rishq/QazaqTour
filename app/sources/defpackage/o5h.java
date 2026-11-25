package defpackage;

import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.reflect.KTypeProjection;

/* JADX INFO: loaded from: classes6.dex */
public final class o5h implements Function0 {
    public final /* synthetic */ byte b;
    public final r5h c;

    public /* synthetic */ o5h(r5h r5hVar, byte b) {
        this.b = b;
        this.c = r5hVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        r5h r5hVar = this.c;
        switch (b) {
            case 0:
                ceh cehVarB = tos.a.b(wra.class);
                mgh mghVar = KTypeProjection.c;
                p3 p3VarT = e78.t(r5hVar.d, null, 7);
                mghVar.getClass();
                return e78.t(cehVarB, a.c(mgh.a(p3VarT)), 6);
            default:
                return new p5h(r5hVar);
        }
    }
}
