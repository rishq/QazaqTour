package com.qazaqtour.qazaqtour.apiclient;

import defpackage.d3h;
import defpackage.kbt;
import defpackage.n6t;
import defpackage.ri1;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u000b2\u00020\u0001:\u0001\u000bB\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\n¨\u0006\f"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/IsUnauthorizedQazaqTourRequestUseCase;", "Ld3h;", "<init>", "()V", "Ln6t;", "request", "Lkbt;", "response", "", "invoke", "(Ln6t;Lkbt;)Z", "Companion", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class IsUnauthorizedQazaqTourRequestUseCase implements d3h {
    public static final int $stable = 0;
    private static final Companion Companion = new Companion(null);

    @Deprecated
    public static final int UnauthorizedResponseCode = 401;

    @Override // defpackage.d3h
    public boolean invoke(n6t request, kbt response) {
        request.getClass();
        response.getClass();
        if (response.e != 401) {
            return false;
        }
        String str = request.a.d;
        ri1.a.getClass();
        return Intrinsics.f(str, ri1.d);
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0006"}, d2 = {"Lcom/qazaqtour/qazaqtour/apiclient/IsUnauthorizedQazaqTourRequestUseCase$Companion;", "", "<init>", "()V", "UnauthorizedResponseCode", "", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }
    }
}
