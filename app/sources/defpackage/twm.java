package defpackage;

import android.util.Base64;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlin.text.c;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public final class twm extends e98 {
    public final qtg i;
    public final aih j;
    public final t7a k;

    public twm(qtg qtgVar) {
        super(qtgVar, s2l.o, "network_capture_data_source");
        this.i = qtgVar;
        this.j = (aih) qtgVar.s.getValue();
        this.k = qtgVar.g;
    }

    public final Set g(String str, String str2) {
        Iterable iterable;
        str.getClass();
        str2.getClass();
        mys mysVar = ((zs5) this.f).q.b;
        if (mysVar == null || (iterable = mysVar.d) == null) {
            iterable = jaa.b;
        }
        LinkedHashSet linkedHashSetP0 = CollectionsKt.P0(iterable);
        if (linkedHashSetP0.isEmpty()) {
            return jaa.b;
        }
        if (StringsKt.L(str, "data.emb-api.com", false)) {
            return jaa.b;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : linkedHashSetP0) {
            xwm xwmVar = (xwm) obj;
            if (StringsKt.L(xwmVar.c, str2, false) && new Regex(xwmVar.d).a(str) && xwmVar.e > 0) {
                arrayList.add(obj);
            }
        }
        LinkedHashSet<xwm> linkedHashSetP1 = CollectionsKt.P0(arrayList);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (xwm xwmVar2 : linkedHashSetP1) {
            Integer numD = ((t4w) this.j).d(rr4.l("io.embrace.networkcapturerule", xwmVar2.a));
            if ((numD != null ? numD.intValue() : 1) <= 0) {
                linkedHashSet.add(xwmVar2);
            }
        }
        linkedHashSetP0.removeAll(linkedHashSet);
        linkedHashSetP1.removeAll(linkedHashSet);
        return linkedHashSetP1;
    }

    public final String h(byte[] bArr, long j) {
        if (bArr == null) {
            return null;
        }
        boolean z = ((long) bArr.length) > j;
        if (z) {
            this.h.c("network_body", vq1.TRUNCATE_STRING);
        }
        return c.k(bArr, 0, (z ? Long.valueOf(j) : Integer.valueOf(bArr.length)).intValue());
    }

    public final void i(w4g w4gVar) {
        Long l;
        PublicKey publicKeyGeneratePublic;
        String strL;
        String str;
        xs5 xs5Var = this.f;
        ftg ftgVar = (ftg) w4gVar.l;
        String str2 = (String) w4gVar.c;
        if (ftgVar != null) {
            zs5 zs5Var = (zs5) xs5Var;
            if (zs5Var.q.d(str2)) {
                String str3 = (String) w4gVar.d;
                Integer num = (Integer) w4gVar.k;
                int iIntValue = num != null ? num.intValue() : -1;
                long j = w4gVar.a;
                long j2 = w4gVar.b;
                String str4 = (String) w4gVar.f;
                qtg qtgVar = this.i;
                long j3 = 0;
                long jMax = Math.max(j2 - j, 0L);
                for (xwm xwmVar : g(str2, str3)) {
                    long j4 = j3;
                    Set set = xwmVar.h;
                    String str5 = str2;
                    int i = iIntValue;
                    long j5 = xwmVar.f;
                    long j6 = j;
                    if (set.contains(Integer.valueOf(i)) && ((l = xwmVar.b) == null || l.longValue() == j4 || jMax >= l.longValue())) {
                        String strH = (String) ftgVar.d;
                        if (strH == null) {
                            strH = h((byte[]) ftgVar.h, j5);
                        }
                        String str6 = strH;
                        String str7 = str3;
                        long j7 = j2;
                        ((t4w) this.j).b(new mbf((Object) xwmVar.a, (Object) this, xwmVar.g, (byte) 5));
                        String str8 = xwmVar.d;
                        String strH2 = h((byte[]) ftgVar.f, j5);
                        byte[] bArr = (byte[]) ftgVar.f;
                        int length = bArr != null ? bArr.length : 0;
                        String str9 = (String) ftgVar.c;
                        Map map = (Map) ftgVar.e;
                        int length2 = bArr != null ? bArr.length : 0;
                        byte[] bArr2 = (byte[]) ftgVar.h;
                        int length3 = bArr2 != null ? bArr2.length : 0;
                        Map map2 = (Map) ftgVar.g;
                        int length4 = bArr2 != null ? bArr2.length : 0;
                        String str10 = (String) qtgVar.p.invoke();
                        xsv xsvVar = ((zsv) qtgVar.o).e;
                        axm axmVar = new axm(Long.valueOf(jMax), Long.valueOf(j7), str7, str8, strH2, Integer.valueOf(length), str9, map, Integer.valueOf(length2), str6, Integer.valueOf(length3), map2, Integer.valueOf(length4), Integer.valueOf(i), xsvVar != null ? xsvVar.a : null, str10, Long.valueOf(j6), str5, str4, null, 1048592);
                        if (zs5Var.q.a() != null) {
                            String strA = zs5Var.q.a();
                            if (strA == null) {
                                str = null;
                            } else {
                                t7a t7aVar = this.k;
                                egh eghVarH0 = jq6.h0(tos.b(axm.class));
                                t7aVar.getClass();
                                String strC = c7a.a.c(eghVarH0, axmVar);
                                try {
                                    try {
                                        publicKeyGeneratePublic = KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(strA, 0)));
                                    } catch (NoSuchAlgorithmException | InvalidKeySpecException unused) {
                                        publicKeyGeneratePublic = null;
                                    }
                                    strL = publicKeyGeneratePublic != null ? sx5.l(publicKeyGeneratePublic, strC) : null;
                                } catch (Exception unused2) {
                                }
                                str = strL;
                            }
                            axmVar = new axm(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, str, 1048575);
                        }
                        hvo.r(this, null, new qyj((Object) axmVar, (byte) 28), 3);
                        return;
                    }
                    iIntValue = i;
                    j3 = j4;
                    str3 = str3;
                    str2 = str5;
                    j2 = j2;
                    j = j6;
                }
            }
        }
    }
}
