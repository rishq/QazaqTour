package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.pm.Signature;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.a;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class fh30 {
    public final hm30 a;
    public final String b;
    public final ypu c;
    public final ah30 d;

    public fh30(Context context, hm30 hm30Var, ypu ypuVar) {
        String strEncodeToString;
        this.b = context.getPackageName();
        this.a = hm30Var;
        this.c = ypuVar;
        hm30 hm30Var2 = ch30.a;
        try {
            if (context.getPackageManager().getApplicationInfo(a.GOOGLE_PLAY_STORE_PACKAGE, 0).enabled) {
                Signature[] signatureArr = context.getPackageManager().getPackageInfo(a.GOOGLE_PLAY_STORE_PACKAGE, 64).signatures;
                if (signatureArr != null && (signatureArr.length) != 0) {
                    for (Signature signature : signatureArr) {
                        byte[] byteArray = signature.toByteArray();
                        try {
                            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
                            messageDigest.update(byteArray);
                            strEncodeToString = Base64.encodeToString(messageDigest.digest(), 11);
                        } catch (NoSuchAlgorithmException unused) {
                            strEncodeToString = "";
                        }
                        if (!"8P1sW0EPJcslw7UzRsiXL64w-O50Ed-RBICtay1g24M".equals(strEncodeToString)) {
                            String str = Build.TAGS;
                            if ((!str.contains("dev-keys") && !str.contains("test-keys")) || !"GXWy8XF3vIml3_MfnmSmyuKBpT3B0dWbHRR_4cgq-gA".equals(strEncodeToString)) {
                            }
                        }
                        this.d = new ah30(context, hm30Var, gh30.a);
                        return;
                    }
                }
                hm30 hm30Var3 = ch30.a;
                Object[] objArr = new Object[0];
                hm30Var3.getClass();
                if (Log.isLoggable("PlayCore", 5)) {
                    Log.w("PlayCore", hm30.b(hm30Var3.a, "Phonesky package is not signed -- possibly self-built package. Could not verify.", objArr));
                }
            }
        } catch (PackageManager.NameNotFoundException unused2) {
        }
        Object[] objArr2 = new Object[0];
        hm30Var.getClass();
        if (Log.isLoggable("PlayCore", 6)) {
            Log.e("PlayCore", hm30.b(hm30Var.a, "Phonesky is not installed.", objArr2));
        }
        this.d = null;
    }

    public static Bundle a(fh30 fh30Var, byte[] bArr, Long l) {
        Bundle bundle = new Bundle();
        bundle.putString("package.name", fh30Var.b);
        bundle.putByteArray("nonce", bArr);
        bundle.putInt("playcore.integrity.version.major", 1);
        bundle.putInt("playcore.integrity.version.minor", 3);
        bundle.putInt("playcore.integrity.version.patch", 0);
        if (l != null) {
            bundle.putLong("cloud.prj", l.longValue());
        }
        ArrayList<dk30> arrayList = new ArrayList();
        arrayList.add(new dk30(System.currentTimeMillis()));
        ArrayList arrayList2 = new ArrayList();
        for (dk30 dk30Var : arrayList) {
            Bundle bundle2 = new Bundle();
            dk30Var.getClass();
            bundle2.putInt("event_type", 3);
            bundle2.putLong("event_timestamp", dk30Var.a);
            arrayList2.add(bundle2);
        }
        bundle.putParcelableArrayList("event_timestamps", new ArrayList<>(arrayList2));
        return bundle;
    }
}
