package com.google.android.gms.net;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.a;
import com.google.android.gms.dynamite.DynamiteModule$LoadingException;
import com.google.android.gms.tasks.Task;
import defpackage.cn1;
import defpackage.d660;
import defpackage.hey;
import defpackage.nx9;
import defpackage.w470;
import java.lang.reflect.Method;
import org.chromium.net.ApiVersion;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public class CronetProviderInstaller {
    public static final String PROVIDER_NAME = "Google-Play-Services-Cronet-Provider";
    private static final String zza = "CronetProviderInstaller";
    private static final a zzb = a.getInstance();
    private static final Object zzc = new Object();
    private static nx9 zzd = null;
    private static String zze = "0";

    private CronetProviderInstaller() {
    }

    public static Task<Void> installProvider(Context context) {
        cn1.y(context, "Context must not be null");
        hey heyVar = new hey();
        boolean zIsInstalled = isInstalled();
        w470 w470Var = heyVar.a;
        if (zIsInstalled) {
            heyVar.b(null);
            return w470Var;
        }
        new Thread(new d660(context, heyVar, (byte) 15)).start();
        return w470Var;
    }

    public static boolean isInstalled() {
        return zza() != null;
    }

    public static nx9 zza() {
        nx9 nx9Var;
        synchronized (zzc) {
            nx9Var = zzd;
        }
        return nx9Var;
    }

    public static String zzb() {
        String str;
        synchronized (zzc) {
            str = zze;
        }
        return str;
    }

    @Deprecated
    public static void zzc(Context context) throws GooglePlayServicesRepairableException, GooglePlayServicesNotAvailableException {
        synchronized (zzc) {
            try {
                if (isInstalled()) {
                    return;
                }
                cn1.y(context, "Context must not be null");
                ClassLoader classLoader = CronetProviderInstaller.class.getClassLoader();
                cn1.x(classLoader);
                try {
                    classLoader.loadClass("org.chromium.net.CronetEngine");
                    int apiLevel = ApiVersion.getApiLevel();
                    a aVar = zzb;
                    aVar.verifyGooglePlayServicesIsAvailable(context, 11925000);
                    try {
                        nx9 nx9VarC = nx9.c(context, nx9.b, "com.google.android.gms.cronet_dynamite");
                        try {
                            Class<?> clsLoadClass = nx9VarC.a.getClassLoader().loadClass("org.chromium.net.impl.ImplVersion");
                            if (clsLoadClass.getClassLoader() == CronetProviderInstaller.class.getClassLoader()) {
                                Log.e(zza, "ImplVersion class is missing from Cronet module.");
                                throw new GooglePlayServicesNotAvailableException();
                            }
                            Method method = clsLoadClass.getMethod("getApiLevel", null);
                            Method method2 = clsLoadClass.getMethod("getCronetVersion", null);
                            Integer num = (Integer) method.invoke(null, null);
                            cn1.x(num);
                            int iIntValue = num.intValue();
                            String str = (String) method2.invoke(null, null);
                            cn1.x(str);
                            zze = str;
                            if (apiLevel <= iIntValue) {
                                zzd = nx9VarC;
                                return;
                            }
                            if (aVar.getErrorResolutionIntent(context, 2, "cr") == null) {
                                Log.e(zza, "Unable to fetch error resolution intent");
                                throw new GooglePlayServicesNotAvailableException();
                            }
                            String str2 = zze;
                            StringBuilder sb = new StringBuilder(String.valueOf(str2).length() + 174);
                            sb.append("Google Play Services update is required. The API Level of the client is ");
                            sb.append(apiLevel);
                            sb.append(". The API Level of the implementation is ");
                            sb.append(iIntValue);
                            sb.append(". The Cronet implementation version is ");
                            sb.append(str2);
                            throw new GooglePlayServicesRepairableException(sb.toString());
                        } catch (Exception e) {
                            Log.e(zza, "Unable to read Cronet version from the Cronet module ", e);
                            throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException().initCause(e));
                        }
                    } catch (DynamiteModule$LoadingException e2) {
                        Log.e(zza, "Unable to load Cronet module", e2);
                        throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException().initCause(e2));
                    }
                } catch (ClassNotFoundException e3) {
                    Log.e(zza, "Cronet API is not available. Have you included all required dependencies?");
                    throw ((GooglePlayServicesNotAvailableException) new GooglePlayServicesNotAvailableException().initCause(e3));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
