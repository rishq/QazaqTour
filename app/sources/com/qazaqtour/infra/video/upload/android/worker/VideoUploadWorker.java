package com.qazaqtour.infra.video.upload.android.worker;

import android.content.Context;
import android.os.Build;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import ch.qos.logback.classic.Level;
import ch.qos.logback.core.CoreConstants;
import defpackage.ai10;
import defpackage.b3j;
import defpackage.c5q;
import defpackage.e5n;
import defpackage.ect;
import defpackage.fbu;
import defpackage.fct;
import defpackage.g89;
import defpackage.gct;
import defpackage.hh20;
import defpackage.hzg;
import defpackage.k530;
import defpackage.lhy;
import defpackage.ln1;
import defpackage.mpi;
import defpackage.ofy;
import defpackage.ppi;
import defpackage.rr4;
import defpackage.tfj;
import defpackage.u;
import defpackage.vm6;
import defpackage.vo6;
import defpackage.wi20;
import defpackage.x2j;
import defpackage.xi20;
import defpackage.yk6;
import defpackage.z58;
import defpackage.zi20;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001:\u0001\u0010B9\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/qazaqtour/infra/video/upload/android/worker/VideoUploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroidx/work/WorkerParameters;", "workerParams", "Lai10;", "uploadVideo", "Lg89;", "detachMapVideo", "Lvm6;", "copyVideoUriToFiles", "Lofy;", "telemetry", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lai10;Lg89;Lvm6;Lofy;)V", "j1y", "infra-video-upload-android"}, k = 1, mv = {2, 4, 0}, xi = 48)
public final class VideoUploadWorker extends CoroutineWorker {
    public final ai10 i;
    public final g89 j;
    public final vm6 k;
    public final ofy l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VideoUploadWorker(Context context, WorkerParameters workerParameters, ai10 ai10Var, g89 g89Var, vm6 vm6Var, ofy ofyVar) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        ai10Var.getClass();
        g89Var.getClass();
        vm6Var.getClass();
        ofyVar.getClass();
        this.i = ai10Var;
        this.j = g89Var;
        this.k = vm6Var;
        this.l = ofyVar;
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        z58 inputData = getInputData();
        inputData.getClass();
        Object objY = b3j.y(inputData);
        ect ectVar = gct.c;
        if (!(objY instanceof fct)) {
            try {
                z58 inputData2 = getInputData();
                inputData2.getClass();
                Object objP0 = x2j.p0(inputData2);
                hzg.W(objP0);
                objY = new Pair((wi20) objY, objP0);
            } catch (Throwable th) {
                ect ectVar2 = gct.c;
                objY = new fct(th);
            }
        }
        Throwable thB = gct.b(objY);
        if (thB != null) {
            tfj.h(this.l.a(), "VideoUploadWorker", "Dropping malformed video upload request", thB, null, null, 24);
            return new mpi();
        }
        Pair pair = (Pair) objY;
        Object objE = e((wi20) pair.b, (hh20) pair.c, (yk6) continuation);
        return objE == vo6.COROUTINE_SUSPENDED ? objE : (ppi) objE;
    }

    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object b(wi20 wi20Var, hh20 hh20Var, yk6 yk6Var) {
        xi20 xi20Var;
        Object objA;
        wi20 wi20Var2 = wi20Var;
        hh20 hh20Var2 = hh20Var;
        if (yk6Var instanceof xi20) {
            xi20Var = (xi20) yk6Var;
            int i = xi20Var.l;
            if ((i & Level.ALL_INT) != 0) {
                xi20Var.l = i - Level.ALL_INT;
            } else {
                xi20Var = new xi20(this, yk6Var);
            }
        } else {
            xi20Var = new xi20(this, yk6Var);
        }
        xi20 xi20Var2 = xi20Var;
        Object obj = xi20Var2.j;
        vo6 vo6Var = vo6.COROUTINE_SUSPENDED;
        int i2 = xi20Var2.l;
        if (i2 == 0) {
            hzg.W(obj);
            long j = wi20Var2.d;
            long j2 = hh20Var2.a;
            xi20Var2.h = wi20Var2;
            xi20Var2.i = hh20Var2;
            xi20Var2.l = 1;
            objA = this.j.a(j, j2, xi20Var2);
            if (objA == vo6Var) {
                return vo6Var;
            }
        } else {
            if (i2 != 1) {
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hh20 hh20Var3 = xi20Var2.i;
            wi20 wi20Var3 = xi20Var2.h;
            hzg.W(obj);
            objA = ((gct) obj).b;
            hh20Var2 = hh20Var3;
            wi20Var2 = wi20Var3;
        }
        Throwable thB = gct.b(objA);
        if (thB != null) {
            Throwable th = !c5q.A(thB) ? thB : null;
            if (th != null) {
                tfj tfjVarA = this.l.a();
                long j3 = hh20Var2.a;
                long j4 = wi20Var2.d;
                StringBuilder sbP = fbu.p(j3, "Left video ", " on map ");
                sbP.append(j4);
                tfj.h(tfjVarA, "VideoUploadWorker", sbP.toString(), th, null, null, 24);
            }
        }
        return Unit.a;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x00ab, code lost:
    
        if (r16.k.a(r1, r3) == r4) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object c(defpackage.wi20 r17, defpackage.hh20 r18, java.lang.Throwable r19, defpackage.yk6 r20) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r20
            boolean r3 = r2 instanceof defpackage.yi20
            if (r3 == 0) goto L19
            r3 = r2
            yi20 r3 = (defpackage.yi20) r3
            int r4 = r3.k
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L19
            int r4 = r4 - r5
            r3.k = r4
            goto L1e
        L19:
            yi20 r3 = new yi20
            r3.<init>(r0, r2)
        L1e:
            java.lang.Object r2 = r3.i
            vo6 r4 = defpackage.vo6.COROUTINE_SUSPENDED
            int r5 = r3.k
            r6 = 2
            r7 = 1
            r8 = 0
            if (r5 == 0) goto L3e
            if (r5 == r7) goto L38
            if (r5 != r6) goto L32
            defpackage.hzg.W(r2)
            goto Lae
        L32:
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            defpackage.k530.f(r0)
            return r8
        L38:
            wi20 r1 = r3.h
            defpackage.hzg.W(r2)
            goto L9f
        L3e:
            defpackage.hzg.W(r2)
            r12 = r19
            boolean r2 = defpackage.l3j.z(r0, r12)
            ofy r5 = r0.l
            if (r2 == 0) goto L7b
            tfj r9 = r5.a()
            java.lang.String r1 = r1.a
            int r0 = r0.getRunAttemptCount()
            int r0 = r0 + r7
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Retrying video "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r1 = " after attempt "
            r2.append(r1)
            r2.append(r0)
            java.lang.String r11 = r2.toString()
            r14 = 0
            r15 = 24
            java.lang.String r10 = "VideoUploadWorker"
            r13 = 0
            defpackage.tfj.h(r9, r10, r11, r12, r13, r14, r15)
            npi r0 = new npi
            r0.<init>()
            return r0
        L7b:
            tfj r9 = r5.a()
            java.lang.String r2 = r1.a
            java.lang.String r5 = "Video upload attempts failed. "
            java.lang.String r11 = defpackage.rr4.l(r5, r2)
            r14 = 0
            r15 = 24
            java.lang.String r10 = "VideoUploadWorker"
            r13 = 0
            r12 = r19
            defpackage.tfj.k(r9, r10, r11, r12, r13, r14, r15)
            r3.h = r1
            r3.k = r7
            r2 = r18
            java.lang.Object r2 = r0.b(r1, r2, r3)
            if (r2 != r4) goto L9f
            goto Lad
        L9f:
            java.lang.String r1 = r1.a
            r3.h = r8
            r3.k = r6
            vm6 r0 = r0.k
            java.lang.Object r0 = r0.a(r1, r3)
            if (r0 != r4) goto Lae
        Lad:
            return r4
        Lae:
            mpi r0 = new mpi
            r0.<init>()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.qazaqtour.infra.video.upload.android.worker.VideoUploadWorker.c(wi20, hh20, java.lang.Throwable, yk6):java.lang.Object");
    }

    /* JADX WARN: Code duplicated, block: B:31:0x00af  */
    /* JADX WARN: Code duplicated, block: B:32:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:35:0x00ca A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:8:0x001c  */
    public final Object e(wi20 wi20Var, hh20 hh20Var, yk6 yk6Var) {
        zi20 zi20Var;
        Object objA;
        CancellationException cancellationException;
        CancellationException cancellationException2;
        Throwable thB;
        Object objC;
        wi20 wi20Var2 = wi20Var;
        hh20 hh20Var2 = hh20Var;
        if (yk6Var instanceof zi20) {
            zi20Var = (zi20) yk6Var;
            int i = zi20Var.m;
            if ((i & Level.ALL_INT) != 0) {
                zi20Var.m = i - Level.ALL_INT;
            } else {
                zi20Var = new zi20(this, yk6Var);
            }
        } else {
            zi20Var = new zi20(this, yk6Var);
        }
        zi20 zi20Var2 = zi20Var;
        Object obj = zi20Var2.k;
        Object obj2 = vo6.COROUTINE_SUSPENDED;
        int i2 = zi20Var2.m;
        ofy ofyVar = this.l;
        Continuation continuation = null;
        if (i2 == 0) {
            hzg.W(obj);
            tfj tfjVarA = ofyVar.a();
            String str = wi20Var2.a;
            long j = wi20Var2.d;
            int runAttemptCount = getRunAttemptCount() + 1;
            StringBuilder sbT = u.t(j, "Starting video ", str, " for map ");
            sbT.append(", attempt ");
            sbT.append(runAttemptCount);
            sbT.append(" of 4");
            tfj.i(tfjVarA, "VideoUploadWorker", sbT.toString(), null, 12);
            try {
                ai10 ai10Var = this.i;
                zi20Var2.h = wi20Var2;
                zi20Var2.i = hh20Var2;
                zi20Var2.m = 1;
                objA = ai10Var.a(wi20Var2, hh20Var2, zi20Var2);
                if (objA != obj2) {
                    zi20Var2.h = null;
                    zi20Var2.i = null;
                    zi20Var2.j = null;
                    zi20Var2.m = 3;
                    thB = gct.b(objA);
                    if (thB == null) {
                        tfj.i(ofyVar.a(), "VideoUploadWorker", rr4.l("Finished video ", wi20Var2.a), null, 12);
                        objC = ppi.a();
                    } else {
                        objC = c(wi20Var2, hh20Var2, thB, zi20Var2);
                    }
                    if (objC == obj2) {
                        return objC;
                    }
                }
            } catch (CancellationException e) {
                e = e;
                cancellationException = e;
                if (Build.VERSION.SDK_INT >= 31 || getStopReason() != 1) {
                    throw cancellationException;
                }
                e5n e5nVar = e5n.b;
                lhy lhyVar = new lhy(this, wi20Var2, hh20Var2, continuation, (byte) 25);
                zi20Var2.h = null;
                zi20Var2.i = null;
                zi20Var2.j = cancellationException;
                zi20Var2.m = 2;
                if (ln1.K0(e5nVar, lhyVar, zi20Var2) != obj2) {
                    cancellationException2 = cancellationException;
                    throw cancellationException2;
                }
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    cancellationException2 = zi20Var2.j;
                    hzg.W(obj);
                    throw cancellationException2;
                }
                if (i2 == 3) {
                    hzg.W(obj);
                    return obj;
                }
                k530.f("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            hh20 hh20Var3 = zi20Var2.i;
            wi20 wi20Var3 = zi20Var2.h;
            try {
                hzg.W(obj);
                objA = ((gct) obj).b;
                hh20Var2 = hh20Var3;
                wi20Var2 = wi20Var3;
                zi20Var2.h = null;
                zi20Var2.i = null;
                zi20Var2.j = null;
                zi20Var2.m = 3;
                thB = gct.b(objA);
                if (thB == null) {
                    tfj.i(ofyVar.a(), "VideoUploadWorker", rr4.l("Finished video ", wi20Var2.a), null, 12);
                    objC = ppi.a();
                } else {
                    objC = c(wi20Var2, hh20Var2, thB, zi20Var2);
                }
                if (objC == obj2) {
                    return objC;
                }
            } catch (CancellationException e2) {
                e = e2;
                hh20Var2 = hh20Var3;
                wi20Var2 = wi20Var3;
                cancellationException = e;
                if (Build.VERSION.SDK_INT >= 31) {
                    throw cancellationException;
                }
                throw cancellationException;
            }
        }
        return obj2;
    }
}
