package com.alltrails.infra.video.upload.android.worker;

import android.content.Context;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.b3j;
import defpackage.gct;
import defpackage.hzg;
import defpackage.k530;
import defpackage.l3j;
import defpackage.mpi;
import defpackage.npi;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.rr4;
import defpackage.tfj;
import defpackage.uv6;
import defpackage.vm6;
import defpackage.vo6;
import defpackage.wi20;
import defpackage.xv6;
import defpackage.yk6;
import defpackage.z58;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u000eB1\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/alltrails/infra/video/upload/android/worker/CreateVideoUploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Luv6;", "createVideoDirectUpload", "Lvm6;", "copyVideoUriToFiles", "Lofy;", "telemetry", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Luv6;Lvm6;Lofy;)V", "ez1", "infra-video-upload-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class CreateVideoUploadWorker extends CoroutineWorker {
    public final uv6 i;
    public final vm6 j;
    public final ofy k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateVideoUploadWorker(Context context, WorkerParameters workerParameters, uv6 uv6Var, vm6 vm6Var, ofy ofyVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        uv6Var.getClass();
        vm6Var.getClass();
        ofyVar.getClass();
        this.i = uv6Var;
        this.j = vm6Var;
        this.k = ofyVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) throws Throwable {
        z58 inputData = getInputData();
        inputData.getClass();
        Object objY = b3j.y(inputData);
        Throwable thB = gct.b(objY);
        if (thB == null) {
            Object objB = b((wi20) objY, (yk6) continuation);
            return objB == vo6.COROUTINE_SUSPENDED ? objB : (ppi) objB;
        }
        tfj.h(this.k.a(), "CreateVideoUploadWorker", "Dropping malformed video upload create request", thB, null, null, 24);
        return new mpi();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00a3, code lost:
    
        if (r8 == r1) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object b(defpackage.wi20 r7, defpackage.yk6 r8) throws java.lang.Throwable {
        /*
            r6 = this;
            boolean r0 = r8 instanceof defpackage.wv6
            if (r0 == 0) goto L13
            r0 = r8
            wv6 r0 = (defpackage.wv6) r0
            int r1 = r0.k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.k = r1
            goto L18
        L13:
            wv6 r0 = new wv6
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.i
            vo6 r1 = defpackage.vo6.COROUTINE_SUSPENDED
            int r2 = r0.k
            r3 = 0
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L3c
            if (r2 == r5) goto L32
            if (r2 != r4) goto L2c
            defpackage.hzg.W(r8)
            goto La6
        L2c:
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r6)
            return r3
        L32:
            wi20 r7 = r0.h
            defpackage.hzg.W(r8)
            gct r8 = (defpackage.gct) r8
            java.lang.Object r8 = r8.b
            goto L4e
        L3c:
            defpackage.hzg.W(r8)
            ji20 r8 = r7.c
            r0.h = r7
            r0.k = r5
            uv6 r2 = r6.i
            java.lang.Object r8 = r2.a(r8, r0)
            if (r8 != r1) goto L4e
            goto La5
        L4e:
            java.lang.Throwable r2 = defpackage.gct.b(r8)
            if (r2 != 0) goto L9b
            hh20 r8 = (defpackage.hh20) r8
            ofy r6 = r6.k
            tfj r6 = r6.a()
            long r0 = r8.a
            java.lang.String r7 = r7.a
            java.lang.String r2 = "Created video upload "
            java.lang.String r4 = " for "
            java.lang.String r7 = defpackage.cy3.i(r0, r2, r4, r7)
            r0 = 12
            java.lang.String r1 = "CreateVideoUploadWorker"
            defpackage.tfj.i(r6, r1, r7, r3, r0)
            java.util.HashMap r6 = new java.util.HashMap
            r6.<init>()
            long r0 = r8.a
            java.lang.Long r7 = java.lang.Long.valueOf(r0)
            java.lang.String r0 = "Keys.VideoReserveWorker.VideoId"
            r6.put(r0, r7)
            java.lang.String r7 = "Keys.VideoReserveWorker.UploadUrl"
            java.lang.String r0 = r8.b
            r6.put(r7, r0)
            java.lang.String r7 = "Keys.VideoReserveWorker.UploadKey"
            java.lang.String r8 = r8.c
            r6.put(r7, r8)
            z58 r7 = new z58
            r7.<init>(r6)
            defpackage.z58.e(r7)
            opi r6 = new opi
            r6.<init>(r7)
            return r6
        L9b:
            r0.h = r3
            r0.k = r4
            java.lang.Object r8 = r6.c(r7, r2, r0)
            if (r8 != r1) goto La6
        La5:
            return r1
        La6:
            ppi r8 = (defpackage.ppi) r8
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alltrails.infra.video.upload.android.worker.CreateVideoUploadWorker.b(wi20, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object c(wi20 wi20Var, Throwable th, yk6 yk6Var) {
        xv6 xv6Var;
        if (yk6Var instanceof xv6) {
            xv6Var = (xv6) yk6Var;
            int i = xv6Var.j;
            if ((i & Level.ALL_INT) != 0) {
                xv6Var.j = i - Level.ALL_INT;
            } else {
                xv6Var = new xv6(this, yk6Var);
            }
        } else {
            xv6Var = new xv6(this, yk6Var);
        }
        Object obj = xv6Var.h;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xv6Var.j;
        if (i2 == 0) {
            hzg.W(obj);
            boolean z = l3j.z(this, th);
            ofy ofyVar = this.k;
            if (z) {
                tfj.h(ofyVar.a(), "CreateVideoUploadWorker", "Retrying create video upload " + wi20Var.a + " after attempt " + (getRunAttemptCount() + 1), th, null, null, 24);
                return new npi();
            }
            tfj.k(ofyVar.a(), "CreateVideoUploadWorker", rr4.l("Video create attempts failed. ", wi20Var.a), th, null, null, 24);
            String str = wi20Var.a;
            xv6Var.j = 1;
            if (this.j.a(str, xv6Var) == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hzg.W(obj);
        }
        return new mpi();
    }
}
