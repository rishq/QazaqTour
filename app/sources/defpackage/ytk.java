package defpackage;

import kotlin.jvm.functions.Function0;

/* JADX INFO: loaded from: classes6.dex */
public final class ytk implements Function0 {
    public final /* synthetic */ byte b;
    public final cuk c;
    public final emr d;
    public final z79 e;

    public /* synthetic */ ytk(cuk cukVar, emr emrVar, z79 z79Var, byte b) {
        this.b = b;
        this.c = cukVar;
        this.d = emrVar;
        this.e = z79Var;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        z79 z79Var = this.e;
        emr emrVar = this.d;
        cuk cukVar = this.c;
        switch (b) {
            case 0:
                fcj fcjVar = ((b79) cukVar.a.a).a;
                ytk ytkVar = new ytk(cukVar, emrVar, z79Var, (byte) 2);
                fcjVar.getClass();
                return new acj(fcjVar, ytkVar);
            case 1:
                fcj fcjVar2 = ((b79) cukVar.a.a).a;
                ytk ytkVar2 = new ytk(cukVar, emrVar, z79Var, (byte) 3);
                fcjVar2.getClass();
                return new acj(fcjVar2, ytkVar2);
            case 2:
                iu iuVar = cukVar.a;
                b1 b1VarA = cukVar.a((eh8) iuVar.c);
                b1VarA.getClass();
                zf1 zf1Var = ((b79) iuVar.a).e;
                vmh returnType = z79Var.getReturnType();
                returnType.getClass();
                return (z66) zf1Var.s(b1VarA, emrVar, returnType);
            default:
                iu iuVar2 = cukVar.a;
                b1 b1VarA2 = cukVar.a((eh8) iuVar2.c);
                b1VarA2.getClass();
                zf1 zf1Var2 = ((b79) iuVar2.a).e;
                vmh returnType2 = z79Var.getReturnType();
                returnType2.getClass();
                return (z66) zf1Var2.r(b1VarA2, emrVar, returnType2);
        }
    }
}
