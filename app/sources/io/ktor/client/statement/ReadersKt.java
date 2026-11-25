package io.ktor.client.statement;

import ch.qos.logback.classic.Level;
import defpackage.ct10;
import defpackage.d8j;
import defpackage.hzg;
import defpackage.k530;
import defpackage.pf8;
import defpackage.ssw;
import defpackage.v39;
import defpackage.vo6;
import defpackage.yk6;
import io.ktor.utils.io.ByteReadChannel;
import io.ktor.utils.io.ByteReadChannelOperationsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086@¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u0014\u0010\u0006\u001a\u00020\u0003*\u00020\u0000H\u0086@¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0014\u0010\u0004\u001a\u00020\u0003*\u00020\u0000H\u0087@¢\u0006\u0004\b\u0004\u0010\u0007\u001a\u0014\u0010\t\u001a\u00020\b*\u00020\u0000H\u0086@¢\u0006\u0004\b\t\u0010\u0007¨\u0006\n"}, d2 = {"Lio/ktor/client/statement/HttpResponse;", "", "count", "", "readBytes", "(Lio/ktor/client/statement/HttpResponse;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "readRawBytes", "(Lio/ktor/client/statement/HttpResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "discardRemaining", "ktor-client-core"}, k = 2, mv = {2, 1, 0}, xi = 48)
public final class ReadersKt {

    /* JADX INFO: renamed from: io.ktor.client.statement.ReadersKt$readBytes$1, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.ReadersKt", f = "Readers.kt", l = {17}, m = "readBytes")
    public static final class AnonymousClass1 extends yk6 {
        Object L$0;
        int label;
        /* synthetic */ Object result;

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ReadersKt.readBytes(null, 0, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.ReadersKt$readBytes$3, reason: invalid class name */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.ReadersKt", f = "Readers.kt", l = {53}, m = "readBytes")
    public static final class AnonymousClass3 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public AnonymousClass3(Continuation<? super AnonymousClass3> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ReadersKt.readBytes(null, this);
        }
    }

    /* JADX INFO: renamed from: io.ktor.client.statement.ReadersKt$readRawBytes$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
    @pf8(c = "io.ktor.client.statement.ReadersKt", f = "Readers.kt", l = {ct10.FEATUREENTITLEMENTS_FIELD_NUMBER}, m = "readRawBytes")
    public static final class C03771 extends yk6 {
        int label;
        /* synthetic */ Object result;

        public C03771(Continuation<? super C03771> continuation) {
            super(continuation);
        }

        @Override // defpackage.x23
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Level.ALL_INT;
            return ReadersKt.readRawBytes(null, this);
        }
    }

    public static final Object discardRemaining(HttpResponse httpResponse, Continuation<? super Unit> continuation) {
        Object objDiscard$default = ByteReadChannelOperationsKt.discard$default(httpResponse.getRawContent(), 0L, continuation, 1, null);
        return objDiscard$default == vo6.COROUTINE_SUSPENDED ? objDiscard$default : Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x0014  */
    public static final Object readBytes(HttpResponse httpResponse, int i, Continuation<? super byte[]> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            int i2 = anonymousClass1.label;
            if ((i2 & Level.ALL_INT) != 0) {
                anonymousClass1.label = i2 - Level.ALL_INT;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        AnonymousClass1 anonymousClass2 = anonymousClass1;
        Object obj = anonymousClass2.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i3 = anonymousClass2.label;
        if (i3 != 0) {
            if (i3 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            byte[] bArr = (byte[]) anonymousClass2.L$0;
            hzg.W(obj);
            return bArr;
        }
        hzg.W(obj);
        byte[] bArr2 = new byte[i];
        ByteReadChannel rawContent = httpResponse.getRawContent();
        anonymousClass2.L$0 = bArr2;
        anonymousClass2.label = 1;
        return ByteReadChannelOperationsKt.readFully$default(rawContent, bArr2, 0, 0, anonymousClass2, 6, null) == vo6Var ? vo6Var : bArr2;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object readRawBytes(HttpResponse httpResponse, Continuation<? super byte[]> continuation) throws Throwable {
        C03771 c03771;
        if (continuation instanceof C03771) {
            c03771 = (C03771) continuation;
            int i = c03771.label;
            if ((i & Level.ALL_INT) != 0) {
                c03771.label = i - Level.ALL_INT;
            } else {
                c03771 = new C03771(continuation);
            }
        } else {
            c03771 = new C03771(continuation);
        }
        Object remaining = c03771.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = c03771.label;
        if (i2 == 0) {
            hzg.W(remaining);
            ByteReadChannel rawContent = httpResponse.getRawContent();
            c03771.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, c03771);
            if (remaining == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(remaining);
        }
        return d8j.N((ssw) remaining);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @v39
    public static final Object readBytes(HttpResponse httpResponse, Continuation<? super byte[]> continuation) throws Throwable {
        AnonymousClass3 anonymousClass3;
        if (continuation instanceof AnonymousClass3) {
            anonymousClass3 = (AnonymousClass3) continuation;
            int i = anonymousClass3.label;
            if ((i & Level.ALL_INT) != 0) {
                anonymousClass3.label = i - Level.ALL_INT;
            } else {
                anonymousClass3 = new AnonymousClass3(continuation);
            }
        } else {
            anonymousClass3 = new AnonymousClass3(continuation);
        }
        Object remaining = anonymousClass3.result;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = anonymousClass3.label;
        if (i2 == 0) {
            hzg.W(remaining);
            ByteReadChannel rawContent = httpResponse.getRawContent();
            anonymousClass3.label = 1;
            remaining = ByteReadChannelOperationsKt.readRemaining(rawContent, anonymousClass3);
            if (remaining == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(remaining);
        }
        return d8j.N((ssw) remaining);
    }
}
