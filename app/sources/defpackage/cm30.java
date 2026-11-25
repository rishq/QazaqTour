package defpackage;

import android.app.Activity;
import com.google.gson.Gson;
import com.userleap.internal.data.ReplayRequest;
import io.netty.handler.codec.http.multipart.DiskFileUpload;
import java.io.File;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class cm30 {
    public static final cm30 c = new cm30();
    public final mj6 a = al6.J(dm30.a);
    public final dl30 b = new dl30();

    public final void a(File file, String str) {
        File file2 = new File(file.getParentFile(), d6e.m(file.getName(), DiskFileUpload.postfix));
        try {
            zxc.d(file2, str);
            if (file2.renameTo(file)) {
                return;
            }
        } catch (IOException unused) {
        }
        boolean z = file2.delete() || !file2.exists();
        dl30.g(this.b, "Failed to update the session upload queue", null, "file: " + file.getName() + ", temp file removed: " + z, 26);
    }

    /* JADX WARN: Code duplicated, block: B:9:0x0025  */
    public final File b() {
        File file;
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        if (activityM != null) {
            file = new File(activityM.getApplicationContext().getFilesDir(), "sprig_queue");
            if (!file.exists() && !file.mkdir()) {
                file = null;
            }
        } else {
            file = null;
        }
        if (file != null) {
            File file2 = new File(file, "sprig_queue_records.json");
            if (file2.exists() || file2.createNewFile()) {
                return file2;
            }
        }
        return null;
    }

    public final am30[] c() {
        File fileB = b();
        if (fileB == null) {
            return new am30[0];
        }
        String strC = zxc.c(fileB);
        if (strC.length() == 0) {
            return new am30[0];
        }
        Object objFromJson = new Gson().fromJson(strC, (Class<Object>) am30[].class);
        objFromJson.getClass();
        return (am30[]) objFromJson;
    }

    public final void d(ReplayRequest replayRequest) {
        if (replayRequest.getSessionRecorderOutcome() instanceof yh30) {
            am30 am30Var = new am30(replayRequest.getSurveyId(), replayRequest);
            File fileB = b();
            if (fileB == null) {
                return;
            }
            ln1.f0(this.a, null, null, new s1z(this, fileB, am30Var, null, (byte) 12), 3);
        }
    }
}
