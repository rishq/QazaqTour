package defpackage;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.IntRange;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class jxh extends m1 {
    public final bcj d;
    public final /* synthetic */ kxh e;

    /* JADX WARN: Illegal instructions before constructor call */
    public jxh(kxh kxhVar) {
        this.e = kxhVar;
        opv opvVar = kxhVar.k;
        super((fcj) ((b00) opvVar.b).a);
        this.d = new bcj((fcj) ((b00) opvVar.b).a, new ixh(kxhVar, (byte) 2));
    }

    @Override // defpackage.y210
    public final do4 C() {
        return this.e;
    }

    @Override // defpackage.y210
    public final boolean E() {
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:103:0x0249  */
    /* JADX WARN: Code duplicated, block: B:104:0x025d  */
    /* JADX WARN: Code duplicated, block: B:106:0x0260  */
    /* JADX WARN: Code duplicated, block: B:108:0x0265  */
    /* JADX WARN: Code duplicated, block: B:111:0x026e  */
    /* JADX WARN: Code duplicated, block: B:114:0x0283 A[LOOP:1: B:112:0x027d->B:114:0x0283, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x02a4  */
    /* JADX WARN: Code duplicated, block: B:119:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:122:0x02b1  */
    /* JADX WARN: Code duplicated, block: B:16:0x0082  */
    /* JADX WARN: Code duplicated, block: B:55:0x0100  */
    /* JADX WARN: Code duplicated, block: B:59:0x0113  */
    /* JADX WARN: Code duplicated, block: B:84:0x01dd  */
    /* JADX WARN: Code duplicated, block: B:87:0x0218  */
    /* JADX WARN: Code duplicated, block: B:90:0x0225  */
    /* JADX WARN: Code duplicated, block: B:93:0x022e  */
    /* JADX WARN: Code duplicated, block: B:94:0x0233  */
    @Override // defpackage.h6
    public final Collection a() {
        Collection<nns> collection;
        String str;
        evd evdVar;
        v5x v5xVar;
        evd evdVar2;
        ArrayList arrayList;
        vcw vcwVarY;
        x9l x9lVar;
        vmh vmhVarH;
        List listC;
        ArrayList arrayList2;
        vmh vmhVarN;
        vmh vmhVarG;
        y210 y210VarC0;
        y210 y210VarC1;
        kxh kxhVar = this.e;
        opv opvVar = kxhVar.k;
        Class cls = kxhVar.i.a;
        int i = 2;
        if (Intrinsics.f(cls, Object.class)) {
            collection = y9a.b;
        } else {
            lb1 lb1Var = new lb1(2);
            Type genericSuperclass = cls.getGenericSuperclass();
            lb1Var.c(genericSuperclass != null ? genericSuperclass : Object.class);
            lb1Var.g(cls.getGenericInterfaces());
            ArrayList arrayList3 = lb1Var.b;
            List listJ = iz4.j(arrayList3.toArray(new Type[arrayList3.size()]));
            ArrayList arrayList4 = new ArrayList(jz4.q(10, listJ));
            Iterator it = listJ.iterator();
            while (it.hasNext()) {
                arrayList4.add(new nns((Type) it.next()));
            }
            collection = arrayList4;
        }
        ArrayList arrayList5 = new ArrayList(collection.size());
        ArrayList<yns> arrayList6 = new ArrayList(0);
        hxh hxhVar = kxhVar.v;
        evd evdVar3 = bbh.p;
        evdVar3.getClass();
        hg1 hg1VarB0 = hxhVar.B0(evdVar3);
        if (hg1VarB0 == null) {
            evdVar = null;
            break;
        }
        Object objY0 = CollectionsKt.y0(hg1VarB0.d().values());
        idx idxVar = objY0 instanceof idx ? (idx) objY0 : null;
        if (idxVar != null && (str = (String) idxVar.a) != null) {
            v5x v5xVar2 = v5x.BEGINNING;
            int length = str.length();
            int i2 = 0;
            while (true) {
                if (i2 < length) {
                    char cCharAt = str.charAt(i2);
                    int i3 = gvd.a[v5xVar2.ordinal()];
                    if (i3 != 1 && i3 != i) {
                        if (i3 != 3) {
                            k530.a();
                            return null;
                        }
                        if (cCharAt == '.') {
                            v5xVar = v5x.AFTER_DOT;
                            v5xVar2 = v5xVar;
                        } else if (!Character.isJavaIdentifierPart(cCharAt)) {
                        }
                        i2++;
                        i = 2;
                    } else if (Character.isJavaIdentifierStart(cCharAt)) {
                        v5xVar = v5x.MIDDLE;
                        v5xVar2 = v5xVar;
                        i2++;
                        i = 2;
                    }
                } else if (v5xVar2 != v5x.AFTER_DOT) {
                    evdVar = new evd(str);
                    break;
                }
                evdVar = null;
                break;
            }
        } else {
            evdVar = null;
            break;
        }
        if (evdVar != null) {
            fvd fvdVar = evdVar.a;
            if (fvdVar.c()) {
                evdVar = null;
            } else {
                ckl cklVar = k2x.j;
                cklVar.getClass();
                if (!fvdVar.h(cklVar)) {
                    evdVar = null;
                }
            }
        } else {
            evdVar = null;
        }
        if (evdVar == null) {
            LinkedHashMap linkedHashMap = s9c.a;
            evdVar2 = (evd) s9c.b.get(y69.g(kxhVar));
            if (evdVar2 == null) {
                vcwVarY = null;
            }
            for (nns nnsVar : collection) {
                vmhVarN = ((rt60) opvVar.e).N(nnsVar, oie.I(q410.SUPERTYPE, false, null, 7));
                Object obj = opvVar.b;
                kbw kbwVar = new kbw(null, false, opvVar, rg1.TYPE_USE, true);
                vmhVarG = ug5.j(vmhVarN.g0(), kbwVar.A(vmhVarN, y9a.b, null, false), 0, kbwVar.b0()).g();
                if (vmhVarG != null) {
                    vmhVarN = vmhVarG;
                }
                if (vmhVarN.c0().C() instanceof u6n) {
                    arrayList6.add(nnsVar);
                }
                y210VarC0 = vmhVarN.c0();
                if (vcwVarY != null) {
                    y210VarC1 = vcwVarY.c0();
                } else {
                    y210VarC1 = null;
                }
                if (!Intrinsics.f(y210VarC0, y210VarC1) && !zkh.y(vmhVarN)) {
                    arrayList5.add(vmhVarN);
                }
            }
            x9lVar = kxhVar.j;
            if (x9lVar != null) {
                vmhVarH = new m410(lwi.S(x9lVar, kxhVar)).h(x9lVar.H(), sc20.INVARIANT);
            } else {
                vmhVarH = null;
            }
            if (vmhVarH != null) {
                arrayList5.add(vmhVarH);
            }
            if (vcwVarY != null) {
                arrayList5.add(vcwVarY);
            }
            if (!arrayList6.isEmpty()) {
                if (arrayList5.isEmpty()) {
                    listC = a.c(((aal) ((b00) opvVar.b).h).f.e());
                } else {
                    listC = CollectionsKt.M0(arrayList5);
                }
                return listC;
            }
            Object obj2 = opvVar.b;
            arrayList2 = new ArrayList(jz4.q(10, arrayList6));
            for (yns ynsVar : arrayList6) {
                ynsVar.getClass();
                arrayList2.add(((nns) ynsVar).a.toString());
            }
            bwm.u("Incomplete hierarchy for class ", kxhVar.getName(), ", unresolved classes ", arrayList2);
            return null;
        }
        evdVar2 = evdVar;
        fvd fvdVar2 = evdVar2.a;
        aal aalVar = (aal) ((b00) opvVar.b).h;
        y3n y3nVar = y3n.FROM_JAVA_LOADER;
        int i4 = y69.a;
        y3nVar.getClass();
        fvdVar2.c();
        do4 do4VarC = aalVar.I(evdVar2.b()).i.c(fvdVar2.g(), y3nVar);
        x9l x9lVar2 = do4VarC instanceof x9l ? (x9l) do4VarC : null;
        if (x9lVar2 == null) {
            vcwVarY = null;
        } else {
            int size = x9lVar2.f().getParameters().size();
            List parameters = kxhVar.q.getParameters();
            parameters.getClass();
            int size2 = parameters.size();
            if (size2 == size) {
                List list = parameters;
                arrayList = new ArrayList(jz4.q(10, list));
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new d410(((t310) it2.next()).H(), sc20.INVARIANT));
                }
            } else if (size2 == 1 && size > 1 && evdVar == null) {
                d410 d410Var = new d410(((t310) CollectionsKt.x0(parameters)).H(), sc20.INVARIANT);
                IntRange intRange = new IntRange(1, size, 1);
                arrayList = new ArrayList(jz4.q(10, intRange));
                Iterator it3 = intRange.iterator();
                while (((oug) it3).d) {
                    ((hug) it3).nextInt();
                    arrayList.add(d410Var);
                }
            } else {
                vcwVarY = null;
            }
            t210.c.getClass();
            vcwVarY = isg.Y(t210.d, x9lVar2, arrayList);
        }
        while (r13.hasNext()) {
            vmhVarN = ((rt60) opvVar.e).N(nnsVar, oie.I(q410.SUPERTYPE, false, null, 7));
            Object obj3 = opvVar.b;
            kbw kbwVar2 = new kbw(null, false, opvVar, rg1.TYPE_USE, true);
            vmhVarG = ug5.j(vmhVarN.g0(), kbwVar2.A(vmhVarN, y9a.b, null, false), 0, kbwVar2.b0()).g();
            if (vmhVarG != null) {
                vmhVarN = vmhVarG;
            }
            if (vmhVarN.c0().C() instanceof u6n) {
                arrayList6.add(nnsVar);
            }
            y210VarC0 = vmhVarN.c0();
            if (vcwVarY != null) {
                y210VarC1 = vcwVarY.c0();
            } else {
                y210VarC1 = null;
            }
            if (!Intrinsics.f(y210VarC0, y210VarC1)) {
                arrayList5.add(vmhVarN);
            }
        }
        x9lVar = kxhVar.j;
        if (x9lVar != null) {
            vmhVarH = new m410(lwi.S(x9lVar, kxhVar)).h(x9lVar.H(), sc20.INVARIANT);
        } else {
            vmhVarH = null;
        }
        if (vmhVarH != null) {
            arrayList5.add(vmhVarH);
        }
        if (vcwVarY != null) {
            arrayList5.add(vcwVarY);
        }
        if (!arrayList6.isEmpty()) {
            if (arrayList5.isEmpty()) {
                listC = CollectionsKt.M0(arrayList5);
            } else {
                listC = a.c(((aal) ((b00) opvVar.b).h).f.e());
            }
            return listC;
        }
        Object obj4 = opvVar.b;
        arrayList2 = new ArrayList(jz4.q(10, arrayList6));
        while (r2.hasNext()) {
            ynsVar.getClass();
            arrayList2.add(((nns) ynsVar).a.toString());
        }
        bwm.u("Incomplete hierarchy for class ", kxhVar.getName(), ", unresolved classes ", arrayList2);
        return null;
    }

    @Override // defpackage.h6
    public final hct e() {
        Object obj = this.e.k.b;
        return hct.r;
    }

    @Override // defpackage.y210
    public final List getParameters() {
        return (List) this.d.invoke();
    }

    @Override // defpackage.m1
    /* JADX INFO: renamed from: j */
    public final x9l C() {
        return this.e;
    }

    public final String toString() {
        String strB = this.e.getName().b();
        strB.getClass();
        return strB;
    }
}
