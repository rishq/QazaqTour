package androidx.core.app;

import android.app.PendingIntent;
import android.os.Parcel;
import android.text.TextUtils;
import androidx.core.graphics.drawable.IconCompat;
import defpackage.qf20;
import defpackage.rf20;
import defpackage.sf20;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class RemoteActionCompatParcelizer {
    public static RemoteActionCompat read(qf20 qf20Var) {
        RemoteActionCompat remoteActionCompat = new RemoteActionCompat();
        sf20 sf20VarH = remoteActionCompat.a;
        boolean z = true;
        if (qf20Var.e(1)) {
            sf20VarH = qf20Var.h();
        }
        remoteActionCompat.a = (IconCompat) sf20VarH;
        CharSequence charSequence = remoteActionCompat.b;
        if (qf20Var.e(2)) {
            charSequence = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((rf20) qf20Var).e);
        }
        remoteActionCompat.b = charSequence;
        CharSequence charSequence2 = remoteActionCompat.c;
        if (qf20Var.e(3)) {
            charSequence2 = (CharSequence) TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(((rf20) qf20Var).e);
        }
        remoteActionCompat.c = charSequence2;
        remoteActionCompat.d = (PendingIntent) qf20Var.g(remoteActionCompat.d, 4);
        boolean z2 = remoteActionCompat.e;
        if (qf20Var.e(5)) {
            z2 = ((rf20) qf20Var).e.readInt() != 0;
        }
        remoteActionCompat.e = z2;
        boolean z3 = remoteActionCompat.f;
        if (!qf20Var.e(6)) {
            z = z3;
        } else if (((rf20) qf20Var).e.readInt() == 0) {
            z = false;
        }
        remoteActionCompat.f = z;
        return remoteActionCompat;
    }

    public static void write(RemoteActionCompat remoteActionCompat, qf20 qf20Var) {
        qf20Var.getClass();
        IconCompat iconCompat = remoteActionCompat.a;
        qf20Var.i(1);
        qf20Var.k(iconCompat);
        CharSequence charSequence = remoteActionCompat.b;
        qf20Var.i(2);
        Parcel parcel = ((rf20) qf20Var).e;
        TextUtils.writeToParcel(charSequence, parcel, 0);
        CharSequence charSequence2 = remoteActionCompat.c;
        qf20Var.i(3);
        TextUtils.writeToParcel(charSequence2, parcel, 0);
        PendingIntent pendingIntent = remoteActionCompat.d;
        qf20Var.i(4);
        parcel.writeParcelable(pendingIntent, 0);
        boolean z = remoteActionCompat.e;
        qf20Var.i(5);
        parcel.writeInt(z ? 1 : 0);
        boolean z2 = remoteActionCompat.f;
        qf20Var.i(6);
        parcel.writeInt(z2 ? 1 : 0);
    }
}
