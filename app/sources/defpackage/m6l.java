package defpackage;

import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes4.dex */
public final class m6l {
    public static final HashMap m = sjk.d(new Pair("embedding.weight", "embed.weight"), new Pair("dense1.weight", "fc1.weight"), new Pair("dense2.weight", "fc2.weight"), new Pair("dense3.weight", "fc3.weight"), new Pair("dense1.bias", "fc1.bias"), new Pair("dense2.bias", "fc2.bias"), new Pair("dense3.bias", "fc3.bias"));
    public final snj a;
    public final snj b;
    public final snj c;
    public final snj d;
    public final snj e;
    public final snj f;
    public final snj g;
    public final snj h;
    public final snj i;
    public final snj j;
    public final snj k;
    public final HashMap l;

    public m6l(HashMap map) {
        Object obj = map.get("embed.weight");
        if (obj == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.a = (snj) obj;
        Object obj2 = map.get("convs.0.weight");
        if (obj2 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.b = sao.b0((snj) obj2);
        Object obj3 = map.get("convs.1.weight");
        if (obj3 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.c = sao.b0((snj) obj3);
        Object obj4 = map.get("convs.2.weight");
        if (obj4 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.d = sao.b0((snj) obj4);
        Object obj5 = map.get("convs.0.bias");
        if (obj5 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.e = (snj) obj5;
        Object obj6 = map.get("convs.1.bias");
        if (obj6 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.f = (snj) obj6;
        Object obj7 = map.get("convs.2.bias");
        if (obj7 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.g = (snj) obj7;
        Object obj8 = map.get("fc1.weight");
        if (obj8 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.h = sao.a0((snj) obj8);
        Object obj9 = map.get("fc2.weight");
        if (obj9 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.i = sao.a0((snj) obj9);
        Object obj10 = map.get("fc1.bias");
        if (obj10 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.j = (snj) obj10;
        Object obj11 = map.get("fc2.bias");
        if (obj11 == null) {
            k530.f("Required value was null.");
            throw null;
        }
        this.k = (snj) obj11;
        this.l = new HashMap();
        for (String str : w52.a0(new String[]{y6l.MTML_INTEGRITY_DETECT.toKey(), y6l.MTML_APP_EVENT_PREDICTION.toKey()})) {
            String strJ = Intrinsics.j(".weight", str);
            String strJ2 = Intrinsics.j(".bias", str);
            snj snjVar = (snj) map.get(strJ);
            snj snjVar2 = (snj) map.get(strJ2);
            if (snjVar != null) {
                this.l.put(strJ, sao.a0(snjVar));
            }
            if (snjVar2 != null) {
                this.l.put(strJ2, snjVar2);
            }
        }
    }

    public final snj a(snj snjVar, String[] strArr, String str) {
        HashMap map = this.l;
        if (!qp6.a.contains(this)) {
            try {
                str.getClass();
                snj snjVarE = sao.E(sao.J(strArr, this.a), this.b);
                sao.A(snjVarE, this.e);
                sao.T(snjVarE);
                snj snjVarE2 = sao.E(snjVarE, this.c);
                sao.A(snjVarE2, this.f);
                sao.T(snjVarE2);
                snj snjVarR = sao.R(snjVarE2, 2);
                snj snjVarE3 = sao.E(snjVarR, this.d);
                sao.A(snjVarE3, this.g);
                sao.T(snjVarE3);
                snj snjVarR2 = sao.R(snjVarE, snjVarE.a[1]);
                snj snjVarR3 = sao.R(snjVarR, snjVarR.a[1]);
                snj snjVarR4 = sao.R(snjVarE3, snjVarE3.a[1]);
                sao.L(snjVarR2);
                sao.L(snjVarR3);
                sao.L(snjVarR4);
                snj snjVarI = sao.I(sao.D(new snj[]{snjVarR2, snjVarR3, snjVarR4, snjVar}), this.h, this.j);
                sao.T(snjVarI);
                snj snjVarI2 = sao.I(snjVarI, this.i, this.k);
                sao.T(snjVarI2);
                snj snjVar2 = (snj) map.get(Intrinsics.j(".weight", str));
                snj snjVar3 = (snj) map.get(Intrinsics.j(".bias", str));
                if (snjVar2 != null && snjVar3 != null) {
                    snj snjVarI3 = sao.I(snjVarI2, snjVar2, snjVar3);
                    sao.X(snjVarI3);
                    return snjVarI3;
                }
            } catch (Throwable th) {
                qp6.a(this, th);
                return null;
            }
        }
        return null;
    }
}
