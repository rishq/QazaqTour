package defpackage;

import java.util.Set;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class qqg extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public /* synthetic */ Object i;
    public final /* synthetic */ uqg j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ qqg(uqg uqgVar, Continuation continuation, byte b) {
        super(2, continuation);
        this.h = b;
        this.j = uqgVar;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        uqg uqgVar = this.j;
        switch (b) {
            case 0:
                qqg qqgVar = new qqg(uqgVar, continuation, (byte) 0);
                qqgVar.i = obj;
                return qqgVar;
            default:
                qqg qqgVar2 = new qqg(uqgVar, continuation, (byte) 1);
                qqgVar2.i = obj;
                return qqgVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        switch (this.h) {
            case 0:
                return ((qqg) create((Set) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
            default:
                return ((qqg) create((prg) obj, (Continuation) obj2)).invokeSuspend(Unit.a);
        }
    }

    /* JADX WARN: Code duplicated, block: B:46:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:48:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:50:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:52:0x0104  */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Exception {
        ge0 ge0Var;
        ie0 ie0Var;
        Boolean bool;
        switch (this.h) {
            case 0:
                Set set = (Set) this.i;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                this.j.K6(new ow(set, (byte) 3));
                return Unit.a;
            default:
                uqg uqgVar = this.j;
                spu spuVar = uqgVar.c;
                prg prgVar = (prg) this.i;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                hzg.W(obj);
                irg irgVar = prgVar.p;
                if (irgVar != null) {
                    if (!(irgVar instanceof hrg)) {
                        if (irgVar instanceof grg) {
                            ps00 ps00Var = uqgVar.r;
                            grg grgVar = (grg) irgVar;
                            ps00Var.getClass();
                            int i = nog.a[((bpg) ps00Var.b).ordinal()];
                            if (i == 1) {
                                ge0Var = ge0.ForYouPage;
                            } else if (i != 2) {
                                ge0Var = i != 5 ? ge0.Unknown : ge0.ActivityPage;
                            } else {
                                ge0Var = ge0.Deeplink;
                            }
                            ge0 ge0Var2 = ge0Var;
                            ofy ofyVar = (ofy) ps00Var.c;
                            caz cazVar = (caz) ps00Var.e;
                            ofyVar.f(cazVar);
                            try {
                                laz lazVar = new laz(ofyVar, cazVar);
                                String strValueOf = String.valueOf(grgVar.a);
                                String str = grgVar.b;
                                String str2 = grgVar.c;
                                long j = grgVar.g;
                                long j2 = grgVar.h;
                                boolean z = grgVar.e;
                                int i2 = nog.b[grgVar.i.ordinal()];
                                if (i2 == 1) {
                                    ie0Var = ie0.Completed;
                                } else if (i2 != 2) {
                                    if (i2 != 3 && i2 != 4) {
                                        throw new NoWhenBranchMatchedException();
                                    }
                                    ie0Var = ie0.NotJoined;
                                } else {
                                    ie0Var = ie0.Joined;
                                }
                                lazVar.a(new tz0(new of4(j2, strValueOf, str2, j, str, z, ge0Var2, ie0Var)));
                                ofyVar.c(cazVar);
                                spuVar.getClass();
                                Boolean bool2 = (Boolean) spuVar.b.h("auto_join_challenge");
                                if (bool2 != null ? bool2.booleanValue() : false) {
                                    grg grgVar2 = (grg) irgVar;
                                    if (grgVar2.f) {
                                        ln1.f0(a930.G(uqgVar), null, null, new sqg(uqgVar, grgVar2.a, null, (byte) 0), 3);
                                    } else {
                                        spuVar.getClass();
                                        bool = (Boolean) spuVar.b.h("show_challenge_achievement_share");
                                        if (bool != null ? bool.booleanValue() : false) {
                                            spuVar.c(Boolean.FALSE, "show_challenge_achievement_share");
                                            if (((grg) irgVar).e) {
                                                uqgVar.C6();
                                            }
                                        }
                                    }
                                } else {
                                    spuVar.getClass();
                                    bool = (Boolean) spuVar.b.h("show_challenge_achievement_share");
                                    if (bool != null ? bool.booleanValue() : false) {
                                        spuVar.c(Boolean.FALSE, "show_challenge_achievement_share");
                                        if (((grg) irgVar).e) {
                                            uqgVar.C6();
                                        }
                                    }
                                }
                            } catch (Exception e) {
                                ofyVar.e(cazVar);
                                throw e;
                            }
                        }
                    }
                    return Unit.a;
                }
                k530.a();
                return null;
        }
    }
}
