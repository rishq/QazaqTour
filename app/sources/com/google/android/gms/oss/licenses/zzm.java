package com.google.android.gms.oss.licenses;

import android.content.Context;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import defpackage.a82;
import defpackage.cn1;
import defpackage.gs50;
import defpackage.hey;
import defpackage.jq30;
import defpackage.s740;
import defpackage.tnt;
import defpackage.v31;
import defpackage.w470;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class zzm extends a82 {
    private List zza;
    private final zze zzb;

    public zzm(Context context, zze zzeVar) {
        super(context.getApplicationContext());
        this.zzb = zzeVar;
    }

    @Override // defpackage.b2j
    public final /* synthetic */ void deliverResult(Object obj) {
        List list = (List) obj;
        this.zza = list;
        super.deliverResult(list);
    }

    @Override // defpackage.a82
    public final Object loadInBackground() {
        int iIndexOf;
        String[] strArrSplit = gs50.a(getContext().getApplicationContext(), "third_party_license_metadata", 0L, -1, R.raw.keep_third_party_licenses).split("\n");
        ArrayList arrayList = new ArrayList(strArrSplit.length);
        for (String str : strArrSplit) {
            int iIndexOf2 = str.indexOf(32);
            String[] strArrSplit2 = str.substring(0, iIndexOf2).split(ServerSentEventKt.COLON);
            if (strArrSplit2.length != 2 || iIndexOf2 <= 0) {
                Object[] objArr = {str};
                StringBuilder sb = new StringBuilder(50);
                char c = 0;
                int i = 0;
                while (c <= 0 && (iIndexOf = "Invalid license meta-data line:\n%s".indexOf("%s", i)) != -1) {
                    sb.append((CharSequence) "Invalid license meta-data line:\n%s", i, iIndexOf);
                    sb.append(objArr[0]);
                    i = iIndexOf + 2;
                    c = 1;
                }
                sb.append((CharSequence) "Invalid license meta-data line:\n%s", i, 34);
                if (c <= 0) {
                    sb.append(" [");
                    sb.append(objArr[0]);
                    sb.append(']');
                }
                throw new IllegalStateException(sb.toString());
            }
            arrayList.add(new com.google.android.gms.internal.oss_licenses.zzg(Integer.parseInt(strArrSplit2[1]), Long.parseLong(strArrSplit2[0]), str.substring(iIndexOf2 + 1)));
        }
        Collections.sort(arrayList);
        zzk zzkVarZzc = this.zzb.zzc();
        Task taskDoRead = zzkVarZzc.doRead(new zzj(zzkVarZzc, arrayList));
        cn1.y(taskDoRead, "Task must not be null");
        cn1.y(TimeUnit.SECONDS, "TimeUnit must not be null");
        s740 s740Var = new s740();
        hey heyVar = new hey(s740Var);
        jq30 jq30Var = new jq30(Looper.getMainLooper(), (byte) 0);
        jq30Var.postDelayed(new v31(heyVar, (byte) 15), 2000L);
        taskDoRead.addOnCompleteListener(new tnt(jq30Var, heyVar, s740Var));
        w470 w470Var = heyVar.a;
        try {
            Tasks.await(w470Var);
            return w470Var.isSuccessful() ? (List) w470Var.getResult() : arrayList;
        } catch (InterruptedException | ExecutionException e) {
            Log.w("OssLicensesLoader", "Error getting license list from service: ".concat(String.valueOf(e.getMessage())));
            return arrayList;
        }
    }

    @Override // defpackage.b2j
    public final void onStartLoading() {
        List list = this.zza;
        if (list != null) {
            super.deliverResult(list);
        } else {
            forceLoad();
        }
    }

    @Override // defpackage.b2j
    public final void onStopLoading() {
        cancelLoad();
    }
}
