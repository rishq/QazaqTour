package com.userleap.internal.sessions.util;

import android.content.Context;
import android.media.MediaCodec;
import android.media.MediaMuxer;
import android.opengl.EGL14;
import android.opengl.EGLContext;
import android.opengl.EGLDisplay;
import android.opengl.EGLSurface;
import android.view.Surface;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import defpackage.an1;
import defpackage.byc;
import defpackage.dl30;
import defpackage.ect;
import defpackage.fct;
import defpackage.fti;
import defpackage.gct;
import defpackage.km30;
import defpackage.mpi;
import defpackage.opi;
import defpackage.si30;
import defpackage.w52;
import defpackage.y9a;
import defpackage.z58;
import java.io.File;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B#\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lcom/userleap/internal/sessions/util/ReplayEncoderWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "Lkm30;", "videoEncoder", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;Lkm30;)V", "userleap_release"}, k = 1, mv = {1, 8, 0})
public final class ReplayEncoderWorker extends CoroutineWorker {
    public final km30 i;
    public final dl30 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ReplayEncoderWorker(Context context, WorkerParameters workerParameters, km30 km30Var) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        km30Var.getClass();
        this.i = km30Var;
        this.j = new dl30();
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        Object fctVar;
        Object fctVar2;
        z58 inputData = getInputData();
        inputData.getClass();
        String strW = fti.W(inputData, "directory");
        if (strW == null) {
            return new mpi();
        }
        File file = new File(strW);
        try {
            ect ectVar = gct.c;
            File[] fileArrListFiles = file.listFiles();
            fctVar = fileArrListFiles != null ? w52.X(fileArrListFiles) : null;
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        dl30 dl30Var = this.j;
        if (thB != null) {
            dl30.g(dl30Var, "ReplayEncoderWorker: Error loading files", null, "Error loading files: " + thB, 26);
        }
        if (gct.b(fctVar) != null) {
            fctVar = y9a.b;
        }
        List list = (List) fctVar;
        if (list == null || list.isEmpty()) {
            dl30.g(dl30Var, "ReplayEncoderWorker: No files to encode", null, null, 30);
            byc.h(file);
            return new mpi();
        }
        File file2 = new File(file, "recording.mp4");
        String path = file2.getPath();
        path.getClass();
        km30 km30Var = this.i;
        km30Var.getClass();
        try {
            km30Var.a(path, list);
            km30Var.b(list);
            si30.a.a(new SprigEvent(EventName.REPLAY_RENDERING_COMPLETED, null));
            fctVar2 = Unit.a;
        } catch (Throwable th2) {
            ect ectVar3 = gct.c;
            fctVar2 = new fct(th2);
        }
        Throwable thB2 = gct.b(fctVar2);
        if (thB2 != null) {
            dl30.g(km30Var.k, "Error encoding video", null, "Error encoding video: " + thB2 + ", outVideoFilePath: " + path + ", images count: " + list.size(), 26);
        }
        MediaCodec mediaCodec = km30Var.a;
        if (mediaCodec != null) {
            mediaCodec.stop();
            mediaCodec.release();
        }
        km30Var.a = null;
        EGLDisplay eGLDisplay = km30Var.g;
        if (eGLDisplay == null || eGLDisplay.equals(EGL14.EGL_NO_DISPLAY)) {
            eGLDisplay = null;
        }
        if (eGLDisplay != null) {
            EGLSurface eGLSurface = km30Var.i;
            if (eGLSurface != null) {
                EGL14.eglDestroySurface(eGLDisplay, eGLSurface);
            }
            EGLContext eGLContext = km30Var.h;
            if (eGLContext != null) {
                EGL14.eglDestroyContext(eGLDisplay, eGLContext);
            }
            EGL14.eglReleaseThread();
            EGL14.eglTerminate(eGLDisplay);
        }
        Surface surface = km30Var.j;
        if (surface != null) {
            surface.release();
        }
        km30Var.j = null;
        km30Var.g = EGL14.EGL_NO_DISPLAY;
        km30Var.h = EGL14.EGL_NO_CONTEXT;
        km30Var.i = EGL14.EGL_NO_SURFACE;
        MediaMuxer mediaMuxer = km30Var.b;
        if (mediaMuxer != null) {
            mediaMuxer.stop();
            mediaMuxer.release();
        }
        km30Var.b = null;
        km30Var.c = -1;
        km30Var.d = 0L;
        Throwable thB3 = gct.b(fctVar2);
        if (thB3 != null) {
            dl30.g(dl30Var, "ReplayEncoderWorker: Error encoding", null, "Error encoding: " + thB3, 26);
            byc.h(file);
            return new mpi();
        }
        Pair[] pairArr = {new Pair("file name", file2.getPath())};
        an1 an1Var = new an1((byte) 1);
        Pair pair = pairArr[0];
        an1Var.e(pair.c, (String) pair.b);
        return new opi(an1Var.b());
    }

    public /* synthetic */ ReplayEncoderWorker(Context context, WorkerParameters workerParameters, km30 km30Var, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, workerParameters, (i & 4) != 0 ? new km30() : km30Var);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ReplayEncoderWorker(Context context, WorkerParameters workerParameters) {
        this(context, workerParameters, null, 4, null);
        context.getClass();
        workerParameters.getClass();
    }
}
