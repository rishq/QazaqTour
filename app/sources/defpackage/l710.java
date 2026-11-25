package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class l710 implements Function1 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ n710 c;

    public /* synthetic */ l710(n710 n710Var, byte b) {
        this.b = b;
        this.c = n710Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        byte b = this.b;
        Object[] objArr = 0;
        n710 n710Var = this.c;
        switch (b) {
            case 0:
                v710 v710Var = (v710) obj;
                v710Var.getClass();
                return ((ll00) n710Var.b).a(n710Var.e, n710Var.f, v710Var);
            case 1:
                List list = (List) obj;
                n710Var.h.invoke();
                lqw lqwVar = n710Var.c;
                list.getClass();
                lqwVar.invoke(list);
                return Unit.a;
            case 2:
                v710 v710Var2 = (v710) obj;
                v710Var2.getClass();
                return ((ll00) n710Var.b).a(n710Var.e, n710Var.f, v710Var2);
            case 3:
                List list2 = (List) obj;
                n710Var.d.y0(0);
                lqw lqwVar2 = n710Var.c;
                list2.getClass();
                lqwVar2.invoke(list2);
                return Unit.a;
            case 4:
                Integer num = (Integer) obj;
                num.getClass();
                return Boolean.valueOf(num.intValue() <= (n710Var.e / 30) + 1);
            case 5:
                Pair pair = (Pair) obj;
                pair.getClass();
                return new rew(new kty(pair, n710Var, (byte) 6), objArr == true ? 1 : 0);
            case 6:
                Pair pair2 = (Pair) obj;
                pair2.getClass();
                return ((ll00) n710Var.b).a(n710Var.e, n710Var.f, (v710) pair2.c);
            default:
                List list3 = (List) obj;
                lqw lqwVar3 = n710Var.c;
                list3.getClass();
                lqwVar3.invoke(list3);
                return Unit.a;
        }
    }
}
