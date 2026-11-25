package defpackage;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class wnp {
    public static Object a(pfa.a aVar) {
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            List sections = aVar.getSections();
            if (sections == null) {
                throw new IllegalStateException("sections is a required field");
            }
            Serializable serializableA = nmp.a(sections);
            hzg.W(serializableA);
            List list = (List) serializableA;
            pfa.a.C0088a metadata = aVar.getMetadata();
            if (metadata == null) {
                throw new IllegalStateException("metadata is a required field");
            }
            Object objC = nmp.c(metadata);
            hzg.W(objC);
            return new smp(0, ((h2l) objC).a(), list);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [y9a] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r3v0, types: [java.util.List] */
    public static Object b(mfa.a aVar, h5p h5pVar) {
        List list;
        ?? arrayList;
        long jA;
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            List sections = aVar.getSections();
            if (sections != null) {
                Serializable serializableA = y4p.a(sections);
                hzg.W(serializableA);
                list = (List) serializableA;
            } else {
                list = y9a.b;
            }
            List list2 = list;
            List links = aVar.getLinks();
            if (links != null) {
                List list3 = links;
                arrayList = new ArrayList(jz4.q(10, list3));
                Iterator it = list3.iterator();
                while (it.hasNext()) {
                    arrayList.add(y4p.d((mfa.a.C0070a) it.next()));
                }
            } else {
                arrayList = y9a.b;
            }
            ?? r3 = arrayList;
            if (h5pVar != null) {
                jA = h5pVar.a();
            } else {
                int i = h5p.b;
                q2j.O();
                jA = 0;
            }
            return new i5p(list2, r3, jA, 0);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }

    public static Object c(nfa.a aVar, Function2 function2) {
        aVar.getClass();
        try {
            ect ectVar = gct.c;
            List sections = aVar.getSections();
            if (sections == null) {
                throw new IllegalStateException("park page sections is a required field");
            }
            Serializable serializableA = ifp.a(sections, function2);
            hzg.W(serializableA);
            List list = (List) serializableA;
            nfa.a.C0074a metadata = aVar.getMetadata();
            if (metadata == null) {
                throw new IllegalStateException("park page metadata is a required field");
            }
            Object objC = ifp.c(metadata);
            hzg.W(objC);
            return new xfp(list, (g2l) objC);
        } catch (Throwable th) {
            ect ectVar2 = gct.c;
            return new fct(th);
        }
    }
}
