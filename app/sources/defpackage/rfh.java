package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.a;
import kotlin.jvm.functions.Function0;
import kotlin.text.c;

/* JADX INFO: loaded from: classes6.dex */
public final class rfh implements Function0 {
    public final /* synthetic */ byte b;
    public final sfh c;
    public final tfh d;

    public rfh(tfh tfhVar, sfh sfhVar) {
        this.b = (byte) 0;
        this.d = tfhVar;
        this.c = sfhVar;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00ac  */
    /* JADX WARN: Code duplicated, block: B:67:0x015a  */
    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws ClassNotFoundException {
        String str;
        dgh ylhVar;
        byte b = this.b;
        tfh tfhVar = this.d;
        sfh sfhVar = this.c;
        switch (b) {
            case 0:
                Class cls = tfhVar.c;
                if (!e4y.c) {
                    kuk kukVarD = sfhVar.d();
                    Iterable<kuk> iterableC = kukVarD instanceof y79 ? a.c(kukVarD) : kukVarD instanceof dd4 ? w52.X(((dd4) kukVarD).c) : y9a.b;
                    ArrayList arrayList = new ArrayList(jz4.q(10, iterableC));
                    for (kuk kukVar : iterableC) {
                        kukVar.getClass();
                        y79 y79Var = (y79) kukVar;
                        arrayList.add(uhj.M(y79Var.h, (dkl) y79Var.b.b, false, 6));
                    }
                    return arrayList;
                }
                Metadata metadata = (Metadata) cls.getAnnotation(Metadata.class);
                nie nieVarM = metadata != null ? ml6.M(metadata) : null;
                if (nieVarM instanceof dlh) {
                    return a.c(((dlh) nieVarM).j);
                }
                if (nieVarM instanceof flh) {
                    return a.c(((flh) nieVarM).j);
                }
                if (!(nieVarM instanceof elh)) {
                    return y9a.b;
                }
                List list = ((elh) nieVarM).j;
                ArrayList arrayList2 = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Class<?> clsLoadClass = zms.d(cls).loadClass(c.r((String) it.next(), '/', CoreConstants.DOT));
                    clsLoadClass.getClass();
                    afh afhVar = (afh) jv3.b.j0(clsLoadClass);
                    afhVar.getClass();
                    oz4.w(arrayList2, ((sfh) ((tfh) afhVar).d.getValue()).a());
                }
                return arrayList2;
            case 1:
                jos josVarB = sfhVar.b();
                if (josVarB != null) {
                    k3g k3gVar = josVarB.b;
                    str = k3gVar.b;
                    if (((blh) k3gVar.d) != blh.MULTIFILE_CLASS_PART) {
                        str = null;
                    }
                } else {
                    str = null;
                }
                if (str == null || str.length() <= 0) {
                    return null;
                }
                ClassLoader classLoaderD = zms.d(tfhVar.c);
                String strReplace = str.replace('/', CoreConstants.DOT);
                strReplace.getClass();
                return classLoaderD.loadClass(strReplace);
            default:
                boolean z = e4y.a;
                tfh tfhVar2 = this.d;
                if (z) {
                    jeh jehVar = new jeh(tfhVar2, (byte) 1);
                    Collection<eh8> collectionL = rzi.L(sfhVar.d(), null, 3);
                    ArrayList arrayList3 = new ArrayList();
                    for (eh8 eh8Var : collectionL) {
                        t49 t49Var = eh8Var instanceof fw3 ? (t49) eh8Var.Q(jehVar, Unit.a) : null;
                        if (t49Var != null) {
                            arrayList3.add(t49Var);
                        }
                    }
                    return CollectionsKt.M0(arrayList3);
                }
                ArrayList arrayList4 = new ArrayList();
                for (kkh kkhVar : sfhVar.a()) {
                    for (lkh lkhVar : kkhVar.b) {
                        lkhVar.getClass();
                        ArrayList arrayList5 = lkhVar.h;
                        String str2 = lkhVar.b;
                        byte b2 = arrayList5.isEmpty() ? lkhVar.f != null ? (byte) 1 : (byte) 0 : (byte) -1;
                        String strT = wv7.t(lkhVar, tfhVar2);
                        if (strT == null) {
                            throw new zo6(rr4.l("No field or getter signature for property: ", str2));
                        }
                        Object obj = hw3.NO_RECEIVER;
                        if (nb2.f(lkhVar)) {
                            if (b2 == -1) {
                                ylhVar = new ylh(tfhVar2, strT, obj, lkhVar, beh.k);
                            } else if (b2 == 0) {
                                ylhVar = new ulh(tfhVar2, strT, obj, lkhVar, beh.k);
                            } else if (b2 != 1) {
                                ylhVar = null;
                            } else {
                                ylhVar = new wlh(tfhVar2, strT, obj, lkhVar, beh.k);
                            }
                        } else if (b2 == -1) {
                            ylhVar = new qmh(tfhVar2, strT, obj, lkhVar, beh.k);
                        } else if (b2 == 0) {
                            ylhVar = new kmh(tfhVar2, strT, obj, lkhVar, beh.k);
                        } else if (b2 != 1) {
                            ylhVar = null;
                        } else {
                            ylhVar = new nmh(tfhVar2, strT, obj, lkhVar, beh.k);
                        }
                        if (ylhVar == null) {
                            StringBuilder sbW = rr4.w("Unsupported property: name=", str2, " signature=", strT, " container=");
                            sbW.append(tfhVar2);
                            throw new zo6(sbW.toString());
                        }
                        arrayList4.add(ylhVar);
                    }
                    for (ikh ikhVar : kkhVar.a) {
                        ikhVar.getClass();
                        och ochVarG = iym.G(ikhVar);
                        if (ochVarG == null) {
                            ktg.i(ikhVar.b, "No signature for function: ");
                            return null;
                        }
                        arrayList4.add(new bmh(tfhVar2, ochVarG.toString(), hw3.NO_RECEIVER, ikhVar, beh.k));
                    }
                }
                return CollectionsKt.M0(arrayList4);
        }
    }

    public /* synthetic */ rfh(sfh sfhVar, tfh tfhVar, byte b) {
        this.b = b;
        this.c = sfhVar;
        this.d = tfhVar;
    }
}
