package com.google.android.gms.ads.internal.client;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import defpackage.jq6;
import defpackage.l170;
import defpackage.sp50;
import defpackage.ua40;
import defpackage.wo;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzr extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zzr> CREATOR = new l170();
    public final String b;
    public final int c;
    public final int d;
    public final boolean e;
    public final int f;
    public final int g;
    public final zzr[] h;
    public final boolean i;
    public final boolean j;
    public boolean k;
    public final boolean l;
    public final boolean m;
    public final boolean n;
    public final boolean o;
    public final boolean p;

    /* JADX WARN: Code duplicated, block: B:42:0x00d5  */
    public zzr(Context context, wo[] woVarArr) {
        int i;
        boolean z;
        boolean z2;
        int i2;
        int i3;
        String str;
        int dimensionPixelSize;
        wo woVar = woVarArr[0];
        this.e = false;
        int i4 = woVar.a;
        int i5 = woVar.b;
        boolean z3 = i4 == -3 && i5 == -4;
        this.j = z3;
        this.n = false;
        boolean z4 = woVar.d;
        this.o = z4;
        boolean z5 = woVar.f;
        this.p = z5;
        if (z3) {
            wo woVar2 = wo.h;
            int i6 = woVar2.a;
            this.f = i6;
            int i7 = woVar2.b;
            this.c = i7;
            i = i7;
            i4 = i6;
            i5 = i;
        } else {
            if (z4) {
                this.f = i4;
                i5 = woVar.e;
                this.c = i5;
            } else if (z5) {
                this.f = i4;
                i5 = woVar.g;
                this.c = i5;
            } else {
                this.f = i4;
                this.c = i5;
            }
            i = i5;
        }
        boolean z6 = i4 == -1;
        boolean z7 = i5 == -2;
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        if (z6) {
            sp50 sp50Var = ua40.f.a;
            if (context.getResources().getConfiguration().orientation != 2) {
                dimensionPixelSize = displayMetrics.widthPixels;
                this.g = dimensionPixelSize;
            } else {
                DisplayMetrics displayMetrics2 = context.getResources().getDisplayMetrics();
                if (((int) (displayMetrics2.heightPixels / displayMetrics2.density)) < 600) {
                    DisplayMetrics displayMetrics3 = context.getResources().getDisplayMetrics();
                    WindowManager windowManager = (WindowManager) context.getSystemService("window");
                    if (windowManager != null) {
                        Display defaultDisplay = windowManager.getDefaultDisplay();
                        defaultDisplay.getRealMetrics(displayMetrics3);
                        int i8 = displayMetrics3.heightPixels;
                        int i9 = displayMetrics3.widthPixels;
                        defaultDisplay.getMetrics(displayMetrics3);
                        int i10 = displayMetrics3.heightPixels;
                        int i11 = displayMetrics3.widthPixels;
                        if (i10 == i8 && i11 == i9) {
                            int i12 = displayMetrics.widthPixels;
                            int identifier = context.getResources().getIdentifier("navigation_bar_width", "dimen", "android");
                            dimensionPixelSize = i12 - (identifier > 0 ? context.getResources().getDimensionPixelSize(identifier) : 0);
                            this.g = dimensionPixelSize;
                        } else {
                            dimensionPixelSize = displayMetrics.widthPixels;
                            this.g = dimensionPixelSize;
                        }
                    } else {
                        dimensionPixelSize = displayMetrics.widthPixels;
                        this.g = dimensionPixelSize;
                    }
                } else {
                    dimensionPixelSize = displayMetrics.widthPixels;
                    this.g = dimensionPixelSize;
                }
            }
            double d = dimensionPixelSize / displayMetrics.density;
            i2 = (int) d;
            z = z7;
            z2 = z3;
            if (d - ((double) i2) >= 0.01d) {
                i2++;
            }
        } else {
            z = z7;
            z2 = z3;
            sp50 sp50Var2 = ua40.f.a;
            this.g = sp50.k(displayMetrics, i4);
            i2 = i4;
        }
        if (z) {
            int i13 = (int) (displayMetrics.heightPixels / displayMetrics.density);
            i3 = i13 <= 400 ? 32 : i13 <= 720 ? 50 : 90;
        } else {
            i3 = i;
        }
        this.d = sp50.k(displayMetrics, i3);
        if (z6 || z) {
            this.b = i2 + "x" + i3 + "_as";
        } else {
            if (z4 || z5) {
                str = i4 + "x" + i + "_as";
            } else if (z2) {
                str = "320x50_mb";
            } else {
                this.b = woVar.c;
            }
            this.b = str;
        }
        int length = woVarArr.length;
        if (length > 1) {
            this.h = new zzr[length];
            for (int i14 = 0; i14 < woVarArr.length; i14++) {
                this.h[i14] = new zzr(context, woVarArr[i14]);
            }
        } else {
            this.h = null;
        }
        this.i = false;
        this.k = false;
    }

    public static zzr Z() {
        return new zzr("interstitial_mb", 0, 0, false, 0, 0, null, false, false, false, false, true, false, false, false);
    }

    public static zzr e0() {
        return new zzr("320x50_mb", 0, 0, false, 0, 0, null, true, false, false, false, false, false, false, false);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iE0 = jq6.E0(20293, parcel);
        jq6.y0(parcel, 2, this.b);
        jq6.D0(parcel, 3, 4);
        parcel.writeInt(this.c);
        jq6.D0(parcel, 4, 4);
        parcel.writeInt(this.d);
        jq6.D0(parcel, 5, 4);
        parcel.writeInt(this.e ? 1 : 0);
        jq6.D0(parcel, 6, 4);
        parcel.writeInt(this.f);
        jq6.D0(parcel, 7, 4);
        parcel.writeInt(this.g);
        jq6.B0(parcel, 8, this.h, i);
        jq6.D0(parcel, 9, 4);
        parcel.writeInt(this.i ? 1 : 0);
        jq6.D0(parcel, 10, 4);
        parcel.writeInt(this.j ? 1 : 0);
        boolean z = this.k;
        jq6.D0(parcel, 11, 4);
        parcel.writeInt(z ? 1 : 0);
        jq6.D0(parcel, 12, 4);
        parcel.writeInt(this.l ? 1 : 0);
        jq6.D0(parcel, 13, 4);
        parcel.writeInt(this.m ? 1 : 0);
        jq6.D0(parcel, 14, 4);
        parcel.writeInt(this.n ? 1 : 0);
        jq6.D0(parcel, 15, 4);
        parcel.writeInt(this.o ? 1 : 0);
        jq6.D0(parcel, 16, 4);
        parcel.writeInt(this.p ? 1 : 0);
        jq6.F0(iE0, parcel);
    }

    public zzr(String str, int i, int i2, boolean z, int i3, int i4, zzr[] zzrVarArr, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, boolean z8, boolean z9) {
        this.b = str;
        this.c = i;
        this.d = i2;
        this.e = z;
        this.f = i3;
        this.g = i4;
        this.h = zzrVarArr;
        this.i = z2;
        this.j = z3;
        this.k = z4;
        this.l = z5;
        this.m = z6;
        this.n = z7;
        this.o = z8;
        this.p = z9;
    }

    public zzr() {
        this("interstitial_mb", 0, 0, true, 0, 0, null, false, false, false, false, false, false, false, false);
    }

    public zzr(Context context, wo woVar) {
        this(context, new wo[]{woVar});
    }
}
