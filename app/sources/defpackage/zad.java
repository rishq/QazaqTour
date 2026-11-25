package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes2.dex */
public abstract class zad extends od10 implements cbd {
    public final vcw c;
    public final vcw d;

    public zad(vcw vcwVar, vcw vcwVar2) {
        vcwVar.getClass();
        vcwVar2.getClass();
        this.c = vcwVar;
        this.d = vcwVar2;
    }

    @Override // defpackage.vmh
    public final List R() {
        return k0().R();
    }

    @Override // defpackage.vmh
    public final t210 a0() {
        return k0().a0();
    }

    @Override // defpackage.vmh
    public final y210 c0() {
        return k0().c0();
    }

    @Override // defpackage.vmh
    public final boolean d0() {
        return k0().d0();
    }

    public vcw k0() {
        return this.c;
    }

    public String l0(p69 p69Var, p69 p69Var2) {
        boolean zP = p69Var2.a.p();
        vcw vcwVar = this.d;
        vcw vcwVar2 = this.c;
        if (!zP) {
            return p69Var.x(p69Var.Q(vcwVar2), p69Var.Q(vcwVar), z7j.I(this));
        }
        return "(" + p69Var.Q(vcwVar2) + CallerDataConverter.DEFAULT_RANGE_DELIMITER + p69Var.Q(vcwVar) + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }

    public String toString() {
        return p69.e.Q(this);
    }

    @Override // defpackage.vmh
    public kuk w() {
        return k0().w();
    }
}
