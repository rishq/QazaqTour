package defpackage;

import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class jsu extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ osu j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jsu(byte b, osu osuVar, Continuation continuation) {
        super(2, continuation);
        this.h = b;
        this.j = osuVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        osu osuVar = this.j;
        switch (b) {
            case 0:
                jsu jsuVar = new jsu((byte) 0, osuVar, continuation);
                jsuVar.i = obj;
                return jsuVar;
            default:
                jsu jsuVar2 = new jsu((byte) 1, osuVar, continuation);
                jsuVar2.i = obj;
                return jsuVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((jsu) create((List) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((jsu) create((Pair) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        byte b = this.h;
        osu osuVar = this.j;
        Object obj2 = this.i;
        switch (b) {
            case 0:
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                osuVar.o.l((List) obj2);
                break;
            default:
                Pair pair = (Pair) obj2;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                csu csuVar = (csu) pair.b;
                kru kruVar = (kru) pair.c;
                unm unmVar = osuVar.n;
                unmVar.getClass();
                csuVar.getClass();
                if (((uo9) unmVar.d) != null && csuVar.b() != ((uo9) unmVar.d)) {
                    unmVar.L0(csuVar);
                }
                osuVar.c.I4(new qks(osuVar, csuVar, kruVar, (byte) 10));
                break;
        }
        return Unit.a;
    }
}
