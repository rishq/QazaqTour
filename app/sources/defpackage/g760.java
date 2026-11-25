package defpackage;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.concurrent.ConcurrentHashMap;
import java.util.logging.Logger;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes5.dex */
public abstract class g760 {
    static {
        Logger.getLogger(g760.class.getName());
        new ConcurrentHashMap();
        HashSet hashSet = new HashSet();
        hashSet.add(s660.class);
        hashSet.add(v660.class);
        hashSet.add(h760.class);
        hashSet.add(x660.class);
        hashSet.add(w660.class);
        hashSet.add(c760.class);
        hashSet.add(vc60.class);
        hashSet.add(e760.class);
        hashSet.add(f760.class);
        Collections.unmodifiableSet(hashSet);
    }

    public static Object a(ue60 ue60Var, Class cls) throws GeneralSecurityException {
        String strD = ue60Var.D();
        bh60 bh60VarC = ue60Var.C();
        sa60 sa60VarC = na60.d.c(strD);
        Class cls2 = sa60VarC.b;
        if (cls2.equals(cls)) {
            return ((ob60) eb60.b.a.get()).a(fb60.b.a(sb60.D(sa60VarC.a, bh60VarC, sa60VarC.c, qf60.RAW, null)), cls2);
        }
        String name = cls.getName();
        String strValueOf = String.valueOf(sa60.class);
        String string = cls2.toString();
        StringBuilder sbW = rr4.w("Primitive type ", name, " not supported by key manager of type ", strValueOf, ", which only supports: ");
        sbW.append(string);
        throw new GeneralSecurityException(sbW.toString());
    }
}
