package com.google.android.gms.oss.licenses;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.MenuItem;
import androidx.fragment.app.a;
import androidx.fragment.app.y;
import defpackage.mk1;
import defpackage.rr4;
import io.ktor.http.LinkHeader;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class OssLicensesMenuActivity extends mk1 {
    private static String zza;
    private boolean zzb;
    private zze zzc;

    public static void setActivityTitle(String str) {
        zza = str;
    }

    public static boolean zza(Context context, String str) {
        InputStream inputStreamOpenRawResource = null;
        try {
            Resources resources = context.getResources();
            inputStreamOpenRawResource = resources.openRawResource(resources.getIdentifier(str, "raw", resources.getResourcePackageName(R.id.license_list)));
            boolean z = inputStreamOpenRawResource.available() > 0;
            try {
                inputStreamOpenRawResource.close();
            } catch (IOException unused) {
            }
            return z;
        } catch (Resources.NotFoundException | IOException unused2) {
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused3) {
                }
            }
            return false;
        } catch (Throwable th) {
            if (inputStreamOpenRawResource != null) {
                try {
                    inputStreamOpenRawResource.close();
                } catch (IOException unused4) {
                }
            }
            throw th;
        }
    }

    @Override // androidx.fragment.app.q, androidx.activity.ComponentActivity, defpackage.lg5, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.zzc = zze.zza(this);
        zza.zza(this);
        setContentView(R.layout.libraries_social_licenses_license_menu_activity);
        boolean z = false;
        if (zza(this, "third_party_licenses") && zza(this, "third_party_license_metadata")) {
            z = true;
        }
        this.zzb = z;
        if (zza == null) {
            Intent intent = getIntent();
            if (intent.hasExtra(LinkHeader.Parameters.Title)) {
                zza = intent.getStringExtra(LinkHeader.Parameters.Title);
                Log.w("OssLicensesMenuActivity", "The intent based title is deprecated. Use OssLicensesMenuActivity.setActivityTitle(title) instead.");
            }
        }
        String str = zza;
        if (str != null) {
            setTitle(str);
        }
        if (getSupportActionBar() != null) {
            getSupportActionBar().q(true);
        }
        String strZzd = this.zzc.zzd(getPackageName());
        zzd zzdVarZzb = zze.zzb(this, strZzd);
        if (!this.zzb) {
            if (bundle == null) {
                zze.zza(this);
                int iZzf = zze.zzf(zzdVarZzb);
                if (((zzc) getSupportFragmentManager().E(iZzf)) == null) {
                    zzc zzcVar = new zzc();
                    y supportFragmentManager = getSupportFragmentManager();
                    a aVarD = rr4.d(supportFragmentManager, supportFragmentManager);
                    aVarD.j(iZzf, zzcVar, null, 1);
                    aVarD.i();
                    return;
                }
                return;
            }
            return;
        }
        if (bundle == null) {
            zze.zza(this);
            int iZzf2 = zze.zzf(zzdVarZzb);
            if (((zzp) getSupportFragmentManager().E(iZzf2)) == null) {
                zzp zzpVar = new zzp();
                if (strZzd != null) {
                    Bundle bundle2 = new Bundle();
                    bundle2.putString("license_activity_package_name", strZzd);
                    zzpVar.setArguments(bundle2);
                }
                y supportFragmentManager2 = getSupportFragmentManager();
                a aVarD2 = rr4.d(supportFragmentManager2, supportFragmentManager2);
                aVarD2.j(iZzf2, zzpVar, null, 1);
                aVarD2.i();
            }
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        finish();
        return true;
    }
}
