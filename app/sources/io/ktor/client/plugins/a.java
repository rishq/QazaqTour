package io.ktor.client.plugins;

import defpackage.n7h;
import io.ktor.client.plugins.internal.ByteChannelReplay;
import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final /* synthetic */ class a implements Function0 {
    public final /* synthetic */ byte b;
    public final /* synthetic */ Object c;

    public /* synthetic */ a(Object obj, byte b) {
        this.b = b;
        this.c = obj;
    }

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() {
        byte b = this.b;
        Object obj = this.c;
        switch (b) {
            case 0:
                return DefaultTransformKt.AnonymousClass2.invokeSuspend$lambda$1$lambda$0((n7h) obj);
            default:
                return ((ByteChannelReplay) obj).replay();
        }
    }
}
