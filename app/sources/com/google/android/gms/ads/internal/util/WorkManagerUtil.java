package com.google.android.gms.ads.internal.util;

import android.content.Context;
import android.os.Parcel;
import com.google.android.gms.ads.internal.offline.buffering.OfflineNotificationPoster;
import com.google.android.gms.ads.internal.offline.buffering.OfflinePingSender;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import defpackage.a96;
import defpackage.h7g;
import defpackage.kt5;
import defpackage.l0n;
import defpackage.l540;
import defpackage.lk40;
import defpackage.m540;
import defpackage.ngn;
import defpackage.oh9;
import defpackage.s0f;
import defpackage.t930;
import defpackage.y830;
import defpackage.z58;
import defpackage.zvz;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class WorkManagerUtil extends l540 implements lk40 {
    public WorkManagerUtil() {
        super("com.google.android.gms.ads.internal.util.IWorkManagerUtil");
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
            String string = parcel.readString();
            String string2 = parcel.readString();
            m540.b(parcel);
            boolean zZzf = zzf(h7gVarN3, string, string2);
            parcel2.writeNoException();
            parcel2.writeInt(zZzf ? 1 : 0);
            return true;
        }
        if (i == 2) {
            h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
            m540.b(parcel);
            zze(h7gVarN4);
            parcel2.writeNoException();
            return true;
        }
        if (i != 3) {
            return false;
        }
        h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
        zza zzaVar = (zza) m540.a(parcel, zza.CREATOR);
        m540.b(parcel);
        boolean zZzg = zzg(h7gVarN5, zzaVar);
        parcel2.writeNoException();
        parcel2.writeInt(zZzg ? 1 : 0);
        return true;
    }

    @Override // defpackage.lk40
    public final void zze(h7g h7gVar) {
        Context context = (Context) ngn.E3(h7gVar);
        try {
            y830.e(context.getApplicationContext(), new kt5(new s0f((byte) 22, false)));
        } catch (IllegalStateException unused) {
        }
        try {
            y830 y830VarD = y830.d(context);
            y830VarD.a("offline_ping_sender_work");
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            l0n l0nVar = l0n.CONNECTED;
            l0nVar.getClass();
            a96 a96Var = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
            oh9 oh9Var = new oh9(OfflinePingSender.class);
            ((t930) oh9Var.b).j = a96Var;
            ((Set) oh9Var.d).add("offline_ping_sender_work");
            y830VarD.b(oh9Var.b());
        } catch (IllegalStateException e) {
            zvz.X("Failed to instantiate WorkManager.", e);
        }
    }

    @Override // defpackage.lk40
    public final boolean zzf(h7g h7gVar, String str, String str2) {
        return zzg(h7gVar, new zza(str, str2, ""));
    }

    @Override // defpackage.lk40
    public final boolean zzg(h7g h7gVar, zza zzaVar) throws Throwable {
        Context context = (Context) ngn.E3(h7gVar);
        try {
            y830.e(context.getApplicationContext(), new kt5(new s0f((byte) 22, false)));
        } catch (IllegalStateException unused) {
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        l0n l0nVar = l0n.CONNECTED;
        l0nVar.getClass();
        a96 a96Var = new a96(l0nVar, false, false, false, false, -1L, -1L, CollectionsKt.Q0(linkedHashSet));
        HashMap map = new HashMap();
        map.put("uri", zzaVar.b);
        map.put("gws_query_id", zzaVar.c);
        map.put("image_url", zzaVar.d);
        z58 z58Var = new z58(map);
        z58.e(z58Var);
        oh9 oh9Var = new oh9(OfflineNotificationPoster.class);
        t930 t930Var = (t930) oh9Var.b;
        t930Var.j = a96Var;
        t930Var.e = z58Var;
        ((Set) oh9Var.d).add("offline_notification_work");
        try {
            y830.d(context).b(oh9Var.b());
            return true;
        } catch (IllegalStateException e) {
            zvz.X("Failed to instantiate WorkManager.", e);
            return false;
        }
    }
}
