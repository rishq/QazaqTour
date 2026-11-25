package defpackage;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class mj9 extends unh implements Function2 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ int i;
    public final /* synthetic */ Object j;
    public final /* synthetic */ Object k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ b4e m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ mj9(Object obj, Object obj2, Object obj3, b4e b4eVar, int i, byte b) {
        super(2);
        this.h = b;
        this.j = obj;
        this.k = obj2;
        this.l = obj3;
        this.m = b4eVar;
        this.i = i;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        byte b = this.h;
        Object obj3 = this.l;
        int i = this.i;
        b4e b4eVar = this.m;
        Object obj4 = this.k;
        Object obj5 = this.j;
        switch (b) {
            case 0:
                ((Number) obj2).intValue();
                wv7.i((String) obj5, (Long) obj4, (Long) obj3, (Function2) b4eVar, (rk5) obj, i | 1);
                break;
            case 1:
                ((Number) obj2).intValue();
                ((npj) obj5).d(i | 1, (rk5) obj, (List) obj4, (Function0) obj3, (Function1) b4eVar);
                break;
            default:
                ((Number) obj2).intValue();
                Object obj6 = this.l;
                f6j.a((Boolean) obj5, (Boolean) obj4, obj6, (y3e) b4eVar, (rk5) obj, i | 1);
                break;
        }
        return Unit.a;
    }
}
