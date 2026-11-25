package defpackage;

import com.alltrails.alltrails.ui.navigator.a;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class sdm extends lwx implements Function2 {
    public final /* synthetic */ byte h = 0;
    public boolean i;
    public final /* synthetic */ a j;
    public /* synthetic */ boolean k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdm(a aVar, boolean z, Continuation continuation) {
        super(2, continuation);
        this.j = aVar;
        this.k = z;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        a aVar = this.j;
        switch (b) {
            case 0:
                sdm sdmVar = new sdm(aVar, continuation);
                sdmVar.k = ((Boolean) obj).booleanValue();
                return sdmVar;
            default:
                return new sdm(aVar, this.k, continuation);
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                Boolean bool = (Boolean) obj;
                bool.booleanValue();
                return ((sdm) create(bool, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((sdm) create((to6) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00bb  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        List listF;
        b40 map;
        wq10 user;
        b40 map2;
        byte b = this.h;
        a aVar = this.j;
        switch (b) {
            case 0:
                pcz pczVar = aVar.k;
                spu spuVar = aVar.B;
                jv20 jv20Var = aVar.h;
                boolean z = this.k;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z2 = this.i;
                if (!z2) {
                    hzg.W(obj);
                    if (pczVar.W.isRecording()) {
                        b40 b40Var = pczVar.Q;
                        listF = b40Var != null ? a5i.f(b40Var) : null;
                        if (listF == null) {
                            listF = y9a.b;
                        }
                    } else if (z) {
                        ws10 ws10Var = aVar.s.a.k;
                        ws10Var.getClass();
                        bf20 bf20Var = aVar.U1;
                        if (bf20Var == null || (map = bf20Var.getMap()) == null || (user = map.getUser()) == null || ws10Var.p() != user.getRemoteId()) {
                            listF = y9a.b;
                        } else {
                            bf20 bf20Var2 = aVar.U1;
                            listF = (bf20Var2 == null || (map2 = bf20Var2.getMap()) == null) ? null : a5i.f(map2);
                            if (listF == null) {
                                listF = y9a.b;
                            }
                        }
                    } else {
                        listF = y9a.b;
                    }
                    this.k = z;
                    this.i = true;
                    if (jv20Var.j(listF, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z2) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (!jv20Var.F3().b.isEmpty()) {
                    spuVar.getClass();
                    if (((LinkedHashMap) spuVar.b.c).containsKey("waypointRemoteId")) {
                        spuVar.getClass();
                        Long l = (Long) spuVar.b.h("waypointRemoteId");
                        d50 d50Var = l != null ? new d50(l.longValue()) : null;
                        if (d50Var != null) {
                            h50 h50VarN1 = jv20Var.n1(d50Var.a);
                            if (h50VarN1 != null) {
                                aVar.P(h50VarN1, aVar.Q6(h50VarN1), false);
                                aVar.B6(new dzl(h50VarN1));
                                aVar.L6(new ltm(h50VarN1.k.b));
                            }
                            spuVar.b("waypointRemoteId");
                        }
                    }
                }
                return Unit.a;
            default:
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    yif yifVar = aVar.t;
                    ree reeVar = ree.b;
                    this.i = true;
                    obj = ((zif) yifVar).b(reeVar, this);
                    if (obj == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                if (((Boolean) obj).booleanValue()) {
                    ljo ljoVar = aVar.V;
                    ljoVar.e.setValue(ljoVar, ljo.f[0], Boolean.valueOf(this.k));
                }
                return Unit.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sdm(a aVar, Continuation continuation) {
        super(2, continuation);
        this.j = aVar;
    }
}
