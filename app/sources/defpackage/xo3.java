package defpackage;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import kotlin.Pair;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class xo3 implements wo3 {
    public final ap3 b = new ap3();

    public final pro a(fcj fcjVar, z9l z9lVar, Iterable iterable, bfq bfqVar, su suVar) throws IOException {
        yo3 yo3Var;
        z9lVar.getClass();
        iterable.getClass();
        bfqVar.getClass();
        suVar.getClass();
        Set<evd> set = k2x.q;
        z0 z0Var = new z0(1, this.b, ap3.class, "loadResource", "loadResource(Ljava/lang/String;)Ljava/io/InputStream;", 0, (byte) 25);
        set.getClass();
        ArrayList arrayList = new ArrayList();
        for (evd evdVar : set) {
            to3.m.getClass();
            InputStream inputStream = (InputStream) z0Var.invoke(to3.a(evdVar));
            if (inputStream != null) {
                Pair pairR = j740.R(inputStream);
                cmr cmrVar = (cmr) pairR.b;
                uo3 uo3Var = (uo3) pairR.c;
                if (cmrVar == null) {
                    throw new UnsupportedOperationException("Kotlin built-in definition format version is not supported: expected " + uo3.f + ", actual " + uo3Var + ". Please update Kotlin");
                }
                yo3Var = new yo3(evdVar, fcjVar, z9lVar, cmrVar, uo3Var);
            } else {
                yo3Var = null;
            }
            if (yo3Var != null) {
                arrayList.add(yo3Var);
            }
        }
        pro proVar = new pro(arrayList);
        q3y q3yVar = new q3y(fcjVar, z9lVar);
        un8 un8Var = new un8((Object) proVar, (byte) 5);
        to3 to3Var = to3.m;
        b79 b79Var = new b79(fcjVar, z9lVar, un8Var, new s39(z9lVar, q3yVar, to3Var), proVar, iterable, q3yVar, suVar, bfqVar, to3Var.a, null, new ug5(fcjVar, y9a.b), 851968);
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((yo3) it.next()).s0(b79Var);
        }
        return proVar;
    }
}
