package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class lx50 {
    public static final String h = new UUID(0, 0).toString();
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final String e;
    public final f000 f;
    public final kx50 g;

    public lx50(Context context, String str, String str2, String str3) {
        f000 f000Var = f000.e;
        if (f000Var == null) {
            f000Var = new f000(context, (byte) 24);
            f000.e = f000Var;
        }
        this.f = f000Var;
        this.g = kx50.O(context);
        this.a = str;
        this.b = str.concat("_3p");
        this.c = str2;
        this.d = str2.concat("_3p");
        this.e = str3;
    }

    public final edj a(String str, long j, String str2, boolean z) throws IOException {
        String str3 = this.b;
        f000 f000Var = this.f;
        if (str != null) {
            try {
                UUID.fromString(str);
                if (!str.equals(h)) {
                    String string = ((SharedPreferences) f000Var.d).getString(str3, null);
                    String string2 = ((SharedPreferences) f000Var.d).getString("paid_3p_hash_key", null);
                    if (string != null && string2 != null && !string.equals(e(str, str2, string2))) {
                        return b(str, str2);
                    }
                }
            } catch (IllegalArgumentException unused) {
            }
            return new edj((byte) 11);
        }
        boolean z2 = str != null;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            k530.f(this.e.concat(": Invalid negative current timestamp. Updating PAID failed"));
            return null;
        }
        String str4 = this.c;
        String str5 = this.d;
        long j2 = ((SharedPreferences) f000Var.d).getLong(z2 ? str5 : str4, -1L);
        if (j2 != -1) {
            if (jCurrentTimeMillis < j2) {
                f000Var.J(Long.valueOf(jCurrentTimeMillis), z2 ? str5 : str4);
            } else if (jCurrentTimeMillis >= j2 + j) {
                return b(str, str2);
            }
        }
        if (!z2) {
            str3 = this.a;
        }
        String string3 = ((SharedPreferences) f000Var.d).getString(str3, null);
        if (string3 == null && !z) {
            return b(str, str2);
        }
        if (z2) {
            str4 = str5;
        }
        return new edj(string3, ((SharedPreferences) f000Var.d).getLong(str4, -1L));
    }

    public final edj b(String str, String str2) throws IOException {
        if (str == null) {
            return c(UUID.randomUUID().toString(), false);
        }
        String string = UUID.randomUUID().toString();
        this.f.J(string, "paid_3p_hash_key");
        return c(e(str, str2, string), true);
    }

    public final edj c(String str, boolean z) throws IOException {
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (jCurrentTimeMillis < 0) {
            k530.f(this.e.concat(": Invalid negative current timestamp. Updating PAID failed"));
            return null;
        }
        String str2 = z ? this.d : this.c;
        Long lValueOf = Long.valueOf(jCurrentTimeMillis);
        f000 f000Var = this.f;
        f000Var.J(lValueOf, str2);
        f000Var.J(str, z ? this.b : this.a);
        return new edj(str, jCurrentTimeMillis);
    }

    public final void d(boolean z) throws IOException {
        String str = z ? this.d : this.c;
        f000 f000Var = this.f;
        f000Var.L(str);
        f000Var.L(z ? this.b : this.a);
    }

    public final String e(String str, String str2, String str3) {
        if (str2 != null) {
            return UUID.nameUUIDFromBytes(d6e.o(str, str2, str3).getBytes(StandardCharsets.UTF_8)).toString();
        }
        throw new IllegalArgumentException(u.p(d6e.v(this.e, ": Invalid argument to generate PAIDv1 on 3p traffic, Ad ID is not null, package name is "), str2 == null ? "null" : "not null", ", hashKey is not null"));
    }
}
