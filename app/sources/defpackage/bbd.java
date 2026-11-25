package defpackage;

import ch.qos.logback.classic.pattern.CallerDataConverter;
import ch.qos.logback.core.CoreConstants;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class bbd extends zad implements jw7 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bbd(vcw vcwVar, vcw vcwVar2) {
        super(vcwVar, vcwVar2);
        vcwVar.getClass();
        vcwVar2.getClass();
    }

    @Override // defpackage.jw7
    public final boolean L() {
        vcw vcwVar = this.c;
        return (vcwVar.c0().C() instanceof t310) && Intrinsics.f(vcwVar.c0(), this.d.c0());
    }

    @Override // defpackage.vmh
    public final vmh f0(bnh bnhVar) {
        vcw vcwVar = this.c;
        vcwVar.getClass();
        vcw vcwVar2 = this.d;
        vcwVar2.getClass();
        return new bbd(vcwVar, vcwVar2);
    }

    @Override // defpackage.od10
    public final od10 h0(boolean z) {
        return isg.A(this.c.h0(z), this.d.h0(z));
    }

    @Override // defpackage.od10
    /* JADX INFO: renamed from: i0 */
    public final od10 f0(bnh bnhVar) {
        vcw vcwVar = this.c;
        vcwVar.getClass();
        vcw vcwVar2 = this.d;
        vcwVar2.getClass();
        return new bbd(vcwVar, vcwVar2);
    }

    @Override // defpackage.od10
    public final od10 j0(t210 t210Var) {
        t210Var.getClass();
        return isg.A(this.c.j0(t210Var), this.d.j0(t210Var));
    }

    @Override // defpackage.jw7
    public final od10 l(vmh vmhVar) {
        od10 od10VarA;
        vmhVar.getClass();
        od10 od10VarG0 = vmhVar.g0();
        if (od10VarG0 instanceof zad) {
            od10VarA = od10VarG0;
        } else {
            if (!(od10VarG0 instanceof vcw)) {
                k530.a();
                return null;
            }
            vcw vcwVar = (vcw) od10VarG0;
            od10VarA = isg.A(vcwVar, vcwVar.h0(true));
        }
        return c8j.T(od10VarA, od10VarG0);
    }

    @Override // defpackage.zad
    public final String toString() {
        return "(" + this.c + CallerDataConverter.DEFAULT_RANGE_DELIMITER + this.d + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
