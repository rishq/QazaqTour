package defpackage;

import android.os.Build;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes3.dex */
public final class wvp {
    public final hz0 a;
    public final bwp b;
    public final gwp c;
    public final awp d;
    public final yvp e;

    static {
        dgh[] dghVarArr = yvp.e;
        dgh[] dghVarArr2 = awp.e;
        dgh[] dghVarArr3 = gwp.f;
        dgh[] dghVarArr4 = bwp.f;
    }

    public wvp(hz0 hz0Var, bwp bwpVar, gwp gwpVar, awp awpVar, yvp yvpVar) {
        hz0Var.getClass();
        this.a = hz0Var;
        this.b = bwpVar;
        this.c = gwpVar;
        this.d = awpVar;
        this.e = yvpVar;
    }

    public static iq0 c(zwp zwpVar) {
        int i = vvp.a[zwpVar.ordinal()];
        if (i == 1) {
            return iq0.AppOpen;
        }
        if (i == 2) {
            return iq0.LiveShare;
        }
        if (i == 3) {
            return iq0.OnboardingModal;
        }
        if (i == 4) {
            return iq0.PostAuth;
        }
        if (i == 5) {
            return iq0.Unknown;
        }
        k530.a();
        return null;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static kq0 d(uvp uvpVar) {
        String permissionString = uvpVar.getPermissionString();
        switch (permissionString.hashCode()) {
            case -1925850455:
                if (permissionString.equals("android.permission.POST_NOTIFICATIONS")) {
                    return kq0.Notification;
                }
                break;
            case -1888586689:
                if (permissionString.equals("android.permission.ACCESS_FINE_LOCATION")) {
                    return kq0.Location;
                }
                break;
            case 463403621:
                if (permissionString.equals("android.permission.CAMERA")) {
                    return kq0.Camera;
                }
                break;
            case 2114579147:
                if (permissionString.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                    return kq0.GallerySystemPrompt;
                }
                break;
        }
        return kq0.Unknown;
    }

    public final void a(uvp uvpVar, zwp zwpVar, boolean z) {
        uvpVar.getClass();
        zwpVar.getClass();
        kq0 kq0VarD = d(uvpVar);
        iq0 iq0VarC = c(zwpVar);
        hz0 hz0Var = this.a;
        if (z) {
            hz0Var.b(new jxp(iq0VarC, kq0VarD));
        } else {
            hz0Var.b(new kxp(iq0VarC, kq0VarD));
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x005c  */
    /* JADX WARN: Code duplicated, block: B:18:0x0065  */
    /* JADX WARN: Code duplicated, block: B:19:0x0070  */
    /* JADX WARN: Code duplicated, block: B:22:0x0079  */
    /* JADX WARN: Code duplicated, block: B:23:0x0084  */
    /* JADX WARN: Code duplicated, block: B:26:0x008b  */
    /* JADX WARN: Code duplicated, block: B:27:0x0094  */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public final void b(uvp uvpVar, zwp zwpVar) {
        boolean z;
        boolean zBooleanValue;
        Number numberValueOf;
        String permissionString;
        uvpVar.getClass();
        zwpVar.getClass();
        String permissionString2 = uvpVar.getPermissionString();
        boolean zF = Intrinsics.f(permissionString2, "android.permission.ACCESS_FINE_LOCATION");
        gwp gwpVar = this.c;
        bwp bwpVar = this.b;
        if (!zF) {
            if (!Intrinsics.f(permissionString2, "android.permission.POST_NOTIFICATIONS") || Build.VERSION.SDK_INT < 33) {
                z = false;
            } else {
                zBooleanValue = ((Boolean) gwpVar.d.getValue(gwpVar, gwp.f[1])).booleanValue();
            }
            numberValueOf = 0L;
            permissionString = uvpVar.getPermissionString();
            switch (permissionString.hashCode()) {
                case -1925850455:
                    if (permissionString.equals("android.permission.POST_NOTIFICATIONS") && Build.VERSION.SDK_INT >= 33) {
                        numberValueOf = Integer.valueOf(gwpVar.e());
                    }
                    break;
                case -1888586689:
                    if (permissionString.equals("android.permission.ACCESS_FINE_LOCATION")) {
                        numberValueOf = Integer.valueOf(bwpVar.e());
                    }
                    break;
                case 463403621:
                    if (permissionString.equals("android.permission.CAMERA")) {
                        numberValueOf = Integer.valueOf(this.d.e());
                    }
                    break;
                case 2114579147:
                    if (permissionString.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                        numberValueOf = Integer.valueOf(this.e.e());
                    }
                    break;
            }
            this.a.b(new lxp(z, c(zwpVar), d(uvpVar), numberValueOf.longValue()));
        }
        zBooleanValue = ((Boolean) bwpVar.d.getValue(bwpVar, bwp.f[1])).booleanValue();
        z = zBooleanValue;
        numberValueOf = 0L;
        permissionString = uvpVar.getPermissionString();
        switch (permissionString.hashCode()) {
            case -1925850455:
                if (permissionString.equals("android.permission.POST_NOTIFICATIONS")) {
                    numberValueOf = Integer.valueOf(gwpVar.e());
                }
                break;
            case -1888586689:
                if (permissionString.equals("android.permission.ACCESS_FINE_LOCATION")) {
                    numberValueOf = Integer.valueOf(bwpVar.e());
                }
                break;
            case 463403621:
                if (permissionString.equals("android.permission.CAMERA")) {
                    numberValueOf = Integer.valueOf(this.d.e());
                }
                break;
            case 2114579147:
                if (permissionString.equals("android.permission.ACCESS_MEDIA_LOCATION")) {
                    numberValueOf = Integer.valueOf(this.e.e());
                }
                break;
        }
        this.a.b(new lxp(z, c(zwpVar), d(uvpVar), numberValueOf.longValue()));
    }
}
