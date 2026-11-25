package defpackage;

import java.math.BigInteger;
import java.security.MessageDigest;
import java.util.List;
import java.util.Map;
import kotlin.coroutines.Continuation;
import kotlin.text.CharsKt;
import kotlin.text.Charsets;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public final class i3r implements oj8 {
    public final String a;
    public final gjr b;
    public final s9 c;
    public final List d;
    public final Map e;

    public i3r(String str, gjr gjrVar, s9 s9Var) {
        gjrVar.getClass();
        s9Var.getClass();
        this.a = str;
        this.b = gjrVar;
        this.c = s9Var;
        this.d = wv7.F(this, new exq((byte) 11));
        this.e = wq60.M(this, new exq((byte) 12));
    }

    @Override // defpackage.oj8
    public final Object a(ji8 ji8Var, Continuation continuation) {
        boolean zEquals = false;
        if (ji8Var.b(qj10.CampaignId.getKey()) != null) {
            qj10 qj10Var = qj10.Hash;
            String strB = ji8Var.b(qj10Var.getKey());
            if (strB != null) {
                try {
                    String strQ = c.q(ji8Var.d.a(), "alltrailsalpha://", "alltrails://", false);
                    String strConcat = StringsKt.n0(StringsKt.j0(strQ, "alltrails://", strQ), "&" + qj10Var.getKey() + "=").concat(this.a);
                    MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                    byte[] bytes = strConcat.getBytes(Charsets.UTF_8);
                    bytes.getClass();
                    zEquals = new BigInteger(1, messageDigest.digest(bytes)).equals(new BigInteger(strB, CharsKt.checkRadix(16)));
                } catch (Throwable unused) {
                }
            }
        }
        if (zEquals) {
            this.b.f(ji8Var.c);
        }
        return new egn(this, ji8Var).invoke(this.c.a.k);
    }

    @Override // defpackage.oj8
    public final List c() {
        return this.d;
    }

    @Override // defpackage.oj8
    public final String getName() {
        return "PremiumUpsellStrategy";
    }

    @Override // defpackage.oj8
    public final Map getParameters() {
        return this.e;
    }
}
