package defpackage;

import java.util.Collections;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class uc60 {
    public static final f000 a;
    public static final f000 b;
    public static final jb60 c;
    public static final hb60 d;
    public static final qa60 e;
    public static final oa60 f;

    static {
        qg60 qg60VarB = zb60.b("type.googleapis.com/google.crypto.tink.HmacKey");
        HashMap map = new HashMap();
        HashMap map2 = new HashMap();
        qf60 qf60Var = qf60.RAW;
        kc60 kc60Var = kc60.e;
        map.put(qf60Var, kc60Var);
        map2.put(kc60Var, qf60Var);
        qf60 qf60Var2 = qf60.TINK;
        kc60 kc60Var2 = kc60.b;
        map.put(qf60Var2, kc60Var2);
        map2.put(kc60Var2, qf60Var2);
        qf60 qf60Var3 = qf60.LEGACY;
        kc60 kc60Var3 = kc60.d;
        map.put(qf60Var3, kc60Var3);
        map2.put(kc60Var3, qf60Var3);
        qf60 qf60Var4 = qf60.CRUNCHY;
        kc60 kc60Var4 = kc60.c;
        map.put(qf60Var4, kc60Var4);
        map2.put(kc60Var4, qf60Var4);
        a = new f000(Collections.unmodifiableMap(map), Collections.unmodifiableMap(map2), (byte) 25);
        HashMap map3 = new HashMap();
        HashMap map4 = new HashMap();
        ie60 ie60Var = ie60.SHA1;
        jc60 jc60Var = jc60.b;
        map3.put(ie60Var, jc60Var);
        map4.put(jc60Var, ie60Var);
        ie60 ie60Var2 = ie60.SHA224;
        jc60 jc60Var2 = jc60.c;
        map3.put(ie60Var2, jc60Var2);
        map4.put(jc60Var2, ie60Var2);
        ie60 ie60Var3 = ie60.SHA256;
        jc60 jc60Var3 = jc60.d;
        map3.put(ie60Var3, jc60Var3);
        map4.put(jc60Var3, ie60Var3);
        ie60 ie60Var4 = ie60.SHA384;
        jc60 jc60Var4 = jc60.e;
        map3.put(ie60Var4, jc60Var4);
        map4.put(jc60Var4, ie60Var4);
        ie60 ie60Var5 = ie60.SHA512;
        jc60 jc60Var5 = jc60.f;
        map3.put(ie60Var5, jc60Var5);
        map4.put(jc60Var5, ie60Var5);
        b = new f000(Collections.unmodifiableMap(map3), Collections.unmodifiableMap(map4), (byte) 25);
        c = new jb60(lc60.class, new a960((byte) 4));
        d = new hb60(qg60VarB, new r760((byte) 5));
        e = new qa60(hc60.class, new s760((byte) 5));
        f = new oa60(qg60VarB, new bz50((byte) 6));
    }
}
