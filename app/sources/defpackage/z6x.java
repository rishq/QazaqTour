package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class z6x implements Function0 {
    public final /* synthetic */ byte b;
    public final a7x c;

    public /* synthetic */ z6x(a7x a7xVar, byte b) {
        this.b = b;
        this.c = a7xVar;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        a7x a7xVar = this.c;
        switch (b) {
            case 0:
                n79 n79Var = a7xVar.b;
                return iz4.j(c0f.w(n79Var), c0f.x(n79Var));
            default:
                return a7xVar.c ? iz4.k(c0f.v(a7xVar.b)) : y9a.b;
        }
    }
}
