package defpackage;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Context;
import com.google.android.gms.common.Feature;
import com.google.android.gms.location.ActivityRecognitionClient;
import com.google.android.gms.location.ActivityTransitionRequest;
import com.google.android.gms.location.SleepSegmentRequest;
import com.google.android.gms.location.zzb;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class b040 extends k1f implements ActivityRecognitionClient {
    public static final fi1 b = new fi1("ActivityRecognition.API", new xm30((byte) 6), new rh1());

    public b040(Activity activity) {
        super(activity, activity, b, oh1.a0, j1f.c);
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task removeActivityTransitionUpdates(PendingIntent pendingIntent) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new vo30((Object) pendingIntent, (byte) 2);
        feyVarBuilder.d = (short) 2406;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task removeActivityUpdates(PendingIntent pendingIntent) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new vwh((Object) pendingIntent, (byte) 18);
        feyVarBuilder.d = (short) 2402;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task removeSleepSegmentUpdates(PendingIntent pendingIntent) {
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new ug10(pendingIntent, (byte) 4);
        feyVarBuilder.d = (short) 2411;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task requestActivityTransitionUpdates(ActivityTransitionRequest activityTransitionRequest, PendingIntent pendingIntent) {
        activityTransitionRequest.e = getContextAttributionTag();
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new f000((Object) activityTransitionRequest, (Object) pendingIntent, (byte) 7);
        feyVarBuilder.d = (short) 2405;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task requestActivityUpdates(long j, PendingIntent pendingIntent) {
        cn1.o("intervalMillis can't be negative.", j >= 0);
        cn1.z("Must set intervalMillis.", j != Long.MIN_VALUE);
        zzb zzbVar = new zzb(j, true, null, null, null, false, null, 0L, null);
        zzbVar.j = getContextAttributionTag();
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new ne20(zzbVar, pendingIntent, (byte) 6);
        feyVarBuilder.d = (short) 2401;
        return doWrite(feyVarBuilder.a());
    }

    @Override // com.google.android.gms.location.ActivityRecognitionClient
    public final Task requestSleepSegmentUpdates(PendingIntent pendingIntent, SleepSegmentRequest sleepSegmentRequest) {
        cn1.y(pendingIntent, "PendingIntent must be specified.");
        fey feyVarBuilder = gey.builder();
        feyVarBuilder.a = new mxt(this, pendingIntent, sleepSegmentRequest);
        feyVarBuilder.c = new Feature[]{ov60.a};
        feyVarBuilder.d = (short) 2410;
        return doRead(feyVarBuilder.a());
    }

    public b040(Context context) {
        super(context, null, b, oh1.a0, j1f.c);
    }
}
