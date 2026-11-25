package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public class wos extends uos {
    public static cfh o(hw3 hw3Var) {
        afh owner = hw3Var.getOwner();
        return owner instanceof cfh ? (cfh) owner : t9a.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // defpackage.uos
    public final dfh a(u4e u4eVar) {
        cfh cfhVarO = o(u4eVar);
        String name = u4eVar.getName();
        String signature = u4eVar.getSignature();
        if (!e4y.a()) {
            boolean z = cfhVarO instanceof ieh;
            int i = 0;
            boolean z2 = z && ((ieh) cfhVarO).c.getAnnotation(Metadata.class) == null && !ml6.K((ceh) cfhVarO);
            if (name.equals("<init>")) {
                Object obj = null;
                constructor = null;
                Constructor<?> constructor = null;
                obj = null;
                if (!z2) {
                    signature.getClass();
                    Iterator it = cfhVarO.P().iterator();
                    Object obj2 = null;
                    while (true) {
                        if (!it.hasNext()) {
                            if (i == 0) {
                                break;
                            }
                            obj = obj2;
                            break;
                        }
                        Object next = it.next();
                        if (String.valueOf(iym.F((bkh) next)).equals(signature)) {
                            if (i != 0) {
                                break;
                            }
                            i = 1;
                            obj2 = next;
                        }
                    }
                    bkh bkhVar = (bkh) obj;
                    if (bkhVar != null) {
                        return new qlh(cfhVarO, signature, u4eVar.getBoundReceiver(), bkhVar);
                    }
                    String strB0 = CollectionsKt.b0(cfhVarO.P(), "\n", null, null, x4h.l, 30);
                    StringBuilder sb = new StringBuilder("Constructor (JVM signature: ");
                    sb.append(signature);
                    sb.append(") not resolved in ");
                    sb.append(cfhVarO);
                    sb.append(CoreConstants.COLON_CHAR);
                    sb.append(strB0.length() != 0 ? " several matching constructors found:\n".concat(strB0) : " no constructors found");
                    throw new zo6(sb.toString());
                }
                signature.getClass();
                Constructor<?>[] declaredConstructors = cfhVarO.s().getDeclaredConstructors();
                declaredConstructors.getClass();
                int length = declaredConstructors.length;
                boolean z3 = false;
                Constructor<?> constructor2 = null;
                while (true) {
                    if (i >= length) {
                        if (!z3) {
                            break;
                        }
                        constructor = constructor2;
                        break;
                    }
                    Constructor<?> constructor3 = declaredConstructors[i];
                    constructor3.getClass();
                    if (bti.U(constructor3).equals(signature)) {
                        if (z3) {
                            break;
                        }
                        z3 = true;
                        constructor2 = constructor3;
                    }
                    i++;
                    z3 = z3;
                }
                if (constructor != null) {
                    return new x5h(cfhVarO, constructor, u4eVar.getBoundReceiver());
                }
                Constructor<?>[] declaredConstructors2 = cfhVarO.s().getDeclaredConstructors();
                declaredConstructors2.getClass();
                String strH = w52.H(declaredConstructors2, "\n", null, null, x4h.m, 30);
                StringBuilder sb2 = new StringBuilder("Constructor (JVM signature: ");
                sb2.append(signature);
                sb2.append(") not resolved in ");
                sb2.append(cfhVarO);
                sb2.append(CoreConstants.COLON_CHAR);
                sb2.append(strH.length() != 0 ? "\n".concat(strH) : " no constructors found");
                throw new zo6(sb2.toString());
            }
            if (cfhVarO instanceof tfh) {
                signature.getClass();
                tfh tfhVar = (tfh) cfhVarO;
                ArrayList arrayListY = tfhVar.Y();
                ArrayList arrayList = new ArrayList();
                for (Object obj3 : arrayListY) {
                    ikh ikhVar = (ikh) obj3;
                    if (Intrinsics.f(ikhVar.a(), name) && String.valueOf(iym.G(ikhVar)).equals(signature)) {
                        arrayList.add(obj3);
                    }
                }
                if (arrayList.size() == 1) {
                    return new bmh(cfhVarO, signature, u4eVar.getBoundReceiver(), (ikh) CollectionsKt.x0(arrayList), beh.k);
                }
                String strB1 = CollectionsKt.b0(tfhVar.Y(), "\n", null, null, x4h.i, 30);
                StringBuilder sbW = rr4.w("Function '", name, "' (JVM signature: ", signature, ") not resolved in ");
                sbW.append(cfhVarO);
                sbW.append(CoreConstants.COLON_CHAR);
                sbW.append(strB1.length() == 0 ? " no members found" : " several matching members found:\n".concat(strB1));
                throw new zo6(sbW.toString());
            }
            if (z) {
                ieh iehVar = (ieh) cfhVarO;
                if (!iehVar.e0() && z2) {
                    signature.getClass();
                    String strSubstring = signature.substring(StringsKt.Q(signature, CoreConstants.LEFT_PARENTHESIS_CHAR, 0, 6), signature.length());
                    ijc ijcVarM = xa20.m(zms.d(iehVar.s()), strSubstring, true);
                    Class[] clsArr = (Class[]) ijcVarM.k().toArray(new Class[0]);
                    Class clsM = ijcVarM.m();
                    clsM.getClass();
                    Method methodV = cfh.V(cfhVarO.T(), name, clsArr, clsM, false);
                    if (methodV != null) {
                        return new f6h(cfhVarO, methodV, u4eVar.getBoundReceiver(), beh.k);
                    }
                    Method[] declaredMethods = iehVar.c.getDeclaredMethods();
                    declaredMethods.getClass();
                    String strH2 = w52.H(declaredMethods, "\n", null, null, x4h.k, 30);
                    StringBuilder sbW2 = rr4.w("Method '", name, "' (JVM signature: ", strSubstring, ") not resolved in ");
                    sbW2.append(cfhVarO);
                    sbW2.append(CoreConstants.COLON_CHAR);
                    sbW2.append(strH2.length() == 0 ? " no methods found" : "\n".concat(strH2));
                    throw new zo6(sbW2.toString());
                }
            }
        }
        return new w49(cfhVarO, name, signature, u4eVar.getBoundReceiver());
    }

    @Override // defpackage.uos
    public final ceh b(Class cls) {
        return jv3.a(cls);
    }

    @Override // defpackage.uos
    public final afh c(Class cls) {
        dn5 dn5Var = jv3.a;
        cls.getClass();
        return (afh) jv3.b.j0(cls);
    }

    @Override // defpackage.uos
    public final fgh d(fgh fghVar) {
        return d3j.z(fghVar);
    }

    @Override // defpackage.uos
    public final lfh e(hhl hhlVar) {
        cfh cfhVarO = o(hhlVar);
        String name = hhlVar.getName();
        String signature = hhlVar.getSignature();
        return !e4y.a() ? new gyh(name, new vos(signature, cfhVarO, (okr) hhlVar, name, (byte) 1)) : new y49(cfhVarO, name, signature, hhlVar.getBoundReceiver());
    }

    @Override // defpackage.uos
    public final nfh f(jhl jhlVar) {
        cfh cfhVarO = o(jhlVar);
        String name = jhlVar.getName();
        String signature = jhlVar.getSignature();
        return !e4y.a() ? new hyh(name, new vos(cfhVarO, name, signature, (okr) jhlVar, (byte) 3)) : new a59(cfhVarO, name, signature, jhlVar.getBoundReceiver());
    }

    @Override // defpackage.uos
    public final zfh g(ikr ikrVar) {
        cfh cfhVarO = o(ikrVar);
        String name = ikrVar.getName();
        String signature = ikrVar.getSignature();
        return !e4y.a() ? new iyh(name, new vos(signature, cfhVarO, (okr) ikrVar, name, (byte) 0)) : new p59(cfhVarO, name, signature, ikrVar.getBoundReceiver());
    }

    @Override // defpackage.uos
    public final bgh h(kkr kkrVar) {
        cfh cfhVarO = o(kkrVar);
        String name = kkrVar.getName();
        String signature = kkrVar.getSignature();
        return !e4y.a() ? new jyh(name, new vos(cfhVarO, name, signature, (okr) kkrVar, (byte) 2)) : new s59(cfhVarO, name, signature, kkrVar.getBoundReceiver());
    }

    @Override // defpackage.uos
    public final cgh i(mkr mkrVar) {
        return new v59(o(mkrVar), mkrVar.getName(), mkrVar.getSignature());
    }

    @Override // defpackage.uos
    public final String j(j4e j4eVar) {
        w49 w49VarS = f6j.S(j4eVar);
        return w49VarS != null ? e3o.F(w49VarS) : super.j(j4eVar);
    }

    @Override // defpackage.uos
    public final String k(unh unhVar) {
        return j(unhVar);
    }

    @Override // defpackage.uos
    public final void l(igh ighVar, List list) {
        if (ighVar instanceof g2i) {
            ((g2i) ighVar).o(list);
        }
    }

    @Override // defpackage.uos
    public final fgh m(peh pehVar, List list, boolean z) {
        if (!(pehVar instanceof ym4)) {
            return e78.u(pehVar, list, z, Collections.EMPTY_LIST, null);
        }
        Class clsS = ((ym4) pehVar).s();
        dn5 dn5Var = jv3.a;
        clsS.getClass();
        list.getClass();
        if (list.isEmpty()) {
            return z ? (p3) jv3.d.j0(clsS) : (p3) jv3.c.j0(clsS);
        }
        ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) jv3.e.j0(clsS);
        Pair pair = new Pair(list, Boolean.valueOf(z));
        Object obj = concurrentHashMap.get(pair);
        if (obj == null) {
            p3 p3VarV = e78.v(jv3.a(clsS), list, z, y9a.b, 8);
            Object objPutIfAbsent = concurrentHashMap.putIfAbsent(pair, p3VarV);
            obj = objPutIfAbsent == null ? p3VarV : objPutIfAbsent;
        }
        obj.getClass();
        return (fgh) obj;
    }

    @Override // defpackage.uos
    public final igh n(ceh cehVar, rgh rghVar) {
        if (cehVar != null || (cehVar instanceof aeh)) {
            return new g2i(cehVar, rghVar);
        }
        i1f.i(cehVar, "Type parameter container must be a class or a callable: ");
        return null;
    }
}
