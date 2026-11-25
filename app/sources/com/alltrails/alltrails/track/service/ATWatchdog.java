package com.alltrails.alltrails.track.service;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import defpackage.c0;
import defpackage.fza;
import defpackage.mze;
import defpackage.sb3;
import defpackage.tfj;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001\u0012B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, d2 = {"Lcom/alltrails/alltrails/track/service/ATWatchdog;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Lfza;", "examineServiceUseCase", "Lmze;", "getWatchdogStateUseCase", "Ltfj;", "logWriter", "Lc0;", "atWatchdogScheduler", "Lsb3;", "bindToRunningService", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lfza;Lmze;Ltfj;Lc0;Lsb3;)V", "a0", "app"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ATWatchdog extends CoroutineWorker {
    public final fza i;
    public final mze j;
    public final tfj k;
    public final c0 l;
    public final sb3 m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ATWatchdog(Context context, WorkerParameters workerParameters, fza fzaVar, mze mzeVar, tfj tfjVar, c0 c0Var, sb3 sb3Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        fzaVar.getClass();
        mzeVar.getClass();
        tfjVar.getClass();
        c0Var.getClass();
        sb3Var.getClass();
        this.i = fzaVar;
        this.j = mzeVar;
        this.k = tfjVar;
        this.l = c0Var;
        this.m = sb3Var;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x009e, code lost:
    
        if (r1 == r3) goto L21;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r53) {
        /*
            Method dump skipped, instruction units count: 2328
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alltrails.alltrails.track.service.ATWatchdog.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
