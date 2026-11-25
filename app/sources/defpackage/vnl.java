package defpackage;

import java.util.ArrayList;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-20df60fc40ae2f5bee5b696c3ab74fa9a1dd65eb46982cc78a763d2eb7022cda */
/* JADX INFO: loaded from: classes.dex */
public final class vnl extends fnl {
    public final pjm h;
    public final String i;
    public final Object j;
    public final ArrayList k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vnl(pjm pjmVar, Object obj, Map map) {
        super(pjmVar.b(cn1.R(xnl.class)), (ceh) null, map);
        pjmVar.getClass();
        obj.getClass();
        map.getClass();
        this.k = new ArrayList();
        this.h = pjmVar;
        this.j = obj;
    }

    @Override // defpackage.fnl
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public final unl a() {
        unl unlVar = (unl) super.a();
        zez zezVar = unlVar.h;
        zezVar.f(this.k);
        Object obj = this.j;
        String str = this.i;
        if (str == null && obj == null) {
            if (this.c != null) {
                k530.f("You must set a start destination route");
                return null;
            }
            k530.f("You must set a start destination id");
            return null;
        }
        if (str != null) {
            zezVar.F(str);
            return unlVar;
        }
        if (obj != null) {
            zezVar.E(obj);
            return unlVar;
        }
        zezVar.D();
        return unlVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vnl(pjm pjmVar, String str, String str2) {
        super(pjmVar.b(cn1.R(xnl.class)), -1, str2);
        pjmVar.getClass();
        str.getClass();
        this.k = new ArrayList();
        this.h = pjmVar;
        this.i = str;
    }
}
