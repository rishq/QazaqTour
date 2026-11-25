package defpackage;

import android.app.job.JobParameters;
import android.net.Network;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public abstract class y3y {
    public static Network a(JobParameters jobParameters) {
        return jobParameters.getNetwork();
    }
}
