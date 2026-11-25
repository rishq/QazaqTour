package com.google.android.gms.oss.licenses;

import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class zzf implements Runnable {
    final /* synthetic */ OssLicensesActivity zza;

    public zzf(OssLicensesActivity ossLicensesActivity) {
        Objects.requireNonNull(ossLicensesActivity);
        this.zza = ossLicensesActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        OssLicensesActivity ossLicensesActivity = this.zza;
        ossLicensesActivity.zza().scrollTo(0, ossLicensesActivity.zzb().getLayout().getLineTop(ossLicensesActivity.zzb().getLayout().getLineForOffset(ossLicensesActivity.zzc())));
    }
}
