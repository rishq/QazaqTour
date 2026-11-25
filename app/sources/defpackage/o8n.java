package defpackage;

import android.app.Notification;
import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.core.graphics.drawable.IconCompat;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class o8n extends p8n {
    public ArrayList a;
    public ArrayList b;
    public int c;
    public boolean d;
    public IconCompat e;
    public IconCompat f;
    public IconCompat g;

    public final int a() {
        ArrayList arrayList = this.a;
        if (arrayList != null && !arrayList.isEmpty()) {
            int i = 0;
            int iAddExact = 0;
            for (int i2 = 0; i2 < arrayList.size(); i2++) {
                int i3 = ((n8n) arrayList.get(i2)).a;
                if (i3 > 0) {
                    try {
                        iAddExact = Math.addExact(iAddExact, i3);
                        i++;
                    } catch (ArithmeticException unused) {
                        return 100;
                    }
                }
            }
            if (i != 0) {
                return iAddExact;
            }
        }
        return 100;
    }

    @Override // defpackage.p8n
    public final void addCompatExtras(Bundle bundle) {
        super.addCompatExtras(bundle);
        if (Build.VERSION.SDK_INT < 36) {
            ArrayList arrayList = this.a;
            ArrayList<? extends Parcelable> arrayList2 = new ArrayList<>();
            if (arrayList != null && !arrayList.isEmpty()) {
                for (int i = 0; i < arrayList.size(); i++) {
                    n8n n8nVar = (n8n) arrayList.get(i);
                    if (n8nVar.a > 0) {
                        Bundle bundle2 = new Bundle();
                        bundle2.putInt("length", n8nVar.a);
                        bundle2.putInt("id", 0);
                        bundle2.putInt("colorInt", n8nVar.b);
                        arrayList2.add(bundle2);
                    }
                }
            }
            bundle.putParcelableArrayList("android.progressSegments", arrayList2);
            ArrayList arrayList3 = this.b;
            ArrayList<? extends Parcelable> arrayList4 = new ArrayList<>();
            if (arrayList3 != null && !arrayList3.isEmpty() && arrayList3.size() > 0) {
                arrayList3.get(0).getClass();
                rbc.f();
                return;
            }
            bundle.putParcelableArrayList("android.progressPoints", arrayList4);
            bundle.putInt("android.progress", this.c);
            bundle.putBoolean("android.progressIndeterminate", false);
            bundle.putInt("android.progressMax", a());
            bundle.putBoolean("android.styledByProgress", this.d);
            d8n d8nVar = this.mBuilder;
            Context context = d8nVar != null ? d8nVar.a : null;
            if (context == null) {
                return;
            }
            IconCompat iconCompat = this.e;
            if (iconCompat != null) {
                bundle.putParcelable("android.progressTrackerIcon", nh60.v(iconCompat, context));
            } else {
                bundle.remove("android.progressTrackerIcon");
            }
            IconCompat iconCompat2 = this.f;
            if (iconCompat2 != null) {
                bundle.putParcelable("android.progressStartIcon", nh60.v(iconCompat2, context));
            } else {
                bundle.remove("android.progressStartIcon");
            }
            IconCompat iconCompat3 = this.g;
            if (iconCompat3 != null) {
                bundle.putParcelable("android.progressEndIcon", nh60.v(iconCompat3, context));
            } else {
                bundle.remove("android.progressEndIcon");
            }
        }
    }

    @Override // defpackage.p8n
    public final void apply(v7n v7nVar) {
        Notification.Builder builder = ((q8n) v7nVar).b;
        if (Build.VERSION.SDK_INT < 36) {
            int iA = a();
            builder.setProgress(iA, Math.min(this.c, iA), false);
            return;
        }
        Context context = v7nVar instanceof q8n ? ((q8n) v7nVar).a : null;
        Notification.ProgressStyle progressStyleB = zm3.b();
        m8n.h(progressStyleB, this.d);
        m8n.a(progressStyleB, this.c);
        m8n.c(progressStyleB, false);
        IconCompat iconCompat = this.f;
        m8n.f(progressStyleB, iconCompat != null ? nh60.v(iconCompat, context) : null);
        IconCompat iconCompat2 = this.g;
        m8n.b(progressStyleB, iconCompat2 != null ? nh60.v(iconCompat2, context) : null);
        IconCompat iconCompat3 = this.e;
        m8n.g(progressStyleB, iconCompat3 != null ? nh60.v(iconCompat3, context) : null);
        m8n.d(progressStyleB, this.b);
        m8n.e(progressStyleB, this.a);
        builder.setStyle(progressStyleB);
    }

    @Override // defpackage.p8n
    public final String getClassName() {
        return "androidx.core.app.NotificationCompat$ProgressStyle";
    }
}
