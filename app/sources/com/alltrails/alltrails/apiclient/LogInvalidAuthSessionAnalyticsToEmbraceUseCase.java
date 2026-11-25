package com.alltrails.alltrails.apiclient;

import defpackage.luv;
import defpackage.ofy;
import defpackage.pfj;
import defpackage.tfj;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0010\u0010\u0006\u001a\u00020\u0005H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, d2 = {"Lcom/alltrails/alltrails/apiclient/LogInvalidAuthSessionAnalyticsToEmbraceUseCase;", "Lofy;", "telemetry", "<init>", "(Lofy;)V", "", "invoke", "()V", "Lofy;", "Ljava/util/concurrent/atomic/AtomicBoolean;", "hasLoggedThisSession", "Ljava/util/concurrent/atomic/AtomicBoolean;", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class LogInvalidAuthSessionAnalyticsToEmbraceUseCase {
    public static final int $stable = 8;
    private final AtomicBoolean hasLoggedThisSession;
    private final ofy telemetry;

    public LogInvalidAuthSessionAnalyticsToEmbraceUseCase(ofy ofyVar) {
        ofyVar.getClass();
        this.telemetry = ofyVar;
        this.hasLoggedThisSession = new AtomicBoolean(false);
    }

    public void invoke() {
        if (this.hasLoggedThisSession.get()) {
            return;
        }
        tfj.h(this.telemetry.a(), "LogInvalidAuthSessionAnalyticsToEmbraceUseCase", "Invalid auth session", null, null, luv.b(pfj.a), 12);
        this.hasLoggedThisSession.set(true);
    }
}
