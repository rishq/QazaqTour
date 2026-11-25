package io.ktor.http.cio;

import defpackage.act;
import defpackage.pf8;
import defpackage.plv;
import defpackage.rz4;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.Sequence;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0010\u0015\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\r\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u001d\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0013\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\r\u0010\u0014\u001a\u00020\b¢\u0006\u0004\b\u0014\u0010\u0003R\u001c\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, d2 = {"Lio/ktor/http/cio/HeadersData;", "", "<init>", "()V", "", "arraysCount", "()I", "subArraysCount", "", "prepare", "(I)V", "index", "at", "(I)I", "value", "set", "(II)V", "Lkotlin/sequences/Sequence;", "headersStarts", "()Lkotlin/sequences/Sequence;", "release", "", "", "arrays", "Ljava/util/List;", "ktor-http-cio"}, k = 1, mv = {2, 1, 0}, xi = 48)
final class HeadersData {
    private List<int[]> arrays = new ArrayList();

    /* JADX INFO: renamed from: io.ktor.http.cio.HeadersData$headersStarts$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lplv;", "", "", "<anonymous>", "(Lplv;)V"}, k = 3, mv = {2, 1, 0})
    @pf8(c = "io.ktor.http.cio.HeadersData$headersStarts$1", f = "HttpHeadersMap.kt", l = {264}, m = "invokeSuspend")
    public static final class AnonymousClass1 extends act implements Function2<plv, Continuation<? super Unit>, Object> {
        int I$0;
        int I$1;
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // defpackage.x23
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = HeadersData.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(plv plvVar, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(plvVar, continuation)).invokeSuspend(Unit.a);
        }

        /* JADX WARN: Code duplicated, block: B:11:0x003d  */
        /* JADX WARN: Code duplicated, block: B:22:0x007a  */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:11:0x003d -> B:12:0x0047). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0051 -> B:21:0x0075). Please report as a decompilation issue!!! */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:19:0x006b -> B:20:0x0070). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // defpackage.x23
        public final java.lang.Object invokeSuspend(java.lang.Object r10) {
            /*
                r9 = this;
                vo6 r0 = defpackage.vo6.COROUTINE_SUSPENDED
                int r1 = r9.label
                r2 = 0
                r3 = 1
                if (r1 == 0) goto L25
                if (r1 != r3) goto L1e
                int r1 = r9.I$1
                int r4 = r9.I$0
                java.lang.Object r5 = r9.L$2
                int[] r5 = (int[]) r5
                java.lang.Object r6 = r9.L$1
                java.util.Iterator r6 = (java.util.Iterator) r6
                java.lang.Object r7 = r9.L$0
                plv r7 = (defpackage.plv) r7
                defpackage.hzg.W(r10)
                goto L70
            L1e:
                java.lang.String r9 = "call to 'resume' before 'invoke' with coroutine"
                defpackage.k530.f(r9)
                r9 = 0
                return r9
            L25:
                defpackage.hzg.W(r10)
                java.lang.Object r10 = r9.L$0
                plv r10 = (defpackage.plv) r10
                io.ktor.http.cio.HeadersData r1 = io.ktor.http.cio.HeadersData.this
                java.util.List r1 = io.ktor.http.cio.HeadersData.access$getArrays$p(r1)
                java.util.Iterator r1 = r1.iterator()
                r4 = r2
            L37:
                boolean r5 = r1.hasNext()
                if (r5 == 0) goto L7d
                java.lang.Object r5 = r1.next()
                int[] r5 = (int[]) r5
                r6 = r5
                r5 = r4
                r4 = r1
                r1 = r2
            L47:
                int r7 = r6.length
                if (r1 >= r7) goto L7a
                io.ktor.http.cio.HeadersData r7 = io.ktor.http.cio.HeadersData.this
                int r7 = r7.at(r5)
                r8 = -1
                if (r7 == r8) goto L75
                java.lang.Integer r7 = new java.lang.Integer
                r7.<init>(r5)
                r9.L$0 = r10
                r9.L$1 = r4
                r9.L$2 = r6
                r9.I$0 = r5
                r9.I$1 = r1
                r9.label = r3
                vo6 r7 = r10.a(r7, r9)
                if (r7 != r0) goto L6b
                return r0
            L6b:
                r7 = r6
                r6 = r4
                r4 = r5
                r5 = r7
                r7 = r10
            L70:
                r10 = r5
                r5 = r4
                r4 = r6
                r6 = r10
                r10 = r7
            L75:
                int r1 = r1 + 6
                int r5 = r5 + 6
                goto L47
            L7a:
                r1 = r4
                r4 = r5
                goto L37
            L7d:
                kotlin.Unit r9 = kotlin.Unit.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.cio.HeadersData.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public final int arraysCount() {
        return this.arrays.size();
    }

    public final int at(int index) {
        return this.arrays.get(index / 768)[index % 768];
    }

    public final Sequence<Integer> headersStarts() {
        return new rz4(new AnonymousClass1(null), (byte) 1);
    }

    public final void prepare(int subArraysCount) {
        for (int i = 0; i < subArraysCount; i++) {
            this.arrays.add((int[]) HttpHeadersMapKt.IntArrayPool.borrow());
        }
    }

    public final void release() {
        Iterator<int[]> it = this.arrays.iterator();
        while (it.hasNext()) {
            HttpHeadersMapKt.IntArrayPool.recycle(it.next());
        }
        this.arrays.clear();
    }

    public final void set(int index, int value) {
        this.arrays.get(index / 768)[index % 768] = value;
    }
}
