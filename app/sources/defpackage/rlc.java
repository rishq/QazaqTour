package defpackage;

import ch.qos.logback.classic.Level;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class rlc {
    public static final a Companion = new a(null);
    public static final String V1 = "v1";
    public static final String VERSION_REQUEST_BASE = "requestedFeedItemVersions";
    private final slc feedItemVersionRepository;

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class b extends Throwable {
        public b() {
            super("Cannot construct feed item version query param string with empty list!");
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class c extends yk6 {
        int label;
        /* synthetic */ Object result;

        public c(Continuation<? super c> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return rlc.this.getAllFeedItemVersionsQueryParams(this);
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class d extends lwx implements Function2 {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        public d(Continuation<? super d> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            d dVar = rlc.this.new d(continuation);
            dVar.L$0 = obj;
            return dVar;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(add addVar, Continuation<? super Unit> continuation) {
            return ((d) create(addVar, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:14:0x0040, code lost:
        
            if (r0.emit(r7, r6) == r1) goto L15;
         */
        @Override // defpackage.x23
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = r6.L$0
                add r0 = (defpackage.add) r0
                vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
                int r2 = r6.label
                r3 = 2
                r4 = 1
                r5 = 0
                if (r2 == 0) goto L24
                if (r2 == r4) goto L1c
                if (r2 != r3) goto L15
                defpackage.hzg.W(r7)
                goto L43
            L15:
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r6)
                r6 = 0
                return r6
            L1c:
                java.lang.Object r0 = r6.L$1
                add r0 = (defpackage.add) r0
                defpackage.hzg.W(r7)
                goto L36
            L24:
                defpackage.hzg.W(r7)
                rlc r7 = defpackage.rlc.this
                r6.L$0 = r5
                r6.L$1 = r0
                r6.label = r4
                java.lang.Object r7 = r7.getAllFeedItemVersionsQueryParams(r6)
                if (r7 != r1) goto L36
                goto L42
            L36:
                r6.L$0 = r5
                r6.L$1 = r5
                r6.label = r3
                java.lang.Object r6 = r0.emit(r7, r6)
                if (r6 != r1) goto L43
            L42:
                return r1
            L43:
                kotlin.Unit r6 = kotlin.Unit.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: rlc.d.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public rlc(slc slcVar) {
        slcVar.getClass();
        this.feedItemVersionRepository = slcVar;
    }

    private final String getQueryParamKeyForFeedItemType(String str) throws b {
        if (str.length() != 0) {
            return d6e.B("requestedFeedItemVersions[", str, "]");
        }
        throw new b();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object getAllFeedItemVersionsQueryParams(Continuation<? super Map<String, String>> continuation) {
        c cVar;
        if (continuation instanceof c) {
            cVar = (c) continuation;
            int i = cVar.label;
            if ((i & Level.ALL_INT) != 0) {
                cVar.label = i - Level.ALL_INT;
            } else {
                cVar = new c(continuation);
            }
        } else {
            cVar = new c(continuation);
        }
        Object feedItemsAndVersions = cVar.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = cVar.label;
        if (i2 == 0) {
            hzg.W(feedItemsAndVersions);
            slc slcVar = this.feedItemVersionRepository;
            cVar.label = 1;
            feedItemsAndVersions = slcVar.getFeedItemsAndVersions(cVar);
            if (feedItemsAndVersions == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(feedItemsAndVersions);
        }
        List<tlc> list = (List) feedItemsAndVersions;
        int iA = rjk.a(jz4.q(10, list));
        if (iA < 16) {
            iA = 16;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(iA);
        for (tlc tlcVar : list) {
            linkedHashMap.put(getQueryParamKeyForFeedItemType(tlcVar.getFeedItem()), String.valueOf(tlcVar.getVersion()));
        }
        return linkedHashMap;
    }

    public final ycd getAllFeedItemVersionsQueryParamsFlow() {
        return new cgu(new d(null));
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }
}
