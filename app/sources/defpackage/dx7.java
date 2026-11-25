package defpackage;

import ch.qos.logback.core.CoreConstants;
import java.io.Serializable;
import kotlin.jvm.functions.Function1;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes6.dex */
public final class dx7 extends psg {
    public final /* synthetic */ byte k;
    public final /* synthetic */ Object l;
    public final /* synthetic */ Serializable m;

    public dx7(els elsVar, Function1 function1) {
        this.k = (byte) 1;
        this.m = elsVar;
        this.l = function1;
    }

    @Override // defpackage.psg
    public final Object b0() {
        byte b = this.k;
        Object obj = this.m;
        switch (b) {
            case 0:
                return Boolean.valueOf(((boolean[]) obj)[0]);
            case 1:
                return (fw3) ((els) obj).b;
            default:
                nbh nbhVar = (nbh) ((els) obj).b;
                return nbhVar == null ? nbh.NOT_CONSIDERED : nbhVar;
        }
    }

    @Override // defpackage.psg
    public void r(Object obj) {
        switch (this.k) {
            case 1:
                fw3 fw3Var = (fw3) obj;
                fw3Var.getClass();
                els elsVar = (els) this.m;
                if (elsVar.b == null && ((Boolean) ((Function1) this.l).invoke(fw3Var)).booleanValue()) {
                    elsVar.b = fw3Var;
                    break;
                }
                break;
        }
    }

    @Override // defpackage.psg
    public final boolean s(Object obj) {
        byte b = this.k;
        Object obj2 = this.l;
        Object obj3 = this.m;
        switch (b) {
            case 0:
                boolean[] zArr = (boolean[]) obj3;
                if (((Boolean) ((Function1) obj2).invoke(obj)).booleanValue()) {
                    zArr[0] = true;
                }
                return !zArr[0];
            case 1:
                ((fw3) obj).getClass();
                return ((els) obj3).b == null;
            default:
                x9l x9lVar = (x9l) obj;
                els elsVar = (els) obj3;
                x9lVar.getClass();
                String str = (String) obj2;
                String str2 = v6h.a;
                jn4 jn4VarG = v6h.g(y69.g(x9lVar).a);
                String strE = d6e.e(CoreConstants.DOT, jn4VarG != null ? wbh.b(jn4VarG) : b0f.h(x9lVar, e0t.w), str);
                if (tbh.b.contains(strE)) {
                    elsVar.b = nbh.HIDDEN;
                } else if (tbh.d.contains(strE)) {
                    elsVar.b = nbh.VISIBLE;
                } else if (tbh.c.contains(strE)) {
                    elsVar.b = nbh.DEPRECATED_LIST_METHODS;
                } else if (tbh.a.contains(strE)) {
                    elsVar.b = nbh.DROP;
                }
                return elsVar.b == null;
        }
    }

    public /* synthetic */ dx7(Object obj, Serializable serializable, byte b) {
        this.k = b;
        this.l = obj;
        this.m = serializable;
    }
}
