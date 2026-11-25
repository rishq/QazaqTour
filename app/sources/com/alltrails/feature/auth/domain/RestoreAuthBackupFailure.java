package com.alltrails.feature.auth.domain;

import defpackage.nm2;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b6\u0018\u00002\u00060\u0001j\u0002`\u0002:\u0002\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0003\u0010\u0004\u0082\u0001\u0002\u0007\b¨\u0006\t"}, d2 = {"Lcom/alltrails/feature/auth/domain/RestoreAuthBackupFailure;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "<init>", "()V", "InvalidBackupData", "FailedMeRequest", "Lcom/alltrails/feature/auth/domain/RestoreAuthBackupFailure$FailedMeRequest;", "Lcom/alltrails/feature/auth/domain/RestoreAuthBackupFailure$InvalidBackupData;", "AllTrails.feature:feature-auth-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
public abstract class RestoreAuthBackupFailure extends Exception {

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001¨\u0006\u0002"}, d2 = {"Lcom/alltrails/feature/auth/domain/RestoreAuthBackupFailure$FailedMeRequest;", "Lcom/alltrails/feature/auth/domain/RestoreAuthBackupFailure;", "AllTrails.feature:feature-auth-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class FailedMeRequest extends RestoreAuthBackupFailure {
        public final nm2 b;

        public FailedMeRequest(nm2 nm2Var) {
            super(0);
            this.b = nm2Var;
        }
    }

    /* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"Lcom/alltrails/feature/auth/domain/RestoreAuthBackupFailure$InvalidBackupData;", "Lcom/alltrails/feature/auth/domain/RestoreAuthBackupFailure;", "<init>", "()V", "AllTrails.feature:feature-auth-domain"}, k = 1, mv = {2, 4, 0}, xi = 48)
    public static final class InvalidBackupData extends RestoreAuthBackupFailure {
        public InvalidBackupData() {
            super(0);
        }
    }

    public /* synthetic */ RestoreAuthBackupFailure(int i) {
        this();
    }

    private RestoreAuthBackupFailure() {
    }
}
