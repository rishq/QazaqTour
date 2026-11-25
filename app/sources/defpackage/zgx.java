package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.google.firebase.analytics.connector.internal.AnalyticsConnectorRegistrar;
import java.time.Instant;
import java.time.ZoneOffset;
import java.time.ZonedDateTime;
import kotlin.coroutines.g;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class zgx implements g, xy0, sg5, mx9 {
    public static zgx c;
    public final /* synthetic */ byte b;

    public /* synthetic */ zgx(byte b) {
        this.b = b;
    }

    public static ZonedDateTime b(zgx zgxVar, String str, int i) {
        Object fctVar;
        pu10 pu10Var = new pu10((byte) 28);
        str.getClass();
        try {
            ect ectVar = gct.c;
            fctVar = Instant.parse(str).atZone(ZoneOffset.ofTotalSeconds(i));
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            fctVar = new fct(th);
        }
        Throwable thB = gct.b(fctVar);
        if (thB != null) {
            fctVar = pu10Var.invoke(thB);
        }
        return (ZonedDateTime) fctVar;
    }

    @Override // defpackage.mx9
    public lx9 a(Context context, String str, kx9 kx9Var) {
        int iB;
        lx9 lx9Var = new lx9();
        int iC = kx9Var.c(context, str);
        lx9Var.a = iC;
        int i = 1;
        int i2 = 0;
        if (iC != 0) {
            iB = kx9Var.b(context, str, false);
            lx9Var.b = iB;
        } else {
            iB = kx9Var.b(context, str, true);
            lx9Var.b = iB;
        }
        int i3 = lx9Var.a;
        if (i3 == 0) {
            if (iB == 0) {
                i = 0;
            }
            lx9Var.c = i;
            return lx9Var;
        }
        i2 = i3;
        if (i2 >= iB) {
            i = -1;
        }
        lx9Var.c = i;
        return lx9Var;
    }

    @Override // defpackage.xy0
    public void g(Bundle bundle) {
        if (Log.isLoggable("FirebaseCrashlytics", 3)) {
            Log.d("FirebaseCrashlytics", "Skipping logging Crashlytics event to Firebase, no Firebase Analytics", null);
        }
    }

    @Override // defpackage.sg5
    public Object j(lxc lxcVar) {
        return AnalyticsConnectorRegistrar.lambda$getComponents$0(lxcVar);
    }

    public String toString() {
        switch (this.b) {
            case 0:
                return "ReusedSlotId";
            default:
                return super.toString();
        }
    }
}
