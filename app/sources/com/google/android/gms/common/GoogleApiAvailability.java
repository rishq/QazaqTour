package com.google.android.gms.common;

import android.R;
import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.q;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.internal.zab;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import defpackage.ap30;
import defpackage.c8n;
import defpackage.cn1;
import defpackage.cn3;
import defpackage.co30;
import defpackage.d6e;
import defpackage.d8n;
import defpackage.dp30;
import defpackage.fbu;
import defpackage.g8i;
import defpackage.gjf;
import defpackage.ho30;
import defpackage.iyu;
import defpackage.k1f;
import defpackage.keh;
import defpackage.kn30;
import defpackage.ko30;
import defpackage.ln30;
import defpackage.mn30;
import defpackage.mo30;
import defpackage.o1f;
import defpackage.oo30;
import defpackage.p1f;
import defpackage.psg;
import defpackage.so30;
import defpackage.szr;
import defpackage.um30;
import defpackage.uo30;
import defpackage.usu;
import defpackage.xo30;
import defpackage.yj;
import defpackage.zn30;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class GoogleApiAvailability extends a {
    public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
    private String zac;
    private co30 zad;
    private static final Object zaa = new Object();
    private static final GoogleApiAvailability zab = new GoogleApiAvailability();
    public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE = a.GOOGLE_PLAY_SERVICES_VERSION_CODE;

    public static GoogleApiAvailability getInstance() {
        return zab;
    }

    public static final Task zaj(gjf gjfVar, gjf... gjfVarArr) {
        o1f o1fVar;
        cn1.y(gjfVar, "Requested API must not be null.");
        for (gjf gjfVar2 : gjfVarArr) {
            cn1.y(gjfVar2, "Requested API must not be null.");
        }
        ArrayList arrayList = new ArrayList(gjfVarArr.length + 1);
        arrayList.add(gjfVar);
        arrayList.addAll(Arrays.asList(gjfVarArr));
        synchronized (o1f.s) {
            cn1.y(o1f.t, "Must guarantee manager is non-null before using getInstance");
            o1fVar = o1f.t;
        }
        o1fVar.getClass();
        xo30 xo30Var = new xo30(arrayList);
        ap30 ap30Var = o1fVar.o;
        ap30Var.sendMessage(ap30Var.obtainMessage(2, xo30Var));
        return xo30Var.b();
    }

    public Task<Void> checkApiAvailability(k1f k1fVar, k1f... k1fVarArr) {
        return zaj(k1fVar, k1fVarArr).onSuccessTask(usu.c);
    }

    public int getClientVersion(Context context) {
        AtomicBoolean atomicBoolean = p1f.a;
        return keh.N(context, context.getPackageName());
    }

    public Dialog getErrorDialog(Fragment fragment, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return zaa(fragment.requireContext(), i, new mo30(fragment, getErrorResolutionIntent(fragment.requireContext(), i, DateTokenConverter.CONVERTER_KEY), i2), onCancelListener, null);
    }

    @Override // com.google.android.gms.common.a
    public Intent getErrorResolutionIntent(Context context, int i, String str) {
        return super.getErrorResolutionIntent(context, i, str);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context, ConnectionResult connectionResult) {
        PendingIntent pendingIntent;
        int i = connectionResult.c;
        return (i == 0 || (pendingIntent = connectionResult.d) == null) ? getErrorResolutionPendingIntent(context, i, 0) : pendingIntent;
    }

    public final String getErrorString(int i) {
        AtomicBoolean atomicBoolean = p1f.a;
        return ConnectionResult.Z(i);
    }

    @Override // com.google.android.gms.common.a
    public int isGooglePlayServicesAvailable(Context context) {
        return isGooglePlayServicesAvailable(context, a.GOOGLE_PLAY_SERVICES_VERSION_CODE);
    }

    public final boolean isUserResolvableError(int i) {
        AtomicBoolean atomicBoolean = p1f.a;
        return i == 1 || i == 2 || i == 3 || i == 9;
    }

    public Task<Void> makeGooglePlayServicesAvailable(Activity activity) {
        int i = GOOGLE_PLAY_SERVICES_VERSION_CODE;
        cn1.t("makeGooglePlayServicesAvailable must be called from the main thread");
        int iIsGooglePlayServicesAvailable = isGooglePlayServicesAvailable(activity, i);
        if (iIsGooglePlayServicesAvailable == 0) {
            return Tasks.d(null);
        }
        mn30 mn30VarM = mn30.m(activity);
        mn30VarM.l(new ConnectionResult(iIsGooglePlayServicesAvailable, null, null), 0);
        return mn30VarM.n();
    }

    public void setDefaultNotificationChannelId(Context context, String str) {
        Object systemService = context.getSystemService("notification");
        cn1.x(systemService);
        cn1.x(((NotificationManager) systemService).getNotificationChannel(str));
        synchronized (zaa) {
            this.zac = str;
        }
    }

    public boolean showErrorDialogFragment(Activity activity, int i, yj yjVar, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogZaa = zaa(activity, i, null, onCancelListener, new um30(this, activity, i, yjVar));
        if (dialogZaa == null) {
            return false;
        }
        zah(activity, dialogZaa, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public void showErrorNotification(Context context, ConnectionResult connectionResult) {
        zac(context, connectionResult.c, null, getErrorResolutionPendingIntent(context, connectionResult));
        zae(context, connectionResult, false);
    }

    public final Dialog zaa(Context context, int i, so30 so30Var, DialogInterface.OnCancelListener onCancelListener, DialogInterface.OnClickListener onClickListener) {
        if (i == 0) {
            return null;
        }
        TypedValue typedValue = new TypedValue();
        context.getTheme().resolveAttribute(R.attr.alertDialogTheme, typedValue, true);
        AlertDialog.Builder builder = "Theme.Dialog.Alert".equals(context.getResources().getResourceEntryName(typedValue.resourceId)) ? new AlertDialog.Builder(context, 5) : null;
        if (builder == null) {
            builder = new AlertDialog.Builder(context);
        }
        builder.setMessage(ho30.c(i, context));
        if (onCancelListener != null) {
            builder.setOnCancelListener(onCancelListener);
        }
        String strE = ho30.e(i, context);
        DialogInterface.OnClickListener onClickListener2 = so30Var;
        if (strE != null) {
            if (so30Var == null) {
                onClickListener2 = onClickListener;
            }
            builder.setPositiveButton(strE, onClickListener2);
        }
        String strA = ho30.a(i, context);
        if (strA != null) {
            builder.setTitle(strA);
        }
        Log.w("GoogleApiAvailability", fbu.f(i, "Creating dialog for Google Play services availability issue. ConnectionResult="), new IllegalArgumentException());
        return builder.create();
    }

    public final boolean zab(Activity activity, g8i g8iVar, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog dialogZaa = zaa(activity, i, new oo30(getErrorResolutionIntent(activity, i, DateTokenConverter.CONVERTER_KEY), g8iVar), onCancelListener, null);
        if (dialogZaa == null) {
            return false;
        }
        zah(activity, dialogZaa, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public final void zac(Context context, int i, String str, PendingIntent pendingIntent) {
        String str2;
        int i2;
        Log.w("GoogleApiAvailability", d6e.h(i, "GMS core API Availability. ConnectionResult=", ", tag=null"), new IllegalArgumentException());
        if (i == 18) {
            zai(context);
            return;
        }
        if (pendingIntent == null) {
            if (i == 6) {
                Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
                return;
            }
            return;
        }
        String strB = ho30.b(i, context);
        String strD = ho30.d(i, context);
        Resources resources = context.getResources();
        Object systemService = context.getSystemService("notification");
        cn1.x(systemService);
        NotificationManager notificationManager = (NotificationManager) systemService;
        d8n d8nVar = new d8n(context);
        d8nVar.p();
        d8nVar.f(true);
        d8nVar.k(strB);
        c8n c8nVar = new c8n();
        c8nVar.a(strD);
        d8nVar.x(c8nVar);
        PackageManager packageManager = context.getPackageManager();
        Boolean boolValueOf = cn3.k;
        if (boolValueOf == null) {
            boolValueOf = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
            cn3.k = boolValueOf;
        }
        boolean zBooleanValue = boolValueOf.booleanValue();
        int i3 = R.drawable.stat_sys_warning;
        if (zBooleanValue) {
            int i4 = context.getApplicationInfo().icon;
            if (i4 != 0) {
                i3 = i4;
            }
            d8nVar.v(i3);
            d8nVar.s(2);
            if (cn3.f0(context)) {
                d8nVar.a(2131231032, pendingIntent, resources.getString(com.qazaqtour.qazaqtour.R.string.common_open_on_phone));
            } else {
                d8nVar.i(pendingIntent);
            }
        } else {
            d8nVar.v(R.drawable.stat_sys_warning);
            d8nVar.y(resources.getString(com.qazaqtour.qazaqtour.R.string.common_google_play_services_notification_ticker));
            d8nVar.z(System.currentTimeMillis());
            d8nVar.i(pendingIntent);
            d8nVar.j(strD);
        }
        synchronized (zaa) {
            str2 = this.zac;
        }
        if (str2 == null) {
            str2 = "com.google.android.gms.availability";
            NotificationChannel notificationChannel = notificationManager.getNotificationChannel("com.google.android.gms.availability");
            String string = context.getResources().getString(com.qazaqtour.qazaqtour.R.string.common_google_play_services_notification_channel_name);
            if (notificationChannel == null) {
                notificationManager.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", string, 4));
            } else if (!string.contentEquals(notificationChannel.getName())) {
                notificationChannel.setName(string);
                notificationManager.createNotificationChannel(notificationChannel);
            }
        }
        d8nVar.h(str2);
        Notification notificationC = d8nVar.c();
        if (i == 1 || i == 2 || i == 3) {
            p1f.a.set(false);
            i2 = 10436;
        } else {
            i2 = 39789;
        }
        notificationManager.notify(i2, notificationC);
    }

    public final boolean zad(Context context, ConnectionResult connectionResult, int i) {
        PendingIntent errorResolutionPendingIntent;
        if (psg.R(context) || (errorResolutionPendingIntent = getErrorResolutionPendingIntent(context, connectionResult)) == null) {
            return false;
        }
        int i2 = connectionResult.c;
        int i3 = GoogleApiActivity.c;
        Intent intent = new Intent(context, (Class<?>) GoogleApiActivity.class);
        intent.putExtra("pending_intent", errorResolutionPendingIntent);
        intent.putExtra("failing_client_id", i);
        intent.putExtra("notify_manager", true);
        zac(context, i2, null, uo30.a(uo30.a | 134217728, context, intent));
        zae(context, connectionResult, false);
        return true;
    }

    public final void zae(Context context, ConnectionResult connectionResult, boolean z) {
        Integer num = connectionResult.f;
        int iIntValue = num == null ? -1 : num.intValue();
        zab zabVar = new zab(iIntValue, connectionResult.c, System.currentTimeMillis(), context.getPackageName(), z);
        co30 dp30Var = this.zad;
        if (dp30Var == null) {
            dp30Var = new dp30(context);
            this.zad = dp30Var;
        }
        ((dp30) dp30Var).c(zabVar);
    }

    public final Dialog zaf(Activity activity, DialogInterface.OnCancelListener onCancelListener) {
        ProgressBar progressBar = new ProgressBar(activity, null, R.attr.progressBarStyleLarge);
        progressBar.setIndeterminate(true);
        progressBar.setVisibility(0);
        AlertDialog.Builder builder = new AlertDialog.Builder(activity);
        builder.setView(progressBar);
        builder.setMessage(ho30.c(18, activity));
        builder.setPositiveButton("", (DialogInterface.OnClickListener) null);
        AlertDialog alertDialogCreate = builder.create();
        zah(activity, alertDialogCreate, "GooglePlayServicesUpdatingDialog", onCancelListener);
        return alertDialogCreate;
    }

    public final ln30 zag(Context context, kn30 kn30Var) {
        IntentFilter intentFilter = new IntentFilter("android.intent.action.PACKAGE_ADDED");
        intentFilter.addDataScheme("package");
        ln30 ln30Var = new ln30(kn30Var);
        szr.J(context, ln30Var, intentFilter);
        ln30Var.a(context);
        if (isUninstalledAppPossiblyUpdating(context, "com.google.android.gms")) {
            return ln30Var;
        }
        kn30Var.a();
        ln30Var.b();
        return null;
    }

    public final void zah(Activity activity, Dialog dialog, String str, DialogInterface.OnCancelListener onCancelListener) {
        try {
            if (activity instanceof q) {
                SupportErrorDialogFragment.c0(dialog, onCancelListener).b0(((q) activity).getSupportFragmentManager(), str);
                return;
            }
        } catch (NoClassDefFoundError unused) {
        }
        ErrorDialogFragment.a(dialog, onCancelListener).show(activity.getFragmentManager(), str);
    }

    public final void zai(Context context) {
        new zn30(this, context).sendEmptyMessageDelayed(1, 120000L);
    }

    @Override // com.google.android.gms.common.a
    public int isGooglePlayServicesAvailable(Context context, int i) {
        return super.isGooglePlayServicesAvailable(context, i);
    }

    public Task<Void> checkApiAvailability(gjf gjfVar, gjf... gjfVarArr) {
        return zaj(gjfVar, gjfVarArr).onSuccessTask(iyu.c);
    }

    public PendingIntent getErrorResolutionPendingIntent(Context context, int i, int i2) {
        return getErrorResolutionPendingIntent(context, i, i2, null);
    }

    public void showErrorNotification(Context context, int i) {
        zac(context, i, null, getErrorResolutionPendingIntent(context, i, 0, "n"));
    }

    public boolean showErrorDialogFragment(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        Dialog errorDialog = getErrorDialog(activity, i, i2, onCancelListener);
        if (errorDialog == null) {
            return false;
        }
        zah(activity, errorDialog, "GooglePlayServicesErrorDialog", onCancelListener);
        return true;
    }

    public boolean showErrorDialogFragment(Activity activity, int i, int i2) {
        return showErrorDialogFragment(activity, i, i2, (DialogInterface.OnCancelListener) null);
    }

    public Dialog getErrorDialog(Activity activity, int i, int i2, DialogInterface.OnCancelListener onCancelListener) {
        return zaa(activity, i, new ko30(getErrorResolutionIntent(activity, i, DateTokenConverter.CONVERTER_KEY), activity, i2), onCancelListener, null);
    }

    public Dialog getErrorDialog(Fragment fragment, int i, int i2) {
        return getErrorDialog(fragment, i, i2, (DialogInterface.OnCancelListener) null);
    }

    public Dialog getErrorDialog(Activity activity, int i, int i2) {
        return getErrorDialog(activity, i, i2, (DialogInterface.OnCancelListener) null);
    }
}
