package androidx.core.graphics.drawable;

import android.content.res.ColorStateList;
import android.graphics.PorterDuff;
import android.os.Parcel;
import android.os.Parcelable;
import defpackage.k530;
import defpackage.qf20;
import defpackage.rf20;
import io.ktor.sse.ServerSentEventKt;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public class IconCompatParcelizer {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public static IconCompat read(qf20 qf20Var) {
        IconCompat iconCompat = new IconCompat();
        iconCompat.a = qf20Var.f(iconCompat.a, 1);
        byte[] bArr = iconCompat.c;
        if (qf20Var.e(2)) {
            Parcel parcel = ((rf20) qf20Var).e;
            int i = parcel.readInt();
            if (i < 0) {
                bArr = null;
            } else {
                byte[] bArr2 = new byte[i];
                parcel.readByteArray(bArr2);
                bArr = bArr2;
            }
        }
        iconCompat.c = bArr;
        iconCompat.d = qf20Var.g(iconCompat.d, 3);
        iconCompat.e = qf20Var.f(iconCompat.e, 4);
        iconCompat.f = qf20Var.f(iconCompat.f, 5);
        iconCompat.g = (ColorStateList) qf20Var.g(iconCompat.g, 6);
        String string = iconCompat.i;
        if (qf20Var.e(7)) {
            string = ((rf20) qf20Var).e.readString();
        }
        iconCompat.i = string;
        String string2 = iconCompat.j;
        if (qf20Var.e(8)) {
            string2 = ((rf20) qf20Var).e.readString();
        }
        iconCompat.j = string2;
        iconCompat.h = PorterDuff.Mode.valueOf(iconCompat.i);
        switch (iconCompat.a) {
            case -1:
                Parcelable parcelable = iconCompat.d;
                if (parcelable != null) {
                    iconCompat.b = parcelable;
                    return iconCompat;
                }
                k530.l("Invalid icon");
                return null;
            case 0:
            default:
                return iconCompat;
            case 1:
            case 5:
                Parcelable parcelable2 = iconCompat.d;
                if (parcelable2 != null) {
                    iconCompat.b = parcelable2;
                    return iconCompat;
                }
                byte[] bArr3 = iconCompat.c;
                iconCompat.b = bArr3;
                iconCompat.a = 3;
                iconCompat.e = 0;
                iconCompat.f = bArr3.length;
                return iconCompat;
            case 2:
            case 4:
            case 6:
                String str = new String(iconCompat.c, Charset.forName("UTF-16"));
                iconCompat.b = str;
                if (iconCompat.a == 2 && iconCompat.j == null) {
                    iconCompat.j = str.split(ServerSentEventKt.COLON, -1)[0];
                }
                return iconCompat;
            case 3:
                iconCompat.b = iconCompat.c;
                return iconCompat;
        }
    }

    public static void write(IconCompat iconCompat, qf20 qf20Var) {
        qf20Var.getClass();
        iconCompat.i = iconCompat.h.name();
        switch (iconCompat.a) {
            case -1:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 1:
            case 5:
                iconCompat.d = (Parcelable) iconCompat.b;
                break;
            case 2:
                iconCompat.c = ((String) iconCompat.b).getBytes(Charset.forName("UTF-16"));
                break;
            case 3:
                iconCompat.c = (byte[]) iconCompat.b;
                break;
            case 4:
            case 6:
                iconCompat.c = iconCompat.b.toString().getBytes(Charset.forName("UTF-16"));
                break;
        }
        int i = iconCompat.a;
        if (-1 != i) {
            qf20Var.j(i, 1);
        }
        byte[] bArr = iconCompat.c;
        if (bArr != null) {
            qf20Var.i(2);
            Parcel parcel = ((rf20) qf20Var).e;
            parcel.writeInt(bArr.length);
            parcel.writeByteArray(bArr);
        }
        Parcelable parcelable = iconCompat.d;
        if (parcelable != null) {
            qf20Var.i(3);
            ((rf20) qf20Var).e.writeParcelable(parcelable, 0);
        }
        int i2 = iconCompat.e;
        if (i2 != 0) {
            qf20Var.j(i2, 4);
        }
        int i3 = iconCompat.f;
        if (i3 != 0) {
            qf20Var.j(i3, 5);
        }
        ColorStateList colorStateList = iconCompat.g;
        if (colorStateList != null) {
            qf20Var.i(6);
            ((rf20) qf20Var).e.writeParcelable(colorStateList, 0);
        }
        String str = iconCompat.i;
        if (str != null) {
            qf20Var.i(7);
            ((rf20) qf20Var).e.writeString(str);
        }
        String str2 = iconCompat.j;
        if (str2 != null) {
            qf20Var.i(8);
            ((rf20) qf20Var).e.writeString(str2);
        }
    }
}
