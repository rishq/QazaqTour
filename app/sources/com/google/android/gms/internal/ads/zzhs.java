package com.google.android.gms.internal.ads;

import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import defpackage.ea20;
import defpackage.i150;
import defpackage.r670;
import defpackage.u;
import defpackage.vi50;
import defpackage.z270;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class zzhs extends zzba {
    public final byte d;
    public final String e;
    public final int f;
    public final r670 g;
    public final int h;
    public final z270 i;
    public final boolean j;

    /* JADX WARN: Illegal instructions before constructor call */
    public zzhs(int i, Exception exc, int i2, String str, int i3, r670 r670Var, int i4, boolean z) {
        String str2;
        int i5;
        String strP;
        String str3;
        if (i == 0) {
            str2 = str;
            i5 = i3;
            strP = "Source error";
        } else if (i != 1) {
            strP = "Unexpected runtime error";
            str2 = str;
            i5 = i3;
        } else {
            String strValueOf = String.valueOf(r670Var);
            int i6 = vi50.a;
            if (i4 == 0) {
                str3 = "NO";
            } else if (i4 == 1) {
                str3 = "NO_UNSUPPORTED_TYPE";
            } else if (i4 == 2) {
                str3 = "NO_UNSUPPORTED_DRM";
            } else if (i4 == 3) {
                str3 = "NO_EXCEEDS_CAPABILITIES";
            } else {
                if (i4 != 4) {
                    ea20.q();
                    throw null;
                }
                str3 = "YES";
            }
            StringBuilder sb = new StringBuilder();
            str2 = str;
            sb.append(str2);
            sb.append(" error, index=");
            i5 = i3;
            sb.append(i5);
            sb.append(", format=");
            sb.append(strValueOf);
            strP = u.p(sb, ", format_supported=", str3);
        }
        this(TextUtils.isEmpty(null) ? strP : strP.concat(": null"), exc, i2, i, str2, i5, r670Var, i4, null, SystemClock.elapsedRealtime(), z);
    }

    public final zzhs a(z270 z270Var) {
        String message = getMessage();
        int i = vi50.a;
        return new zzhs(message, getCause(), this.b, this.d, this.e, this.f, this.g, this.h, z270Var, this.c, this.j);
    }

    public zzhs(int i, Exception exc, int i2) {
        this(i, exc, i2, null, -1, null, 4, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public zzhs(String str, Throwable th, int i, int i2, String str2, int i3, r670 r670Var, int i4, z270 z270Var, long j, boolean z) {
        byte b;
        boolean z2;
        super(str, th, i, j);
        Bundle bundle = Bundle.EMPTY;
        if (!z) {
            b = i2;
            z2 = true;
        } else if (i2 == 1) {
            b = 1;
            z2 = true;
        } else {
            b = i2;
            z2 = false;
        }
        i150.d(z2);
        i150.d(th != null);
        this.d = b;
        this.e = str2;
        this.f = i3;
        this.g = r670Var;
        this.h = i4;
        this.i = z270Var;
        this.j = z;
    }
}
