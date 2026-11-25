package defpackage;

import com.google.android.gms.ads.internal.util.client.VersionInfoParcel;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Random;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class ua40 {
    public static final ua40 f = new ua40();
    public final sp50 a;
    public final n640 b;
    public final String c;
    public final VersionInfoParcel d;
    public final Random e;

    public ua40() {
        sp50 sp50Var = new sp50();
        sp50Var.a = -1.0f;
        n640 n640Var = new n640((Object) new me40("com.google.android.gms.ads.AdManagerCreatorImpl", (byte) 3), (Object) new me40("com.google.android.gms.ads.AdLoaderBuilderCreatorImpl", (byte) 2), (Object) new me40("com.google.android.gms.ads.NativeAdViewDelegateCreatorImpl", (byte) 0), (Object) new me40("com.google.android.gms.ads.AdOverlayCreatorImpl", (byte) 1), (byte) 0);
        UUID uuidRandomUUID = UUID.randomUUID();
        byte[] byteArray = BigInteger.valueOf(uuidRandomUUID.getLeastSignificantBits()).toByteArray();
        byte[] byteArray2 = BigInteger.valueOf(uuidRandomUUID.getMostSignificantBits()).toByteArray();
        String string = new BigInteger(1, byteArray).toString();
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                messageDigest.update(byteArray);
                messageDigest.update(byteArray2);
                byte[] bArr = new byte[8];
                System.arraycopy(messageDigest.digest(), 0, bArr, 0, 8);
                string = new BigInteger(1, bArr).toString();
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        VersionInfoParcel versionInfoParcel = new VersionInfoParcel(0, 250505300, true);
        Random random = new Random();
        this.a = sp50Var;
        this.b = n640Var;
        this.c = string;
        this.d = versionInfoParcel;
        this.e = random;
    }

    public static Random a() {
        return f.e;
    }
}
