package defpackage;

import ch.qos.logback.classic.Level;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class cdr {
    public static final int $stable = 8;
    private final yza executeNetworkCall;
    private final rlc feedItemVersionBuilder;
    private final coc feedService;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a extends yk6 {
        long J$0;
        int label;
        /* synthetic */ Object result;

        public a(Continuation<? super a> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return cdr.this.loadProfileFeed(0L, this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class b extends lwx implements Function1 {
        final /* synthetic */ long $userRemoteId;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(long j, Continuation<? super b> continuation) {
            super(1, continuation);
            this.$userRemoteId = j;
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Continuation<?> continuation) {
            return cdr.this.new b(this.$userRemoteId, continuation);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Object invoke(Continuation<? super lbt<dmc>> continuation) {
            return ((b) create(continuation)).invokeSuspend(Unit.a);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
            int i = this.label;
            if (i == 0) {
                hzg.W(obj);
                rlc rlcVar = cdr.this.feedItemVersionBuilder;
                this.label = 1;
                obj = rlcVar.getAllFeedItemVersionsQueryParams(this);
                if (obj != vo6Var) {
                }
            }
            if (i != 1) {
                if (i != 2) {
                    k530.f("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                hzg.W(obj);
                return obj;
            }
            hzg.W(obj);
            coc cocVar = cdr.this.feedService;
            long j = this.$userRemoteId;
            this.L$0 = null;
            this.label = 2;
            Object profileFeed$default = coc.getProfileFeed$default(cocVar, j, 0, (Map) obj, this, 2, null);
            return profileFeed$default == vo6Var ? vo6Var : profileFeed$default;
        }
    }

    public cdr(coc cocVar, rlc rlcVar, yza yzaVar) {
        cocVar.getClass();
        rlcVar.getClass();
        yzaVar.getClass();
        this.feedService = cocVar;
        this.feedItemVersionBuilder = rlcVar;
        this.executeNetworkCall = yzaVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object loadProfileFeed(long j, Continuation<? super bdr> continuation) {
        a aVar;
        Object objB;
        if (continuation instanceof a) {
            aVar = (a) continuation;
            int i = aVar.label;
            if ((i & Level.ALL_INT) != 0) {
                aVar.label = i - Level.ALL_INT;
            } else {
                aVar = new a(continuation);
            }
        } else {
            aVar = new a(continuation);
        }
        Object obj = aVar.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = aVar.label;
        if (i2 == 0) {
            hzg.W(obj);
            yza yzaVar = this.executeNetworkCall;
            b bVar = new b(j, null);
            aVar.J$0 = j;
            aVar.label = 1;
            objB = yzaVar.b(bVar, aVar);
            if (objB == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
            objB = ((gct) obj).b;
        }
        return gct.b(objB) == null ? new adr((dmc) objB) : zcr.INSTANCE;
    }
}
