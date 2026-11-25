package io.ktor.util;

import defpackage.ch4;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lwx;
import defpackage.pf8;
import defpackage.to6;
import defpackage.vo6;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lto6;", "", "<anonymous>", "(Lto6;)Ljava/lang/String;"}, k = 3, mv = {2, 1, 0})
@pf8(c = "io.ktor.util.CryptoKt__CryptoJvmKt$generateNonceBlocking$1", f = "CryptoJvm.kt", l = {75}, m = "invokeSuspend")
public final class CryptoKt__CryptoJvmKt$generateNonceBlocking$1 extends lwx implements Function2<to6, Continuation<? super String>, Object> {
    int label;

    public CryptoKt__CryptoJvmKt$generateNonceBlocking$1(Continuation<? super CryptoKt__CryptoJvmKt$generateNonceBlocking$1> continuation) {
        super(2, continuation);
    }

    @Override // defpackage.x23
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new CryptoKt__CryptoJvmKt$generateNonceBlocking$1(continuation);
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(to6 to6Var, Continuation<? super String> continuation) {
        return ((CryptoKt__CryptoJvmKt$generateNonceBlocking$1) create(to6Var, continuation)).invokeSuspend(Unit.a);
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                hzg.W(obj);
                return obj;
            }
            k530.f("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        hzg.W(obj);
        ch4 seedChannel = NonceKt.getSeedChannel();
        this.label = 1;
        Object objReceive = seedChannel.receive(this);
        return objReceive == vo6Var ? vo6Var : objReceive;
    }
}
