package com.google.firebase.messaging;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.j52;
import defpackage.jq6;
import defpackage.tuc;
import defpackage.tzs;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class RemoteMessage extends AbstractSafeParcelable {
    public static final Parcelable.Creator<RemoteMessage> CREATOR = new tzs();
    public final Bundle b;
    public j52 c;
    public tuc d;

    public RemoteMessage(Bundle bundle) {
        this.b = bundle;
    }

    public final Map Z() {
        j52 j52Var = this.c;
        if (j52Var == null) {
            j52Var = new j52(0);
            Bundle bundle = this.b;
            for (String str : bundle.keySet()) {
                Object obj = bundle.get(str);
                if (obj instanceof String) {
                    String str2 = (String) obj;
                    if (!str.startsWith("google.") && !str.startsWith("gcm.") && !str.equals("from") && !str.equals("message_type") && !str.equals("collapse_key")) {
                        j52Var.put(str, str2);
                    }
                }
            }
            this.c = j52Var;
        }
        return j52Var;
    }

    public final String e0() {
        return this.b.getString("google.to");
    }

    public final void n0(Intent intent) {
        intent.putExtras(this.b);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.t0(parcel, 2, this.b);
        jq6.F0(iE0, parcel);
    }
}
