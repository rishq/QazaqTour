package defpackage;

import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class yc40 extends l540 implements hd40 {
    public final Drawable b;
    public final Uri c;
    public final double d;
    public final int e;
    public final int f;

    public yc40(Drawable drawable, Uri uri, double d, int i, int i2) {
        super("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        this.b = drawable;
        this.c = uri;
        this.d = d;
        this.e = i;
        this.f = i2;
    }

    public static hd40 b4(IBinder iBinder) {
        if (iBinder == null) {
            return null;
        }
        IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.ads.internal.formats.client.INativeAdImage");
        return iInterfaceQueryLocalInterface instanceof hd40 ? (hd40) iInterfaceQueryLocalInterface : new gd40(iBinder);
    }

    @Override // defpackage.l540
    public final boolean a4(int i, Parcel parcel, Parcel parcel2) {
        if (i == 1) {
            h7g h7gVarD = d();
            parcel2.writeNoException();
            m540.e(parcel2, h7gVarD);
            return true;
        }
        if (i == 2) {
            parcel2.writeNoException();
            m540.d(parcel2, this.c);
            return true;
        }
        if (i == 3) {
            parcel2.writeNoException();
            parcel2.writeDouble(this.d);
            return true;
        }
        if (i == 4) {
            parcel2.writeNoException();
            parcel2.writeInt(this.e);
            return true;
        }
        if (i != 5) {
            return false;
        }
        parcel2.writeNoException();
        parcel2.writeInt(this.f);
        return true;
    }

    @Override // defpackage.hd40
    public final Uri c() {
        return this.c;
    }

    @Override // defpackage.hd40
    public final h7g d() {
        return new ngn(this.b);
    }

    @Override // defpackage.hd40
    public final double g() {
        return this.d;
    }

    @Override // defpackage.hd40
    public final int i() {
        return this.f;
    }

    @Override // defpackage.hd40
    public final int k() {
        return this.e;
    }
}
