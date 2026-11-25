package com.userleap.internal.sessions.util;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.CoroutineWorker;
import androidx.work.WorkerParameters;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import defpackage.aaa;
import defpackage.byc;
import defpackage.dl30;
import defpackage.ect;
import defpackage.eo1;
import defpackage.fct;
import defpackage.fti;
import defpackage.gct;
import defpackage.m330;
import defpackage.m6t;
import defpackage.mpi;
import defpackage.npi;
import defpackage.p6t;
import defpackage.ppi;
import defpackage.s6t;
import defpackage.t6t;
import defpackage.tnt;
import defpackage.usk;
import defpackage.z58;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.io.File;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import okhttp3.OkHttpClient;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/userleap/internal/sessions/util/UploadWorker;", "Landroidx/work/CoroutineWorker;", "Landroid/content/Context;", "appContext", "Landroidx/work/WorkerParameters;", "params", "<init>", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "userleap_release"}, k = 1, mv = {1, 8, 0})
public final class UploadWorker extends CoroutineWorker {
    public final dl30 i;
    public final m330 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UploadWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.i = new dl30();
        this.j = new m330((byte) 2);
    }

    @Override // androidx.work.CoroutineWorker
    public final Object a(Continuation continuation) {
        Object fctVar;
        String string;
        z58 inputData = getInputData();
        inputData.getClass();
        String strW = fti.W(inputData, "file name");
        if (strW == null) {
            return new mpi();
        }
        z58 inputData2 = getInputData();
        inputData2.getClass();
        String strW2 = fti.W(inputData2, "upload URL");
        if (strW2 == null) {
            return new mpi();
        }
        SharedPreferences sharedPreferences = getApplicationContext().getSharedPreferences("sprig_upload_data", 0);
        int i = sharedPreferences.getInt(strW2, 1);
        dl30 dl30Var = this.i;
        if (i > 5) {
            b();
            dl30.g(dl30Var, "UploadWorker: Invalid URL or too many attempts", null, "URL payload: " + strW2 + ", attempt: " + i, 26);
            return new mpi();
        }
        try {
            ect ectVar = gct.c;
            if (!new File(strW).exists()) {
                dl30.g(dl30Var, "UploadWorker: File does not exist", null, "File does not exist at path ".concat(strW), 26);
                return new mpi();
            }
            s6t s6tVar = t6t.Companion;
            File file = new File(strW);
            Pattern pattern = usk.e;
            usk uskVarS = eo1.s("video/mp4");
            s6tVar.getClass();
            fctVar = new p6t(uskVarS, file);
            if (fctVar instanceof fct) {
                fctVar = null;
            }
            t6t t6tVar = (t6t) fctVar;
            if (t6tVar == null) {
                b();
                dl30.g(dl30Var, "UploadWorker: Failed to prepare upload", null, "Failed to prepare upload for file at path ".concat(strW), 26);
                return new mpi();
            }
            m330 m330Var = this.j;
            m330Var.getClass();
            try {
                tnt tntVar = (tnt) m330Var.c;
                aaa aaaVar = aaa.b;
                aaaVar.getClass();
                string = new JSONObject(tntVar.c("/2/environments/integrations/upload", strW2, aaaVar)).getJSONObject("upload").getString(RtspHeaders.Values.URL);
                string.getClass();
            } catch (Exception e) {
                dl30.g((dl30) m330Var.d, "Failed to generate upload url", "", "error: " + e + ", payload: " + strW2, 24);
                string = "";
            }
            m6t m6tVar = new m6t();
            m6tVar.h(string);
            m6tVar.f("PUT", t6tVar);
            if (FirebasePerfOkHttpClient.execute(new OkHttpClient().newCall(m6tVar.b())).b()) {
                b();
                return ppi.a();
            }
            sharedPreferences.edit().putInt(strW2, i + 1).apply();
            return new npi();
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
    }

    public final void b() {
        try {
            ect ectVar = gct.c;
            z58 inputData = getInputData();
            inputData.getClass();
            String strW = fti.W(inputData, "directory");
            if (strW != null) {
                byc.h(new File(strW));
            }
        } catch (Throwable unused) {
            ect ectVar2 = gct.c;
        }
    }
}
