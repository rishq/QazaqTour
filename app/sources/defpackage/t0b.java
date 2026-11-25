package defpackage;

import android.os.Handler;
import android.os.Looper;
import ch.qos.logback.core.net.ssl.SSL;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.Security;
import java.text.SimpleDateFormat;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Stack;
import java.util.TimeZone;
import javax.crypto.Cipher;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class t0b extends ThreadLocal {
    public final /* synthetic */ byte a;

    public /* synthetic */ t0b(byte b) {
        this.a = b;
    }

    /* JADX WARN: Code duplicated, block: B:106:0x0083 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:41:0x0088  */
    @Override // java.lang.ThreadLocal
    public final Object initialValue() {
        Provider provider;
        SecureRandom secureRandom;
        Provider provider2 = null;
        switch (this.a) {
            case 0:
                return new SimpleDateFormat("yyyy:MM:dd", Locale.US);
            case 1:
                return new SimpleDateFormat("HH:mm:ss", Locale.US);
            case 2:
                return new SimpleDateFormat("yyyy:MM:dd HH:mm:ss", Locale.US);
            case 3:
                SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss.SSS'Z'", Locale.US);
                simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
                return simpleDateFormat;
            case 4:
                if (Looper.myLooper() == Looper.getMainLooper()) {
                    return doj.D();
                }
                if (Looper.myLooper() != null) {
                    return new dif(new Handler(Looper.myLooper()));
                }
                return null;
            case 5:
                return new LinkedList();
            case 6:
                return new char[1024];
            case 7:
                return new Stack();
            case 8:
                return new sv20();
            case 9:
                return ByteBuffer.allocate(32);
            case 10:
                try {
                    return (Cipher) ig60.b.a.l("AES/GCM/NoPadding");
                } catch (GeneralSecurityException e) {
                    bwm.r(e);
                    return null;
                }
            case 11:
                try {
                    Cipher cipher = (Cipher) ig60.b.a.l("ChaCha20-Poly1305");
                    if (z960.a(cipher)) {
                        return cipher;
                    }
                    return null;
                } catch (GeneralSecurityException unused) {
                    return null;
                }
            case 12:
                try {
                    Cipher cipher2 = (Cipher) ig60.b.a.l("AES/GCM-SIV/NoPadding");
                    if (la60.a(cipher2)) {
                        return cipher2;
                    }
                    return null;
                } catch (GeneralSecurityException e2) {
                    bwm.r(e2);
                    return null;
                }
            case 13:
                String[] strArr = oy2.E;
                int i = 0;
                while (true) {
                    if (i < 3) {
                        provider = Security.getProvider(strArr[i]);
                        if (provider == null) {
                            i++;
                        }
                    } else {
                        provider = null;
                    }
                }
                if (provider == null) {
                    provider2 = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                    if (provider2 != null) {
                        secureRandom = SecureRandom.getInstance(SSL.DEFAULT_SECURE_RANDOM_ALGORITHM, provider2);
                    } else {
                        secureRandom = new SecureRandom();
                    }
                    break;
                } else {
                    try {
                        secureRandom = SecureRandom.getInstance(SSL.DEFAULT_SECURE_RANDOM_ALGORITHM, provider);
                    } catch (GeneralSecurityException unused2) {
                        try {
                            provider2 = (Provider) Class.forName("org.conscrypt.Conscrypt").getMethod("newProvider", null).invoke(null, null);
                        } catch (ClassNotFoundException | IllegalAccessException | IllegalArgumentException | NoSuchMethodException | InvocationTargetException unused3) {
                        }
                        if (provider2 != null) {
                            try {
                                secureRandom = SecureRandom.getInstance(SSL.DEFAULT_SECURE_RANDOM_ALGORITHM, provider2);
                            } catch (GeneralSecurityException unused4) {
                                secureRandom = new SecureRandom();
                            }
                        } else {
                            secureRandom = new SecureRandom();
                        }
                    }
                    break;
                }
                secureRandom.nextLong();
                return secureRandom;
            case 14:
                try {
                    return (Cipher) ig60.b.a.l("AES/CTR/NoPadding");
                } catch (GeneralSecurityException e3) {
                    bwm.r(e3);
                    return null;
                }
            case 15:
                try {
                    return (Cipher) ig60.b.a.l("AES/ECB/NOPADDING");
                } catch (GeneralSecurityException e4) {
                    bwm.r(e4);
                    return null;
                }
            case 16:
                try {
                    return (Cipher) ig60.b.a.l("AES/CTR/NOPADDING");
                } catch (GeneralSecurityException e5) {
                    bwm.r(e5);
                    return null;
                }
            default:
                try {
                    return (Cipher) ig60.b.a.l("AES/ECB/NoPadding");
                } catch (GeneralSecurityException e6) {
                    bwm.r(e6);
                    return null;
                }
        }
    }
}
