package io.ktor.utils.io;

import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.pf8;
import defpackage.yk6;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = 48)
@pf8(c = "io.ktor.utils.io.ByteChannelScanner", f = "ByteChannelScanner.kt", l = {53, 55, 58, CoreConstants.OOS_RESET_FREQUENCY}, m = "findNext$ktor_io")
public final class ByteChannelScanner$findNext$1 extends yk6 {
    boolean Z$0;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ ByteChannelScanner this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ByteChannelScanner$findNext$1(ByteChannelScanner byteChannelScanner, Continuation<? super ByteChannelScanner$findNext$1> continuation) {
        super(continuation);
        this.this$0 = byteChannelScanner;
    }

    @Override // defpackage.x23
    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Level.ALL_INT;
        return this.this$0.findNext$ktor_io(false, this);
    }
}
