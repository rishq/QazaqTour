package defpackage;

import io.ktor.http.LinkHeader;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class gxh implements iwq {
    public static final /* synthetic */ dgh[] h = {new lkr(gxh.class, "fqName", "getFqName()Lorg/jetbrains/kotlin/name/FqName;", 0), new lkr(gxh.class, LinkHeader.Parameters.Type, "getType()Lorg/jetbrains/kotlin/types/SimpleType;", 0), new lkr(gxh.class, "allValueArguments", "getAllValueArguments()Ljava/util/Map;", 0)};
    public final opv a;
    public final ans b;
    public final acj c;
    public final bcj d;
    public final oeu e;
    public final bcj f;
    public final boolean g;

    public gxh(ans ansVar, opv opvVar, boolean z) {
        opvVar.getClass();
        ansVar.getClass();
        this.a = opvVar;
        this.b = ansVar;
        b00 b00Var = (b00) opvVar.b;
        fcj fcjVar = (fcj) b00Var.a;
        this.c = new acj(fcjVar, new fxh(this, (byte) 0));
        this.d = new bcj(fcjVar, new fxh(this, (byte) 1));
        this.e = jy9.J(ansVar);
        this.f = new bcj((fcj) b00Var.a, new fxh(this, (byte) 2));
        this.g = z;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final z66 a(bns bnsVar) {
        yns ensVar;
        vmh vmhVarH;
        if (bnsVar instanceof sns) {
            return e3o.r(((sns) bnsVar).b, null);
        }
        if (bnsVar instanceof qns) {
            Enum r6 = ((qns) bnsVar).b;
            Class<?> enclosingClass = r6.getClass();
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            enclosingClass.getClass();
            return new fsa(zms.a(enclosingClass), ckl.e(r6.name()));
        }
        boolean z = bnsVar instanceof dns;
        opv opvVar = this.a;
        if (z) {
            dns dnsVar = (dns) bnsVar;
            ckl cklVar = dnsVar.a;
            if (cklVar == null) {
                cklVar = bbh.b;
            }
            cklVar.getClass();
            ArrayList arrayListA = dnsVar.a();
            if (!hzg.D((vcw) bb20.V(this.d, h[1]))) {
                x9l x9lVarD = y69.d(this);
                x9lVarD.getClass();
                lc20 lc20VarM = psg.M(cklVar, x9lVarD);
                if (lc20VarM == null || (vmhVarH = lc20VarM.getType()) == null) {
                    vmhVarH = ((aal) ((b00) opvVar.b).h).f.h(oua.c(mua.UNKNOWN_ARRAY_ELEMENT_TYPE_OF_ANNOTATION_ARGUMENT, new String[0]), sc20.INVARIANT);
                }
                ArrayList arrayList = new ArrayList(jz4.q(10, arrayListA));
                Iterator it = arrayListA.iterator();
                while (it.hasNext()) {
                    z66 z66VarA = a((bns) it.next());
                    if (z66VarA == null) {
                        z66VarA = new ren(null);
                    }
                    arrayList.add(z66VarA);
                }
                return new x410(arrayList, vmhVarH);
            }
        } else {
            if (bnsVar instanceof cns) {
                return new xg1((Object) new gxh(new ans(((cns) bnsVar).b), opvVar, false));
            }
            if (bnsVar instanceof mns) {
                Class cls = ((mns) bnsVar).b;
                if (cls.isPrimitive()) {
                    ensVar = new wns(cls);
                } else if ((cls instanceof GenericArrayType) || cls.isArray()) {
                    ensVar = new ens(cls);
                } else {
                    ensVar = cls instanceof WildcardType ? new bos((WildcardType) cls) : new nns(cls);
                }
                vmh vmhVarN = ((rt60) opvVar.e).N(ensVar, oie.I(q410.COMMON, false, null, 7));
                if (!hzg.D(vmhVarN)) {
                    vmh vmhVarB = vmhVarN;
                    int i = 0;
                    while (zkh.z(vmhVarB)) {
                        vmhVarB = ((c410) CollectionsKt.x0(vmhVarB.R())).b();
                        vmhVarB.getClass();
                        i++;
                    }
                    do4 do4VarC = vmhVarB.c0().C();
                    if (do4VarC instanceof x9l) {
                        jn4 jn4VarF = y69.f(do4VarC);
                        return jn4VarF == null ? new oeh(new leh(vmhVarN)) : new oeh(jn4VarF, i);
                    }
                    if (do4VarC instanceof t310) {
                        evd evdVarI = j2x.a.i();
                        return new oeh(new jn4(evdVarI.b(), evdVarI.a.g()), 0);
                    }
                }
            }
        }
        return null;
    }

    @Override // defpackage.hg1
    public final ysw c() {
        return this.e;
    }

    @Override // defpackage.hg1
    public final Map d() {
        return (Map) bb20.V(this.f, h[2]);
    }

    @Override // defpackage.hg1
    public final evd e() {
        dgh dghVar = h[0];
        acj acjVar = this.c;
        acjVar.getClass();
        dghVar.getClass();
        return (evd) acjVar.invoke();
    }

    @Override // defpackage.hg1
    public final vmh getType() {
        return (vcw) bb20.V(this.d, h[1]);
    }

    public final String toString() {
        return p69.c.p(this, null);
    }
}
