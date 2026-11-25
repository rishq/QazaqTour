package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.InputStream;
import java.lang.ref.SoftReference;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class fp3 {
    public static final ConcurrentHashMap a = new ConcurrentHashMap();
    public static final ConcurrentHashMap b = new ConcurrentHashMap();

    public static final cgl a(ceh cehVar) {
        jn4 jn4VarZ;
        jn4 jn4Var;
        Object objPutIfAbsent;
        ieh iehVar = cehVar instanceof ieh ? (ieh) cehVar : null;
        if (iehVar == null || (jn4VarZ = iehVar.Z()) == null || (jn4Var = (jn4) v6h.m.get(jn4VarZ)) == null) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = b;
        Object eglVar = concurrentHashMap.get(jn4Var);
        if (eglVar == null && (objPutIfAbsent = concurrentHashMap.putIfAbsent(jn4Var, (eglVar = new egl((ieh) cehVar, jn4Var)))) != null) {
            eglVar = objPutIfAbsent;
        }
        return (cgl) eglVar;
    }

    public static final xjh b(jn4 jn4Var) {
        InputStream inputStreamA;
        bp3 bp3Var;
        jn4Var.getClass();
        evd evdVar = jn4Var.a;
        pxm pxmVar = null;
        if (!k2x.q.contains(evdVar)) {
            return null;
        }
        ConcurrentHashMap concurrentHashMap = a;
        SoftReference softReference = (SoftReference) concurrentHashMap.get(evdVar);
        if (softReference == null || (bp3Var = (bp3) softReference.get()) == null) {
            zms.d(Unit.class).getClass();
            evdVar.getClass();
            ckl cklVar = k2x.j;
            cklVar.getClass();
            if (evdVar.a.h(cklVar)) {
                to3.m.getClass();
                inputStreamA = ap3.a(to3.a(evdVar));
            } else {
                inputStreamA = null;
            }
            if (inputStreamA == null) {
                bp3Var = bp3.b;
            } else {
                cmr cmrVar = (cmr) j740.R(inputStreamA).b;
                if (cmrVar != null) {
                    pxmVar = new pxm();
                    jkh jkhVar = new jkh((byte) 0);
                    kmr kmrVar = cmrVar.e;
                    kmrVar.getClass();
                    imr imrVar = cmrVar.f;
                    imrVar.getClass();
                    fkl fklVar = new fkl(kmrVar, imrVar);
                    if ((cmrVar.d & 4) == 4) {
                        bmr bmrVar = cmrVar.g;
                        bmrVar.getClass();
                        uhj.M(bmrVar, fklVar, false, 6);
                    }
                    List<flr> list = cmrVar.h;
                    list.getClass();
                    for (flr flrVar : list) {
                        flrVar.getClass();
                        jkhVar.a.add(uhj.J(flrVar, fklVar, false, 6));
                    }
                    pxmVar.b = jkhVar;
                }
                if (pxmVar == null) {
                    throw new zo6("Builtins metadata for " + evdVar + " has unsupported version. Please update kotlin-reflect.");
                }
                bp3Var = new bp3((jkh) pxmVar.b);
                concurrentHashMap.put(evdVar, new SoftReference(bp3Var));
            }
        }
        xjh xjhVar = (xjh) bp3Var.a.get(jn4Var.b());
        if (xjhVar != null) {
            return xjhVar;
        }
        throw new zo6("Builtin class metadata not found for " + jn4Var + CoreConstants.DOT);
    }
}
