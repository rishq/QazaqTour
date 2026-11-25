package defpackage;

import java.time.Month;
import java.util.ArrayList;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: loaded from: classes3.dex */
public final class y5 implements Function0 {
    public final /* synthetic */ byte b;
    public final int c;
    public final Object d;
    public final Object e;

    public /* synthetic */ y5(Object obj, int i, Object obj2, byte b) {
        this.b = b;
        this.d = obj;
        this.c = i;
        this.e = obj2;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        int i = this.c;
        Object obj = this.d;
        Object obj2 = this.e;
        switch (b) {
            case 0:
                keh kehVar = (keh) obj;
                a6 a6Var = (a6) ((ArrayList) obj2).get(i);
                kehVar.getClass();
                rg1 rg1VarP = ((a6Var.c == null) || (kehVar.P() == rg1.TYPE_PARAMETER_BOUNDS)) ? kehVar.P() : rg1.TYPE_USE;
                d7h d7hVar = a6Var.b;
                if (d7hVar != null) {
                    return (i5h) d7hVar.a.get(rg1VarP);
                }
                return null;
            case 1:
                yff yffVar = (yff) obj2;
                ((a4e) obj).invoke(new u9f(yffVar.a), yffVar.c, hff.GuideIndex, Integer.valueOf(i));
                return Unit.a;
            case 2:
                vff vffVar = (vff) obj2;
                ((c4e) obj).invoke(new u9f(vffVar.a), vffVar.c, hff.GuideIndexPreview, Integer.valueOf(i), null);
                return Unit.a;
            case 3:
                c5s c5sVar = (c5s) obj2;
                ((q31) obj).invoke(Long.valueOf(c5sVar.b), Integer.valueOf(i), c5sVar.e);
                return Unit.a;
            case 4:
                ((Function2) obj).invoke((n6z) obj2, Integer.valueOf(i));
                return Unit.a;
            case 5:
                ((Function2) obj).invoke(Integer.valueOf(i), (l7v) obj2);
                return Unit.a;
            default:
                ((Function1) obj2).invoke(new euy((Month) obj, i));
                return Unit.a;
        }
    }

    public /* synthetic */ y5(Object obj, Object obj2, int i, byte b) {
        this.b = b;
        this.d = obj;
        this.e = obj2;
        this.c = i;
    }
}
