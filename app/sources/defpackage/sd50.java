package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.android.gms.internal.measurement.zzdw;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class sd50 extends ge50 {
    public final /* synthetic */ String f;
    public final /* synthetic */ String g;
    public final /* synthetic */ Context h;
    public final /* synthetic */ Bundle i;
    public final /* synthetic */ je50 j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sd50(je50 je50Var, String str, String str2, Context context, Bundle bundle) {
        super(je50Var);
        this.f = str;
        this.g = str2;
        this.h = context;
        this.i = bundle;
        this.j = je50Var;
    }

    @Override // defpackage.ge50
    public final void a() {
        boolean z;
        String str;
        String str2;
        String str3;
        try {
            String str4 = this.f;
            if (this.g != null && str4 != null) {
                try {
                    Class.forName("com.google.firebase.analytics.FirebaseAnalytics", false, je50.class.getClassLoader());
                } catch (ClassNotFoundException unused) {
                    z = true;
                }
            }
            z = false;
            h750 h750VarAsInterface = null;
            if (z) {
                str3 = this.g;
                str2 = this.f;
                str = this.j.a;
            } else {
                str = null;
                str2 = null;
                str3 = null;
            }
            cn1.x(this.h);
            je50 je50Var = this.j;
            try {
                h750VarAsInterface = x850.asInterface(nx9.c(this.h, nx9.c, ModuleDescriptor.MODULE_ID).b("com.google.android.gms.measurement.internal.AppMeasurementDynamiteService"));
            } catch (DynamiteModule$LoadingException e) {
                je50Var.f(e, true, false);
            }
            je50Var.i = h750VarAsInterface;
            if (this.j.i == null) {
                Log.w(this.j.a, "Failed to connect to measurement client.");
                return;
            }
            int iA = nx9.a(this.h, ModuleDescriptor.MODULE_ID);
            int iD = nx9.d(this.h, ModuleDescriptor.MODULE_ID, false);
            zzdw zzdwVar = new zzdw(106000L, Math.max(iA, iD), iD < iA, str, str2, str3, this.i, ne20.u(this.h));
            h750 h750Var = this.j.i;
            cn1.x(h750Var);
            h750Var.initialize(new ngn(this.h), zzdwVar, this.b);
        } catch (Exception e2) {
            this.j.f(e2, true, false);
        }
    }
}
