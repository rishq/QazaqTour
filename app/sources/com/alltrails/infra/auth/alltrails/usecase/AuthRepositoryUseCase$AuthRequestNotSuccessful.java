package com.alltrails.infra.auth.alltrails.usecase;

import defpackage.rr4;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002¨\u0006\u0003"}, d2 = {"com/alltrails/infra/auth/alltrails/usecase/AuthRepositoryUseCase$AuthRequestNotSuccessful", "Ljava/lang/Exception;", "Lkotlin/Exception;", "infra-auth-alltrails"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class AuthRepositoryUseCase$AuthRequestNotSuccessful extends Exception {
    public final Integer b;
    public final String c;
    public final boolean d;

    public AuthRepositoryUseCase$AuthRequestNotSuccessful(Integer num, String str, boolean z) {
        this.b = num;
        this.c = str;
        this.d = z;
    }

    @Override // java.lang.Throwable
    public final String getMessage() {
        return rr4.l("Auth request not successful: ", this.c);
    }

    public /* synthetic */ AuthRepositoryUseCase$AuthRequestNotSuccessful() {
        this(null, null, false);
    }
}
