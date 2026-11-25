package defpackage;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteException;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build;
import android.os.Parcel;
import android.os.RemoteException;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.NotificationManagerCompat;
import androidx.core.graphics.drawable.IconCompat;
import com.qazaqtour.qazaqtour.R;
import com.google.android.gms.ads.internal.offline.buffering.zza;
import java.io.IOException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import java.util.Timer;
import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class cg50 extends l540 implements vk40 {
    public static final /* synthetic */ int i = 0;
    public final HashMap b;
    public final Context c;
    public final pa50 d;
    public final g370 e;
    public final cf50 f;
    public String g;
    public String h;

    public cg50(Context context, cf50 cf50Var, g370 g370Var, pa50 pa50Var) {
        super("com.google.android.gms.ads.internal.offline.IOfflineUtils");
        this.b = new HashMap();
        this.c = context;
        this.d = pa50Var;
        this.e = g370Var;
        this.f = cf50Var;
    }

    public static void b4(Context context, pa50 pa50Var, cf50 cf50Var, String str, String str2) {
        c4(context, pa50Var, cf50Var, str, str2, new HashMap());
    }

    public static void c4(Context context, pa50 pa50Var, cf50 cf50Var, String str, String str2, Map map) {
        String strB;
        String str3 = true != g470.A.g.a(context) ? "offline" : "online";
        if (pa50Var != null) {
            f000 f000VarA = pa50Var.a();
            f000VarA.B("gqi", str);
            f000VarA.B("action", str2);
            f000VarA.B("device_connectivity", str3);
            f000VarA.B("event_timestamp", String.valueOf(System.currentTimeMillis()));
            for (Map.Entry entry : map.entrySet()) {
                f000VarA.B((String) entry.getKey(), (String) entry.getValue());
            }
            strB = ((pa50) f000VarA.d).a.f.b((ConcurrentHashMap) f000VarA.c);
        } else {
            strB = "";
        }
        String str4 = strB;
        g470.A.getClass();
        w040 w040Var = new w040(System.currentTimeMillis(), str, str4, 2);
        cf50Var.getClass();
        cf50Var.b(new f000((Object) cf50Var, (Object) w040Var, (byte) 21));
    }

    public static final PendingIntent e4(Context context, String str, String str2, String str3) {
        Intent intent = new Intent();
        intent.setAction(str);
        intent.putExtra("offline_notification_action", str);
        intent.putExtra("gws_query_id", str2);
        intent.putExtra("uri", str3);
        if (Build.VERSION.SDK_INT < 29 || !str.equals("offline_notification_clicked")) {
            intent.setClassName(context, "com.google.android.gms.ads.AdService");
            return PendingIntent.getService(context, 0, rx50.a(intent, 1140850688), 1140850688);
        }
        intent.setClassName(context, "com.google.android.gms.ads.NotificationHandlerActivity");
        return PendingIntent.getActivity(context, 0, rx50.a(intent, 201326592), 201326592);
    }

    public static String f4(int i2, String str) {
        Resources resourcesB = g470.A.g.b();
        if (resourcesB == null) {
            return str;
        }
        try {
            return resourcesB.getString(i2);
        } catch (Resources.NotFoundException unused) {
            return str;
        }
    }

    @Override // defpackage.vk40
    public final void Q1(h7g h7gVar, zza zzaVar) {
        Bitmap bitmapDecodeStream;
        String str;
        Context context = (Context) ngn.E3(h7gVar);
        String str2 = zzaVar.b;
        String str3 = zzaVar.c;
        String str4 = zzaVar.d;
        af50 af50Var = (af50) this.b.get(this.g);
        String str5 = af50Var == null ? "" : af50Var.a;
        o570 o570Var = g470.A.e;
        qa40 qa40Var = xa40.g8;
        qb40 qb40Var = qb40.d;
        wa40 wa40Var = qb40Var.c;
        wa40 wa40Var2 = qb40Var.c;
        NotificationChannel notificationChannel = new NotificationChannel("offline_notification_channel", "AdMob Offline Notifications", ((Integer) wa40Var.a(qa40Var)).intValue());
        notificationChannel.setShowBadge(false);
        ((NotificationManager) context.getSystemService(NotificationManager.class)).createNotificationChannel(notificationChannel);
        PendingIntent pendingIntentE4 = e4(context, "offline_notification_clicked", str3, str2);
        PendingIntent pendingIntentE5 = e4(context, "offline_notification_dismissed", str3, str2);
        d8n d8nVar = new d8n(context, "offline_notification_channel");
        if (TextUtils.isEmpty(str5)) {
            d8nVar.k(f4(R.string.offline_notification_title, "You are back online! Let's pick up where we left off"));
        } else {
            d8nVar.k(String.format(f4(R.string.offline_notification_title_with_advertiser, "You are back online! Continue learning about %s"), str5));
        }
        d8nVar.l(16, true);
        Notification notification = d8nVar.G;
        notification.deleteIntent = pendingIntentE5;
        d8nVar.h = pendingIntentE4;
        notification.icon = context.getApplicationInfo().icon;
        d8nVar.k = ((Integer) wa40Var2.a(xa40.f8)).intValue();
        if (!((Boolean) wa40Var2.a(xa40.h8)).booleanValue() || str4.isEmpty()) {
            bitmapDecodeStream = null;
        } else {
            try {
                bitmapDecodeStream = BitmapFactory.decodeStream(new URL(str4).openConnection().getInputStream());
            } catch (IOException unused) {
                bitmapDecodeStream = null;
            }
        }
        if (bitmapDecodeStream != null) {
            try {
                d8nVar.o(bitmapDecodeStream);
                b8n b8nVar = new b8n();
                IconCompat iconCompat = new IconCompat(1);
                iconCompat.b = bitmapDecodeStream;
                b8nVar.a = iconCompat;
                b8nVar.b = null;
                b8nVar.c = true;
                d8nVar.x(b8nVar);
            } catch (Resources.NotFoundException unused2) {
            }
        }
        NotificationManager notificationManager = (NotificationManager) context.getSystemService("notification");
        HashMap map = new HashMap();
        try {
            notificationManager.notify(str3, 54321, d8nVar.c());
            str = "offline_notification_impression";
        } catch (IllegalArgumentException e) {
            map.put("notification_not_shown_reason", e.getMessage());
            str = "offline_notification_failed";
        }
        g4(str3, str, map);
    }

    @Override // defpackage.vk40
    public final void Z3(h7g h7gVar) {
        bf50 bf50Var = (bf50) ngn.E3(h7gVar);
        Activity activity = bf50Var.a;
        eu30 eu30Var = bf50Var.b;
        this.g = bf50Var.c;
        this.h = bf50Var.d;
        if (((Boolean) qb40.d.c.a(xa40.e8)).booleanValue()) {
            i4(activity, eu30Var);
            return;
        }
        g4(this.g, "dialog_impression", l260.h);
        m170 m170Var = g470.A.c;
        AlertDialog.Builder builderJ = m170.j(activity);
        byte b = 1;
        builderJ.setTitle(f4(R.string.offline_opt_in_title, "Open ad when you're back online.")).setMessage(f4(R.string.offline_opt_in_message, "We'll send you a notification with a link to the advertiser site.")).setPositiveButton(f4(R.string.offline_opt_in_confirm, "OK"), new df50(this, activity, eu30Var, b)).setNegativeButton(f4(R.string.offline_opt_in_decline, "No thanks"), new ef50(this, eu30Var, b)).setOnCancelListener(new ag50(this, eu30Var, b));
        builderJ.create().show();
    }

    @Override // defpackage.l540
    public final boolean a4(int i2, Parcel parcel, Parcel parcel2) {
        switch (i2) {
            case 1:
                Intent intent = (Intent) m540.a(parcel, Intent.CREATOR);
                m540.b(parcel);
                p0(intent);
                break;
            case 2:
                h7g h7gVarN3 = ngn.n3(parcel.readStrongBinder());
                String string = parcel.readString();
                String string2 = parcel.readString();
                m540.b(parcel);
                Q1(h7gVarN3, new zza(string, string2, ""));
                break;
            case 3:
                h();
                break;
            case 4:
                h7g h7gVarN4 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                Z3(h7gVarN4);
                break;
            case 5:
                String[] strArrCreateStringArray = parcel.createStringArray();
                int[] iArrCreateIntArray = parcel.createIntArray();
                h7g h7gVarN5 = ngn.n3(parcel.readStrongBinder());
                m540.b(parcel);
                s0(strArrCreateStringArray, iArrCreateIntArray, h7gVarN5);
                break;
            case 6:
                h7g h7gVarN6 = ngn.n3(parcel.readStrongBinder());
                zza zzaVar = (zza) m540.a(parcel, zza.CREATOR);
                m540.b(parcel);
                Q1(h7gVarN6, zzaVar);
                break;
            default:
                return false;
        }
        parcel2.writeNoException();
        return true;
    }

    public final void d4(String str, b650 b650Var) {
        hd40 hd40Var;
        String string = "";
        String strP = b650Var.p();
        String strB = b650Var.b();
        if (TextUtils.isEmpty(strP)) {
            strP = strB != null ? strB : "";
        }
        hd40 hd40VarK = b650Var.k();
        if (hd40VarK != null) {
            try {
                string = hd40VarK.c().toString();
            } catch (RemoteException unused) {
            }
        }
        synchronized (b650Var) {
            hd40Var = b650Var.s;
        }
        Drawable drawable = null;
        if (hd40Var != null) {
            try {
                h7g h7gVarD = hd40Var.d();
                if (h7gVarD != null) {
                    drawable = (Drawable) ngn.E3(h7gVarD);
                }
            } catch (RemoteException unused2) {
            }
        }
        this.b.put(str, new af50(strP, string, drawable));
    }

    public final void g4(String str, String str2, Map map) {
        c4(this.c, this.d, this.f, str, str2, map);
    }

    @Override // defpackage.vk40
    public final void h() {
        this.f.b(new w030((Object) this.e, (byte) 15));
    }

    public final void h4() {
        boolean zZzg;
        Context context = this.c;
        try {
            m170 m170Var = g470.A.c;
            lk40 lk40VarA = m170.a(context);
            ngn ngnVar = new ngn(context);
            String str = this.h;
            String str2 = this.g;
            af50 af50Var = (af50) this.b.get(str2);
            zZzg = lk40VarA.zzg(ngnVar, new zza(str, str2, af50Var == null ? "" : af50Var.b));
            if (!zZzg) {
                try {
                    zZzg = lk40VarA.zzf(new ngn(context), this.h, this.g);
                } catch (RemoteException e) {
                    e = e;
                    zvz.U("Failed to schedule offline notification poster.", e);
                }
            }
        } catch (RemoteException e2) {
            e = e2;
            zZzg = false;
        }
        if (zZzg) {
            return;
        }
        this.f.a(this.g);
        g4(this.g, "offline_notification_worker_not_scheduled", l260.h);
    }

    public final void i4(Activity activity, eu30 eu30Var) {
        m170 m170Var = g470.A.c;
        if (NotificationManagerCompat.from(activity).areNotificationsEnabled()) {
            h4();
            j4(activity, eu30Var);
            return;
        }
        int i2 = Build.VERSION.SDK_INT;
        l260 l260Var = l260.h;
        if (i2 >= 33) {
            activity.requestPermissions(new String[]{"android.permission.POST_NOTIFICATIONS"}, 12345);
            g4(this.g, "asnpdi", l260Var);
            return;
        }
        AlertDialog.Builder builderJ = m170.j(activity);
        byte b = 0;
        builderJ.setTitle(f4(R.string.notifications_permission_title, "Allow app to send you notifications?")).setPositiveButton(f4(R.string.notifications_permission_confirm, "Allow"), new df50(this, activity, eu30Var, b)).setNegativeButton(f4(R.string.notifications_permission_decline, "Don't allow"), new ef50(this, eu30Var, b)).setOnCancelListener(new ag50(this, eu30Var, b));
        builderJ.create().show();
        g4(this.g, "rtsdi", l260Var);
    }

    public final void j4(Activity activity, eu30 eu30Var) {
        XmlResourceParser layout;
        AlertDialog alertDialogCreate;
        g470 g470Var = g470.A;
        m170 m170Var = g470Var.c;
        AlertDialog.Builder onCancelListener = m170.j(activity).setOnCancelListener(new z040(eu30Var, (byte) 3));
        Resources resourcesB = g470Var.g.b();
        if (resourcesB == null) {
            layout = null;
        } else {
            try {
                layout = resourcesB.getLayout(R.layout.offline_ads_dialog);
            } catch (Resources.NotFoundException unused) {
                layout = null;
            }
        }
        if (layout == null) {
            onCancelListener.setMessage(f4(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
            alertDialogCreate = onCancelListener.create();
        } else {
            try {
                View viewInflate = activity.getLayoutInflater().inflate(layout, (ViewGroup) null);
                onCancelListener.setView(viewInflate);
                String str = this.g;
                HashMap map = this.b;
                af50 af50Var = (af50) map.get(str);
                String str2 = af50Var == null ? "" : af50Var.a;
                if (!TextUtils.isEmpty(str2)) {
                    TextView textView = (TextView) viewInflate.findViewById(R.id.offline_dialog_advertiser_name);
                    textView.setVisibility(0);
                    textView.setText(str2);
                }
                af50 af50Var2 = (af50) map.get(this.g);
                Drawable drawable = af50Var2 != null ? af50Var2.c : null;
                if (drawable != null) {
                    ((ImageView) viewInflate.findViewById(R.id.offline_dialog_image)).setImageDrawable(drawable);
                }
                alertDialogCreate = onCancelListener.create();
                alertDialogCreate.getWindow().setBackgroundDrawable(new ColorDrawable(0));
            } catch (Resources.NotFoundException unused2) {
                onCancelListener.setMessage(f4(R.string.offline_dialog_text, "Thanks for your interest.\nWe will share more once you're back online."));
                alertDialogCreate = onCancelListener.create();
            }
        }
        alertDialogCreate.show();
        Timer timer = new Timer();
        timer.schedule(new bg50(alertDialogCreate, timer, eu30Var), 3000L);
    }

    @Override // defpackage.vk40
    public final void p0(Intent intent) {
        cf50 cf50Var = this.f;
        String stringExtra = intent.getStringExtra("offline_notification_action");
        if (stringExtra != null) {
            if (stringExtra.equals("offline_notification_clicked") || stringExtra.equals("offline_notification_dismissed")) {
                String stringExtra2 = intent.getStringExtra("gws_query_id");
                String stringExtra3 = intent.getStringExtra("uri");
                lp40 lp40Var = g470.A.g;
                Context context = this.c;
                boolean zA = lp40Var.a(context);
                HashMap map = new HashMap();
                char c = 2;
                if (stringExtra.equals("offline_notification_clicked")) {
                    map.put("offline_notification_action", "offline_notification_clicked");
                    c = true == zA ? (char) 1 : (char) 2;
                    map.put("obvs", String.valueOf(Build.VERSION.SDK_INT));
                    map.put("olaih", String.valueOf(stringExtra3.startsWith("http")));
                    try {
                        Intent launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage(stringExtra3);
                        if (launchIntentForPackage == null) {
                            launchIntentForPackage = new Intent("android.intent.action.VIEW");
                            launchIntentForPackage.setData(Uri.parse(stringExtra3));
                        }
                        launchIntentForPackage.addFlags(268435456);
                        context.startActivity(launchIntentForPackage);
                        map.put("olaa", "olas");
                    } catch (ActivityNotFoundException unused) {
                        map.put("olaa", "olaf");
                    }
                } else {
                    map.put("offline_notification_action", "offline_notification_dismissed");
                }
                g4(stringExtra2, "offline_notification_action", map);
                try {
                    SQLiteDatabase writableDatabase = cf50Var.getWritableDatabase();
                    if (c == 1) {
                        cf50Var.c.execute(new c86((Object) writableDatabase, (Object) stringExtra2, (Object) this.e, (byte) 17));
                    } else {
                        writableDatabase.delete("offline_buffered_pings", "gws_query_id = ? AND event_state = ?", new String[]{stringExtra2, Integer.toString(0)});
                    }
                } catch (SQLiteException e) {
                    zvz.T("Failed to get writable offline buffering database: ".concat(e.toString()));
                }
            }
        }
    }

    @Override // defpackage.vk40
    public final void s0(String[] strArr, int[] iArr, h7g h7gVar) {
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (strArr[i2].equals("android.permission.POST_NOTIFICATIONS")) {
                bf50 bf50Var = (bf50) ngn.E3(h7gVar);
                Activity activity = bf50Var.a;
                eu30 eu30Var = bf50Var.b;
                HashMap map = new HashMap();
                if (iArr[i2] == 0) {
                    map.put("dialog_action", "confirm");
                    h4();
                    j4(activity, eu30Var);
                } else {
                    map.put("dialog_action", "dismiss");
                    if (eu30Var != null) {
                        eu30Var.n();
                    }
                }
                g4(this.g, "asnpdc", map);
                return;
            }
        }
    }
}
