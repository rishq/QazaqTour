package defpackage;

import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import java.util.LinkedHashMap;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class w1b {
    public static final w1b b = new w1b(new rp00((k9c) null, (miw) null, (ah4) null, (ytu) null, (LinkedHashMap) null, ModuleDescriptor.MODULE_VERSION));
    public static final w1b c = new w1b(new rp00((k9c) null, (miw) null, (ah4) null, (ytu) null, (LinkedHashMap) null, 95));
    public final rp00 a;

    public w1b(rp00 rp00Var) {
        this.a = rp00Var;
    }

    public final w1b a(w1b w1bVar) {
        k9c k9cVar = w1bVar.a.a;
        if (k9cVar == null) {
            k9cVar = this.a.a;
        }
        rp00 rp00Var = w1bVar.a;
        miw miwVar = rp00Var.b;
        if (miwVar == null) {
            miwVar = this.a.b;
        }
        ah4 ah4Var = rp00Var.c;
        if (ah4Var == null) {
            ah4Var = this.a.c;
        }
        ytu ytuVar = rp00Var.d;
        if (ytuVar == null) {
            ytuVar = this.a.d;
        }
        boolean z = rp00Var.e;
        rp00 rp00Var2 = this.a;
        return new w1b(new rp00(k9cVar, miwVar, ah4Var, ytuVar, z || rp00Var2.e, sjk.h(rp00Var2.f, rp00Var.f)));
    }

    public final boolean equals(Object obj) {
        return (obj instanceof w1b) && ((w1b) obj).a.equals(this.a);
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        if (equals(b)) {
            return "ExitTransition.None";
        }
        if (equals(c)) {
            return "ExitTransition.KeepUntilTransitionsFinished";
        }
        StringBuilder sb = new StringBuilder("ExitTransition: \nFade - ");
        rp00 rp00Var = this.a;
        k9c k9cVar = rp00Var.a;
        sb.append(k9cVar != null ? k9cVar.toString() : null);
        sb.append(",\nSlide - ");
        miw miwVar = rp00Var.b;
        sb.append(miwVar != null ? miwVar.toString() : null);
        sb.append(",\nShrink - ");
        ah4 ah4Var = rp00Var.c;
        sb.append(ah4Var != null ? ah4Var.toString() : null);
        sb.append(",\nScale - ");
        ytu ytuVar = rp00Var.d;
        sb.append(ytuVar != null ? ytuVar.toString() : null);
        sb.append(",\nKeepUntilTransitionsFinished - ");
        sb.append(rp00Var.e);
        return sb.toString();
    }
}
