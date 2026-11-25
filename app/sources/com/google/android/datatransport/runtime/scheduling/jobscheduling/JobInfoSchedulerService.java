package com.google.android.datatransport.runtime.scheduling.jobscheduling;

import android.app.job.JobParameters;
import android.app.job.JobService;
import android.util.Base64;
import defpackage.bi10;
import defpackage.br00;
import defpackage.iu;
import defpackage.q5r;
import defpackage.qv2;
import defpackage.rt60;
import defpackage.z21;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class JobInfoSchedulerService extends JobService {
    public static final /* synthetic */ int b = 0;

    @Override // android.app.job.JobService
    public final boolean onStartJob(JobParameters jobParameters) {
        String string = jobParameters.getExtras().getString("backendName");
        String string2 = jobParameters.getExtras().getString("extras");
        int i = jobParameters.getExtras().getInt("priority");
        int i2 = jobParameters.getExtras().getInt("attemptNumber");
        br00.b(getApplicationContext());
        rt60 rt60VarA = qv2.a();
        rt60VarA.F(string);
        rt60VarA.d = q5r.b(i);
        if (string2 != null) {
            rt60VarA.c = Base64.decode(string2, 0);
        }
        iu iuVar = br00.a().d;
        ((Executor) iuVar.e).execute(new bi10(iuVar, rt60VarA.b(), i2, new z21(this, jobParameters, (byte) 16)));
        return true;
    }

    @Override // android.app.job.JobService
    public final boolean onStopJob(JobParameters jobParameters) {
        return true;
    }
}
