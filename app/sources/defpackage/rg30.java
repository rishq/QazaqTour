package defpackage;

import android.app.Activity;
import android.content.Context;
import android.media.MediaMetadataRetriever;
import com.userleap.EventName;
import com.userleap.SprigEvent;
import com.userleap.internal.data.GenerateVideoUploadUrlPayload;
import com.userleap.internal.data.ReplayRequest;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Pattern;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.text.StringsKt;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class rg30 {
    public static volatile boolean g;
    public static lek i;
    public static Context j;
    public mj30 b;
    public Integer e;
    public static rg30 f = new ug30();
    public static final AtomicReference h = new AtomicReference(null);
    public final LinkedHashMap a = new LinkedHashMap();
    public final dl30 c = new dl30();
    public final LinkedHashMap d = new LinkedHashMap();

    public final void a() {
        wf30 wf30Var = (wf30) h.getAndSet(null);
        if (wf30Var == null) {
            return;
        }
        g = true;
        iyu.f();
        dl30.g(this.c, "Shut down replays due to max main thread MS threshold being exceeded", null, wf30Var.b, 26);
        si30 si30Var = si30.a;
        si30.c("Session replay capture is shut down. Reason: " + wf30Var.a, null, 0, 6);
    }

    public final void b(ni30 ni30Var) {
        si30 si30Var = si30.a;
        LinkedHashMap linkedHashMap = this.a;
        Continuation continuation = null;
        si30.c("Cleaning up session state. Reason: " + ni30Var + ", Active requests: " + linkedHashMap.size(), null, 0, 6);
        this.b = null;
        this.e = null;
        for (ReplayRequest replayRequest : linkedHashMap.values()) {
            if (replayRequest != null) {
                URL sessionRecordingFileUrl = replayRequest.getSessionRecordingFileUrl();
                if (sessionRecordingFileUrl != null) {
                    try {
                        File file = new File(sessionRecordingFileUrl.toURI());
                        if (file.exists()) {
                            boolean zDelete = file.delete();
                            si30 si30Var2 = si30.a;
                            si30.c("Cleanup file: " + file.getPath() + ", Deleted: " + zDelete, null, 0, 6);
                        }
                    } catch (Exception e) {
                        si30 si30Var3 = si30.a;
                        si30.c(rr4.l("Failed to delete recording file: ", e.getMessage()), ezw.ERROR, 0, 4);
                    }
                }
                replayRequest.setSessionRecorderOutcome(null);
                replayRequest.setSessionRecordingFileUrl(null);
            }
        }
        linkedHashMap.clear();
        this.d.clear();
        cm30 cm30Var = cm30.c;
        File fileB = cm30Var.b();
        if (fileB != null) {
            ln1.f0(cm30Var.a, null, null, new qh10(cm30Var, fileB, continuation, (byte) 18), 3);
        }
        si30 si30Var4 = si30.a;
        si30.c("Session state cleaned up. Reason: " + ni30Var, null, 0, 6);
        a();
    }

    public final void c(ReplayRequest replayRequest) {
        this.b = null;
        this.a.put(Integer.valueOf(replayRequest.getSurveyId()), null);
        this.d.put(Integer.valueOf(replayRequest.getSurveyId()), null);
        URL sessionRecordingFileUrl = replayRequest.getSessionRecordingFileUrl();
        if (sessionRecordingFileUrl != null) {
            try {
                new File(sessionRecordingFileUrl.toURI()).delete();
            } catch (Exception unused) {
                Unit unit = Unit.a;
            }
        }
        a();
    }

    public final void d(ReplayRequest replayRequest) {
        String responseGroupUid;
        usk uskVarS;
        if (((ReplayRequest) this.a.get(Integer.valueOf(replayRequest.getSurveyId()))) == null) {
            c(replayRequest);
            return;
        }
        if (replayRequest.getSessionRecorderOutcome() instanceof yh30) {
            eg30 eg30Var = new eg30(this, replayRequest, (byte) 0);
            mi30 sessionRecorderOutcome = replayRequest.getSessionRecorderOutcome();
            Unit unit = null;
            yh30 yh30Var = sessionRecorderOutcome instanceof yh30 ? (yh30) sessionRecorderOutcome : null;
            if (yh30Var != null) {
                pi30 pi30Var = pi30.b;
                Activity activityM = pi30.m();
                if (activityM == null) {
                    k530.f("Context is null");
                    return;
                }
                tnt tntVar = new tnt(activityM.getApplicationContext(), 2);
                GenerateVideoUploadUrlPayload generateVideoUploadUrlPayload = replayRequest.getGenerateVideoUploadUrlPayload();
                if (generateVideoUploadUrlPayload == null || (responseGroupUid = generateVideoUploadUrlPayload.getResponseGroupUid()) == null) {
                    responseGroupUid = "";
                }
                String strG = tntVar.g();
                List<vh30> list = yh30Var.b;
                ArrayList arrayList = new ArrayList(jz4.q(10, list));
                for (vh30 vh30Var : list) {
                    bqj bqjVar = new bqj();
                    bqjVar.put(LinkHeader.Parameters.Type, vh30Var.b.toString());
                    bqjVar.put("timestampUnixMs", Long.valueOf(vh30Var.a));
                    String str = vh30Var.c;
                    if (str != null) {
                        bqjVar.put("name", str);
                    }
                    Integer num = vh30Var.d;
                    if (num != null) {
                        bqjVar.put("surveyId", Integer.valueOf(num.intValue()));
                    }
                    arrayList.add(bqjVar.b());
                }
                Map mapE = sjk.e(new Pair("surveyId", Integer.valueOf(replayRequest.getSurveyId())), new Pair("responseGroupUuid", responseGroupUid), new Pair("eventDigest", arrayList), new Pair("userAgent", strG));
                zk30.b.getClass();
                String str2 = zk30.C;
                m330 m330Var = new m330(eg30Var, yh30Var, (byte) 1);
                s6t s6tVar = t6t.Companion;
                String string = new JSONObject(mapE).toString();
                string.getClass();
                Pattern pattern = usk.e;
                try {
                    uskVarS = eo1.s("application/json; charset=utf-8");
                } catch (IllegalArgumentException unused) {
                    uskVarS = null;
                }
                s6tVar.getClass();
                r6t r6tVarB = s6t.b(string, uskVarS);
                pi9 pi9Var = pi9.a;
                ln1.f0(al6.J(yn8.b), null, null, new lo00((Object) tntVar, (Object) r6tVarB, (Object) str2, (Object) m330Var, (Continuation) null, (byte) 10), 3);
                unit = Unit.a;
            }
            if (unit == null) {
                eg30Var.invoke(new zf30(new IllegalStateException("ReplayCaptureOutcome was not a success")));
            }
        }
    }

    public final void e(ReplayRequest replayRequest, mi30 mi30Var) {
        Long lP0;
        Boolean hasQuestions;
        boolean z = mi30Var instanceof yh30;
        dl30 dl30Var = this.c;
        LinkedHashMap linkedHashMap = this.a;
        if (!z) {
            if (mi30Var instanceof uh30) {
                replayRequest.setSessionRecorderOutcome(mi30Var);
                linkedHashMap.put(Integer.valueOf(replayRequest.getSurveyId()), replayRequest);
                Exception exc = ((uh30) mi30Var).a;
                String string = exc.toString();
                if (exc instanceof CancellationException) {
                    si30 si30Var = si30.a;
                    si30.c(rr4.l("Recording cancelled: ", string), ezw.WARNING, 0, 4);
                    dl30.i(dl30Var, "Recording cancelled", null, string, null, 58);
                } else {
                    si30 si30Var2 = si30.a;
                    si30.c(rr4.l("Error recording session: ", string), ezw.ERROR, 0, 4);
                    dl30.g(dl30Var, "Error recording session", null, string, 26);
                }
                a();
                return;
            }
            return;
        }
        URL url = ((yh30) mi30Var).a;
        url.getClass();
        MediaMetadataRetriever mediaMetadataRetriever = new MediaMetadataRetriever();
        try {
            try {
                mediaMetadataRetriever.setDataSource(new File(url.toURI()).getAbsolutePath());
                String strExtractMetadata = mediaMetadataRetriever.extractMetadata(9);
                lP0 = strExtractMetadata != null ? StringsKt.p0(10, strExtractMetadata) : null;
                try {
                    ect ectVar = gct.c;
                    mediaMetadataRetriever.release();
                    Unit unit = Unit.a;
                } catch (Throwable unused) {
                    ect ectVar2 = gct.c;
                }
            } catch (Throwable unused2) {
                ect ectVar3 = gct.c;
                lP0 = null;
            }
        } catch (Exception unused3) {
            ect ectVar4 = gct.c;
            mediaMetadataRetriever.release();
            Unit unit2 = Unit.a;
            lP0 = null;
            if (lP0 == null) {
            }
            replayRequest.setSessionRecorderOutcome(mi30Var);
            replayRequest.setSessionRecordingFileUrl(url);
            hasQuestions = replayRequest.getHasQuestions();
            if (hasQuestions != null) {
            }
            d(replayRequest);
            return;
        } catch (Throwable th) {
            try {
                ect ectVar5 = gct.c;
                mediaMetadataRetriever.release();
                Unit unit3 = Unit.a;
                throw th;
            } catch (Throwable unused4) {
                ect ectVar6 = gct.c;
                throw th;
            }
        }
        if (lP0 == null && lP0.longValue() < 3000) {
            String str = "Survey ID: " + replayRequest.getSurveyId() + ", duration: " + lP0 + "ms";
            si30 si30Var3 = si30.a;
            si30.c("Discarding session replay shorter than 3000ms. ".concat(str), null, 0, 6);
            dl30.h(dl30Var, "Discarding session replay shorter than 3000ms", str, null, null, 58);
            try {
                new File(((yh30) mi30Var).a.toURI()).delete();
            } catch (Throwable unused5) {
                ect ectVar7 = gct.c;
            }
            c(replayRequest);
            si30.a.a(new SprigEvent(EventName.REPLAY_CAPTURE_STOPPED, new JSONObject(d6e.w("reason", "REPLAY_TOO_SHORT"))));
            return;
        }
        replayRequest.setSessionRecorderOutcome(mi30Var);
        replayRequest.setSessionRecordingFileUrl(url);
        hasQuestions = replayRequest.getHasQuestions();
        if (hasQuestions != null || !hasQuestions.booleanValue()) {
            d(replayRequest);
            return;
        }
        Boolean bool = (Boolean) this.d.get(Integer.valueOf(replayRequest.getSurveyId()));
        if (bool != null ? bool.booleanValue() : false) {
            d(replayRequest);
        } else if (linkedHashMap.get(Integer.valueOf(replayRequest.getSurveyId())) != null) {
            cm30.c.d(replayRequest);
        } else {
            c(replayRequest);
        }
    }

    public final void f(ni30 ni30Var) {
        ni30Var.getClass();
        si30 si30Var = si30.a;
        si30.c("Shutting down session replay capture. Reason: " + ni30Var, null, 0, 6);
        g = true;
        h.set(null);
        pi30 pi30Var = pi30.b;
        Activity activityM = pi30.m();
        Context applicationContext = activityM != null ? activityM.getApplicationContext() : null;
        if (applicationContext == null) {
            si30.c("Could not cancel pending replay work: no context available.", ezw.WARNING, 0, 4);
        } else {
            try {
                y830 y830VarD = y830.d(applicationContext);
                y830VarD.getClass();
                y830VarD.a("ReplayEncoderWorker");
                y830VarD.a("UploadWorker");
                si30.c("Cancelled pending replay encode and upload work.", null, 0, 6);
            } catch (Exception e) {
                si30 si30Var2 = si30.a;
                si30.c(rr4.l("Could not cancel pending replay work: ", e.getMessage()), ezw.WARNING, 0, 4);
            }
        }
        mj30 mj30Var = this.b;
        if (mj30Var != null) {
            mj30Var.d(ni30Var);
        }
        b(ni30Var);
        iyu.f();
        si30.c("Session replay capture is shut down. Reason: " + ni30Var, null, 0, 6);
    }

    public final void g(ReplayRequest replayRequest) {
        if (g || h.get() != null) {
            si30 si30Var = si30.a;
            si30.c(d6e.h(replayRequest.getSurveyId(), "Ignoring replay request for survey ", ": session replay capture is turned off."), null, 0, 6);
            dl30.i(this.c, "Ignoring replay request: session replay capture is turned off", null, d6e.h(replayRequest.getSurveyId(), "Survey ID: ", ". turnOffSessionReplayCapture() was called. Replays stay off until the app is restarted."), null, 58);
            return;
        }
        if (this.b == null) {
            pi30 pi30Var = pi30.b;
            Activity activityM = pi30.m();
            if (activityM == null) {
                dl30.g(this.c, "Can't start recording", null, "Activity is null", 26);
                return;
            }
            Context applicationContext = activityM.getApplicationContext();
            applicationContext.getClass();
            if (i == null) {
                Context applicationContext2 = applicationContext.getApplicationContext();
                lek lekVar = new lek(this, (byte) 1);
                applicationContext2.registerComponentCallbacks(lekVar);
                i = lekVar;
                j = applicationContext2;
            }
            if (activityM.getFilesDir().getUsableSpace() > 32505856) {
                this.e = Integer.valueOf(activityM.getApplicationContext().getResources().getConfiguration().orientation);
                replayRequest.setSessionRecorderOutcome(null);
                this.a.put(Integer.valueOf(replayRequest.getSurveyId()), replayRequest);
                mj30 mj30VarF = sh30.a.f(replayRequest);
                this.b = mj30VarF;
                mj30VarF.record();
            }
        }
    }

    public final void h(ni30 ni30Var) {
        ni30Var.getClass();
        si30 si30Var = si30.a;
        si30.c("Stopping recording. Reason: " + ni30Var, null, 0, 6);
        mj30 mj30Var = this.b;
        if (mj30Var != null) {
            mj30Var.d(ni30Var);
        }
        this.e = null;
        if (ni30Var != ni30.RECORDING_COMPLETE) {
            b(ni30Var);
        }
    }
}
