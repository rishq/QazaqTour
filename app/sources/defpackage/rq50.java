package defpackage;

import android.content.ComponentName;
import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.os.Parcelable;
import com.google.android.gms.ads.internal.client.zze;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class rq50 implements a150 {
    public final HashSet b = new HashSet();
    public final Context c;
    public final np40 d;

    public rq50(Context context, np40 np40Var) {
        this.c = context;
        this.d = np40Var;
    }

    /* JADX WARN: Code duplicated, block: B:79:0x00d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public final Bundle a() {
        String str;
        Bundle bundle;
        boolean z;
        Bundle bundle2;
        np40 np40Var = this.d;
        Context context = this.c;
        np40Var.getClass();
        HashSet<fp40> hashSet = new HashSet();
        synchronized (np40Var.a) {
            hashSet.addAll(np40Var.e);
            np40Var.e.clear();
        }
        Bundle bundle3 = new Bundle();
        mp40 mp40Var = np40Var.d;
        g620 g620Var = np40Var.c;
        synchronized (g620Var) {
            str = (String) g620Var.d;
        }
        synchronized (mp40Var.f) {
            try {
                bundle = new Bundle();
                if (!mp40Var.h.k()) {
                    bundle.putString("session_id", mp40Var.g);
                }
                bundle.putLong("basets", mp40Var.b);
                bundle.putLong("currts", mp40Var.a);
                bundle.putString("seq_num", str);
                bundle.putInt("preqs", mp40Var.c);
                bundle.putInt("preqs_in_session", mp40Var.d);
                bundle.putLong("time_in_session", mp40Var.e);
                bundle.putInt("pclick", mp40Var.i);
                bundle.putInt("pimp", mp40Var.j);
                int i = rm40.a;
                Context applicationContext = context.getApplicationContext();
                if (applicationContext != null) {
                    context = applicationContext;
                }
                int identifier = context.getResources().getIdentifier("Theme.Translucent", "style", "android");
                if (identifier == 0) {
                    zvz.V("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                } else {
                    try {
                        if (identifier == context.getPackageManager().getActivityInfo(new ComponentName(context.getPackageName(), "com.google.android.gms.ads.AdActivity"), 0).theme) {
                            z = true;
                            bundle.putBoolean("support_transparent_background", z);
                            synchronized (mp40Var.f) {
                                int i2 = mp40Var.k;
                            }
                            bundle.putInt("consent_form_action_identifier", i2);
                        } else {
                            zvz.V("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                        }
                    } catch (PackageManager.NameNotFoundException unused) {
                        zvz.W("Fail to fetch AdActivity theme");
                        zvz.V("Please set theme of AdActivity to @android:style/Theme.Translucent to enable transparent background interstitial ad.");
                    }
                }
                z = false;
                bundle.putBoolean("support_transparent_background", z);
                synchronized (mp40Var.f) {
                    int i3 = mp40Var.k;
                    bundle.putInt("consent_form_action_identifier", i3);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        bundle3.putBundle("app", bundle);
        Bundle bundle4 = new Bundle();
        Iterator it = np40Var.f.iterator();
        if (it.hasNext()) {
            throw u.e(it);
        }
        bundle3.putBundle("slots", bundle4);
        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
        for (fp40 fp40Var : hashSet) {
            synchronized (fp40Var.d) {
                try {
                    bundle2 = new Bundle();
                    bundle2.putString("seq_num", fp40Var.e);
                    bundle2.putString("slotid", fp40Var.f);
                    bundle2.putBoolean("ismediation", false);
                    bundle2.putLong("treq", fp40Var.j);
                    bundle2.putLong("tresponse", fp40Var.k);
                    bundle2.putLong("timp", fp40Var.g);
                    bundle2.putLong("tload", fp40Var.h);
                    bundle2.putLong("pcc", fp40Var.i);
                    bundle2.putLong("tfetch", -1L);
                    ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
                    for (ep40 ep40Var : fp40Var.c) {
                        ep40Var.getClass();
                        Bundle bundle5 = new Bundle();
                        bundle5.putLong("topen", ep40Var.a);
                        bundle5.putLong("tclose", ep40Var.b);
                        arrayList2.add(bundle5);
                    }
                    bundle2.putParcelableArrayList("tclick", arrayList2);
                } catch (Throwable th2) {
                    throw th2;
                }
            }
            arrayList.add(bundle2);
        }
        bundle3.putParcelableArrayList("ads", arrayList);
        synchronized (this) {
            this.b.clear();
            this.b.addAll(hashSet);
        }
        return bundle3;
    }

    @Override // defpackage.a150
    public final synchronized void b1(zze zzeVar) {
        if (zzeVar.b != 3) {
            np40 np40Var = this.d;
            HashSet hashSet = this.b;
            synchronized (np40Var.a) {
                np40Var.e.addAll(hashSet);
            }
        }
    }
}
