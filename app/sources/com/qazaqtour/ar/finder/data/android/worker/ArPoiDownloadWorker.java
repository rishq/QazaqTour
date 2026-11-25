package com.qazaqtour.ar.finder.data.android.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.core.CoreConstants;
import defpackage.aw1;
import defpackage.ofy;
import defpackage.wvh;
import kotlin.Metadata;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000fB5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u0010"}, d2 = {"Lcom/qazaqtour/ar/finder/data/android/worker/ArPoiDownloadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Lofy;", "telemetry", "Law1;", "arFinderPoiRepository", "Lwvh;", "Li27;", "currentLocationUseCase", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lofy;Law1;Lwvh;)V", "ez1", "ar-finder-data-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class ArPoiDownloadWorker extends CoroutineWorker {
    public final ofy i;
    public final aw1 j;
    public final wvh k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ArPoiDownloadWorker(Context context, WorkerParameters workerParameters, ofy ofyVar, aw1 aw1Var, wvh wvhVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        ofyVar.getClass();
        aw1Var.getClass();
        wvhVar.getClass();
        this.i = ofyVar;
        this.j = aw1Var;
        this.k = wvhVar;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:37:0x00bd  */
    /* JADX WARN: Code duplicated, block: B:41:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:42:0x00c4 A[PHI: r4
  0x00c4: PHI (r4v7 vie) = (r4v4 vie), (r4v8 vie) binds: [B:33:0x00a7, B:41:0x00c3] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x009a, code lost:
    
        if (r1 == r3) goto L36;
     */
    @Override // androidx.work.CoroutineWorker
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object a(kotlin.coroutines.Continuation r20) {
        /*
            Method dump skipped, instruction units count: 234
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.ar.finder.data.android.worker.ArPoiDownloadWorker.a(kotlin.coroutines.Continuation):java.lang.Object");
    }
}
