package defpackage;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class yx30 extends wm30 implements gz30 {
    public final Bundle E3(String str, String str2, Bundle bundle) {
        Parcel parcelC2 = C2();
        parcelC2.writeInt(9);
        parcelC2.writeString(str);
        parcelC2.writeString(str2);
        u140.c(parcelC2, bundle);
        Parcel parcelU2 = U2(902, parcelC2);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) u140.a(parcelU2);
        parcelU2.recycle();
        return bundle2;
    }

    public final Bundle a4(String str, String str2, String str3) {
        Parcel parcelC2 = C2();
        parcelC2.writeInt(3);
        parcelC2.writeString(str);
        parcelC2.writeString(str2);
        parcelC2.writeString(str3);
        parcelC2.writeString(null);
        Parcel parcelU2 = U2(3, parcelC2);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) u140.a(parcelU2);
        parcelU2.recycle();
        return bundle;
    }

    public final Bundle b4(int i, String str, String str2, String str3, Bundle bundle) {
        Parcel parcelC2 = C2();
        parcelC2.writeInt(i);
        parcelC2.writeString(str);
        parcelC2.writeString(str2);
        parcelC2.writeString(str3);
        parcelC2.writeString(null);
        u140.c(parcelC2, bundle);
        Parcel parcelU2 = U2(8, parcelC2);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) u140.a(parcelU2);
        parcelU2.recycle();
        return bundle2;
    }

    public final Bundle c4(String str, String str2) {
        Parcel parcelC2 = C2();
        parcelC2.writeInt(3);
        parcelC2.writeString(str);
        parcelC2.writeString("subs");
        parcelC2.writeString(str2);
        Parcel parcelU2 = U2(4, parcelC2);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle = (Bundle) u140.a(parcelU2);
        parcelU2.recycle();
        return bundle;
    }

    public final Bundle d4(int i, Bundle bundle, String str, String str2) {
        Parcel parcelC2 = C2();
        parcelC2.writeInt(i);
        parcelC2.writeString(str);
        parcelC2.writeString("subs");
        parcelC2.writeString(str2);
        u140.c(parcelC2, bundle);
        Parcel parcelU2 = U2(11, parcelC2);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle2 = (Bundle) u140.a(parcelU2);
        parcelU2.recycle();
        return bundle2;
    }

    public final Bundle e4(int i, String str, String str2, Bundle bundle, Bundle bundle2) {
        Parcel parcelC2 = C2();
        parcelC2.writeInt(i);
        parcelC2.writeString(str);
        parcelC2.writeString(str2);
        u140.c(parcelC2, bundle);
        u140.c(parcelC2, bundle2);
        Parcel parcelU2 = U2(901, parcelC2);
        Parcelable.Creator creator = Bundle.CREATOR;
        Bundle bundle3 = (Bundle) u140.a(parcelU2);
        parcelU2.recycle();
        return bundle3;
    }
}
