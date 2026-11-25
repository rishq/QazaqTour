package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class emh extends plh implements dfh, wfh {
    /* JADX WARN: Illegal instructions before constructor call */
    public emh() {
        beh behVar = beh.k;
        behVar.getClass();
        super(behVar);
    }

    @Override // defpackage.dos
    public final cfh B() {
        return H().d;
    }

    public mkh E() {
        return H().g.d;
    }

    @Override // defpackage.dos
    public final Object F() {
        return H().f;
    }

    public abstract omh H();

    @Override // defpackage.zdh
    public final List getAnnotations() {
        Annotation[] annotations;
        if (vzd.w(H())) {
            return y9a.b;
        }
        Member memberB = v().b();
        List listX = null;
        Method method = memberB instanceof Method ? (Method) memberB : null;
        if (method != null && (annotations = method.getAnnotations()) != null) {
            listX = w52.X(annotations);
        }
        if (listX == null) {
            listX = y9a.b;
        }
        return xa20.t(listX);
    }

    @Override // defpackage.aeh, defpackage.lgh
    public final List getTypeParameters() {
        return H().getTypeParameters();
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        ep20 ep20Var;
        sgh sghVarS;
        mkh mkhVarE = E();
        return (mkhVarE == null || (ep20Var = (ep20) nb2.w.q(mkhVarE, nb2.a[46])) == null || (sghVarS = wv7.S(ep20Var)) == null) ? H().getVisibility() : sghVarS;
    }

    @Override // defpackage.dfh
    public final boolean isExternal() {
        mkh mkhVarE = E();
        return mkhVarE != null && nb2.y.p(mkhVarE, nb2.a[49]);
    }

    @Override // defpackage.dfh
    public final boolean isInfix() {
        return false;
    }

    @Override // defpackage.dfh
    public final boolean isInline() {
        mkh mkhVarE = E();
        return mkhVarE != null && nb2.z.p(mkhVarE, nb2.a[50]);
    }

    @Override // defpackage.dfh
    public final boolean isOperator() {
        return false;
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.dos
    public final h6l k() {
        h6l h6lVar;
        mkh mkhVarE = E();
        return (mkhVarE == null || (h6lVar = (h6l) nb2.x.q(mkhVarE, nb2.a[47])) == null) ? H().k() : h6lVar;
    }

    @Override // defpackage.dos
    public final yw3 x() {
        return null;
    }

    @Override // defpackage.dos
    public final dos y(cfh cfhVar, beh behVar) {
        cfhVar.getClass();
        behVar.getClass();
        throw new IllegalStateException("Property accessors can only be copied by copying the corresponding property");
    }
}
