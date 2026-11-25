package defpackage;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Member;
import java.lang.reflect.Modifier;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public abstract class u5h extends eos {
    public final cfh d;
    public final Member e;
    public final Object f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5h(cfh cfhVar, Member member, Object obj, beh behVar) {
        super(behVar);
        cfhVar.getClass();
        behVar.getClass();
        this.d = cfhVar;
        this.e = member;
        this.f = obj;
    }

    @Override // defpackage.dos
    public final cfh B() {
        return this.d;
    }

    @Override // defpackage.dos
    public final Object F() {
        return this.f;
    }

    @Override // defpackage.zdh
    public final List getAnnotations() {
        Member memberB = v().b();
        AnnotatedElement annotatedElement = memberB instanceof AnnotatedElement ? (AnnotatedElement) memberB : null;
        if (annotatedElement == null) {
            return y9a.b;
        }
        Annotation[] annotations = annotatedElement.getAnnotations();
        annotations.getClass();
        return xa20.t(w52.X(annotations));
    }

    @Override // defpackage.aeh
    public final sgh getVisibility() {
        int modifiers = this.e.getModifiers();
        if (Modifier.isPublic(modifiers)) {
            return sgh.PUBLIC;
        }
        if (Modifier.isPrivate(modifiers)) {
            return sgh.PRIVATE;
        }
        return null;
    }

    @Override // defpackage.aeh, defpackage.dfh
    public final boolean isSuspend() {
        return false;
    }

    @Override // defpackage.dos
    public h6l k() {
        h6l h6lVar = this.b.b;
        if (h6lVar != null) {
            return h6lVar;
        }
        Member member = this.e;
        if (Modifier.isFinal(member.getModifiers()) || ml6.J(member)) {
            return h6l.FINAL;
        }
        return Modifier.isAbstract(member.getModifiers()) ? h6l.ABSTRACT : h6l.OPEN;
    }

    @Override // defpackage.dos
    public final boolean p() {
        int modifiers = this.e.getModifiers();
        evd evdVar = xa20.a;
        return (Modifier.isPublic(modifiers) || Modifier.isProtected(modifiers) || Modifier.isPrivate(modifiers)) ? false : true;
    }
}
