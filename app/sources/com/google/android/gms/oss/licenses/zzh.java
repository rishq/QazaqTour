package com.google.android.gms.oss.licenses;

import android.os.RemoteException;
import defpackage.gey;
import defpackage.hey;
import defpackage.mh1;
import java.util.Objects;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
final class zzh extends gey {
    final /* synthetic */ String zza;

    public zzh(zzk zzkVar, String str) {
        this.zza = str;
        Objects.requireNonNull(zzkVar);
    }

    @Override // defpackage.gey
    public final /* bridge */ /* synthetic */ void doExecute(mh1 mh1Var, hey heyVar) throws RemoteException {
        heyVar.b(((zzl) mh1Var).zzp(this.zza));
    }
}
