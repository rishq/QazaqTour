package defpackage;

import com.qazaqtour.invalid.localmunity.feed.singlepost.SingleCommunityFeedPostFragment;
import com.qazaqtour.invalid.localmunity.service.feed.models.a;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class sdw extends lwx implements Function2 {
    public final /* synthetic */ byte h;
    public boolean i;
    public /* synthetic */ Object j;
    public final /* synthetic */ SingleCommunityFeedPostFragment k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ sdw(Continuation continuation, SingleCommunityFeedPostFragment singleCommunityFeedPostFragment, byte b) {
        super(2, continuation);
        this.h = b;
        this.k = singleCommunityFeedPostFragment;
    }

    @Override // defpackage.x23
    public final Continuation create(Object obj, Continuation continuation) {
        byte b = this.h;
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = this.k;
        switch (b) {
            case 0:
                sdw sdwVar = new sdw(continuation, singleCommunityFeedPostFragment, (byte) 0);
                sdwVar.j = obj;
                return sdwVar;
            default:
                sdw sdwVar2 = new sdw(continuation, singleCommunityFeedPostFragment, (byte) 1);
                sdwVar2.j = obj;
                return sdwVar2;
        }
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(Object obj, Object obj2) {
        Continuation continuation = (Continuation) obj2;
        switch (this.h) {
            case 0:
                break;
        }
        return ((sdw) create(obj, continuation)).invokeSuspend(Unit.a);
    }

    /* JADX WARN: Code duplicated, block: B:100:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:103:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:34:0x0097  */
    /* JADX WARN: Code duplicated, block: B:45:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:98:0x029e  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v4, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v11, types: [java.lang.Object, kotlin.coroutines.Continuation] */
    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) throws Throwable {
        char c;
        Throwable th;
        vei veiVarA;
        io6 io6Var;
        jit jitVar;
        Object bmcVar;
        String urlSuffix;
        e35 e35Var;
        ae3 commentSummary;
        ae3 commentSummary2;
        be3 createCommentLink;
        byte b = this.h;
        SingleCommunityFeedPostFragment singleCommunityFeedPostFragment = this.k;
        switch (b) {
            case 0:
                v2y v2yVar = singleCommunityFeedPostFragment.y;
                Object obj2 = this.j;
                vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
                boolean z = this.i;
                if (!z) {
                    hzg.W(obj);
                    ndw ndwVar = (ndw) obj2;
                    pew pewVar = ndwVar.a;
                    f45 f45Var = ndwVar.b;
                    jmc jmcVar = ndwVar.c;
                    qyi qyiVar = pewVar.a;
                    if (!(qyiVar instanceof nyi)) {
                        usu usuVar = SingleCommunityFeedPostFragment.D;
                        la5 la5VarD0 = singleCommunityFeedPostFragment.d0();
                        boolean z2 = qyiVar instanceof kyi;
                        if (z2) {
                            a aVar = (a) ((kyi) qyiVar).a;
                            if (!(aVar instanceof a.b) || (commentSummary2 = ((a.b) aVar).getFeedItemData().getCommentSummary()) == null || (createCommentLink = commentSummary2.getCreateCommentLink()) == null) {
                                urlSuffix = null;
                            } else {
                                urlSuffix = createCommentLink.getUrlSuffix();
                            }
                        } else {
                            urlSuffix = null;
                        }
                        la5VarD0.k.l(urlSuffix);
                        la5 la5VarD1 = singleCommunityFeedPostFragment.d0();
                        if (z2) {
                            a aVar2 = (a) ((kyi) qyiVar).a;
                            if (!(aVar2 instanceof a.b) || (commentSummary = ((a.b) aVar2).getFeedItemData().getCommentSummary()) == null) {
                                e35Var = null;
                            } else {
                                Object objM18toDomaind1pmJ48 = commentSummary.m18toDomaind1pmJ48();
                                Throwable thB = gct.b(objM18toDomaind1pmJ48);
                                if (thB == null) {
                                    e35Var = (e35) objM18toDomaind1pmJ48;
                                } else {
                                    y.i("SingleCommunityFeedPostViewState", "Invalid comments summary", thB);
                                    e35Var = null;
                                }
                            }
                        } else {
                            e35Var = null;
                        }
                        la5VarD1.l.a(e35Var);
                    }
                    usu usuVar2 = SingleCommunityFeedPostFragment.D;
                    vei veiVarB = kotlin.collections.a.b();
                    byte b2 = 2;
                    if (qyiVar == null) {
                        c = 1;
                    } else {
                        if (qyiVar instanceof nyi) {
                            singleCommunityFeedPostFragment.c0().x.setRefreshing(true);
                            veiVarB.addAll(iz4.j((cg20) ((lew) v2yVar.getValue()).g.getValue(), new plc(1L)));
                            if (singleCommunityFeedPostFragment.m == null) {
                                Intrinsics.l("commentsGroupFactory");
                                throw null;
                            }
                            vei veiVarB2 = kotlin.collections.a.b();
                            for (int i = 0; i < 6; i++) {
                                f25.Companion.getClass();
                                bxr bxrVar = cxr.b;
                                int length = f25.values().length;
                                bxrVar.getClass();
                                veiVarB2.add(new g25(i, f25.values()[cxr.c.f(0, length)]));
                            }
                            veiVarB.addAll(kotlin.collections.a.a(veiVarB2));
                            th = null;
                            c = 1;
                        } else if (qyiVar instanceof kyi) {
                            singleCommunityFeedPostFragment.c0().x.setRefreshing(false);
                            lew lewVar = (lew) v2yVar.getValue();
                            a aVar3 = (a) ((kyi) qyiVar).a;
                            zxo zxoVar = new zxo(singleCommunityFeedPostFragment.g0(), b2);
                            lewVar.getClass();
                            aVar3.getClass();
                            jmcVar.getClass();
                            nnc nncVar = lewVar.a;
                            c = 1;
                            o920 o920Var = lewVar.c;
                            th = null;
                            esu esuVar = new esu(1, lewVar.e, a64.class, "invoke", "invoke(Lcom/qazaqtour/model/QazaqTourMap;)Z", 0, (byte) 21);
                            ene eneVar = lewVar.f;
                            nncVar.getClass();
                            veiVarB.addAll(iz4.j((cg20) lewVar.g.getValue(), lewVar.b.a(nnc.a(aVar3, jmcVar, o920Var, esuVar, eneVar), 0, aVar3, s2l.p, zxoVar)));
                            if (singleCommunityFeedPostFragment.m == null) {
                                Intrinsics.l("commentsGroupFactory");
                                throw null;
                            }
                            djv djvVar = new djv(0, singleCommunityFeedPostFragment.d0(), la5.class, "onViewPreviousCommentsClicked", "onViewPreviousCommentsClicked()V", 0, (byte) 26);
                            f45Var.getClass();
                            vei veiVarB3 = kotlin.collections.a.b();
                            veiVarB3.add(new q85(l35.a));
                            if (f45Var.d) {
                                veiVarB3.add(new v15(Long.MAX_VALUE));
                            }
                            if (f45Var.e) {
                                veiVarB3.add(new g35(djvVar));
                            }
                            veiVarB.addAll(kotlin.collections.a.a(veiVarB3));
                        } else {
                            c = 1;
                        }
                        veiVarA = kotlin.collections.a.a(veiVarB);
                        io6Var = singleCommunityFeedPostFragment.p;
                        if (io6Var != null) {
                            Throwable th2 = th;
                            Intrinsics.l("mainDispatcher");
                            throw th2;
                        }
                        ?? r6 = th;
                        jitVar = new jit(singleCommunityFeedPostFragment, veiVarA, r6, (byte) 23);
                        this.j = r6;
                        this.i = c;
                        if (ln1.K0(io6Var, jitVar, this) == vo6Var) {
                            return vo6Var;
                        }
                    }
                    th = null;
                    singleCommunityFeedPostFragment.c0().x.setRefreshing(false);
                    lew lewVar2 = (lew) v2yVar.getValue();
                    s0o s0oVar = singleCommunityFeedPostFragment.k;
                    if (s0oVar == null) {
                        Intrinsics.l("offlineController");
                        throw null;
                    }
                    boolean zIsConnected = s0oVar.isConnected();
                    myi myiVar = qyiVar instanceof myi ? (myi) qyiVar : null;
                    Throwable th3 = myiVar != null ? myiVar.a : null;
                    kiu kiuVar = lewVar2.i;
                    if (zIsConnected) {
                        if (th3 == null) {
                            th3 = new Throwable();
                        }
                        bmcVar = new q2(th3);
                    } else {
                        if (th3 == null) {
                            th3 = new Throwable();
                        }
                        bmcVar = new bmc(th3);
                    }
                    u7f u7fVar = (u7f) kiuVar.invoke(bmcVar);
                    u7f[] u7fVarArr = new u7f[2];
                    u7fVarArr[0] = (cg20) lewVar2.g.getValue();
                    u7fVarArr[c] = u7fVar;
                    veiVarB.addAll(iz4.j(u7fVarArr));
                    veiVarA = kotlin.collections.a.a(veiVarB);
                    io6Var = singleCommunityFeedPostFragment.p;
                    if (io6Var != null) {
                        Throwable th4 = th;
                        Intrinsics.l("mainDispatcher");
                        throw th4;
                    }
                    ?? r7 = th;
                    jitVar = new jit(singleCommunityFeedPostFragment, veiVarA, r7, (byte) 23);
                    this.j = r7;
                    this.i = c;
                    if (ln1.K0(io6Var, jitVar, this) == vo6Var) {
                        return vo6Var;
                    }
                } else {
                    if (!z) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
            default:
                Object obj3 = this.j;
                vo6 vo6Var2 = vo6.COROUTINE_SUSPENDED;
                boolean z3 = this.i;
                if (!z3) {
                    hzg.W(obj);
                    p0p p0pVar = (p0p) obj3;
                    io6 io6Var2 = singleCommunityFeedPostFragment.p;
                    if (io6Var2 == null) {
                        Intrinsics.l("mainDispatcher");
                        throw null;
                    }
                    jit jitVar2 = new jit(singleCommunityFeedPostFragment, p0pVar, null, (byte) 24);
                    this.j = null;
                    this.i = true;
                    if (ln1.K0(io6Var2, jitVar2, this) == vo6Var2) {
                        return vo6Var2;
                    }
                } else {
                    if (!z3) {
                        k530.f("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    hzg.W(obj);
                }
                return Unit.a;
        }
    }
}
