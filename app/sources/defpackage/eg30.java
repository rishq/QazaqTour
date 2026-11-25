package defpackage;

import android.app.Activity;
import com.userleap.internal.data.ReplayRequest;
import com.userleap.internal.sessions.util.UploadWorker;
import io.netty.handler.codec.http.HttpConstants;
import java.io.File;
import java.net.URL;
import java.util.Set;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class eg30 extends unh implements Function1 {
    public final /* synthetic */ byte h;
    public final /* synthetic */ rg30 i;
    public final /* synthetic */ ReplayRequest j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ eg30(rg30 rg30Var, ReplayRequest replayRequest, byte b) {
        super(1);
        this.h = b;
        this.i = rg30Var;
        this.j = replayRequest;
    }

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        URL sessionRecordingFileUrl;
        byte b = this.h;
        ReplayRequest replayRequest = this.j;
        rg30 rg30Var = this.i;
        switch (b) {
            case 0:
                og30 og30Var = (og30) obj;
                og30Var.getClass();
                rg30Var.a.put(Integer.valueOf(replayRequest.getSurveyId()), replayRequest);
                if (og30Var instanceof cg30) {
                    nj30 nj30Var = egc.B;
                    if (nj30Var == null) {
                        Intrinsics.l("instance");
                        throw null;
                    }
                    hpk hpkVarD = nj30Var.d(replayRequest);
                    eg30 eg30Var = new eg30(rg30Var, replayRequest, (byte) 1);
                    ReplayRequest replayRequest2 = (ReplayRequest) hpkVarD.c;
                    pi30 pi30Var = pi30.b;
                    Activity activityM = pi30.m();
                    if (activityM != null && (sessionRecordingFileUrl = replayRequest2.getSessionRecordingFileUrl()) != null) {
                        String absolutePath = new File(sessionRecordingFileUrl.toURI()).getAbsolutePath();
                        cm30.c.d(replayRequest2);
                        oh9 oh9Var = new oh9(UploadWorker.class);
                        ((Set) oh9Var.d).add("UploadWorker");
                        Pair[] pairArr = {new Pair("upload URL", replayRequest2.getGenerateVideoUploadUrlPayloadAsJsonString()), new Pair("file name", absolutePath), new Pair("directory", new File(absolutePath).getParent())};
                        an1 an1Var = new an1((byte) 1);
                        for (int i = 0; i < 3; i++) {
                            Pair pair = pairArr[i];
                            an1Var.e(pair.c, (String) pair.b);
                        }
                        ((t930) oh9Var.b).e = an1Var.b();
                        oh9Var.h(yy2.EXPONENTIAL, 1L, TimeUnit.MINUTES);
                        o8o o8oVarB = oh9Var.b();
                        y830.d(activityM).b(o8oVarB);
                        pi9 pi9Var = pi9.a;
                        ln1.f0(z0f.b, boj.a, null, new mc2(activityM, o8oVarB, eg30Var, hpkVarD, sessionRecordingFileUrl, null, HttpConstants.CR), 2);
                    }
                } else if (og30Var instanceof zf30) {
                    dl30.g(rg30Var.c, "Could not complete session replay", null, "Survey ID: " + replayRequest.getSurveyId() + ", error: " + ((zf30) og30Var).a, 26);
                    rg30Var.a();
                }
                return Unit.a;
            default:
                fj30 fj30Var = (fj30) obj;
                fj30Var.getClass();
                if (fj30Var instanceof zi30) {
                    rg30Var.c(replayRequest);
                } else if (fj30Var instanceof wi30) {
                    Exception exc = ((wi30) fj30Var).a;
                    boolean z = exc instanceof CancellationException;
                    dl30 dl30Var = rg30Var.c;
                    if (z) {
                        dl30.i(dl30Var, "Session replay upload cancelled", null, String.valueOf(exc), null, 58);
                    } else {
                        dl30.g(dl30Var, "Error uploading session replay", null, String.valueOf(exc), 26);
                    }
                    rg30Var.a();
                }
                return Unit.a;
        }
    }
}
