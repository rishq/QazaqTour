package defpackage;

import com.google.android.gms.internal.ads.zzgwz;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class k960 {
    public static final jb60 a;
    public static final hb60 b;
    public static final qa60 c;
    public static final oa60 d;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.KmsEnvelopeAeadKey");
        a = new jb60(j960.class, new e060((byte) 2));
        b = new hb60(qg60VarB, new l060((byte) 2));
        c = new qa60(h960.class, new y060((byte) 2));
        d = new oa60(qg60VarB, new r160((byte) 2));
    }

    public static j960 a(pf60 pf60Var, qf60 qf60Var) throws GeneralSecurityException {
        i960 i960Var;
        y660 y660Var = y660.h;
        ve60 ve60VarZ = we60.z();
        ve60VarZ.g(pf60Var.z().E());
        ve60VarZ.h(pf60Var.z().D());
        ve60VarZ.f(qf60.RAW);
        d760 d760VarA = hf50.a(((we60) ve60VarZ.c()).c());
        boolean z = d760VarA instanceof n860;
        i960 i960Var2 = i960.i;
        i960 i960Var3 = i960.h;
        i960 i960Var4 = i960.g;
        i960 i960Var5 = i960.e;
        i960 i960Var6 = i960.f;
        i960 i960Var7 = i960.d;
        if (z) {
            i960Var = i960Var7;
        } else if (d760VarA instanceof y860) {
            i960Var = i960Var6;
        } else if (d760VarA instanceof s960) {
            i960Var = i960Var5;
        } else if (d760VarA instanceof f860) {
            i960Var = i960Var4;
        } else if (d760VarA instanceof j860) {
            i960Var = i960Var3;
        } else {
            if (!(d760VarA instanceof u860)) {
                throw new GeneralSecurityException("Unsupported DEK parameters when parsing ".concat(d760VarA.toString()));
            }
            i960Var = i960Var2;
        }
        int iOrdinal = qf60Var.ordinal();
        if (iOrdinal == 1) {
            y660Var = y660.g;
        } else if (iOrdinal != 3) {
            throw new GeneralSecurityException(fbu.f(qf60Var.zza(), "Unable to parse OutputPrefixType: "));
        }
        String strD = pf60Var.D();
        v760 v760Var = (v760) d760VarA;
        if (strD == null) {
            vf30.h("kekUri must be set");
            return null;
        }
        if (v760Var == null) {
            vf30.h("dekParametersForNewKeys must be set");
            return null;
        }
        if (v760Var.a()) {
            vf30.h("dekParametersForNewKeys must not have ID Requirements");
            return null;
        }
        if ((i960Var == i960Var7 && (v760Var instanceof n860)) || ((i960Var == i960Var6 && (v760Var instanceof y860)) || ((i960Var == i960Var5 && (v760Var instanceof s960)) || ((i960Var == i960Var4 && (v760Var instanceof f860)) || ((i960Var == i960Var3 && (v760Var instanceof j860)) || (i960Var == i960Var2 && (v760Var instanceof u860))))))) {
            return new j960(y660Var, strD, i960Var, v760Var);
        }
        throw new GeneralSecurityException(u.k("Cannot use parsing strategy ", i960Var.c, " when new keys are picked according to ", String.valueOf(v760Var), "."));
    }

    public static pf60 b(j960 j960Var) {
        byte[] bArrC = ((we60) ((tb60) fb60.b.d(j960Var.d)).d).c();
        try {
            jh60 jh60Var = jh60.b;
            si60 si60Var = si60.c;
            we60 we60VarB = we60.B(bArrC, jh60.c);
            of60 of60VarA = pf60.A();
            String str = j960Var.b;
            of60VarA.d();
            pf60.F((pf60) of60VarA.c, str);
            of60VarA.d();
            pf60.E((pf60) of60VarA.c, we60VarB);
            return (pf60) of60VarA.c();
        } catch (zzgwz e) {
            throw new GeneralSecurityException("Parsing KmsEnvelopeAeadKeyFormat failed: ", e);
        }
    }
}
