package com.google.android.gms.oss.licenses;

import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ScrollView;
import android.widget.TextView;
import defpackage.gs50;
import defpackage.mk1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class OssLicensesActivity extends mk1 {
    zzd zza;
    private com.google.android.gms.internal.oss_licenses.zzg zzb;
    private String zzc = "";
    private ScrollView zzd = null;
    private TextView zze = null;
    private int zzf = 0;
    private zze zzg;

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public void onCreate(Bundle bundle) {
        OssLicensesActivity ossLicensesActivity;
        super.onCreate(bundle);
        zza.zza(this);
        setContentView(R.layout.libraries_social_licenses_license_activity);
        TextView textView = (TextView) findViewById(R.id.license_activity_textview);
        this.zze = textView;
        textView.setText(getString(R.string.license_is_loading));
        this.zzg = zze.zza(this);
        this.zzb = (com.google.android.gms.internal.oss_licenses.zzg) getIntent().getParcelableExtra("license");
        if (getSupportActionBar() != null) {
            getSupportActionBar().z(this.zzb.b);
            getSupportActionBar().r(true);
            getSupportActionBar().q(true);
            getSupportActionBar().w();
        }
        zzd zzdVarZzb = zze.zzb(this, this.zzg.zzd(getPackageName()));
        this.zza = zzdVarZzb;
        this.zzd = (ScrollView) findViewById(zzdVarZzb.zza.getIdentifier("license_activity_scrollview", "id", zzdVarZzb.zzb));
        zzd zzdVar = this.zza;
        this.zze = (TextView) findViewById(zzdVar.zza.getIdentifier("license_activity_textview", "id", zzdVar.zzb));
        String strZze = this.zzg.zze(this.zzb);
        this.zzc = strZze;
        if (strZze == null || strZze.isEmpty()) {
            com.google.android.gms.internal.oss_licenses.zzg zzgVar = this.zzb;
            ossLicensesActivity = this;
            ossLicensesActivity.zzc = gs50.a(ossLicensesActivity, "third_party_licenses", zzgVar.c, zzgVar.d, R.raw.keep_third_party_licenses);
        } else {
            ossLicensesActivity = this;
        }
        String string = ossLicensesActivity.zzc;
        if (string == null) {
            string = ossLicensesActivity.getString(R.string.license_content_error);
            ossLicensesActivity.zzc = string;
        }
        ossLicensesActivity.zze.setText(string);
        if (ossLicensesActivity.zzf == 0) {
            return;
        }
        ossLicensesActivity.zzd.post(new zzf(ossLicensesActivity));
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }

    @Override // android.app.Activity
    public void onRestoreInstanceState(Bundle bundle) {
        super.onRestoreInstanceState(bundle);
        this.zzf = bundle.getInt("scroll_pos");
    }

    @Override // androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        TextView textView = this.zze;
        if (textView == null || this.zzd == null) {
            return;
        }
        bundle.putInt("scroll_pos", this.zze.getLayout().getLineStart(textView.getLayout().getLineForVertical(this.zzd.getScrollY())));
    }

    public final /* synthetic */ ScrollView zza() {
        return this.zzd;
    }

    public final /* synthetic */ TextView zzb() {
        return this.zze;
    }

    public final /* synthetic */ int zzc() {
        return this.zzf;
    }
}
