package com.google.android.gms.oss.licenses;

import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import defpackage.b2j;
import defpackage.c2j;
import defpackage.cn1;
import defpackage.e2j;
import defpackage.g2j;
import defpackage.h2j;
import defpackage.k530;
import defpackage.ln1;
import defpackage.ut3;
import defpackage.yvw;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzp extends Fragment implements c2j {
    private ListView zza;
    private ArrayAdapter zzb;
    private zzd zzc;
    private String zzd;
    private zze zze;
    private Context zzf;

    @Override // androidx.fragment.app.Fragment
    public final void onAttach(Context context) {
        super.onAttach(context);
        this.zzf = context;
        this.zze = zze.zza(context);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Bundle arguments;
        super.onCreate(bundle);
        if (bundle == null && (arguments = getArguments()) != null) {
            this.zzd = arguments.getString("license_activity_package_name");
        }
        String packageName = this.zzd;
        if (packageName == null) {
            packageName = this.zzf.getPackageName();
            this.zzd = packageName;
        }
        this.zzc = zze.zzb(this.zzf, packageName);
    }

    @Override // defpackage.c2j
    public final b2j onCreateLoader(int i, Bundle bundle) {
        return new zzm(this.zzf, this.zze);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        zzd zzdVar = this.zzc;
        return layoutInflater.inflate(zzdVar.zza.getIdentifier("license_menu_fragment", "layout", zzdVar.zzb), viewGroup, false);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        q activity = getActivity();
        if (activity != null) {
            g2j g2jVar = ((h2j) activity.getSupportLoaderManager()).b;
            boolean z = g2jVar.d;
            yvw yvwVar = g2jVar.c;
            if (z) {
                k530.f("Called while creating a loader");
                return;
            }
            if (Looper.getMainLooper() != Looper.myLooper()) {
                k530.f("destroyLoader must be called on the main thread");
                return;
            }
            yvwVar.getClass();
            e2j e2jVar = (e2j) ut3.h0(yvwVar, 54321);
            if (e2jVar != null) {
                e2jVar.l();
                yvwVar.getClass();
                int iM = ln1.m(yvwVar.e, 54321, yvwVar.c);
                if (iM >= 0) {
                    Object[] objArr = yvwVar.d;
                    Object obj = objArr[iM];
                    Object obj2 = ut3.b;
                    if (obj != obj2) {
                        objArr[iM] = obj2;
                        yvwVar.b = true;
                    }
                }
            }
        }
    }

    @Override // defpackage.c2j
    public final /* bridge */ /* synthetic */ void onLoadFinished(b2j b2jVar, Object obj) {
        this.zzb.clear();
        this.zzb.addAll((List) obj);
        this.zzb.notifyDataSetChanged();
    }

    @Override // defpackage.c2j
    public final void onLoaderReset(b2j b2jVar) {
        this.zzb.clear();
        this.zzb.notifyDataSetChanged();
    }

    @Override // androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        super.onViewCreated(view, bundle);
        q activity = getActivity();
        cn1.x(activity);
        activity.getSupportLoaderManager().b(54321, this);
        zzd zzdVar = this.zzc;
        this.zza = (ListView) view.findViewById(zzdVar.zza.getIdentifier("license_list", "id", zzdVar.zzb));
        zzo zzoVar = new zzo(this, activity);
        this.zzb = zzoVar;
        this.zza.setAdapter((ListAdapter) zzoVar);
        this.zza.setOnItemClickListener(new zzn(this));
    }

    public final /* synthetic */ zzd zza() {
        return this.zzc;
    }

    public final /* synthetic */ Context zzb() {
        return this.zzf;
    }
}
