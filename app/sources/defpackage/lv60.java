package defpackage;

import android.content.pm.PackageManager;
import android.os.SystemClock;
import android.util.Pair;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.HashMap;
import java.util.Locale;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class lv60 extends qw60 {
    public final HashMap f;
    public final kk60 g;
    public final kk60 h;
    public final kk60 i;
    public final kk60 j;
    public final kk60 k;
    public final kk60 l;

    public lv60(ax60 ax60Var) {
        super(ax60Var);
        this.f = new HashMap();
        this.g = new kk60(K1(), "last_delete_stale", 0L);
        this.h = new kk60(K1(), "last_delete_stale_batch", 0L);
        this.i = new kk60(K1(), "backoff", 0L);
        this.j = new kk60(K1(), "last_upload", 0L);
        this.k = new kk60(K1(), "last_upload_attempt", 0L);
        this.l = new kk60(K1(), "midnight_offset", 0L);
    }

    @Override // defpackage.qw60
    public final boolean Z1() {
        return false;
    }

    public final String a2(String str, boolean z) {
        S1();
        String str2 = z ? (String) b2(str).first : "00000000-0000-0000-0000-000000000000";
        MessageDigest messageDigestG3 = qy60.g3();
        if (messageDigestG3 == null) {
            return null;
        }
        return String.format(Locale.US, "%032X", new BigInteger(1, messageDigestG3.digest(str2.getBytes())));
    }

    public final Pair b2(String str) {
        kv60 kv60Var;
        mw mwVarA;
        S1();
        ln60 ln60Var = (ln60) this.c;
        vl8 vl8Var = ln60Var.o;
        wu30 wu30Var = ln60Var.h;
        vl8Var.getClass();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        HashMap map = this.f;
        kv60 kv60Var2 = (kv60) map.get(str);
        if (kv60Var2 != null && jElapsedRealtime < kv60Var2.c) {
            return new Pair(kv60Var2.a, Boolean.valueOf(kv60Var2.b));
        }
        wu30Var.getClass();
        long jA2 = wu30Var.a2(str, se40.b) + jElapsedRealtime;
        try {
            try {
                mwVarA = nw.a(ln60Var.b);
            } catch (PackageManager.NameNotFoundException unused) {
                if (kv60Var2 != null && jElapsedRealtime < kv60Var2.c + wu30Var.a2(str, se40.c)) {
                    return new Pair(kv60Var2.a, Boolean.valueOf(kv60Var2.b));
                }
                mwVarA = null;
            }
            if (mwVarA == null) {
                return new Pair("00000000-0000-0000-0000-000000000000", Boolean.FALSE);
            }
            String str2 = mwVarA.a;
            kv60Var = str2 != null ? new kv60(str2, mwVarA.b, jA2) : new kv60("", mwVarA.b, jA2);
            map.put(str, kv60Var);
            return new Pair(kv60Var.a, Boolean.valueOf(kv60Var.b));
        } catch (Exception e) {
            j().o.a(e, "Unable to get advertising id");
            kv60Var = new kv60("", false, jA2);
        }
    }
}
