package defpackage;

import android.app.PendingIntent;
import android.graphics.drawable.Icon;
import android.os.Bundle;
import androidx.core.graphics.drawable.IconCompat;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class z7n {
    public final Bundle a;
    public IconCompat b;
    public final jzs[] c;
    public final boolean d;
    public final boolean e;
    public final int f;
    public final CharSequence g;
    public final PendingIntent h;

    public z7n(IconCompat iconCompat, CharSequence charSequence, PendingIntent pendingIntent, Bundle bundle, jzs[] jzsVarArr) {
        this.e = true;
        this.b = iconCompat;
        if (iconCompat != null) {
            int i = iconCompat.a;
            if ((i == -1 ? ((Icon) iconCompat.b).getType() : i) == 2) {
                this.f = iconCompat.c();
            }
        }
        this.g = d8n.e(charSequence);
        this.h = pendingIntent;
        this.a = bundle;
        this.c = jzsVarArr;
        this.d = true;
        this.e = true;
    }

    public z7n(int i, CharSequence charSequence, PendingIntent pendingIntent) {
        this(i != 0 ? IconCompat.b(null, "", i) : null, charSequence, pendingIntent, new Bundle(), null);
    }
}
