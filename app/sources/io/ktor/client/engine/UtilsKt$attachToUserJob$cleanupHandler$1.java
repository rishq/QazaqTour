package io.ktor.client.engine;

import ch.qos.logback.core.net.SyslogConstants;
import defpackage.m7h;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(k = 3, mv = {2, 1, 0}, xi = SyslogConstants.LOG_LOCAL6)
public final class UtilsKt$attachToUserJob$cleanupHandler$1 implements Function1<Throwable, Unit> {
    final /* synthetic */ m7h $callJob;

    public UtilsKt$attachToUserJob$cleanupHandler$1(m7h m7hVar) {
        this.$callJob = m7hVar;
    }

    public final void invoke(Throwable th) {
        if (th == null) {
            return;
        }
        this.$callJob.a(new CancellationException(th.getMessage()));
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((Throwable) obj);
        return Unit.a;
    }
}
